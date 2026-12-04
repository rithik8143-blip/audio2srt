package com.rithik.academy.data

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

/**
 * Schema migrations. Nothing is ever dropped: v1 (cloud-AI era) tables and rows stay, so existing
 * notes, projects, chats and AI lessons survive the move to the offline app.
 * The CREATE statements must match Room's generated schema exactly; a unit test compares them with
 * the exported schema JSON (schemas/…/2.json) on every CI build.
 */
object Migrations {
    val CREATE_V2: Map<String, String> = linkedMapOf(
        "lesson_state" to "CREATE TABLE IF NOT EXISTS `lesson_state` (`lessonKey` TEXT NOT NULL, `sectionsDone` TEXT NOT NULL, `completed` INTEGER NOT NULL, `lastOpened` INTEGER NOT NULL, `completedAt` INTEGER NOT NULL, PRIMARY KEY(`lessonKey`))",
        "attempts" to "CREATE TABLE IF NOT EXISTS `attempts` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `kind` TEXT NOT NULL, `levelNo` INTEGER NOT NULL, `chapterNo` INTEGER NOT NULL, `score` REAL NOT NULL, `maxScore` REAL NOT NULL, `passed` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL)",
        "answers" to "CREATE TABLE IF NOT EXISTS `answers` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `attemptId` INTEGER NOT NULL, `questionId` TEXT NOT NULL, `lessonKey` TEXT NOT NULL, `competency` TEXT NOT NULL, `correct` INTEGER NOT NULL, `score` REAL NOT NULL, `maxScore` REAL NOT NULL, `response` TEXT NOT NULL, `createdAt` INTEGER NOT NULL)",
        "reflections" to "CREATE TABLE IF NOT EXISTS `reflections` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `kind` TEXT NOT NULL, `ref` TEXT NOT NULL, `prompt` TEXT NOT NULL, `text` TEXT NOT NULL, `selfScore` INTEGER NOT NULL, `maxScore` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL)",
        "sim_runs" to "CREATE TABLE IF NOT EXISTS `sim_runs` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `simId` TEXT NOT NULL, `path` TEXT NOT NULL, `finished` INTEGER NOT NULL, `quality` INTEGER NOT NULL, `maxQuality` INTEGER NOT NULL, `metrics` TEXT NOT NULL, `startedAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL)",
        "revision" to "CREATE TABLE IF NOT EXISTS `revision` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `lessonKey` TEXT NOT NULL, `questionId` TEXT NOT NULL, `reason` TEXT NOT NULL, `done` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL)",
        "documents" to "CREATE TABLE IF NOT EXISTS `documents` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `title` TEXT NOT NULL, `fileName` TEXT NOT NULL, `mime` TEXT NOT NULL, `localPath` TEXT NOT NULL, `sizeBytes` INTEGER NOT NULL, `sha256` TEXT NOT NULL, `pages` INTEGER NOT NULL, `textStatus` TEXT NOT NULL, `textPath` TEXT, `resourceId` TEXT, `lastPage` INTEGER NOT NULL, `importedAt` INTEGER NOT NULL)",
        "doc_marks" to "CREATE TABLE IF NOT EXISTS `doc_marks` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `docId` INTEGER NOT NULL, `page` INTEGER NOT NULL, `label` TEXT NOT NULL, `createdAt` INTEGER NOT NULL)",
        "audit_answers" to "CREATE TABLE IF NOT EXISTS `audit_answers` (`qid` TEXT NOT NULL, `value` TEXT NOT NULL, `followUp` TEXT, `updatedAt` INTEGER NOT NULL, PRIMARY KEY(`qid`))",
    )

    val ALTER_V2 = listOf(
        "ALTER TABLE `notes` ADD COLUMN `ref` TEXT",
        "ALTER TABLE `sessions` ADD COLUMN `lessonKey` TEXT",
    )

    val MIGRATION_1_2 = object : Migration(1, 2) {
        override fun migrate(db: SupportSQLiteDatabase) {
            CREATE_V2.values.forEach { db.execSQL(it) }
            ALTER_V2.forEach { db.execSQL(it) }
        }
    }
}
