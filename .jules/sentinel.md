## 2024-05-23 - Packet Flooding Loop
**Vulnerability:** Unbounded user input (`timesToSend`) controlling a packet sending loop allowed triggering a local Denial of Service (DoS) by freezing the client thread or flooding the network connection.
**Learning:** Even in client-side mods, input validation is crucial to prevent self-inflicted DoS or accidental abuse (getting banned from servers). Swing Event Dispatch Thread (EDT) operations must be kept short.
**Prevention:** Enforce hard limits (`MAX_PACKET_SEND_COUNT`) on all user inputs that control loop iterations or resource allocation.
