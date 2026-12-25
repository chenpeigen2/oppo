package com.android.systemui.keyguard.ui.binder;

import com.android.systemui.CoreStartable;
import dagger.Lazy;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardDismissActionBinder implements CoreStartable {
    private final Lazy interactorLazy;
    private final CoroutineScope scope;

    public KeyguardDismissActionBinder(Lazy lazy, CoroutineScope coroutineScope) {
        this.interactorLazy = lazy;
        this.scope = coroutineScope;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
