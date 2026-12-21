# Design notes (decisions so far)

## Target phones
- Minimum **Android 8.0 (API 26)**, which covers nearly all phones in use.
- Android 11+ (API 30): screenshots through `AccessibilityService.takeScreenshot`, no prompt.
- Android 8–10: `MediaProjection` fallback, with one "start recording?" prompt per session.
- Every coordinate is stored **relative to the screen** (0..1), never in raw pixels, so that the same logic works on any resolution and aspect ratio.

## Any Town Hall, any army
The bot is a general automation system. It adapts to the account rather than assuming a setup.

**First-launch setup questions** (all editable later from the bubble):
1. Town Hall level (checked against the screen where possible).
2. Army to farm with: pick a saved profile, or "use whatever is trained".
3. Loot minimums for a base to be worth attacking (defaults scale with Town Hall level).
4. Stop when storages are full? Spend on upgrades and walls? Keep a reserve?
5. Use heroes and spells in attacks?

**Read from the screen to confirm or fill gaps:** Town Hall level, troops and spells in the army, camp capacity, current loot and storage fill.

**Army profiles are data** (JSON): troop list, counts, deploy order, placement style (`edge_spread`, `funnel`, `one_side`, `split`) and when to use heroes and spells. A new army or Town Hall level is a new profile, not new code.
Testing starts with one simple profile (Barbarians + Archers), so deploy bugs are separate from vision bugs. The engine stays general from day one.

## Safety rules (hard-coded, never configurable)
- Never tap a gem, shop or purchase button.
- Stop and notify on any screen it can't classify, instead of guessing.

## Keep working without maintenance (decided Dec 21)
The owner wants the bot to survive game updates without anyone patching it. Gameplay (loot, collectors,
the red deploy border, troop drops) barely changes between versions, but button art and popups do.
So recognition prefers signals that rarely change and falls back in layers:

1. **Text on screen (OCR)** first: "Attack!", "Find a Match", "Next", "Return Home", loot numbers. Words survive restyles.
2. **Colour and layout rules**: the red border, green confirm buttons, corner positions as fractions of the screen.
3. **Image templates** last, matched at several scales.
4. **Self-healing**: when a template stops matching but OCR finds the button, the bot saves the new look and uses it next time.
5. **Unknown popup**: try the generic closers (X in a corner, "Okay", "Close", back), never anything with a gem or price.
Only if all of these fail does it stop and notify.
