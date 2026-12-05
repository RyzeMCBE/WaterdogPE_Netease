# Exact-name network identity (experimental)

Start both Waterdog and the matching Ryze Nukkit-MOT fork with the same JVM flag before -jar:
`java -Dryze.exact-name-identity=true -jar Waterdog.jar`

The exact display name is the account key: RyzeMC, ryzemc and RYZEMC are distinct.
No spaces are replaced in this mode; edge whitespace, controls, formatting, reserved names and unsafe characters are refused, not normalized. Plugins must not rewrite the login name.
A deterministic domain-separated UUID adapts the name to the Bedrock wire/API; it does not authenticate a player.
A duplicate exact account keeps the registered session; the newcomer is rejected.
Authentication/transport binding and NetEase verification are not disabled by this patch. Keep online_mode enabled unless a separate network authentication system verifies ownership of each exact name BEFORE access to account data or privileges. Restrict backend ports to the proxy.
Existing UUID-based plugin data, ranks and native server data require a separately reviewed migration. Test with a disposable world and no production accounts first. Case-distinct accounts require both matching binaries and plugins that respect exact names. Do not reuse lowercased permissions or credential records.
