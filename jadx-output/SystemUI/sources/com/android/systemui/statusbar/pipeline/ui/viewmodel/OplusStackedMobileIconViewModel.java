package com.android.systemui.statusbar.pipeline.ui.viewmodel;

import com.android.systemui.common.shared.model.Text;
import com.android.systemui.lifecycle.Activatable;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.OplusNetworkTypeTextModel;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusStackedMobileIconViewModel extends Activatable {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        OplusStackedMobileIconViewModel create(StackedMobileIconViewModel stackedMobileIconViewModel);
    }

    @Override // com.android.systemui.lifecycle.Activatable
    /* synthetic */ Object activate(Continuation continuation);

    boolean getActivityContainerVisible();

    int getActivityIndicatorIconResId();

    OplusNetworkTypeTextModel getNetworkTypeTextInfo();

    Text getRoamingText();
}
