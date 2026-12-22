# Trivy scan of python:3.8-slim and python:3.12-slim

I scanned two Python base images with Trivy to see what a container inherits from its base layer, and how much a newer base image changes.

## Environment

- Kali Linux (bare metal), Docker 28.5.2
- Trivy 0.76.2 (Kali package 0.76.2-0kali1)
- Vulnerability DB: version 2, updated 2026-12-21 13:07 UTC, downloaded 2026-12-21 17:42 UTC

## Commands

```bash
docker pull python:3.8-slim
docker pull python:3.12-slim
trivy image --download-db-only --timeout 20m
trivy image --skip-db-update --offline-scan python:3.8-slim > trivy-python38.txt
trivy image --skip-db-update --offline-scan --severity CRITICAL python:3.8-slim > critical-only.txt
trivy image --skip-db-update --offline-scan python:3.12-slim > trivy-python312.txt
```

The first database download timed out on a slow connection, so I downloaded it separately and scanned offline.

## Results

| Image | Base OS | CRITICAL | HIGH | Total |
|-------|---------|----------|------|-------|
| python:3.8-slim | Debian 12 (bookworm) | 9 | 155 | 687 |
| python:3.12-slim | Debian 13 | 0 | 51 | 217 |

The python:3.12-slim total includes 211 OS package findings and 6 Python package findings. The python:3.8-slim total is from OS packages only, since its Python packages had no findings.

## What stood out

Most findings are in Debian OS packages (apt, glibc, gnutls, krb5, util-linux), not in Python itself. An application container inherits the vulnerabilities of its base image's operating system, so the base image choice matters.

Moving from python:3.8-slim to python:3.12-slim removed all CRITICAL findings and cut the total from 687 to 217. The newer image still has 51 HIGH findings, so changing the base image is not a complete fix.

Some findings have no fix available. zlib1g is marked `will_not_fix`, and libsqlite3-0 has no fixed version listed, so rebuilding won't remove every finding.

## CRITICAL findings (python:3.8-slim)

| Package | CVE | Installed | Fixed in |
|---------|-----|-----------|----------|
| libgnutls30 | CVE-2026-33845 | 3.7.9-2+deb12u3 | 3.7.9-2+deb12u7 |
| libgnutls30 | CVE-2026-42010 | 3.7.9-2+deb12u3 | 3.7.9-2+deb12u7 |
| libsqlite3-0 | CVE-2025-7458 | 3.40.1-2 | No fix listed |
| libssl3, openssl | CVE-2026-31789 | 3.0.14-1~deb12u2 | 3.0.19-1~deb12u2 |
| perl-base | CVE-2026-13221 | 5.36.0-7+deb12u1 | 5.36.0-7+deb12u4 |
| perl-base | CVE-2026-42496 | 5.36.0-7+deb12u1 | 5.36.0-7+deb12u4 |
| perl-base | CVE-2026-8376 | 5.36.0-7+deb12u1 | 5.36.0-7+deb12u4 |
| zlib1g | CVE-2023-45853 | 1:1.2.13.dfsg-1 | No fix (will_not_fix) |

The table lists 9 findings across 8 CVEs, because CVE-2026-31789 affects both libssl3 and openssl.

## Recommendation

Rebuild on a newer base image, rescan, and confirm the CRITICAL count before deploying. Review the remaining HIGH findings in the newer image as well.

## Limitations

- Trivy matches installed package versions against known CVEs. It does not show whether the vulnerable code is reachable in the application.
- Results reflect the database snapshot above and will change as new CVEs are published.
