package com.oplus.systemui.media.output;

import java.lang.invoke.VarHandle;
import kotlin.KotlinNothingValueException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class OplusMediaOutputShareDevicePage$initScanningJob$1 extends SuspendLambda implements Function2 {
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ OplusMediaOutputShareDevicePage this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusMediaOutputShareDevicePage$initScanningJob$1(OplusMediaOutputShareDevicePage oplusMediaOutputShareDevicePage, Continuation continuation) {
        super(2, continuation);
        this.this$0 = oplusMediaOutputShareDevicePage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        OplusMediaOutputShareDevicePage$initScanningJob$1 oplusMediaOutputShareDevicePage$initScanningJob$1 = new OplusMediaOutputShareDevicePage$initScanningJob$1(this.this$0, continuation);
        oplusMediaOutputShareDevicePage$initScanningJob$1.L$0 = obj;
        return oplusMediaOutputShareDevicePage$initScanningJob$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusMediaOutputShareDevicePage$initScanningJob$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OplusMediaOutputShareDevicePage oplusMediaOutputShareDevicePage = this.this$0;
                StateFlow scannedDevices = oplusMediaOutputShareDevicePage.getAudioSharingInteractor().getScannedDevices();
                OplusMediaOutputShareDevicePage$initScanningJob$1$1$1 oplusMediaOutputShareDevicePage$initScanningJob$1$1$1 = new OplusMediaOutputShareDevicePage$initScanningJob$1$1$1();
                oplusMediaOutputShareDevicePage$initScanningJob$1$1$1.this$0 = oplusMediaOutputShareDevicePage;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.I$0 = 0;
                this.label = 1;
                if (scannedDevices.collect(oplusMediaOutputShareDevicePage$initScanningJob$1$1$1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        } catch (Throwable th) {
            Result.m10817constructorimpl(ResultKt.createFailure(th));
            return Unit.INSTANCE;
        }
    }
}
