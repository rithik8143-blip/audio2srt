package com.rithik.academy.workspace

import com.rithik.academy.data.AcademyDb
import com.rithik.academy.data.DocSection
import com.rithik.academy.data.Milestone
import com.rithik.academy.data.Project
import com.rithik.academy.data.ProjectTask
import com.rithik.academy.data.RoadmapProposal
import com.rithik.academy.data.WorkspaceDoc

object WorkspaceSeed {
    const val MISSION = "Create a business that helps people develop awareness about human suffering through philosophy, " +
        "psychology, critical thinking, logical reasoning and a deeper understanding of the human mind. " +
        "Planned hybrid model: content & media, courses, digital products/apps, membership & community, books, " +
        "sponsorships — validated and developed one at a time. Long-term aim: ₹10–20 lakh monthly revenue (revenue, not profit)."

    val projectKinds = listOf(
        "YouTube" to "YouTube channel",
        "Instagram" to "Instagram",
        "Courses" to "Educational courses",
        "Apps" to "Digital applications",
        "Books" to "Books and publishing",
        "Community" to "Membership and community",
        "Sponsorships" to "Sponsorships and partnerships",
        "Other" to "Future opportunities",
    )

    private val sectionHints = mapOf(
        DocSection.AUDIENCE to "Customer research, audience profiles, problems and market opportunities.",
        DocSection.BRAND to "Brand identity, positioning, differentiation and communication strategy.",
        DocSection.CONTENT to "Content plans, distribution strategies and content experiments.",
        DocSection.PRODUCT to "Product concepts, MVP plans, validation and development progress.",
        DocSection.FINANCE to "Educational financial models and learning exercises. This is not bookkeeping.",
        DocSection.OPERATIONS to "Business processes, workflows, project plans and operational documentation.",
    )

    suspend fun seedIfEmpty(db: AcademyDb) {
        val w = db.workspace()
        if (w.projectsNow().isEmpty()) {
            w.addProjects(projectKinds.map { (kind, name) -> Project(kind = kind, name = name) })
        }
        if (w.docsNow().isEmpty()) {
            w.upsertDoc(WorkspaceDoc(section = DocSection.VISION, title = "Business Vision",
                markdown = "## Mission\n${MISSION}\n\n## Objectives\n- \n\n## Positioning\n- \n\n## Long-term strategy\n- "))
            sectionHints.forEach { (section, hint) ->
                w.upsertDoc(WorkspaceDoc(section = section, title = section, markdown = "_${hint}_\n\n"))
            }
        }
    }
}

/** Roadmap approval gate: AI suggestions become official milestones only through these calls. */
class RoadmapService(private val db: AcademyDb) {
    suspend fun approve(p: RoadmapProposal) {
        db.workspace().upsertMilestone(Milestone(projectId = p.projectId, title = p.title, detail = p.detail))
        db.workspace().updateProposal(p.copy(status = "APPROVED"))
    }

    suspend fun reject(p: RoadmapProposal) = db.workspace().updateProposal(p.copy(status = "REJECTED"))

    suspend fun toggleTask(t: ProjectTask) {
        db.workspace().upsertTask(t.copy(done = !t.done, doneAt = if (!t.done) System.currentTimeMillis() else 0))
        refreshProgress(t.projectId)
    }

    suspend fun addTask(projectId: Long, title: String) {
        if (title.isBlank()) return
        db.workspace().upsertTask(ProjectTask(projectId = projectId, title = title.trim()))
        refreshProgress(projectId)
    }

    suspend fun deleteTask(t: ProjectTask) {
        db.workspace().deleteTask(t)
        refreshProgress(t.projectId)
    }

    /** Project progress is task completion — measurable, not guessed. */
    private suspend fun refreshProgress(projectId: Long) {
        val tasks = db.workspace().tasksNow(projectId)
        val p = db.workspace().projectNow(projectId) ?: return
        val pct = if (tasks.isEmpty()) 0 else tasks.count { it.done } * 100 / tasks.size
        db.workspace().updateProject(p.copy(progress = pct, updatedAt = System.currentTimeMillis()))
    }
}
