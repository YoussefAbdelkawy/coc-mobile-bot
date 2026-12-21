package com.cocbot.app

import org.junit.Assert.assertTrue
import org.junit.Test

class PhaseZeroStatusTest {
    @Test
    fun reportsOpenCvState() {
        assertTrue(PhaseZeroStatus.describe("0.0.1", true).contains("OpenCV: loaded"))
        assertTrue(PhaseZeroStatus.describe("0.0.1", false).contains("FAILED"))
    }
}
