# Phase 0: screenshot capture guide

The bot learns to recognise screens from real screenshots taken on a real phone. These screenshots are also the test set for every later phase. Each phase's "check" runs against them before the bot touches the live game.

**Target:** at least 200 screenshots, from your spare account, at your phone's normal resolution. Don't crop, resize or edit them.

## How to take them

1. Open Clash of Clans on the spare account.
2. Take a screenshot with **Power + Volume down**. Don't use a screen-recording app or a third-party screenshot app.
3. When a screen is listed below, take **several** of it at different moments: different times of day, after scrolling, with and without builders busy.
4. Send them to me in the project thread, zipped or a few at a time. I'll sort them into `dataset/` in the repo.

If you can, also send one screenshot from a **second phone** with a different screen shape (for example a tall 20:9 phone and an older 16:9 one). It helps the bot work on "most phones".

## What to capture

| Folder | Screen | How many | Notes |
|---|---|---|---|
| `village` | Home village, idle | 20 | Zoomed in, zoomed out, scrolled to each corner |
| `village_collect` | Village with gold/elixir/dark bubbles above collectors | 10 | Wait until collectors show their full bubble |
| `army` | Army overview (the Army button) | 10 | Empty, half-trained, full camps |
| `train_troops` | Train Troops tab | 10 | Include the quick-train tab |
| `train_spells` | Brew Spells tab | 5 | |
| `attack_menu` | The Attack screen (Find a Match, Practice and so on) | 5 | |
| `search` | Base found, before you attack (loot shown top left) | **60** | Most important. Press Next many times and screenshot each base. Write nothing; I'll read the loot from the image |
| `battle` | Mid-attack, troops being dropped | 20 | Include the red no-deploy border showing |
| `battle_end` | "Return Home" / results screen | 10 | Wins and losses |
| `clouds` | Searching clouds between bases | 5 | |
| `popups` | Every popup you meet | 20+ | Daily rewards, Clan Games, season pass, "chief, you've been attacked", update notices, rate-the-game |
| `connection` | "Another device is connecting", "connection lost", maintenance | any | Only if they happen; don't force them |
| `avoid_shop` | Shop and gem screens | 10 | The bot must **never** tap these. Open the shop, gem pack offers and any "buy with gems" confirm, but **don't buy anything** |
| `builder_base` | Builder Base village | 5 | Optional for now |
| `settings` | In-game Settings | 2 | |

## Also tell me

- Your **Town Hall level** on the test account, and which troops are unlocked.
- **Phone model and Android version** (Settings → About phone).
- **Screen resolution** if you know it. If you don't, the screenshots tell me.
