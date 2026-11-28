# MyTestFramework
(Java + Selenide + TestNG + Allure, Selenium Grid / Selenoid, Jenkins)

## Run locally

```
mvn test -Dbrowser=chrome -Denvironment=local
mvn test -Dbrowser=chrome -Denvironment=remote          # Selenium Grid, http://localhost:4444/wd/hub
```

Parameters (system property > `src/test/resources/config.properties` > default):

| property | values | default |
|---|---|---|
| browser | chrome, firefox, opera | chrome |
| environment | local, remote (`docker`/`aws` = legacy aliases) | local |
| headless | true/false (or 1/0) | false |
| remote.url | hub URL | http://localhost:4444/wd/hub |
| remote.selenoid | true = hub is Selenoid (adds `selenoid:options`) | false |
| remote.browser.version.&lt;browser&gt; | empty = any version on the node | empty (opera: opera-109.0) |
| testng.suite | TestNG suite file | src/test/resources/testng.xml |

Opera works only on Selenoid with an Opera image; the official Selenium Grid has no Opera node.

Allure report: `allure serve target/allure-results`

## Tests

- `com.mystore.tests.forms`: every HTML form on https://the-internet.herokuapp.com
  (login/2FA/forgot password, form validation, large form, checkboxes, radios, read-only,
  key presses, dynamic controls, date pickers, file upload, modal dialog, shadow DOM rating,
  slow API, WebSocket echo, chat). Page objects: `com.mystore.app.pages.herokuapp`.
- `HerokuAppTests`, `ElmirTests`; `GoogleTests` is quarantined (Google CAPTCHA).

Browser options shared by local and remote runs live in `core/BrowserOptions`: Chrome's
password manager and Firefox's form history are off, because their popups swallow
keyboard input after a login (later `setValue()` calls leave fields empty).

## Infrastructure (Docker Desktop)

- `E:\Docker\Selenide`: Selenium Grid (hub + Chrome + Firefox). Grid UI http://localhost:4444/ui,
  live browsers (noVNC, password `secret`): Chrome http://localhost:7900, Firefox http://localhost:7901
- `E:\Docker\Jenkins`: Jenkins with Maven, Allure and plugins baked in, configured by `casc/jenkins.yaml`.
  http://localhost:8080

Start / stop: `docker compose up -d` / `docker compose down` in the folder.

## Jenkins job `MyTestFramework`

Pipeline from this repo's `Jenkinsfile`: `mvn clean test` against the Grid
(`http://host.docker.internal:4444/wd/hub` from inside the Jenkins container), then JUnit results
and the Allure report (link "Allure Report" on the build page). Test failures make the build
UNSTABLE, not FAILED.

Parameters: `BRANCH`, `browser`, `remoteUrl`, `selenoid`, `headless`, `suite`.
Always runs with `environment=remote`: the Jenkins container has no browsers.
