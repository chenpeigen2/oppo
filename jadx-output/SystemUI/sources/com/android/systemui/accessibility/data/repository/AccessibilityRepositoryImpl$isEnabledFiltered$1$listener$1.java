package com.android.systemui.accessibility.data.repository;

import android.view.accessibility.AccessibilityManager;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AccessibilityRepositoryImpl$isEnabledFiltered$1$listener$1 implements AccessibilityManager.AccessibilityServicesStateChangeListener {
    public /* synthetic */ ProducerScope $$this$tracedConflatedCallbackFlow;

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityServicesStateChangeListener
    public final void onAccessibilityServicesStateChanged(AccessibilityManager accessibilityManager) {
        this.$$this$tracedConflatedCallbackFlow.mo11133trySendJP2dKIU(Boolean.valueOf(!accessibilityManager.getEnabledAccessibilityServiceList(47).isEmpty()));
    }
}
