package com.android.systemui.volume.dialog.sliders.ui.viewmodel;

import com.android.systemui.volume.dialog.shared.model.VolumeDialogStreamModel;
import com.android.systemui.volume.dialog.sliders.domain.model.VolumeDialogSliderType;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogSliderViewModel$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ VolumeDialogSliderViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumeDialogSliderViewModel$special$$inlined$flatMapLatest$1(VolumeDialogSliderViewModel volumeDialogSliderViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = volumeDialogSliderViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        VolumeDialogSliderViewModel$special$$inlined$flatMapLatest$1 volumeDialogSliderViewModel$special$$inlined$flatMapLatest$1 = new VolumeDialogSliderViewModel$special$$inlined$flatMapLatest$1(this.this$0, (Continuation) obj3);
        volumeDialogSliderViewModel$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        volumeDialogSliderViewModel$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return volumeDialogSliderViewModel$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow audioSharingIcon;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            VolumeDialogStreamModel volumeDialogStreamModel = (VolumeDialogStreamModel) obj2;
            boolean z = volumeDialogStreamModel.getMuteSupported() && volumeDialogStreamModel.getMuted();
            VolumeDialogSliderType volumeDialogSliderType = this.this$0.sliderType;
            if (volumeDialogSliderType instanceof VolumeDialogSliderType.Stream) {
                audioSharingIcon = this.this$0.volumeDialogSliderIconProvider.getStreamIcon(((VolumeDialogSliderType.Stream) this.this$0.sliderType).getAudioStream(), volumeDialogStreamModel.getLevel(), volumeDialogStreamModel.getLevelMin(), volumeDialogStreamModel.getLevelMax(), z, volumeDialogStreamModel.getRoutedToBluetooth());
            } else if (volumeDialogSliderType instanceof VolumeDialogSliderType.RemoteMediaStream) {
                audioSharingIcon = this.this$0.volumeDialogSliderIconProvider.getCastIcon(z);
            } else {
                if (!(volumeDialogSliderType instanceof VolumeDialogSliderType.AudioSharingStream)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                audioSharingIcon = this.this$0.volumeDialogSliderIconProvider.getAudioSharingIcon(z);
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, audioSharingIcon, this) == coroutine_suspended) {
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
