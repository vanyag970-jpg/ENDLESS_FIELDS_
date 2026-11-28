# Design decisions preserved for iteration

- Project/level: ENDLESS FIELDS.
- Target: Minecraft Java 1.20.1, Forge 47.x.
- Separate dimension, one level in this first build.
- Spawn in the dense wheat; barn center exactly 200 blocks forward (+X).
- Barn interior empty; no furniture or loot.
- Straight power-line corridor to the player's right; repeated pylons at regular spacing.
- Generate chunks as Minecraft loads them; do not pre-generate an unlimited world outside the player's loaded area.
- Lighting/fog presentation is delegated to the player's shaders; the dimension keeps a late-sunset fixed time.
- Whale: distant, muted blue-grey, realistic intent, slightly hazed; 2D billboard rather than a 3D model; one appearance per visit, one pass, signature sound, then fade out.
- First alpha currently schedules the whale 120 seconds after entry, and the 2D texture is a placeholder for in-game review.
