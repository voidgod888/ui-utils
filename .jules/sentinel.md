## 2025-05-25 - Resource Exhaustion via Unbounded Packet Queue
**Vulnerability:** The `delayedUIPackets` list in `SharedVariables` grows indefinitely when packet delaying is enabled, potentially leading to OutOfMemoryError.
**Learning:** Even client-side mods need to manage resource usage to prevent self-inflicted DoS, especially when buffering user actions.
**Prevention:** Implement hard limits on buffer sizes.

## 2025-05-25 - Unbounded Packet Fabrication Loop
**Vulnerability:** The "Fabricate Packet" feature allowed users to enter an arbitrary large number for `timesToSend`, causing the Swing Event Dispatch Thread (EDT) to freeze while processing the loop, effectively creating a self-inflicted Denial of Service (DoS).
**Learning:** Input validation must include magnitude checks (e.g., maximum values), not just format checks (e.g., isInteger). UI operations that trigger loops should always have upper bounds.
**Prevention:** Enforce `MAX_PACKET_SEND_COUNT` (1000) on user inputs that drive loop iterations.
