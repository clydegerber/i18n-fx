# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/).

## [2.0.0] - 2027-01-01

### Changed

- **Breaking:** upgraded `dev.javai18n:i18n-core` from 1.5.1 to 2.0.0. It is a
  `compile` dependency, so consumers get it too. On the module path, i18n-core
  now loads bundles on behalf of the module that contains them, so a module no
  longer registers a callback. A module that contains subclasses of this
  library's classes keeps a provider interface for each subclass, declared with
  `uses` and `provides`, and now also exports the package of those interfaces
  to `dev.javai18n.core`. This library's own bundles load the same way.
- Upgraded `dev.javai18n:i18n-swing` from 1.2.11 to 2.0.0. It is a `test`
  dependency, so consumers are not affected.
- Upgraded the Maven Source plugin from 3.4.0 to 3.5.0. Build-time only, with no
  effect on consumers.

### Removed

- `ModuleResourceBundleCallback`, this library's callback, which i18n-core
  2.0.0 no longer uses.

## [1.2.4] - 2026-12-26

### Changed

- Upgraded `dev.javai18n:i18n-core` from 1.5.0 to 1.5.1. It is a `compile`
  dependency, so consumers get it too. On the class path, it now finds bundles
  when a framework loads the libraries with a class loader of its own, as in a
  Spring Boot executable jar or a web application's `WEB-INF/lib`, where the
  first use of a localized control previously failed. See the i18n-core 1.5.1
  release notes for details.
- Updated `i18n-swing` test dependency from 1.2.10 to 1.2.11. Test scope only, with
  no effect on consumers.
- The project URL in the POM, which Maven Central shows, now points to the
  documentation site, https://javai18n.dev/libraries/fx/. The README links to it
  too.
- `LICENSE` now contains the official Apache License 2.0 text. The license
  itself is unchanged.

### Fixed

- Demo app: a progress update from a directory-size task that has already finished,
  been cancelled or been replaced no longer puts stale "Computing directory sizes"
  text back in the status bar. Demo sources only, with no effect on consumers.

## [1.2.3] - 2026-12-22

### Changed

- Upgraded `dev.javai18n:i18n-core` from 1.4.7 to 1.5.0. It is a `compile`
  dependency, so consumers get it too. It adds a configurable bundle-name suffix
  and stops fetching the `java.util.Properties` DTD over the network when it loads
  XML bundles.
- Upgraded JavaFX from 27.0.1 to 27.0.1.1. `javafx-controls`, `javafx-graphics`
  and `javafx-web` are `compile` dependencies, so consumers get it too;
  `javafx-fxml` and `javafx-swing` are test scope.
- Updated `i18n-swing` test dependency from 1.2.9 to 1.2.10. Test scope only, with
  no effect on consumers.
- The README links to the renamed `clydegerber/i18n-core` repository.
- The package has an overview page that explains how to create controls and when
  to call `dispose()`, and each `dispose()` method links to it.

## [1.2.2] - 2026-12-19

### Changed

- Updated `i18n-core` dependency from 1.4.6 to 1.4.7, which transitively upgrades
  `jackson-databind` from 3.3.0 to 3.3.1. No advisory is associated with this
  upgrade (see i18n-core 1.4.7 release notes for details).
- Updated `i18n-swing` test dependency from 1.2.8 to 1.2.9. Test scope only, with
  no effect on consumers.
- Upgraded the Maven Surefire plugin from 3.6.1 to 3.7.0. Build-time only, with no
  effect on consumers of this library.

## [1.2.1] - 2026-11-15

### Changed

- Updated `i18n-core` dependency from 1.4.5 to 1.4.6, which transitively upgrades
  `jackson-databind` from 3.2.4 to 3.3.0. No advisory is associated with this
  upgrade (see i18n-core 1.4.6 release notes for details).
- Updated `i18n-swing` test dependency from 1.2.7 to 1.2.8. Test scope only, with
  no effect on consumers.

