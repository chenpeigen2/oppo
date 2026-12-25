package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface MobileIconViewModelCommon {
    Flow getActivityContainerVisible();

    Flow getActivityInVisible();

    Flow getActivityOutVisible();

    Flow getContentDescription();

    Flow getIcon();

    StateFlow getNetworkTypeBackground();

    Flow getNetworkTypeIcon();

    Flow getRoaming();

    int getSubscriptionId();

    StateFlow isVisible();
}
