package com.android.systemui.volume.dialog.domain.interactor;

import com.android.systemui.volume.dialog.shared.model.VolumeDialogCsdWarningModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class VolumeDialogCsdWarningInteractor$csdWarning$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ VolumeDialogCsdWarningModel $model;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumeDialogCsdWarningInteractor$csdWarning$2$1(VolumeDialogCsdWarningModel volumeDialogCsdWarningModel, Continuation continuation) {
        super(2, continuation);
        this.$model = volumeDialogCsdWarningModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        VolumeDialogCsdWarningInteractor$csdWarning$2$1 volumeDialogCsdWarningInteractor$csdWarning$2$1 = new VolumeDialogCsdWarningInteractor$csdWarning$2$1(this.$model, continuation);
        volumeDialogCsdWarningInteractor$csdWarning$2$1.L$0 = obj;
        return volumeDialogCsdWarningInteractor$csdWarning$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VolumeDialogCsdWarningInteractor$csdWarning$2$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0062, code lost:
    
        if (r0.emit(null, r7) != r1) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r7.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L28
            if (r2 == r5) goto L24
            if (r2 == r4) goto L20
            if (r2 != r3) goto L19
            kotlin.ResultKt.throwOnFailure(r8)
            goto L65
        L19:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            r7 = 0
            return r7
        L20:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L55
        L24:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L42
        L28:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.systemui.volume.dialog.shared.model.VolumeDialogCsdWarningModel r8 = r7.$model
            com.android.systemui.volume.dialog.shared.model.VolumeDialogCsdWarningModel$Visible r8 = (com.android.systemui.volume.dialog.shared.model.VolumeDialogCsdWarningModel.Visible) r8
            int r8 = r8.getWarning()
            java.lang.Integer r8 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r8)
            r7.L$0 = r0
            r7.label = r5
            java.lang.Object r8 = r0.emit(r8, r7)
            if (r8 != r1) goto L42
            goto L64
        L42:
            com.android.systemui.volume.dialog.shared.model.VolumeDialogCsdWarningModel r8 = r7.$model
            com.android.systemui.volume.dialog.shared.model.VolumeDialogCsdWarningModel$Visible r8 = (com.android.systemui.volume.dialog.shared.model.VolumeDialogCsdWarningModel.Visible) r8
            long r5 = r8.m6919getDurationUwyO8pc()
            r7.L$0 = r0
            r7.label = r4
            java.lang.Object r8 = kotlinx.coroutines.DelayKt.m11125delayVtjQ1oo(r5, r7)
            if (r8 != r1) goto L55
            goto L64
        L55:
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r7.L$0 = r8
            r7.label = r3
            r8 = 0
            java.lang.Object r7 = r0.emit(r8, r7)
            if (r7 != r1) goto L65
        L64:
            return r1
        L65:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.dialog.domain.interactor.VolumeDialogCsdWarningInteractor$csdWarning$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
