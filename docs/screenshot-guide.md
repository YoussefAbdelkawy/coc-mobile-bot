# Reference images: where they come from

Decision (Dec 21): the bot does **not** rely on screenshots taken by the owner. Reference images come from public sources:

1. **MIT-licensed bot repos.** Templates already in `app/src/main/assets/templates/` (see `THIRD_PARTY_NOTICES.md`).
2. **Public labelled datasets** of Clash of Clans screens (for example on Roboflow Universe), used only when their license allows reuse.
3. **Public screenshots** (wiki pages, patch notes) for screens the sources above miss, used under Supercell's Fan Content Policy.

## Any screen size
These images were captured at emulator resolutions (around 860×732 to 1920×1080). On the phone they are matched at
**several scales** with OpenCV, and every tap position is stored as a fraction of the screen (0..1), not in pixels.
At startup the bot measures one known element (for example the Attack button), works out the scale for that phone,
and reuses it from then on.

## When a reference is outdated
Supercell changes the UI in updates. If a template stops matching, the bot stops and logs which one failed, and the
fix is a new public reference image. It never keeps tapping blind.
