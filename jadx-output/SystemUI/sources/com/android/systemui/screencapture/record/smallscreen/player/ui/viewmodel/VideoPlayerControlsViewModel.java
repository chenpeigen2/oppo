package com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel;

import android.content.Context;
import android.icu.text.MeasureFormat;
import android.media.MediaPlayer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.android.settingslib.utils.StringUtil;
import com.android.systemui.R;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class VideoPlayerControlsViewModel extends HydratedActivatable implements DrawableLoaderViewModel {
    private final State a11yProgressDescription$delegate;
    private final Context context;
    private final DrawableLoaderViewModel drawableLoaderViewModel;
    private final MediaPlayer mediaPlayer;
    private final MutableState muted$delegate;
    private final State videoPositionMillis$delegate;
    private Boolean wasPlayingBeforeSeek;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        VideoPlayerControlsViewModel create(MediaPlayer mediaPlayer);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerControlsViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerControlsViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ VideoPlayerControlsViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(VideoPlayerControlsViewModel videoPlayerControlsViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = videoPlayerControlsViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws IllegalStateException {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                MediaPlayer unused = this.this$0.mediaPlayer;
                try {
                    this.this$0.mediaPlayer.seekTo(0);
                } catch (IllegalStateException unused2) {
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = VideoPlayerControlsViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return FlowKt.launchIn(FlowKt.onEach(FlowKt.callbackFlow(new VideoPlayerControlsViewModelKt$onComplete$1(VideoPlayerControlsViewModel.this.mediaPlayer, null)), new AnonymousClass1(VideoPlayerControlsViewModel.this, null)), coroutineScope);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* renamed from: $r8$lambda$ciGZbbX5FTNQAtfJpT0N3sAHo-0, reason: not valid java name */
    public static String m6608$r8$lambda$ciGZbbX5FTNQAtfJpT0N3sAHo0(VideoPlayerControlsViewModel videoPlayerControlsViewModel) {
        Context context = videoPlayerControlsViewModel.context;
        double videoPositionMillis = videoPlayerControlsViewModel.getVideoPositionMillis();
        MeasureFormat.FormatWidth formatWidth = MeasureFormat.FormatWidth.WIDE;
        return context.getString(R.string.screen_record_video_preview_elapsed_time_a11y_template, StringUtil.formatElapsedTime(context, videoPositionMillis, true, formatWidth), StringUtil.formatElapsedTime(videoPlayerControlsViewModel.context, videoPlayerControlsViewModel.getVideoDurationMillis(), true, formatWidth));
    }

    public static Unit $r8$lambda$phlSSIXCZDQb5jl7cd9trv_nw0Y(boolean z, VideoPlayerControlsViewModel videoPlayerControlsViewModel, MediaPlayer mediaPlayer) {
        if (z) {
            mediaPlayer.setVolume(0.0f);
        } else {
            mediaPlayer.setVolume(1.0f);
        }
        videoPlayerControlsViewModel.setMuted(z);
        return Unit.INSTANCE;
    }

    public VideoPlayerControlsViewModel(MediaPlayer mediaPlayer, Context context, DrawableLoaderViewModel drawableLoaderViewModel) {
        super(3, null, false);
        this.mediaPlayer = mediaPlayer;
        this.context = context;
        this.drawableLoaderViewModel = drawableLoaderViewModel;
        Duration.Companion companion = Duration.Companion;
        Flow flowMerge = FlowKt.merge(FlowKt.flow(new VideoPlayerControlsViewModelKt$currentPositionFlow$polling$1(DurationKt.toDuration(10, DurationUnit.MILLISECONDS), null)), FlowConflatedKt.conflatedCallbackFlow(new VideoPlayerControlsViewModelKt$currentPositionFlow$seeking$1(mediaPlayer, null)));
        VideoPlayerControlsViewModelKt$currentPositionFlowHG0u8IE$$inlined$mapNotNull$1 videoPlayerControlsViewModelKt$currentPositionFlowHG0u8IE$$inlined$mapNotNull$1 = new VideoPlayerControlsViewModelKt$currentPositionFlowHG0u8IE$$inlined$mapNotNull$1();
        videoPlayerControlsViewModelKt$currentPositionFlowHG0u8IE$$inlined$mapNotNull$1.$this_unsafeTransform$inlined = flowMerge;
        videoPlayerControlsViewModelKt$currentPositionFlowHG0u8IE$$inlined$mapNotNull$1.$this_currentPositionFlow$inlined = mediaPlayer;
        VarHandle.storeStoreFence();
        this.videoPositionMillis$delegate = hydratedStateOf(FlowKt.distinctUntilChanged(videoPlayerControlsViewModelKt$currentPositionFlowHG0u8IE$$inlined$mapNotNull$1), "VideoPlayerControlsViewModel#videoPositionMillis", 0);
        VideoPlayerControlsViewModel$$ExternalSyntheticLambda2 videoPlayerControlsViewModel$$ExternalSyntheticLambda2 = new VideoPlayerControlsViewModel$$ExternalSyntheticLambda2();
        videoPlayerControlsViewModel$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.a11yProgressDescription$delegate = SnapshotStateKt.derivedStateOf(videoPlayerControlsViewModel$$ExternalSyntheticLambda2);
        this.muted$delegate = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
    }

    private final void setMuted(boolean z) {
        this.muted$delegate.setValue(Boolean.valueOf(z));
    }

    public final String getA11yProgressDescription() {
        return (String) this.a11yProgressDescription$delegate.getValue();
    }

    public final boolean getMuted() {
        return ((Boolean) this.muted$delegate.getValue()).booleanValue();
    }

    public final boolean getPlaying() {
        Object objInvoke;
        try {
            objInvoke = new VideoPlayerControlsViewModel$$ExternalSyntheticLambda0(0).invoke(this.mediaPlayer);
        } catch (IllegalStateException unused) {
            objInvoke = null;
        }
        Boolean bool = (Boolean) objInvoke;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final int getVideoDurationMillis() {
        Object objInvoke;
        try {
            objInvoke = new VideoPlayerControlsViewModel$$ExternalSyntheticLambda0(1).invoke(this.mediaPlayer);
        } catch (IllegalStateException unused) {
            objInvoke = null;
        }
        Integer num = (Integer) objInvoke;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final int getVideoPositionMillis() {
        return ((Number) this.videoPositionMillis$delegate.getValue()).intValue();
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel
    public Object loadDrawable(Context context, int i, Continuation continuation) {
        return this.drawableLoaderViewModel.loadDrawable(context, i, continuation);
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final void seek(int i) {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        try {
            if (this.wasPlayingBeforeSeek == null) {
                this.wasPlayingBeforeSeek = Boolean.valueOf(getPlaying());
                updatePlaying(false);
            }
            mediaPlayer.seekTo(i, 3);
        } catch (IllegalStateException unused) {
        }
    }

    public final void seekFinished() throws IllegalStateException {
        Boolean bool = this.wasPlayingBeforeSeek;
        if (bool != null) {
            updatePlaying(bool.booleanValue());
        }
        this.wasPlayingBeforeSeek = null;
    }

    public final void updateMuted(boolean z) {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        VideoPlayerControlsViewModel$$ExternalSyntheticLambda3 videoPlayerControlsViewModel$$ExternalSyntheticLambda3 = new VideoPlayerControlsViewModel$$ExternalSyntheticLambda3();
        videoPlayerControlsViewModel$$ExternalSyntheticLambda3.f$0 = z;
        videoPlayerControlsViewModel$$ExternalSyntheticLambda3.f$1 = this;
        VarHandle.storeStoreFence();
        try {
            videoPlayerControlsViewModel$$ExternalSyntheticLambda3.invoke(mediaPlayer);
        } catch (IllegalStateException unused) {
        }
    }

    public final void updatePlaying(boolean z) throws IllegalStateException {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        try {
            if (z) {
                mediaPlayer.start();
            } else {
                mediaPlayer.pause();
            }
        } catch (IllegalStateException unused) {
        }
    }
}
