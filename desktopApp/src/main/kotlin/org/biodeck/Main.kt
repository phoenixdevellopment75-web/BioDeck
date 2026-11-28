/*
 * Copyright (c) 2026 BioDeck Contributors
 *
 * This file is part of BioDeck - Material 3 biology learning and focus companion.
 *
 * BioDeck is free software: you can redistribute it and/or modify it under the terms of the GNU
 * General Public License as published by the Free Software Foundation, either version 3 of the
 * License, or (at your option) any later version.
 *
 * BioDeck is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even
 * the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the GNU General
 * Public License for more details.
 *
 * You should have received a copy of the GNU General Public License along with BioDeck.
 * If not, see <https://www.gnu.org/licenses/>.
 */

package org.biodeck

import androidx.compose.ui.InternalComposeUiApi
import androidx.compose.ui.platform.registerSkikoComposeImplementation
import androidx.compose.ui.window.application
import io.github.vinceglb.filekit.FileKit
import org.koin.core.context.startKoin
import org.biodeck.di.dbModule
import org.biodeck.di.desktopModule
import org.biodeck.di.flavorModule
import org.biodeck.di.flavorUiModule
import org.biodeck.di.servicesModule
import org.biodeck.di.viewModels

@OptIn(InternalComposeUiApi::class)
fun main() {
    registerSkikoComposeImplementation()

    application {
        FileKit.init(appId = "org.biodeck")

        startKoin {
            modules(
                dbModule,
                servicesModule,
                desktopModule,
                viewModels,
                flavorModule,
                flavorUiModule
            )
        }

        AppWindow()
    }
}