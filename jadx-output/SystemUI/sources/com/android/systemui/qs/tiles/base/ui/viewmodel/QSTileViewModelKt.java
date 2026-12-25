package com.android.systemui.qs.tiles.base.ui.viewmodel;

import com.android.systemui.qs.tiles.base.shared.model.QSTileState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class QSTileViewModelKt {
    public static final QSTileState getCurrentState(QSTileViewModel qSTileViewModel) {
        return (QSTileState) qSTileViewModel.getState().getValue();
    }
}
