package com.android.systemui.accessibility.data.repository;

import android.view.accessibility.AccessibilityManager;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class AccessibilityRepositoryKt$sam$android_view_accessibility_AccessibilityManager_TouchExplorationStateChangeListener$0 implements AccessibilityManager.TouchExplorationStateChangeListener {
    public /* synthetic */ Function1 function;

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final /* synthetic */ void onTouchExplorationStateChanged(boolean z) {
        ((AccessibilityRepositoryImpl$isTouchExplorationEnabled$1$listener$1) this.function).invoke(Boolean.valueOf(z));
    }
}
