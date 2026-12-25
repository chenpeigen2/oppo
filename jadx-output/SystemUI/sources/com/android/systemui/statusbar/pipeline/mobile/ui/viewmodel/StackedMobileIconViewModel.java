package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import android.content.Context;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.lifecycle.Activatable;
import com.android.systemui.statusbar.pipeline.mobile.ui.model.DualSim;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface StackedMobileIconViewModel extends Activatable {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        StackedMobileIconViewModel create();
    }

    @Override // com.android.systemui.lifecycle.Activatable
    /* synthetic */ Object activate(Continuation continuation);

    boolean getActivityContainerVisible();

    boolean getActivityInVisible();

    boolean getActivityOutVisible();

    String getContentDescription();

    DualSim getDualSim();

    Context getMobileContext();

    Icon.Resource getNetworkTypeIcon();

    boolean getRoaming();

    boolean isIconVisible();
}
