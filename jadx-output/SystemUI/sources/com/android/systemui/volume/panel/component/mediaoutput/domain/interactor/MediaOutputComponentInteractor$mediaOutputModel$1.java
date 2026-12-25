package com.android.systemui.volume.panel.component.mediaoutput.domain.interactor;

import com.android.systemui.volume.domain.model.AudioOutputDevice;
import com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaOutputComponentModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class MediaOutputComponentInteractor$mediaOutputModel$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;
    final /* synthetic */ MediaOutputComponentInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaOutputComponentInteractor$mediaOutputModel$1(MediaOutputComponentInteractor mediaOutputComponentInteractor, Continuation continuation) {
        super(4, continuation);
        this.this$0 = mediaOutputComponentInteractor;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        MediaOutputComponentInteractor$mediaOutputModel$1 mediaOutputComponentInteractor$mediaOutputModel$1 = new MediaOutputComponentInteractor$mediaOutputModel$1(this.this$0, (Continuation) obj4);
        mediaOutputComponentInteractor$mediaOutputModel$1.Z$0 = zBooleanValue;
        mediaOutputComponentInteractor$mediaOutputModel$1.Z$1 = zBooleanValue2;
        mediaOutputComponentInteractor$mediaOutputModel$1.L$0 = (AudioOutputDevice) obj3;
        return mediaOutputComponentInteractor$mediaOutputModel$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        AudioOutputDevice audioOutputDevice = (AudioOutputDevice) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        MediaOutputComponentInteractor mediaOutputComponentInteractor = this.this$0;
        if (z2) {
            return FlowKt.flowOf(new MediaOutputComponentModel.Calling(audioOutputDevice, z, mediaOutputComponentInteractor.context.getPackageManager().hasSystemFeature("android.hardware.type.pc")));
        }
        Flow flowFilterData = com.android.systemui.volume.panel.shared.model.ResultKt.filterData(mediaOutputComponentInteractor.sessionWithPlaybackState);
        MediaOutputComponentInteractor$mediaOutputModel$1$invokeSuspend$$inlined$map$1 mediaOutputComponentInteractor$mediaOutputModel$1$invokeSuspend$$inlined$map$1 = new MediaOutputComponentInteractor$mediaOutputModel$1$invokeSuspend$$inlined$map$1();
        mediaOutputComponentInteractor$mediaOutputModel$1$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = flowFilterData;
        mediaOutputComponentInteractor$mediaOutputModel$1$invokeSuspend$$inlined$map$1.$currentAudioDevice$inlined = audioOutputDevice;
        mediaOutputComponentInteractor$mediaOutputModel$1$invokeSuspend$$inlined$map$1.$isInAudioSharing$inlined = z;
        VarHandle.storeStoreFence();
        return mediaOutputComponentInteractor$mediaOutputModel$1$invokeSuspend$$inlined$map$1;
    }
}
