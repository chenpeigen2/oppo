package com.android.systemui.bouncer.domain.startable;

import com.android.systemui.CoreStartable;
import dagger.Lazy;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BouncerStartable implements CoreStartable {
    private final Lazy keyguardMediaKeyInteractor;
    private final CoroutineScope scope;

    public BouncerStartable(Lazy lazy, CoroutineScope coroutineScope) {
        this.keyguardMediaKeyInteractor = lazy;
        this.scope = coroutineScope;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
