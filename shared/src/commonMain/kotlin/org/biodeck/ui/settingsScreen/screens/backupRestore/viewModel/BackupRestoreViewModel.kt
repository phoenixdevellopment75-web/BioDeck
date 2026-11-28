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

package org.biodeck.ui.settingsScreen.screens.backupRestore.viewModel

import androidx.lifecycle.ViewModel
import io.github.vinceglb.filekit.PlatformFile
import org.biodeck.data.BackupRestoreManager

class BackupRestoreViewModel(
    val backupRestoreManager: BackupRestoreManager
) : ViewModel() {
    suspend fun performBackup(directory: PlatformFile) =
        backupRestoreManager.performBackup(directory)

    suspend fun performRestore(file: PlatformFile?) =
        backupRestoreManager.performRestore(file)

    fun restartApp() =
        backupRestoreManager.restartApp()
}