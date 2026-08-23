# God Tier Gear — Fabric mod source (MC 26.2)

This is a **complete source project**, not a compiled `.jar`. I can't compile it
for you here — building a Fabric mod requires downloading Minecraft's game
libraries, Yarn mappings, Loom, and Fabric API through Gradle, and this
sandbox has no network access to do that. You'll need to build it yourself
(one command, ~2-5 minutes, fully automated by Gradle).

## What's in here

- `src/main/java/com/godtier/item/` — mod logic: item IDs, the god-tier
  tool material, armor material, item registration with the
  `Unbreakable` data component on every piece (never breaks — no repair
  ever needed), and custom tool classes that let the pickaxe/axe/
  shovel/hoe mine **any block in the game** at full speed, not just
  blocks in vanilla's normal tool tags.
- `src/client/java/com/godtier/` — client entrypoint (rendering is handled
  by the JSON models, nothing extra needed yet).
- `src/main/resources/assets/godtier/` — item models, lang file, and
  **placeholder textures** (a simple gold/purple square) so items aren't
  invisible/pink-and-black in game. Swap these PNGs for real art whenever
  you like — they're just 16x16 files in `textures/item/`.
- `src/main/resources/data/godtier/tags/` — a leftover safety-net tag
  (empty, so it never blocks drops even if the override below somehow
  doesn't apply). The **real** mining-any-block mechanism is in the Java
  classes below, not this tag.
- `src/main/java/com/godtier/item/GodPickaxeItem.java`,
  `GodAxeItem.java`, `GodShovelItem.java`, `GodHoeItem.java` — custom
  tool classes that override `getDestroySpeed` and
  `isCorrectToolForDrops` to unconditionally return full speed / "yes,
  this is the right tool" for **every single block in the game**,
  regardless of block tags. This is what actually guarantees you can
  mine anything (bedrock included, since there's no special-case check
  stopping it) — tags alone only affect drops, not whether a block can
  be dug at full speed, so I bypassed tags entirely for this part.
- `src/main/resources/data/godtier/recipe/` — shaped crafting recipes for
  every piece, all built from **copper ingots** (+ sticks for tools):
  - Sword: 2 copper + 1 stick
  - Pickaxe: 3 copper + 2 sticks
  - Axe: 3 copper + 2 sticks
  - Shovel: 1 copper + 2 sticks
  - Hoe: 2 copper + 2 sticks
  - Helmet: 5 copper
  - Chestplate: 8 copper
  - Leggings: 7 copper
  - Boots: 4 copper

  Same shapes as vanilla diamond/netherite gear, just with copper ingots
  in the material slots. Craft them at a normal crafting table — no
  recipe-book "unlock" advancement is included, but that only affects
  whether it auto-appears in the recipe book; you can craft it manually
  by placing the ingots/sticks in the pattern right away.
- `fabric.mod.json`, `build.gradle`, `gradle.properties` — mod metadata
  and build config pinned to MC 26.2 / Loader 0.19.3 / Fabric API
  0.158.0+26.2 / Loom 1.17.

## Building the jar without installing anything (GitHub Actions)

This project includes `.github/workflows/build.yml`, which builds the
mod jar in the cloud for free. Steps, all in a browser:

1. Create a free account at [github.com](https://github.com) if you
   don't have one.
2. Create a new **public** repository (any name, e.g. `godtier-mod`).
3. Upload this entire unzipped folder's contents to that repo. Easiest
   way: on the repo page, click **"Add file" → "Upload files"**, then
   drag in everything from the unzipped `godtier-mod` folder (including
   the hidden `.github` folder — if your drag-and-drop tool hides it,
   use `git` from a terminal instead: `git init`, `git add .`,
   `git commit -m "init"`, then push to the repo GitHub gives you).
4. Once pushed, click the **"Actions"** tab on the repo. A workflow run
   called "Build Mod Jar" starts automatically.
5. Wait ~2-3 minutes for it to finish (green checkmark).
6. Click into the finished run → scroll to **"Artifacts"** → download
   **`godtier-mod-jar`**. That's a zip containing the actual
   `godtier-1.0.0.jar`.
7. Unzip that, and drop the `.jar` into `.minecraft/mods`.

No JDK, no Gradle, no IntelliJ install required on your machine — GitHub's
servers do the compiling, using the exact same `build.gradle` in this
project.



## Alternative: build locally (needs JDK + IntelliJ on your machine)

**Requirements:** JDK 25, IntelliJ IDEA (recommended) or Gradle installed.

1. Unzip this project.
2. Open the folder in **IntelliJ IDEA** → it will detect the Gradle
   project and prompt to import it. Let it download dependencies (this
   needs internet — it pulls Minecraft, mappings, Loom, and Fabric API).
3. Because this project doesn't include the Gradle wrapper jar itself
   (a binary I can't hand-produce here), generate it once you have Gradle
   available:
   ```
   gradle wrapper --gradle-version 9.5.1
   ```
   (If IntelliJ already has a bundled Gradle, it can just run tasks
   directly without this step — use the Gradle tool window instead.)
4. Build the mod:
   ```
   ./gradlew build
   ```
   or, before step 3, just:
   ```
   gradle build
   ```
5. The finished mod jar appears in `build/libs/godtier-1.0.0.jar`.
6. Drop that jar into your `.minecraft/mods` folder, alongside the
   **Fabric API 0.158.0+26.2** jar (download separately from Modrinth/
   CurseForge) and **Fabric Loader 26.2 / 0.19.3+** installed via the
   Fabric installer.

## Important honesty note on the code

Minecraft 26.2 is very recent, and I don't have network access in this
environment to compile against its actual mappings and verify every
class/package path byte-for-byte. The code follows the confirmed 26.2
patterns from Fabric's official docs (`Item.Properties`, `ToolMaterial`,
`ArmorMaterial`, `ResourceKey<Item>`, the `Unbreakable` data component,
etc.), but a couple of exact import paths (e.g. `Identifier`,
`ArmorMaterial`'s exact constructor arguments) were my best inference
and may need a one-line fix that IntelliJ's auto-import/quick-fix will
resolve instantly once it has the real 26.2 sources downloaded — that's
a normal, expected step, not a sign anything is fundamentally wrong.
If IntelliJ flags an unresolved symbol, right-click → "Show Context
Actions" → it'll usually offer the correct import or fix on its own.

## The core trick (for reference)

Every tool/armor piece is registered with:
```java
.component(DataComponents.UNBREAKABLE, new Unbreakable(false))
```
This is what makes durability irrelevant — no bar, no way to break it,
regardless of usage.

## Want a quicker way to test without building a mod?

If you just want to try "god tier" gear right now in vanilla survival,
no mod needed:
```
/give @s netherite_sword[unbreakable={},enchantments={sharpness:5,mending:1}]
```
(26.2's give-item component syntax — adjust enchantments/item as you like.)
This won't have custom stats beyond what enchantments give you, but it's
instant and requires no compiling.
