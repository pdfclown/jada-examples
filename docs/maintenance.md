Jada Examples > [Documentation](README.md) >

# Project Maintenance

This document describes maintenance activities for the Jada Examples project.

## Module Updates

Anytime the module list changes (add, remove, rename), the project MUST be aligned through additional chores:

- [common module updates](https://github.com/pdfclown/pdfclown-common/blob/v0.10.0/docs/common/maintenance.md#module-updates) < pdfClown.org

## Dependency Updates

Anytime the following dependencies are updated (manually or via Dependabot PRs), the project MUST be aligned through additional chores:

- [common dependency updates](https://github.com/pdfclown/pdfclown-common/blob/v0.10.0/docs/common/maintenance.md#dependency-updates) < pdfClown.org
- `org.pdfclown:jada-*` (`jada.version`):
  - bump the references to its documentation (`https://github.com/pdfclown/jada/...`, `https://javadoc.io/doc/org.pdfclown/jada-*/...`) to the corresponding version (for example, if the new version is 0.5.0, every link shall become like `https://github.com/pdfclown/jada/blob/v0.5.0/...`, `https://github.com/pdfclown/jada/tree/v0.5.0/...`, `https://javadoc.io/doc/org.pdfclown/jada-*/0.5.0/...`), *excluding the references from operative pages* (`CONTRIBUTING.md`, `PULL_REQUEST_TEMPLATE.md`, etc.).<br>This way, ordinary documentation sticks to its historic context (tagged version) for later reproducibility, whilst operative documentation (which is meaningful only to the current audience) is always aligned to the latest contents ([`main` branch](https://github.com/pdfclown/jada/tree/main/)).