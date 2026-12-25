package com.mahdi.ai

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent

/**
 * Starter service only. It deliberately performs no taps, text entry,
 * message sending, purchases, deletions, or other actions automatically.
 * Any future actions must be narrowly scoped and explicitly approved.
 */
class MahdiAccessibilityService : AccessibilityService() {
    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // Future, user-approved navigation support can be implemented here.
    }

    override fun onInterrupt() {
        // Nothing to interrupt in this starter build.
    }
}
