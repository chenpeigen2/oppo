package com.android.systemui.keyguard.ui.viewmodel;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LockscreenContentViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ LockscreenContentViewModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        LockscreenContentViewModel lockscreenContentViewModel = this.f$0;
        return lockscreenContentViewModel.lockscreenAlphaViewModelFactory.create(lockscreenContentViewModel.viewStateAccessor);
    }
}