## [1.2.0] - 2026-11-09

### Security

- JavaFX is upgraded from 26.0.2 to 27.0.1, which includes the October 2026
  Critical Patch Update: 14 security fixes across controls (CSS, input methods,
  rich text), graphics (drag-and-drop, rendering, image handling), web (scripting
  and resource loading, plus an update to WebKit 625.1) and window-toolkit
  (image loading, clipboard). Details of these issues are not public; see the
  [JavaFX 27.0.1 release notes](https://github.com/openjdk/jfx27u/blob/master/doc-files/release-notes-27.0.1.md).
  The JavaFX 26 line receives no further updates, so 26.0.2 will not get these
  fixes. `javafx-controls`, `javafx-graphics` and `javafx-web` are `compile`
  scope, so consumers receive JavaFX 27.0.1 transitively, and
  `ResourcefulHTMLEditor` is built on the patched WebView.

### Changed

- **Java 25 is now the minimum.** JavaFX 27 requires Java 25, so the library is
  now compiled for Java 25 (previously Java 24). Projects still on Java 24 should
  stay on 1.1.1.
- JavaFX 27.0.1 no longer deserializes object graphs from the clipboard or
  during drag-and-drop by default. This library does not use either, but
  applications that do can restore the previous behavior by setting the
  `javafx.dnd.deserializeObjectGraph` system property to `true`.

## [1.1.1] - 2026-11-02

### Fixed

- The demo application's FXML and Swing interop windows now open in the
  application's current locale rather than the JVM default. Demo sources only,
  with no effect on consumers of this library.
- The classpath test configuration (`useModulePath=false`, `-Dprism.order=sw`)
  and the pinned `maven-surefire-plugin` version now apply to every build. They
  previously lived in an `activeByDefault` profile, which Maven deactivates
  whenever another profile is active, and the platform-specific JavaFX profiles
  are always active, so tests ran on the module path under Maven's default
  surefire 3.2.5. Build only, with no effect on consumers.

## [1.1.0] - 2026-11-01

### Changed

- **Java 24 is now the minimum.** JavaFX is upgraded from 21.0.10 to 26.0.2, and
  JavaFX 26 requires Java 24, so the library is now compiled for Java 24
  (previously Java 21). `javafx-controls`, `javafx-graphics` and `javafx-web`
  are `compile` scope, so consumers receive JavaFX 26 transitively. Projects
  still on Java 21–23 should stay on 1.0.7.
- Updated JUnit test dependencies from 5.13.4 (platform 1.13.4) to 6.1.3. Test
  scope only, with no effect on consumers.
- Updated build plugins: `maven-compiler-plugin` 3.15.0 → 3.16.0,
  `maven-surefire-plugin` 3.5.6 → 3.6.1, `central-publishing-maven-plugin`
  0.11.0 → 0.12.0. Build only, with no effect on consumers.

## [1.0.7] - 2026-10-30

### Changed

- Updated `i18n-core` dependency from 1.4.4 to 1.4.5, which transitively upgrades
  `jackson-databind` from 3.2.3 to 3.2.4. No advisory is associated with this
  upgrade (see i18n-core 1.4.5 release notes for details)
- Updated `i18n-swing` test dependency from 1.2.6 to 1.2.7

## [1.0.6] - 2026-09-25

### Added

- The demo application's About dialog now shows the application version, as an
  internationalized line translated for all eight bundle locales. Demo and test
  sources only, with no effect on consumers of this library.

### Changed

- Updated `i18n-core` dependency from 1.4.3 to 1.4.4, which transitively upgrades
  `jackson-databind` from 3.2.2 to 3.2.3. No advisory is associated with this
  upgrade (see i18n-core 1.4.4 release notes for details)
- Updated `i18n-swing` test dependency from 1.2.5 to 1.2.6

## [1.0.5] - 2026-08-21

### Changed

- Updated `i18n-core` dependency from 1.4.2 to 1.4.3, which transitively upgrades
  `jackson-databind` from 3.2.1 to 3.2.2. No advisory is associated with this
  upgrade (see i18n-core 1.4.3 release notes for details)
- Updated `i18n-swing` test dependency from 1.2.4 to 1.2.5

## [1.0.4] - 2026-07-17

### Changed

- Updated `i18n-core` dependency from 1.4.1 to 1.4.2, which transitively upgrades
  `jackson-databind` from 3.2.0 to 3.2.1 and resolves CVE-2026-59889 and
  GHSA-mhm7-754m-9p8w (see i18n-core 1.4.2 release notes for details)
- Updated `i18n-swing` test dependency from 1.2.3 to 1.2.4

## [1.0.3] - 2026-07-02

### Fixed

- Added Javadoc to `Resourceful*` component members (protected constructors,
  `initialize()`, `setLocale`/`getLocale`, `updateLocaleSpecificValues()`) and
  declared generic type parameters on `ResourcefulSpinner`, `ResourcefulListView`,
  `ResourcefulTreeView`, `ResourcefulTableView`, `ResourcefulTableColumn`, and
  `ResourcefulTreeTableView`, so the release profile's `doclint:all` check
  produces zero warnings

## [1.0.2] - 2026-06-30

### Changed

- Updated `i18n-core` dependency from 1.4.0 to 1.4.1, which transitively upgrades
  `jackson-databind` from 3.1.0 to 3.2.0 and resolves multiple advisories
  (see i18n-core 1.4.1 release notes for details)
- Updated `i18n-swing` test dependency from 1.2.2 to 1.2.3

## [1.0.1] - 2026-03-19

### Changed

- Demo app: Sort By Size now sorts files and directories together by numeric
  size rather than grouping directories before files
- Demo app: Sort By Type added to the View > Sort By menu (sorts by file
  extension; was previously only available by clicking the Type column header)
- Demo app: column header clicks and View menu sort selections now use the
  same sort logic and keep each other's state in sync; the column sort
  indicator arrow always reflects the active sort

## [1.0] - 2026-03-15

### Added

- `LocalizableStage` — locale-event source extending `Stage`; fires locale events on the JavaFX Application Thread
- `LocalizablePopup` — locale-event source extending `Popup`; `updateLocaleSpecificValues()` is a no-op in the base class — subclasses override it to apply locale-specific content to nodes placed inside the popup
- `ResourcefulButton` — localizes button text, graphic, tooltip, style, and accessibility attributes
- `ResourcefulCheckBox` — localizes check box text, graphic, tooltip, style, and accessibility attributes
- `ResourcefulRadioButton` — localizes radio button text, graphic, tooltip, style, and accessibility attributes
- `ResourcefulToggleButton` — localizes toggle button text, graphic, tooltip, style, and accessibility attributes
- `ResourcefulHyperlink` — localizes hyperlink text, graphic, tooltip, style, and accessibility attributes
- `ResourcefulLabel` — localizes label text, graphic, tooltip, style, and accessibility attributes
- `ResourcefulTextField` — localizes text field prompt text, tooltip, style, and accessibility attributes
- `ResourcefulPasswordField` — localizes password field prompt text, tooltip, style, and accessibility attributes
- `ResourcefulTextArea` — localizes text area prompt text, tooltip, style, and accessibility attributes
- `ResourcefulComboBox` — localizes combo box prompt text, item values, tooltip, style, and accessibility attributes
- `ResourcefulChoiceBox` — localizes choice box item values, tooltip, style, and accessibility attributes
- `ResourcefulListView` — localizes list view tooltip, style, and accessibility attributes
- `ResourcefulTableView` — localizes table view tooltip, style, and accessibility attributes
- `ResourcefulTreeView` — localizes tree view tooltip, style, and accessibility attributes
- `ResourcefulTreeTableView` — localizes tree table view tooltip, style, and accessibility attributes
- `ResourcefulSpinner` — localizes spinner tooltip, style, and accessibility attributes
- `ResourcefulSlider` — localizes slider tooltip, style, and accessibility attributes
- `ResourcefulProgressBar` — localizes progress bar tooltip, style, and accessibility attributes
- `ResourcefulProgressIndicator` — localizes progress indicator tooltip, style, and accessibility attributes
- `ResourcefulScrollBar` — localizes scroll bar tooltip, style, and accessibility attributes
- `ResourcefulScrollPane` — localizes scroll pane tooltip, style, and accessibility attributes
- `ResourcefulSplitPane` — localizes split pane tooltip, style, and accessibility attributes
- `ResourcefulTabPane` — localizes tab pane tooltip, style, and accessibility attributes
- `ResourcefulTitledPane` — localizes titled pane title text, graphic, tooltip, style, and accessibility attributes
- `ResourcefulAccordion` — localizes accordion tooltip, style, and accessibility attributes
- `ResourcefulMenuBar` — localizes menu bar tooltip, style, and accessibility attributes
- `ResourcefulToolBar` — localizes tool bar tooltip, style, and accessibility attributes
- `ResourcefulSeparator` — localizes separator tooltip, style, and accessibility attributes
- `ResourcefulPagination` — localizes pagination tooltip, style, and accessibility attributes
- `ResourcefulHTMLEditor` — localizes HTML editor tooltip, style, and accessibility attributes
- `ResourcefulMenuItem` — localizes menu item text and graphic
- `ResourcefulMenu` — localizes menu text and graphic
- `ResourcefulCheckMenuItem` — localizes check menu item text and graphic
- `ResourcefulRadioMenuItem` — localizes radio menu item text and graphic
- `ResourcefulTab` — localizes tab title text, graphic, and tooltip
- `ResourcefulTableColumn` — localizes table column header text and graphic
- `ResourcefulTooltip` — localizes tooltip text
- `NodePropertyBundle` — base `AttributeCollection` for name, style, and accessibility properties
- `ControlPropertyBundle` — extends `NodePropertyBundle` with tooltip text
- `LabeledPropertyBundle` — extends `ControlPropertyBundle` with text and graphic
- `ButtonBasePropertyBundle` — extends `LabeledPropertyBundle` (type marker)
- `TextInputPropertyBundle` — extends `ControlPropertyBundle` with prompt text
- `ComboBoxPropertyBundle` — extends `ControlPropertyBundle` with prompt text and item values
- `ChoiceBoxPropertyBundle` — extends `NodePropertyBundle` with item values
- `TitledPanePropertyBundle` — extends `ControlPropertyBundle` with title text and graphic
- `StagePropertyBundle` — extends `NodePropertyBundle` with title and icon images
- `MenuItemPropertyBundle` — `AttributeCollection` for menu item text and graphic
- `TabPropertyBundle` — `AttributeCollection` for tab title text, graphic, and tooltip
- `TableColumnPropertyBundle` — `AttributeCollection` for table column header text and graphic
- `TooltipPropertyBundle` — `AttributeCollection` for tooltip text
- Classpath and module-path test profiles
- Release profile with javadoc and source JAR generation

### Changed

- Updated `i18n-swing` dependency from 1.2.1 to 1.2.2 (test scope)
- Demo app: `AppStage.getAvailableLocales()` now delegates to
  `FXLogger.FX_LOGGER.getAvailableLocales()` instead of maintaining a
  separate hard-coded locale array

### Fixed

- Test factory methods (`TestComponentSource.create()`, `AppStage.create()`)
  now call `setBundleLocale(Locale.ROOT)` immediately after construction so
  that `testInitialProperties` assertions pass regardless of the JVM default
  locale
- `TestDemoStage.testDemoStageJsonBundle()` now passes `Locale.ROOT` explicitly
  to `ResourceBundle.getBundle()` before asserting English string values
