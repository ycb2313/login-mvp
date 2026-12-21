# Login sequence

User -> LoginService: login(username,password)
LoginService -> CredentialStore: compare hash
CredentialStore --> LoginService: match / mismatch
LoginService --> User: token / null
