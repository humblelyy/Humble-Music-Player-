
# Security Policy

## Supported Versions

Security updates are provided for the latest supported release of HUMBLE MUSIC.

| Version | Supported |
| --- | --- |
| Latest release | Yes |
| Older releases | No |

Install the latest official release from the project's official release page.

## Reporting a Vulnerability

Please report security vulnerabilities privately and responsibly.

**Do not** report vulnerabilities through public GitHub issues, pull requests, discussions, or social media.

Use GitHub's **Private vulnerability reporting** feature for this repository, if enabled. If it is unavailable, contact the maintainers through the contact method listed in the repository profile and request a private channel.

Include as much of the following information as possible:

- A clear description of the vulnerability.
- The affected app version, Android version, and device model, if relevant.
- Steps to reproduce the issue.
- The potential impact.
- Proof-of-concept material or screenshots, if safe to share.
- Any suggested mitigation or fix.

Do not include passwords, access tokens, private keys, personal data, or other secrets in your report.

## What to Expect

The maintainers will make a reasonable effort to:

1. Acknowledge a valid report within **7 days**.
2. Investigate the report and assess its severity and impact.
3. Provide updates when meaningful progress is made.
4. Prepare and publish a fix or mitigation where appropriate.
5. Credit the reporter in the release notes, unless they prefer to remain anonymous.

Response times may vary depending on severity, complexity, and maintainer availability. Please avoid public disclosure until a fix or coordinated disclosure plan is available.

## Scope

This policy covers security issues in the HUMBLE MUSIC Android application and code maintained in this repository, including:

- Authentication and account-session handling implemented by the app.
- Local storage of application data and credentials.
- Network communication initiated by the app.
- Update-checking and release-download mechanisms.
- Deep links, intents, and exported Android components.
- App permissions and sensitive-data handling.

Third-party services are not maintained by this project. Issues in those services should be reported to their respective owners. Reports about how HUMBLE MUSIC handles or integrates with those services are welcome.

## Out of Scope

The following are generally not considered vulnerabilities unless they demonstrate a concrete security impact:

- Bugs or crashes without a security impact.
- Issues in unsupported or modified builds.
- Vulnerabilities in third-party services unrelated to this project's implementation.
- Social engineering, phishing, or attacks requiring physical access to an already-unlocked device.
- Automated scanner output without a reproducible security impact.

## Responsible Testing

Please:

- Test only accounts, devices, and data that you own or have explicit permission to test.
- Avoid accessing, modifying, or deleting other users' data.
- Do not disrupt services, perform denial-of-service testing, or conduct destructive testing.
- Do not publish exploit details or proof-of-concept code before coordinating with the maintainers.

## Secrets and Credentials

Never commit secrets to the repository. This includes API keys, signing keys, keystore files, passwords, access tokens, and private certificates.

If a secret is accidentally exposed, notify the maintainers immediately and revoke or rotate the exposed credential as soon as possible. Removing a secret from the latest commit does not make an exposed credential safe.

## Policy Updates

This security policy may be updated as the project and its release process evolve.
