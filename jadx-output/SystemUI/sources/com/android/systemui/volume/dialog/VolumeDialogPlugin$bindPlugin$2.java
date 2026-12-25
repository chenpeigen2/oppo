package com.android.systemui.volume.dialog;

import com.android.systemui.volume.CsdWarningAction;
import com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogPluginViewModel;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class VolumeDialogPlugin$bindPlugin$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ VolumeDialogPluginViewModel $viewModel;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ VolumeDialogPlugin this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumeDialogPlugin$bindPlugin$2(VolumeDialogPluginViewModel volumeDialogPluginViewModel, VolumeDialogPlugin volumeDialogPlugin, Continuation continuation) {
        super(2, continuation);
        this.$viewModel = volumeDialogPluginViewModel;
        this.this$0 = volumeDialogPlugin;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        VolumeDialogPlugin$bindPlugin$2 volumeDialogPlugin$bindPlugin$2 = new VolumeDialogPlugin$bindPlugin$2(this.$viewModel, this.this$0, continuation);
        volumeDialogPlugin$bindPlugin$2.L$0 = obj;
        return volumeDialogPlugin$bindPlugin$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VolumeDialogPlugin$bindPlugin$2) create((Integer) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer num = (Integer) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (num != null) {
                this.$viewModel.onCsdWarningDialogShown();
                VolumeDialogPlugin volumeDialogPlugin = this.this$0;
                int iIntValue = num.intValue();
                List<CsdWarningAction> actions = this.$viewModel.getCsdWarningConfigModel().getActions();
                VolumeDialogPluginViewModel volumeDialogPluginViewModel = this.$viewModel;
                VolumeDialogPlugin$bindPlugin$1$$ExternalSyntheticLambda0 volumeDialogPlugin$bindPlugin$1$$ExternalSyntheticLambda0 = new VolumeDialogPlugin$bindPlugin$1$$ExternalSyntheticLambda0(1);
                volumeDialogPlugin$bindPlugin$1$$ExternalSyntheticLambda0.f$0 = volumeDialogPluginViewModel;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(num);
                this.label = 1;
                if (VolumeDialogPlugin.access$showCsdWarningDialog(volumeDialogPlugin, iIntValue, actions, volumeDialogPlugin$bindPlugin$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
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
