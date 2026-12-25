package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.lifecycle.Activatable;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel;
import com.android.systemui.statusbar.pipeline.mobile.ui.model.MobileContentDescription;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface MobileIconState extends Activatable {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        MobileIconState create();

        int getSubscriptionId();
    }

    @Override // com.android.systemui.lifecycle.Activatable
    /* synthetic */ Object activate(Continuation continuation);

    boolean getActivityContainerVisible();

    boolean getActivityInVisible();

    boolean getActivityOutVisible();

    MobileContentDescription getContentDescription();

    SignalIconModel getIcon();

    Icon.Resource getNetworkTypeBackground();

    Icon.Resource getNetworkTypeIcon();

    boolean getRoaming();
}
