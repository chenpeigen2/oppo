package com.oplus.systemui.volume.repository;

import android.net.Uri;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class RingModeRepository$observeSettings$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RingModeRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RingModeRepository$observeSettings$1(RingModeRepository ringModeRepository, Continuation continuation) {
        super(2, continuation);
        this.this$0 = ringModeRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        RingModeRepository$observeSettings$1 ringModeRepository$observeSettings$1 = new RingModeRepository$observeSettings$1(this.this$0, continuation);
        ringModeRepository$observeSettings$1.L$0 = obj;
        return ringModeRepository$observeSettings$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RingModeRepository$observeSettings$1) create((Uri) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Uri uri = (Uri) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        boolean zAreEqual = Intrinsics.areEqual(uri, this.this$0.mAlertSliderUri);
        RingModeRepository ringModeRepository = this.this$0;
        if (zAreEqual) {
            RingModeRepository.access$handleAlertSliderChange(ringModeRepository);
        } else if (Intrinsics.areEqual(uri, ringModeRepository.mVibrateWhenSilentUri)) {
            RingModeRepository.access$handleVibrateWhenSilent(this.this$0);
        }
        return Unit.INSTANCE;
    }
}
