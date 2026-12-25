package com.android.systemui.screencapture.record.smallscreen.player.ui.compose;

import android.view.Surface;
import androidx.compose.foundation.BaseAndroidExternalSurfaceState$dispatchSurfaceCreated$1$receiver$1;
import androidx.compose.foundation.SurfaceCoroutineScope;
import com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class VideoPlayer$Content$1$1$1$1$1 extends SuspendLambda implements Function5 {
    final /* synthetic */ VideoPlayerViewModel $playerViewModel;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoPlayer$Content$1$1$1$1$1(VideoPlayerViewModel videoPlayerViewModel, Continuation continuation) {
        super(5, continuation);
        this.$playerViewModel = videoPlayerViewModel;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        ((Number) obj3).intValue();
        ((Number) obj4).intValue();
        VideoPlayer$Content$1$1$1$1$1 videoPlayer$Content$1$1$1$1$1 = new VideoPlayer$Content$1$1$1$1$1(this.$playerViewModel, (Continuation) obj5);
        videoPlayer$Content$1$1$1$1$1.L$0 = (SurfaceCoroutineScope) obj;
        videoPlayer$Content$1$1$1$1$1.L$1 = (Surface) obj2;
        return videoPlayer$Content$1$1$1$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SurfaceCoroutineScope surfaceCoroutineScope = (SurfaceCoroutineScope) this.L$0;
        Surface surface = (Surface) this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            VideoPlayerViewModel videoPlayerViewModel = this.$playerViewModel;
            this.L$0 = surfaceCoroutineScope;
            this.L$1 = surface;
            this.label = 1;
            if (videoPlayerViewModel.onSurfaceCreated(surface, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        VideoPlayerViewModel videoPlayerViewModel2 = this.$playerViewModel;
        VideoPlayer$$ExternalSyntheticLambda1 videoPlayer$$ExternalSyntheticLambda1 = new VideoPlayer$$ExternalSyntheticLambda1(1);
        videoPlayer$$ExternalSyntheticLambda1.f$0 = videoPlayerViewModel2;
        VarHandle.storeStoreFence();
        ((BaseAndroidExternalSurfaceState$dispatchSurfaceCreated$1$receiver$1) surfaceCoroutineScope).onDestroyed(surface, videoPlayer$$ExternalSyntheticLambda1);
        return Unit.INSTANCE;
    }
}
