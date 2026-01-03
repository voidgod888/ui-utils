## 2024-05-23 - Render Loop Caching
**Learning:** String concatenation and `Color.getRGB()` calls in Minecraft's render loop (called every frame) can create significant GC pressure and CPU overhead.
**Action:** Cache strings that don't change frequently (like sync IDs) and use constants for static colors (like `0xFFFFFFFF` for white) instead of object methods.
