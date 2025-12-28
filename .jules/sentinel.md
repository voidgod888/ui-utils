## 2024-05-24 - [DoS Prevention in Loop Constructs]
**Vulnerability:** User-controlled input (`timesToSend`) was used directly as the upper bound for a loop that generates and sends packets.
**Learning:** Swing Event Dispatch Thread (EDT) operations that run in loops based on user input can freeze the UI and cause Denial of Service (Self-DoS) if unbounded.
**Prevention:** Enforce strict upper bounds (constants) on all user-input-driven loops. Use `MAX_PACKET_SEND_COUNT` pattern for any repeated actions.
