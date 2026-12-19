"""Run from the public Android project root, before building."""
import json
import re
from pathlib import Path
from urllib.parse import unquote

SITE = 'https://moyoung-dev.github.io/watch-sdk-android/'
JAVA = 'sample/src/main/java/com/crrepa/sdk/sample/'
REPO = 'https://github.com/moyoung-dev/watch-sdk-android'
ROOT_FILES = {
    '.gitignore', 'README.md', 'README_CN.md', 'LICENSE', 'THIRD_PARTY_NOTICES.txt',
    'SECURITY.md', 'SUPPORT.md', 'CHANGELOG.md', 'gradlew', 'gradlew.bat',
    'build.gradle', 'gradle.properties', 'settings.gradle', 'gradle/wrapper/gradle-wrapper.jar',
    'gradle/wrapper/gradle-wrapper.properties', 'sample/build.gradle', 'sample/.gitignore',
    'sample/lint-baseline.xml', 'sample/proguard-rules.pro', 'sample/src/main/AndroidManifest.xml',
    'docs/.nojekyll', 'docs/index.html', 'docs/versions.json', '.github/workflows/android.yml',
    '.github/pull_request_template.md', '.github/check.py',
    *('screenshots/' + name + '.png' for name in ('device', 'features', 'logs')),
    *('.github/ISSUE_TEMPLATE/' + name + '.yml' for name in
      ('bug_report', 'device_compatibility', 'feature_request', 'documentation', 'config'))
}
SOURCE = re.compile(r'(?:' + JAVA + r'(?:examples/)?\w+\.java|sample/src/main/res/[\w-]+/\w+\.xml)')
PRIVATE = re.compile(
    r'/Users/|/home/[^/]+/|file:///|\.aliyun\.com|publish_config|credentials\s*\{|'
    r'project\([\x27"]:|/internal/|[A-Fa-f0-9]{2}(?::[A-Fa-f0-9]{2}){5}|'
    r'BEGIN [A-Z ]*PRIVATE KEY|(?:github_pat_|ghp_)[\w]{20,}|'
    r'(?i:(?:password|api_key|secret|access_token)\s*[:=]\s*["\x27]?\S{5,})')


def require(ok, message):
    if not ok:
        raise ValueError(message)


def check():
    meta = json.loads(Path('docs/versions.json').read_text())
    version = meta['latest']
    require(version in meta['versions'], 'Latest guide missing')
    expected = ROOT_FILES.copy()
    for v in meta['versions']:
        require(re.fullmatch(r'\d+\.\d+\.\d+', v), 'Invalid version')
        expected.add(f'docs/versions/{v}/index.html')
    found = set()
    for path in Path('.').rglob('*'):
        if path.parts[0] == '.git':
            continue
        require(not path.is_symlink(), f'Symlink: {path}')
        if path.is_dir():
            continue
        name = str(path)
        require(name in expected or SOURCE.fullmatch(name), f'Unexpected file: {name}')
        found.add(name)
        if path.suffix not in ('.jar', '.png') and name != '.github/check.py':
            require(not PRIVATE.search(path.read_text()), f'Private content: {name}')
    require(expected <= found, f'Missing: {expected - found}')
    guide = Path('docs/index.html').read_text()
    for name, prefix in [('README.md', 'en-'), ('README_CN.md', '')]:
        text = Path(name).read_text()
        require(SITE + '#'+prefix+'home' in text, name)
        require(not re.search(r'@[A-Z]+@', text), f'Unexpanded field: {name}')
        for url in re.findall(r'\]\(([^)]+)\)|<img src="([^"]+)"', text):
            link = unquote(url[0] or url[1])
            if link.startswith(SITE):
                require(link.startswith((SITE+'#', SITE+'versions/'+version+'/#')), link)
                anchor = link.split('#')[1]
                require(anchor.startswith('en-') == bool(prefix) and f'id="{anchor}"' in guide, link)
            elif not link.startswith('https://'):
                require(link in found, link)
    for file, ref in [('docs/index.html', 'main'), (f'docs/versions/{version}/index.html', 'v'+version)]:
        html = Path(file).read_text()
        links = re.findall(r'<a href="([^"]+)" class="source-link"', html)
        require(links, 'Missing example links')
        base = REPO + '/blob/' + ref + '/'
        for link in links:
            require(link.startswith(base + JAVA) and link[len(base):] in found, link)
    print(f'Checked {len(found)} public files and bilingual links for {version}')


if __name__ == '__main__':
    check()
