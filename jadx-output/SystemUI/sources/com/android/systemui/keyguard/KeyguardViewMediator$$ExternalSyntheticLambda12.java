package com.android.systemui.keyguard;

import com.android.systemui.keyguard.KeyguardViewMediator;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KeyguardViewMediator$$ExternalSyntheticLambda12 implements Executor {
    public /* synthetic */ KeyguardViewMediator.AnonymousClass14 f$0;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f$0.post(runnable);
    }
}
