# LDLib Experimental 1.20 UI -> 1.18 Progress

Date: 2026-05-16

## Objective

Backport the LDLib 1.20.1 editor/UI/configurator/scene support required by the Photon 1.20.1 direct-port experiment onto the existing LDLib 1.18.2 codebase.

This branch exists only to support Photon branch:

```text
/Users/rubenvancraenenbroeck/IdeaProjects/Photon
experiment/1.20-direct-port-to-1.18
```

## Branch

- LDLib-MultiLoader branch: `experiment/1.20-ui-to-1.18`
- Created from 1.18.2 commit: `be66528a`

## Rules

- Stay on LDLib1.
- Do not port LDLib2.
- Port only 1.20.1 LDLib editor/UI pieces needed by Photon.
- Publish to Maven local with a clearly experimental version before wiring Photon.
- Update Photon docs at `docs/experimental-120-port/LDLIB_NOTES.md` with details.

## First inspection targets

Compare `1.18.2` vs `origin/1.20.1` for:

- editor base UI classes
- scene editor object/scene/transform classes
- widget list/tree/drag helpers
- configurators/accessors used by Photon 1.20 settings
- resource panel behavior
- button/toggle/dropdown/text input rendering
- texture/icon resources referenced by Photon 1.20

## Validation

Expected publish shape, finalize after checking Gradle settings:

```bash
sh ./gradlew -Dorg.gradle.java.home="$(/usr/libexec/java_home -v 17)" publishToMavenLocal -Pmod_version=1.0.26-120port.1 --no-daemon --stacktrace
```

## Status

- [x] Experimental branch created.
- [x] Minimal progress doc created.
- [x] 1.20 source worktree created/read.
- [x] Photon-required LDLib API inventory completed.
- [x] First LDLib editor/UI support slice ported.
- [x] Experimental artifact published to Maven local.
- [x] Photon resolves experimental artifact.
- [x] Photon Forge dev client launches against the experimental LDLib dev-shadow artifact.

## Latest notes

- Created detached LDLib 1.20.1 comparison worktree at `/tmp/ldlib-120` (`5d68947b`, `origin/1.20.1`).
- Changed local experimental LDLib version to `1.0.26-120port.1`.
- `publishToMavenLocal` succeeded on 2026-05-16.
- Photon dependency insight confirmed `com.lowdragmc.ldlib:ldlib-forge-1.18.2:1.0.26-120port.1` is resolved by the experimental Photon branch.
- Photon-required LDLib gap inventory is recorded in Photon `docs/experimental-120-port/INVENTORY.md`.

## Bridge slice 1 - configurator/layout API

- Added `IConfiguratorContainer` bridge API.
- Added `ConfiguratorSelectorConfigurator` adapted from LDLib 1.20 to the 1.18 PoseStack widget stack.
- Added `gui.widget.layout.Layout` and `Align` enums required by Photon 1.20 object-list UI.
- Added `SelectorWidget#setCandidatesSupplier` and dynamic candidate sync support.
- Added configurator change listener/container support needed by the 1.20 selector configurator while preserving existing 1.18 visible-control styling.
- Validation: `:ldlib-forge:compileJava` passed; `publishToMavenLocal` passed; Photon `:photon-forge:compileJava` still passes against the experimental artifact.

## Bridge slice 2 - scene object/runtime API

- Added explicit JOML dependency for 1.20-style Photon/LDLib scene/runtime classes.
- Added `Vector3fHelper`.
- Added scene editor bridge API: `SceneEditorWidget`, `Ray`, `Transform`, `IScene`, `ISceneObject`, `ISceneInteractable`, `ISceneRendering`, `SceneObject`, and `BlockModelObject`.
- Added 1.20 compatibility methods to 1.18 `SceneWidget`: public `camZoom()`, JOML `setCenter(...)` overload, and `getRange()`.
- Transform gizmo rendering/manipulation is intentionally a minimal no-op bridge for now; Photon 1.20 `ParticleScenePanel` still provides basic selected-object dragging/cull box display.
- Validation: `:ldlib-forge:compileJava` passed; `publishToMavenLocal` passed; Photon `:photon-forge:compileJava --rerun-tasks` passed against the republished artifact.

## Bridge slice 3 - shader SSBO API

- Added minimal `ShaderSSBO` bridge class required by Photon 1.20 trail particles.
- Validation: `:ldlib-forge:compileJava publishToMavenLocal` passed.

## Bridge slice 4 - 1.20 resource panel/static resource API

- Backported the LDLib 1.20 `Resource` static/builtin resource model with `Either<String, File>` keys while keeping 1.18 string overloads for older LDLib callers.
- Added `StaticResource` loading/saving support and updated resource containers to the 1.20 key/menu/edit/remove model.
- Updated texture/color/renderer/entry resource containers and UI resource texture serialization for the mixed 1.18/1.20 bridge.
- Added missing resource UI affordances used by Photon 1.20: local/global icons and text texture background helper methods.
- Validation: `:ldlib-forge:compileJava` passed; `publishToMavenLocal -Pmod_version=1.0.26-120port.1` passed.

