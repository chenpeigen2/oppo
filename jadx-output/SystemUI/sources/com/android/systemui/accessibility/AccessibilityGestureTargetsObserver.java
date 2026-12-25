package com.android.systemui.accessibility;

import android.content.Context;
import com.android.systemui.navigationbar.NavBarHelper;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.util.settings.SecureSettings;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class AccessibilityGestureTargetsObserver extends SecureSettingsContentObserver {
    public AccessibilityGestureTargetsObserver(Context context, UserTracker userTracker, SecureSettings secureSettings) {
        super(context, userTracker, secureSettings, "accessibility_gesture_targets");
    }

    public String getCurrentAccessibilityGestureTargets() {
        return getSettingsValue();
    }

    @Override // com.android.systemui.accessibility.SecureSettingsContentObserver
    public final void onValueChanged(Object obj, String str) {
        ((NavBarHelper) obj).updateA11yState();
    }
}
