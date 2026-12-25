package com.android.systemui.keyguard;

import java.util.concurrent.ThreadFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KeyguardViewMediator$$ExternalSyntheticLambda19 implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new Thread(runnable, "KeyguardStatusBarDisable");
    }
}
