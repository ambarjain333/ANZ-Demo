package com.anz.anzdemo.feature.users

import android.util.Log
import com.anz.anzdemo.domain.GetUsersUseCase
import com.anz.anzdemo.domain.User
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkStatic
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class UserViewModelTest {

    private val getUsersUseCase = mockk<GetUsersUseCase>()
    private lateinit var viewModel: UserViewModel
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        mockkStatic(Log::class)
        every { Log.d(any(), any()) } returns 0
        every { Log.e(any(), any(), any()) } returns 0
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `fetchUsers updates users state`() = runTest {
        // Given
        val users = listOf(
            User(
                1, "Ambar", "ambar_jain", "ambar@gmail.com", "9009024340", "ANZ", "JP Nagar, Bengaluru", "KA",
                "India",
                "560078",
                "url"
            )
        )
        every { getUsersUseCase() } returns flowOf(users)

        // When
        viewModel = UserViewModel(getUsersUseCase)
        advanceUntilIdle()

        // Then
        assertEquals(users, viewModel.users.value)
        assertEquals(false, viewModel.isLoading.value)
    }
}
