package com.android.systemui.globalactions.ui.viewmodel;

import com.android.systemui.globalactions.shared.model.GlobalActionType;
import com.android.systemui.lifecycle.HydratedActivatable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class GlobalActionViewModel extends HydratedActivatable {
    public GlobalActionViewModel() {
        super(3, null, false);
    }

    public abstract GlobalActionType getKey();

    public abstract GlobalActionUiState getState();
}
