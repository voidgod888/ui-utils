## 2025-05-25 - Resource Exhaustion via Unbounded Packet Queue
**Vulnerability:** The `delayedUIPackets` list in `SharedVariables` grows indefinitely when packet delaying is enabled, potentially leading to OutOfMemoryError.
**Learning:** Even client-side mods need to manage resource usage to prevent self-inflicted DoS, especially when buffering user actions.
**Prevention:** Implement hard limits on buffer sizes.

## 2025-05-25 - Race Condition in Packet Buffer
**Vulnerability:** `SharedVariables.delayedUIPackets` was an `ArrayList` accessed concurrently by the Swing Event Dispatch Thread (via "Fabricate Packet" GUI) and the Minecraft Main Thread (via "Delay Packets" toggle), causing `ConcurrentModificationException` and client crashes.
**Learning:** Mixing Swing components (which run on EDT) with Minecraft logic (Main Thread) requires careful thread synchronization for shared state.
**Prevention:** Use `Collections.synchronizedList` or `CopyOnWriteArrayList` for shared collections, and synchronize manually during iteration.
