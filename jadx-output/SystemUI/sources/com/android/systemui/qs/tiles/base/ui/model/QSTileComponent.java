package com.android.systemui.qs.tiles.base.ui.model;

import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface QSTileComponent {
    CoroutineScope coroutineScope();

    QSTileDataInteractor dataInteractor();

    QSTileDataToStateMapper dataToStateMapper();

    QSTileUserActionInteractor userActionInteractor();
}
