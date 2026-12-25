package com.android.systemui.accessibility.data.repository;

import android.view.accessibility.AccessibilityManager;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class AccessibilityRepositoryKt$sam$android_view_accessibility_AccessibilityManager_AccessibilityStateChangeListener$0 implements AccessibilityManager.AccessibilityStateChangeListener {
    public /* synthetic */ Function1 function;

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final /* synthetic */ void onAccessibilityStateChanged(boolean z) {
        ((AccessibilityRepositoryImpl$isEnabled$1$listener$1) this.function).invoke(Boolean.valueOf(z));
    }
}
