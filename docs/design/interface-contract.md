# Login interface contract

- `POST /login`
- Request: `username`, `password`
- Response: success returns a non-empty `TOKEN-*`; failure returns `null` in the console MVP
- Lock rule: five consecutive failures lock the account for 15 minutes
- Change V1.1: `captchaInput` must match `captchaCode` before credential verification
