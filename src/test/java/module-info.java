/*
 * Copyright 2026 Clyde Gerber
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

module dev.javai18n.fx.test
{
    requires static org.junit.jupiter.api;
    requires java.desktop;
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires javafx.swing;
    requires javafx.web;
    requires dev.javai18n.fx;
    requires dev.javai18n.swing;
    exports dev.javai18n.fx.test;
    opens dev.javai18n.fx.test;
    // i18n-core loads this module's bundles through this provider.
    provides dev.javai18n.core.AssociativeResourceBundleProvider with dev.javai18n.fx.test.spi.ModuleProviderImpl;
    // For TestDemoStage's direct ResourceBundle.getBundle calls.
    uses dev.javai18n.fx.test.spi.DemoStageProvider;
    provides dev.javai18n.fx.test.spi.DemoStageProvider with dev.javai18n.fx.test.spi.ModuleProviderImpl;
}
