## 2025-05-25 - Resource Exhaustion via Unbounded Packet Queue
**Vulnerability:** The `delayedUIPackets` list in `SharedVariables` grows indefinitely when packet delaying is enabled, potentially leading to OutOfMemoryError.
**Learning:** Even client-side mods need to manage resource usage to prevent self-inflicted DoS, especially when buffering user actions.
**Prevention:** Implement hard limits on buffer sizes.

## 2026-01-01 - UI Freeze via Unbounded Loop
**Vulnerability:** The packet fabrication feature allowed an unbounded `timesToSend` loop, which froze the UI thread (Self-DoS).
**Learning:** Any user input that controls loop iterations must be validated against a hard maximum.
**Prevention:** Enforce strict upper bounds (e.g., `MAX_PACKET_SEND_COUNT`) on all user-controlled loop counters.
