package com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel;

import android.media.session.MediaController;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class CastVolumeSliderViewModel$slider$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MediaController.PlaybackInfo $it;
    int label;
    final /* synthetic */ CastVolumeSliderViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CastVolumeSliderViewModel$slider$1$1(CastVolumeSliderViewModel castVolumeSliderViewModel, MediaController.PlaybackInfo playbackInfo, Continuation continuation) {
        super(2, continuation);
        this.this$0 = castVolumeSliderViewModel;
        this.$it = playbackInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CastVolumeSliderViewModel$slider$1$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CastVolumeSliderViewModel$slider$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return CastVolumeSliderViewModel.access$getCurrentState(this.this$0, this.$it);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
