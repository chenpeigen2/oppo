package com.android.systemui.volume.dialog.domain.interactor;

import com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class VolumeDialogVisibilityInteractor$dialogVisibility$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ VolumeDialogVisibilityInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumeDialogVisibilityInteractor$dialogVisibility$1(VolumeDialogVisibilityInteractor volumeDialogVisibilityInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = volumeDialogVisibilityInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        VolumeDialogVisibilityInteractor$dialogVisibility$1 volumeDialogVisibilityInteractor$dialogVisibility$1 = new VolumeDialogVisibilityInteractor$dialogVisibility$1(this.this$0, continuation);
        volumeDialogVisibilityInteractor$dialogVisibility$1.L$0 = obj;
        return volumeDialogVisibilityInteractor$dialogVisibility$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VolumeDialogVisibilityInteractor$dialogVisibility$1) create((VolumeDialogVisibilityModel) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        VolumeDialogVisibilityModel volumeDialogVisibilityModel = (VolumeDialogVisibilityModel) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.controller.notifyVisible(volumeDialogVisibilityModel instanceof VolumeDialogVisibilityModel.Visible);
        return Unit.INSTANCE;
    }
}
