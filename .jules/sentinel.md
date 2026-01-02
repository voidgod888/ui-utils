## 2025-05-25 - Resource Exhaustion via Unbounded Packet Queue
**Vulnerability:** The `delayedUIPackets` list in `SharedVariables` grows indefinitely when packet delaying is enabled, potentially leading to OutOfMemoryError.
**Learning:** Even client-side mods need to manage resource usage to prevent self-inflicted DoS, especially when buffering user actions.
**Prevention:** Implement hard limits on buffer sizes.

## 2025-05-25 - Self-DoS via Unbounded Loop
**Vulnerability:** User-controlled loop counter in `MainClient.java` allowed entering excessively large numbers (e.g., `MAX_INT`), freezing the Swing UI thread and potentially spamming the server.
**Learning:** Swing inputs triggering loops must have explicit upper bounds, as processing happens on the Event Dispatch Thread or network thread, directly impacting client responsiveness.
**Prevention:** Validate all user-numeric inputs against safe, constant maximums (e.g., `MAX_PACKET_SEND_COUNT`).
