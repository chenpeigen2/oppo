package com.oplus.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface OplusMobileIconViewModelCommon {
    StateFlow getActivityVisible();

    StateFlow getIcon();

    StateFlow getMobileActivityResId();

    StateFlow getNetworkTypeIcon();

    StateFlow getNetworkTypeText();

    StateFlow getRoamId();

    int getSubscriptionId();

    StateFlow isRoaming();

    StateFlow isUnstackedUseTheme17();

    StateFlow isVisible();
}
