# PulseWorks Security Audit

## Initial finding

The initial `npm audit` reported Zod below 4.6.6 as a **high-severity** vulnerability.

- Package: `zod`
- Severity: High
- Advisory: Oversized constrained collections can exhaust process memory (CWE-770).
- Impact: An unauthenticated API request could trigger excessive memory use and potentially cause denial of service.

## Fix

Ran `npm audit fix`, then upgraded Zod to the fixed 4.6.7 release. The validation middleware was updated to support Zod 4's `error.issues` field.

## Verification

PulseWorks Jest and Supertest testing passes 9 API tests. The fixed Zod and Nodemon findings are removed from the final audit. Remaining moderate findings are in Jest and test-tooling dependencies; `npm audit fix` applies no further non-breaking resolution.
