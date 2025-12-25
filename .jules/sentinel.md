## 2025-05-25 - Resource Exhaustion via Unbounded Packet Queue
**Vulnerability:** The `delayedUIPackets` list in `SharedVariables` grows indefinitely when packet delaying is enabled, potentially leading to OutOfMemoryError.
**Learning:** Even client-side mods need to manage resource usage to prevent self-inflicted DoS, especially when buffering user actions.
**Prevention:** Implement hard limits on buffer sizes.

## 2025-05-25 - Resource Exhaustion via Packet Fabrication
**Vulnerability:** The packet fabrication tool allowed users to specify an arbitrary number of packets to send (`timesToSend`), which could be set to `2^31-1`. This resulted in a massive loop on the UI thread, causing the client to freeze (Self-DoS) or crash.
**Learning:** Always validate user input that controls loop limits or resource allocation, even in client-side utility mods. "Trust the user" does not apply when a simple typo can freeze the application.
**Prevention:** Enforce hard limits (`MAX_PACKET_SEND_COUNT`) on loop variables controlled by user input.
