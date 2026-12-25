package com.android.systemui.volume.dialog.sliders.ui.viewmodel;

import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogStreamModel;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogStreamModelKt;
import com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import kotlin.ranges.RangesKt__RangesKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class VolumeDialogSliderViewModel$state$2 extends SuspendLambda implements Function5 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ VolumeDialogSliderViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumeDialogSliderViewModel$state$2(VolumeDialogSliderViewModel volumeDialogSliderViewModel, Continuation continuation) {
        super(5, continuation);
        this.this$0 = volumeDialogSliderViewModel;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        VolumeDialogSliderViewModel$state$2 volumeDialogSliderViewModel$state$2 = new VolumeDialogSliderViewModel$state$2(this.this$0, (Continuation) obj5);
        volumeDialogSliderViewModel$state$2.Z$0 = zBooleanValue;
        volumeDialogSliderViewModel$state$2.L$0 = (VolumeDialogStreamModel) obj2;
        volumeDialogSliderViewModel$state$2.L$1 = (Icon.Loaded) obj3;
        volumeDialogSliderViewModel$state$2.L$2 = (VolumeDialogSliderViewModel.VolumeUpdate) obj4;
        return volumeDialogSliderViewModel$state$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int levelMin;
        float volume;
        boolean z = this.Z$0;
        VolumeDialogStreamModel volumeDialogStreamModel = (VolumeDialogStreamModel) this.L$0;
        Icon.Loaded loaded = (Icon.Loaded) this.L$1;
        VolumeDialogSliderViewModel.VolumeUpdate volumeUpdate = (VolumeDialogSliderViewModel.VolumeUpdate) this.L$2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        boolean z2 = volumeUpdate != null && this.this$0.getTimestampMillis() - volumeUpdate.getTimestampMillis() < 1000;
        boolean z3 = volumeUpdate != null && volumeDialogStreamModel.getLevelMin() == volumeUpdate.getLevel();
        if (volumeUpdate == null || !z2) {
            levelMin = volumeDialogStreamModel.getMuted() ? volumeDialogStreamModel.getLevelMin() : volumeDialogStreamModel.getLevel();
        } else {
            if (!z3) {
                volume = volumeUpdate.getVolume();
                return new VolumeDialogSliderStateModel(volume, z, RangesKt__RangesKt.rangeTo(volumeDialogStreamModel.getLevelMin(), volumeDialogStreamModel.getLevelMax()), loaded, VolumeDialogStreamModelKt.streamLabel(volumeDialogStreamModel, this.this$0.context));
            }
            levelMin = volumeDialogStreamModel.getLevelMin();
        }
        volume = levelMin;
        return new VolumeDialogSliderStateModel(volume, z, RangesKt__RangesKt.rangeTo(volumeDialogStreamModel.getLevelMin(), volumeDialogStreamModel.getLevelMax()), loaded, VolumeDialogStreamModelKt.streamLabel(volumeDialogStreamModel, this.this$0.context));
    }
}
