package com.juandgaines.todoapp.presentation

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.isDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import com.google.common.truth.Truth
import com.juandgaines.todoapp.MainActivity
import com.juandgaines.todoapp.data.TaskDao
import com.juandgaines.todoapp.data.TaskEntity
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import javax.inject.Inject

@HiltAndroidTest
class HomeScreenTest {
    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)
    @get:Rule(order = 1)
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Inject
    lateinit var taskDao: TaskDao

    @Before
    fun init() {
        hiltRule.inject()
        runBlocking {
            taskDao.deleteAllTasks()
        }
    }

    @Test
    fun givenNoTask_whenEntersHomeScreen_thenShowEmptyState() {
        composeTestRule.onNodeWithContentDescription("Empty Tasks State")
            .assertIsDisplayed()
    }

    @Test
    fun givenATask_whenInsertInTheLocalDataBase_thenShowTaskList() {
        runBlocking {
            val testTask = TaskEntity(
                id = "1",
                title = "Test Task",
                description = "Test Description",
                isCompleted = false,
                category = null,
            )
            taskDao.upsertTask(testTask)
        }

        composeTestRule.onNodeWithContentDescription("Pending task: Test Task")
            .assertIsDisplayed()
    }

    @Test
    fun givenATask_whenAddNewTask_thenShowTaskList() {
        composeTestRule.onNodeWithContentDescription("Add task")
            .performClick()

        composeTestRule.waitUntil {
            composeTestRule.onNodeWithContentDescription("Task screen").isDisplayed()
        }
        composeTestRule.onNodeWithContentDescription("Task title input")
            .performTextInput("New task")
        composeTestRule.onNodeWithContentDescription("Task description input")
            .performTextInput("New task description")
        composeTestRule.onNodeWithContentDescription("Save task button")
            .performClick()
        composeTestRule.waitUntil {
            composeTestRule.onNodeWithContentDescription("Home screen").isDisplayed()
        }

        composeTestRule.onNodeWithText("New task")
            .assertIsDisplayed()

        runBlocking {
            val tasks = taskDao.getAllTasks().first()
            Truth.assertThat(tasks.any{ it.title == "New task" }).isTrue()
        }
    }
}