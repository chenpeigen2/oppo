package com.android.systemui.volume.dialog.domain.interactor;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class VolumeDialogCallbacksInteractor$event$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ VolumeDialogCallbacksInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumeDialogCallbacksInteractor$event$1(VolumeDialogCallbacksInteractor volumeDialogCallbacksInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = volumeDialogCallbacksInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        VolumeDialogCallbacksInteractor$event$1 volumeDialogCallbacksInteractor$event$1 = new VolumeDialogCallbacksInteractor$event$1(this.this$0, continuation);
        volumeDialogCallbacksInteractor$event$1.L$0 = obj;
        return volumeDialogCallbacksInteractor$event$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VolumeDialogCallbacksInteractor$event$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0071, code lost:
    
        if (kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, r4, r6) == r1) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.L$0
            kotlinx.coroutines.channels.ProducerScope r0 = (kotlinx.coroutines.channels.ProducerScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r6.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L29
            if (r2 == r4) goto L21
            if (r2 != r3) goto L1a
            java.lang.Object r6 = r6.L$1
            com.android.systemui.volume.dialog.domain.interactor.VolumeDialogCallbacksInteractor$VolumeDialogEventModelProducer r6 = (com.android.systemui.volume.dialog.domain.interactor.VolumeDialogCallbacksInteractor.VolumeDialogEventModelProducer) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L74
        L1a:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            r6 = 0
            return r6
        L21:
            java.lang.Object r2 = r6.L$1
            com.android.systemui.volume.dialog.domain.interactor.VolumeDialogCallbacksInteractor$VolumeDialogEventModelProducer r2 = (com.android.systemui.volume.dialog.domain.interactor.VolumeDialogCallbacksInteractor.VolumeDialogEventModelProducer) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L51
        L29:
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.systemui.volume.dialog.domain.interactor.VolumeDialogCallbacksInteractor$VolumeDialogEventModelProducer r2 = new com.android.systemui.volume.dialog.domain.interactor.VolumeDialogCallbacksInteractor$VolumeDialogEventModelProducer
            com.android.systemui.volume.dialog.domain.interactor.VolumeDialogCallbacksInteractor r7 = r6.this$0
            r2.<init>(r0)
            com.android.systemui.volume.dialog.domain.interactor.VolumeDialogCallbacksInteractor r7 = r6.this$0
            com.android.systemui.plugins.VolumeDialogController r7 = com.android.systemui.volume.dialog.domain.interactor.VolumeDialogCallbacksInteractor.access$getVolumeDialogController$p(r7)
            com.android.systemui.volume.dialog.domain.interactor.VolumeDialogCallbacksInteractor r5 = r6.this$0
            android.os.Handler r5 = com.android.systemui.volume.dialog.domain.interactor.VolumeDialogCallbacksInteractor.access$getBgHandler$p(r5)
            r7.addCallback(r2, r5)
            com.android.systemui.volume.dialog.domain.model.VolumeDialogEventModel$SubscribedToEvents r7 = com.android.systemui.volume.dialog.domain.model.VolumeDialogEventModel.SubscribedToEvents.INSTANCE
            r6.L$0 = r0
            r6.L$1 = r2
            r6.label = r4
            java.lang.Object r7 = r0.send(r7, r6)
            if (r7 != r1) goto L51
            goto L73
        L51:
            com.android.systemui.volume.dialog.domain.interactor.VolumeDialogCallbacksInteractor r7 = r6.this$0
            com.android.systemui.volume.dialog.domain.interactor.VolumeDialogCallbacksInteractor$event$1$$ExternalSyntheticLambda0 r4 = new com.android.systemui.volume.dialog.domain.interactor.VolumeDialogCallbacksInteractor$event$1$$ExternalSyntheticLambda0
            r4.<init>()
            r4.f$0 = r7
            r4.f$1 = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r6.L$0 = r7
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r6.L$1 = r7
            r6.label = r3
            java.lang.Object r6 = kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, r4, r6)
            if (r6 != r1) goto L74
        L73:
            return r1
        L74:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.dialog.domain.interactor.VolumeDialogCallbacksInteractor$event$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
