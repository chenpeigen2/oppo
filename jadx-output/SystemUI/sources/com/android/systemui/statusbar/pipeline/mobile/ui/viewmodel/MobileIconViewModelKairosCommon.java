package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.kairos.State;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface MobileIconViewModelKairosCommon {
    State getActivityContainerVisible();

    State getActivityInVisible();

    State getActivityOutVisible();

    State getContentDescription();

    State getIcon();

    MobileIconInteractorKairos getIconInteractor();

    State getNetworkTypeBackground();

    State getNetworkTypeIcon();

    State getRoaming();

    int getSubscriptionId();

    State isVisible();
}
