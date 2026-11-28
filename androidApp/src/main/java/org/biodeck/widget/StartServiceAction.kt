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

package org.biodeck.widget

import android.content.Context
import android.content.Intent
import android.util.Log
import androidx.glance.GlanceId
import androidx.glance.action.ActionParameters
import androidx.glance.appwidget.action.ActionCallback
import org.biodeck.service.TimerService

class StartServiceAction : ActionCallback {
    override suspend fun onAction(
        context: Context,
        glanceId: GlanceId,
        parameters: ActionParameters
    ) {
        val timerAction = parameters[key] as TimerService.Actions

        val serviceIntent = Intent(context, TimerService::class.java).apply {
            action = timerAction.toString()
        }

        try {
            context.startForegroundService(serviceIntent)
        } catch (e: Exception) {
            Log.e("StartServiceAction", "Cannot start service: ${e.message}")
            e.printStackTrace()
        }
    }

    companion object {
        val key = ActionParameters.Key<TimerService.Actions>("action")
    }
}