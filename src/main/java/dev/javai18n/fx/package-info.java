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

/**
 * Localizable JavaFX windows and Resourceful versions of the standard JavaFX controls, built on
 * {@code dev.javai18n.core}.
 *
 * <h2>Windows and controls</h2>
 * <p>{@link dev.javai18n.fx.LocalizableStage} and {@link dev.javai18n.fx.LocalizablePopup} are
 * {@code Localizable} windows, each with its own locale. Each Resourceful control, such as
 * {@link dev.javai18n.fx.ResourcefulButton}, takes a {@code Resource} whose source is usually its window. It
 * reads its text and other properties from a property bundle stored under the resource's key, and reloads them
 * when the source's locale changes. Updates run on the JavaFX Application Thread, whichever thread changes the
 * locale.</p>
 *
 * <h2>Creating controls</h2>
 * <p>In code, create a control with its static {@code create(Resource)} method. For FXML, every Resourceful
 * control also has a public no-argument constructor, so {@code FXMLLoader} can create it without a resource;
 * the controller must then call its {@code initialize(Resource)} method once, before the control is shown. A
 * second call throws {@code IllegalStateException}, and so does adding a control that is a
 * {@link javafx.scene.Node} to a scene before it is initialized.</p>
 *
 * <h2>Discarding controls</h2>
 * <p>A Resourceful control registers itself as a locale-event listener on its resource's source when it
 * receives its resource, and stays registered until its {@code dispose()} method is called. The source holds a
 * strong reference to each listener, so a control that has been removed from the scene graph but not disposed
 * stays in memory, and keeps reloading its content on every locale change, for as long as its source
 * lives.</p>
 * <p>Call {@code dispose()} on a control when you discard it while its source lives on, for example a pane's
 * controls when the pane is removed from a long-lived main stage. A control discarded together with its
 * source, such as a control of a popup that is its source, needs no {@code dispose()} call: both become
 * unreachable together. {@code dispose()} does nothing on a control that never received a resource, and
 * {@code setResource(Resource)} moves the listener from the old source to the new one.</p>
 * <p>{@code dispose()} is declared on each Resourceful class rather than on the {@code Resourceful}
 * interface.</p>
 */
package dev.javai18n.fx;
