package com.android.systemui.volume.panel.component.spatial.ui.viewmodel;

import com.android.systemui.R;
import com.android.systemui.volume.panel.component.button.ui.viewmodel.ButtonViewModel;
import com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioAvailabilityModel;
import com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class SpatialAudioViewModel$spatialAudioButton$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ SpatialAudioViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpatialAudioViewModel$spatialAudioButton$1(SpatialAudioViewModel spatialAudioViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = spatialAudioViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        SpatialAudioViewModel$spatialAudioButton$1 spatialAudioViewModel$spatialAudioButton$1 = new SpatialAudioViewModel$spatialAudioButton$1(this.this$0, (Continuation) obj3);
        spatialAudioViewModel$spatialAudioButton$1.L$0 = (SpatialAudioEnabledModel) obj;
        spatialAudioViewModel$spatialAudioButton$1.L$1 = (SpatialAudioAvailabilityModel) obj2;
        return spatialAudioViewModel$spatialAudioButton$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SpatialAudioEnabledModel spatialAudioEnabledModel = (SpatialAudioEnabledModel) this.L$0;
        SpatialAudioAvailabilityModel spatialAudioAvailabilityModel = (SpatialAudioAvailabilityModel) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        ButtonViewModel buttonViewModelAccess$toViewModel = SpatialAudioViewModel.access$toViewModel(this.this$0, spatialAudioEnabledModel, spatialAudioEnabledModel instanceof SpatialAudioEnabledModel.SpatialAudioEnabled, spatialAudioAvailabilityModel instanceof SpatialAudioAvailabilityModel.HeadTracking, true);
        return buttonViewModelAccess$toViewModel.copy(buttonViewModelAccess$toViewModel.icon, this.this$0.context.getString(R.string.volume_panel_spatial_audio_title), buttonViewModelAccess$toViewModel.isActive, buttonViewModelAccess$toViewModel.stateDescription);
    }
}
