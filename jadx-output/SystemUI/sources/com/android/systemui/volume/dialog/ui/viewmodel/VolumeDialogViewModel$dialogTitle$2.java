package com.android.systemui.volume.dialog.ui.viewmodel;

import com.android.systemui.R;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogStateModel;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogStreamModel;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogStreamModelKt;
import com.android.systemui.volume.dialog.sliders.domain.model.VolumeDialogSliderType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class VolumeDialogViewModel$dialogTitle$2 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ VolumeDialogViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumeDialogViewModel$dialogTitle$2(VolumeDialogViewModel volumeDialogViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = volumeDialogViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        VolumeDialogViewModel$dialogTitle$2 volumeDialogViewModel$dialogTitle$2 = new VolumeDialogViewModel$dialogTitle$2(this.this$0, (Continuation) obj3);
        volumeDialogViewModel$dialogTitle$2.L$0 = (VolumeDialogStateModel) obj;
        volumeDialogViewModel$dialogTitle$2.L$1 = (VolumeDialogSliderType) obj2;
        return volumeDialogViewModel$dialogTitle$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        VolumeDialogStateModel volumeDialogStateModel = (VolumeDialogStateModel) this.L$0;
        VolumeDialogSliderType volumeDialogSliderType = (VolumeDialogSliderType) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        VolumeDialogStreamModel volumeDialogStreamModel = volumeDialogStateModel.getStreamModels().get(Boxing.boxInt(volumeDialogSliderType.getAudioStream()));
        if (volumeDialogStreamModel == null) {
            return "";
        }
        VolumeDialogViewModel volumeDialogViewModel = this.this$0;
        String string = volumeDialogViewModel.context.getString(R.string.volume_dialog_title, VolumeDialogStreamModelKt.streamLabel(volumeDialogStreamModel, volumeDialogViewModel.context));
        return string == null ? "" : string;
    }
}
