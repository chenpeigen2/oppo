package com.oplus.systemui.keyguard.data.quickaffordance;

import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.qrcodescanner.controller.QRCodeScannerController;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class OplusQrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ OplusQrCodeScannerKeyguardQuickAffordanceConfig this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusQrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1(OplusQrCodeScannerKeyguardQuickAffordanceConfig oplusQrCodeScannerKeyguardQuickAffordanceConfig, Continuation continuation) {
        super(2, continuation);
        this.this$0 = oplusQrCodeScannerKeyguardQuickAffordanceConfig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        OplusQrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1 oplusQrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1 = new OplusQrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1(this.this$0, continuation);
        oplusQrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1.L$0 = obj;
        return oplusQrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusQrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            OplusQrCodeScannerKeyguardQuickAffordanceConfig oplusQrCodeScannerKeyguardQuickAffordanceConfig = this.this$0;
            OplusQrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1$callback$1 oplusQrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1$callback$1 = new OplusQrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1$callback$1();
            oplusQrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
            oplusQrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1$callback$1.this$0 = oplusQrCodeScannerKeyguardQuickAffordanceConfig;
            VarHandle.storeStoreFence();
            ((QRCodeScannerController) oplusQrCodeScannerKeyguardQuickAffordanceConfig.controller.get()).addCallback((QRCodeScannerController.Callback) oplusQrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1$callback$1);
            ((QRCodeScannerController) this.this$0.controller.get()).registerQRCodeScannerChangeObservers(0, 1);
            ChannelExt.INSTANCE.trySendWithFailureLogging(producerScope, OplusQrCodeScannerKeyguardQuickAffordanceConfig.access$state(this.this$0), "initial state", "OplusQrCodeScannerKeyguardQuickAffordanceConfig");
            OplusQrCodeScannerKeyguardQuickAffordanceConfig oplusQrCodeScannerKeyguardQuickAffordanceConfig2 = this.this$0;
            OplusQrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1$$ExternalSyntheticLambda0 oplusQrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1$$ExternalSyntheticLambda0 = new OplusQrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1$$ExternalSyntheticLambda0();
            oplusQrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1$$ExternalSyntheticLambda0.f$0 = oplusQrCodeScannerKeyguardQuickAffordanceConfig2;
            oplusQrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1$$ExternalSyntheticLambda0.f$1 = oplusQrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(oplusQrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1$callback$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, oplusQrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
