package com.android.systemui.screenrecord;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenRecordPermissionContentManager$initRecordOptionsView$4 extends View.AccessibilityDelegate {
    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        accessibilityNodeInfo.removeAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_LONG_CLICK);
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
    }
}
