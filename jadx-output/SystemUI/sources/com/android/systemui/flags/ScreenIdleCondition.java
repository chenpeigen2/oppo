package com.android.systemui.flags;

import com.android.systemui.flags.ConditionalRestarter;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import dagger.Lazy;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ScreenIdleCondition implements ConditionalRestarter.Condition {
    private final Lazy powerInteractorLazy;

    public ScreenIdleCondition(Lazy lazy) {
        this.powerInteractorLazy = lazy;
    }

    @Override // com.android.systemui.flags.ConditionalRestarter.Condition
    public Flow getCanRestartNow() {
        return ((PowerInteractor) this.powerInteractorLazy.get()).isAsleep();
    }
}