## Bridge slice 5 - 1.20 editor tab/text/layout helpers

- Backported/minimally bridged 1.20 editor project serialization defaults in `IProject`.
- Added tab removal/index helpers and the 1.20-style `StringTabContainer#addTab(icon, name, group, onSelected, onDeselected, onRemoved)` signature used by Photon 1.20 FX sub-panels.
- Added `WidgetGroup#setDynamicSized`, layout setters, and vertical/horizontal layout recomputation for the FX object tree.
- Added `TextTextureWidget` adapted to the 1.18 PoseStack/Component API.
- Validation: `:ldlib-forge:compileJava` passed; `publishToMavenLocal -Pmod_version=1.0.26-120port.1` passed.

## Bridge slice 6 - shader capability flags

- Added `Shaders.supportComputeShader()` and `Shaders.supportSSBO()` compatibility flags for Photon 1.20 trail smoothing checks.
- Both return `false` on the 1.18 bridge; Photon keeps the CPU smoothing path when 1.20 compute shader support is unavailable.
- Validation: `:ldlib-forge:compileJava publishToMavenLocal -Pmod_version=1.0.26-120port.1` passed.


## Bridge slice 7 - Maven-local dev-shadow/runtime launch support

- Published the LDLib Forge `dev-shadow` artifact as a Maven-local classifier under the existing experimental version `1.0.26-120port.1`.
- Added JOML to LDLib Forge runtime library wiring because the 1.20 scene/object bridge exposes `org.joml.*` classes during Photon annotation scanning.
- Validation: `:ldlib-forge:compileJava publishToMavenLocal -Pmod_version=1.0.26-120port.1` passed.
- Photon validation: `:photon-forge:dependencyInsight --dependency ldlib-forge --configuration modImplementation` resolved `com.lowdragmc.ldlib:ldlib-forge-1.18.2:1.0.26-120port.1`; `:photon-forge:compileJava` passed; `:photon-forge:runClient` reached the Minecraft client with no LDLib/JOML startup crash.

## Bridge slice 8 - missing 1.20 GUI icon resources

- Fixed a concrete editor resource-panel regression from the latest Photon editor smoke: the client log reported `Failed to load texture: ldlib:textures/gui/icon/local.png`, and resource thumbnails showed magenta/black missing-texture corners.
- Copied the LDLib 1.20 GUI icon resources missing from the 1.18 bridge: `local`, `global`, checkbox/radiobox states, and transform mode icons.
- Restored the matching `Icons` constants for checkbox/radiobox/transform resources so later 1.20 UI pieces can reference them directly.
- Validation: `:ldlib-forge:compileJava publishToMavenLocal -Pmod_version=1.0.26-120port.1` passed on 2026-05-16.
- Photon validation after republish: `:photon-forge:compileJava` passed; `:photon-forge:runClient` reached the client with no startup `Failed to load texture` / `FileNotFound` / error lines in `forge/run/logs/latest.log` before editor interaction.


## Bridge slice 9 - visible controls and float panel styling

- Restored visible 1.20-style editor controls in the 1.18 bridge:
  - supplier-backed `TextTexture` values now update before drawing, fixing placeholder `A` labels in Photon editor panels.
  - Boolean configurators and `IToggleConfigurable` controls now use visible checkbox-style switch rendering.
  - `SwitchWidget` has an opt-in checkbox style for gray bordered off state and filled on state.
  - Configurator row layout no longer pushes toggle controls out to an unusable far-right position.
  - Resource/selection overlays render under their child widgets where needed so thumbnails and labels remain readable.
- Matched the 1.20 `FloatViewWidget` panel palette more closely (`T_RED` title, black content, gray border), which improves the Photon Particle Information view background.
- Validation passed:
  - `:ldlib-forge:compileJava publishToMavenLocal -Pmod_version=1.0.26-120port.1`
  - Photon refresh/compile against the republished artifact
  - Photon auto-open editor screenshot smoke (`/tmp/codex-screens/photon-after-floatview.png`)


## Bridge slice 10 - JOML sync-data serialization

- Backported and registered LDLib 1.20 JOML accessors needed by Photon 1.20 FX save/export:
  - `Vector3fAccessor` for `org.joml.Vector3f`
  - `QuaternionfAccessor` for `org.joml.Quaternionf`
- This fixes `Failed to create ref of localPosition with type:org.joml.Vector3f` during Photon FX serialization.
- Validation passed:
  - LDLib `:ldlib-forge:compileJava publishToMavenLocal -Pmod_version=1.0.26-120port.1`
  - Photon refresh/compile against the republished artifact
  - Photon export/reload/spawn smoke exported and loaded `codex_smoke.fx` successfully.
