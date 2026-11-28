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

package org.biodeck.data

import androidx.sqlite.SQLiteException
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

interface TopicRepository {
    suspend fun insertTopic(topic: Topic): Long

    /**
     * Writes [topic] to the database
     * @return true if the update was successful, false otherwise
     */
    suspend fun updateTopic(topic: Topic): Boolean
    suspend fun deleteTopic(topic: Topic)
    suspend fun deleteTopicMergingStats(topic: Topic, targetTopicId: Long)
    fun getAllTopics(): Flow<List<Topic>>
    suspend fun getTopicById(id: Long): Topic?
    fun observeTopicById(id: Long): Flow<Topic?>
    suspend fun getTopicIds(): List<Long>
}

class AppTopicRepository(
    private val topicDao: TopicDao,
    private val ioDispatcher: CoroutineDispatcher
) : TopicRepository {
    override suspend fun insertTopic(topic: Topic): Long = withContext(ioDispatcher) {
        topicDao.insertTopic(topic)
    }

    override suspend fun updateTopic(topic: Topic): Boolean = withContext(ioDispatcher) {
        try {
            topicDao.updateTopic(topic)
            true
        } catch (_: SQLiteException) {
            false
        }
    }

    override suspend fun deleteTopic(topic: Topic) = withContext(ioDispatcher) {
        topicDao.deleteTopic(topic)
    }

    override suspend fun deleteTopicMergingStats(topic: Topic, targetTopicId: Long) =
        withContext(ioDispatcher) {
            topicDao.deleteTopicMergingStats(topic, targetTopicId)
        }

    override fun getAllTopics(): Flow<List<Topic>> = topicDao.getAllTopics()

    override suspend fun getTopicById(id: Long): Topic? = withContext(ioDispatcher) {
        topicDao.getTopicById(id)
    }

    override fun observeTopicById(id: Long): Flow<Topic?> = topicDao.observeTopicById(id)

    override suspend fun getTopicIds(): List<Long> = withContext(ioDispatcher) {
        topicDao.getTopicIds()
    }
}
