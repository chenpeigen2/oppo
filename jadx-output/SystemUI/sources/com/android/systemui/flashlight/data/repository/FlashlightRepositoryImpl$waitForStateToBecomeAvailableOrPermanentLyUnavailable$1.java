package com.android.systemui.flashlight.data.repository;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class FlashlightRepositoryImpl$waitForStateToBecomeAvailableOrPermanentLyUnavailable$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FlashlightRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashlightRepositoryImpl$waitForStateToBecomeAvailableOrPermanentLyUnavailable$1(FlashlightRepositoryImpl flashlightRepositoryImpl, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = flashlightRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return FlashlightRepositoryImpl.access$waitForStateToBecomeAvailableOrPermanentLyUnavailable(this.this$0, this);
    }
}
