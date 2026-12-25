package com.android.systemui.biometrics.ui.binder;

import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ButtonAccessibilityDelegate extends AccessibilityDelegateCompat {
    private final String resId;

    public ButtonAccessibilityDelegate(String str) {
        this.resId = str;
    }

    public final String getResId() {
        return this.resId;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.setViewIdResourceName(this.resId);
    }
}
