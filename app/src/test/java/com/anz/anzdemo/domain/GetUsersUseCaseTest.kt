package com.anz.anzdemo.domain

import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class GetUsersUseCaseTest {

    private val userRepository = mockk<UserRepository>()
    private val getUsersUseCase = GetUsersUseCase(userRepository)

    @Test
    fun `invoke should call getUsers from userRepository`() = runTest {
        // Given
        val expectedUsers = listOf(
            User(
                1, "Ambar", "ambar_jain", "ambar@gmail.com", "9009024340", "ANZ", "JP Nagar, Bengaluru", "KA",
                "India",
                "560078",
                "url"
            )
        )
        every { userRepository.getUsers() } returns flowOf(expectedUsers)

        // When
        val resultFlow = getUsersUseCase()

        // Then
        resultFlow.collect { users ->
            assertEquals(expectedUsers, users)
        }
        verify(exactly = 1) { userRepository.getUsers() }
    }
}
