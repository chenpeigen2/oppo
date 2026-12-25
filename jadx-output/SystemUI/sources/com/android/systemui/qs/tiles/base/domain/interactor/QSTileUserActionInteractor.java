package com.android.systemui.qs.tiles.base.domain.interactor;

import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface QSTileUserActionInteractor {
    Object handleInput(QSTileInput qSTileInput, Continuation continuation);
}
