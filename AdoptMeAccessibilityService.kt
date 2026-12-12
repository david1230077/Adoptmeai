package com.david.adoptmeai

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent

class AdoptMeAccessibilityService : AccessibilityService() {
    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // Reserved for later, user-approved interaction features.
        // No automatic taps or game actions are performed in this starter build.
    }

    override fun onInterrupt() {}
}
