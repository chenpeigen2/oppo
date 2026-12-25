package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.lifecycle.Activatable;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconState;
import java.util.List;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface MobileIconsState extends Activatable {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory {
        MobileIconsState create();
    }

    @Override // com.android.systemui.lifecycle.Activatable
    /* synthetic */ Object activate(Continuation continuation);

    List<MobileIconState.Factory> getMobileSubViewModels();
}
