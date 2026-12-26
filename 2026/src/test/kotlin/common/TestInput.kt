package common

import org.junit.jupiter.api.Assertions
import uk.co.veryhappythings.common.Vec2
import kotlin.test.Test

class TestInput {
    @Test
    fun `Test Vec2 rotation`() {
        val v = Vec2(2, 1)
        val rotated = v.rotated(90.0) // Anti clockwise rotation
        Assertions.assertEquals(Vec2(-1, 2), rotated)
    }
}