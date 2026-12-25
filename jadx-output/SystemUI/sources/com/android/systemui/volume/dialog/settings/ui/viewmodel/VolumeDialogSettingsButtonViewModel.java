package com.android.systemui.volume.dialog.settings.ui.viewmodel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.airbnb.lottie.LottieDrawable;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.qs.panels.ui.viewmodel.DetailsViewModel;
import com.android.systemui.qs.tiles.dialog.AudioDetailsViewModel;
import com.android.systemui.volume.dialog.settings.domain.VolumeDialogSettingsButtonInteractor;
import com.android.systemui.volume.dialog.ui.VolumeDialogUiEvent;
import com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaDeviceSessionInteractor;
import com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputInteractor;
import com.android.systemui.volume.panel.shared.model.ResultKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogSettingsButtonViewModel {
    private final AudioDetailsViewModel.Factory audioDetailsViewModelFactory;
    private final Context context;
    private final CoroutineScope coroutineScope;
    private final DetailsViewModel detailsViewModel;

    @SuppressLint({"UseCompatLoadingForDrawables"})
    private final Flow drawables;
    private final Flow icon;
    private final VolumeDialogSettingsButtonInteractor interactor;
    private final StateFlow isVisible;
    private final MediaDeviceSessionInteractor mediaDeviceSessionInteractor;
    private final CoroutineContext uiBgCoroutineContext;
    private final UiEventLogger uiEventLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Drawables {
        private final Drawable idle;
        private final LottieDrawable playing;
        private final LottieDrawable start;
        private final LottieDrawable stop;

        public Drawables(LottieDrawable lottieDrawable, LottieDrawable lottieDrawable2, LottieDrawable lottieDrawable3, Drawable drawable) {
            this.start = lottieDrawable;
            this.playing = lottieDrawable2;
            this.stop = lottieDrawable3;
            this.idle = drawable;
        }

        public final LottieDrawable component1() {
            return this.start;
        }

        public final LottieDrawable component2() {
            return this.playing;
        }

        public final LottieDrawable component3() {
            return this.stop;
        }

        public final Drawable component4() {
            return this.idle;
        }

        public final Drawables copy(LottieDrawable lottieDrawable, LottieDrawable lottieDrawable2, LottieDrawable lottieDrawable3, Drawable drawable) {
            return new Drawables(lottieDrawable, lottieDrawable2, lottieDrawable3, drawable);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Drawables)) {
                return false;
            }
            Drawables drawables = (Drawables) obj;
            return Intrinsics.areEqual(this.start, drawables.start) && Intrinsics.areEqual(this.playing, drawables.playing) && Intrinsics.areEqual(this.stop, drawables.stop) && Intrinsics.areEqual(this.idle, drawables.idle);
        }

        public final Drawable getIdle() {
            return this.idle;
        }

        public final LottieDrawable getPlaying() {
            return this.playing;
        }

        public final LottieDrawable getStart() {
            return this.start;
        }

        public final LottieDrawable getStop() {
            return this.stop;
        }

        public final int hashCode() {
            return this.idle.hashCode() + ((this.stop.hashCode() + ((this.playing.hashCode() + (this.start.hashCode() * 31)) * 31)) * 31);
        }

        public String toString() {
            return "Drawables(start=" + this.start + ", playing=" + this.playing + ", stop=" + this.stop + ", idle=" + this.idle + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PlaybackStates {
        public final boolean isCurrentActive;
        private final Boolean isPreviousActive;

        public PlaybackStates(Boolean bool, boolean z) {
            this.isPreviousActive = bool;
            this.isCurrentActive = z;
        }

        public final Boolean component1() {
            return this.isPreviousActive;
        }

        public final PlaybackStates copy(Boolean bool, boolean z) {
            return new PlaybackStates(bool, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PlaybackStates)) {
                return false;
            }
            PlaybackStates playbackStates = (PlaybackStates) obj;
            return Intrinsics.areEqual(this.isPreviousActive, playbackStates.isPreviousActive) && this.isCurrentActive == playbackStates.isCurrentActive;
        }

        public final int hashCode() {
            Boolean bool = this.isPreviousActive;
            return Boolean.hashCode(this.isCurrentActive) + ((bool == null ? 0 : bool.hashCode()) * 31);
        }

        public final Boolean isPreviousActive() {
            return this.isPreviousActive;
        }

        public String toString() {
            return "PlaybackStates(isPreviousActive=" + this.isPreviousActive + ", isCurrentActive=" + this.isCurrentActive + ")";
        }
    }

    public VolumeDialogSettingsButtonViewModel(Context context, CoroutineContext coroutineContext, CoroutineScope coroutineScope, MediaOutputInteractor mediaOutputInteractor, MediaDeviceSessionInteractor mediaDeviceSessionInteractor, VolumeDialogSettingsButtonInteractor volumeDialogSettingsButtonInteractor, DetailsViewModel detailsViewModel, AudioDetailsViewModel.Factory factory, UiEventLogger uiEventLogger) {
        this.context = context;
        this.uiBgCoroutineContext = coroutineContext;
        this.coroutineScope = coroutineScope;
        this.mediaDeviceSessionInteractor = mediaDeviceSessionInteractor;
        this.interactor = volumeDialogSettingsButtonInteractor;
        this.detailsViewModel = detailsViewModel;
        this.audioDetailsViewModelFactory = factory;
        this.uiEventLogger = uiEventLogger;
        this.drawables = FlowKt.filterNotNull(FlowKt.stateIn(FlowKt.flowOn(FlowKt.buffer$default(0, 3, FlowKt.flow(new VolumeDialogSettingsButtonViewModel$drawables$1(this, null))), coroutineContext), coroutineScope, SharingStarted.Companion.getEagerly(), null));
        this.isVisible = volumeDialogSettingsButtonInteractor.isVisible();
        this.icon = FlowKt.filterNotNull(FlowKt.runningFold(FlowKt.flow(new VolumeDialogSettingsButtonViewModel$special$$inlined$transform$1(FlowKt.distinctUntilChangedBy(FlowKt.buffer(FlowKt.filterNotNull(FlowKt.runningFold(FlowKt.transformLatest(ResultKt.filterData(mediaOutputInteractor.getDefaultActiveMediaSession()), new VolumeDialogSettingsButtonViewModel$special$$inlined$flatMapLatest$1(this, null)), null, new VolumeDialogSettingsButtonViewModel$icon$2(3, null))), 1, BufferOverflow.DROP_OLDEST), new VolumeDialogSettingsButtonViewModel$$ExternalSyntheticLambda0()), null, this)), null, new VolumeDialogSettingsButtonViewModel$icon$5(3, null)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0100, code lost:
    
        if (r10.emit(r12, r0) == r1) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0145, code lost:
    
        if (r10.emit(r12, r0) == r1) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$emitDrawables(com.android.systemui.volume.dialog.settings.ui.viewmodel.VolumeDialogSettingsButtonViewModel r9, kotlinx.coroutines.flow.FlowCollector r10, com.android.systemui.volume.dialog.settings.ui.viewmodel.VolumeDialogSettingsButtonViewModel.PlaybackStates r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.dialog.settings.ui.viewmodel.VolumeDialogSettingsButtonViewModel.access$emitDrawables(com.android.systemui.volume.dialog.settings.ui.viewmodel.VolumeDialogSettingsButtonViewModel, kotlinx.coroutines.flow.FlowCollector, com.android.systemui.volume.dialog.settings.ui.viewmodel.VolumeDialogSettingsButtonViewModel$PlaybackStates, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Flow getIcon() {
        return this.icon;
    }

    public final StateFlow isVisible() {
        return this.isVisible;
    }

    public final void onButtonClicked() {
        this.interactor.onButtonClicked();
        this.interactor.isExpandedAudioTileDetailsEnabled();
        this.uiEventLogger.log(VolumeDialogUiEvent.VOLUME_DIALOG_SETTINGS_CLICK);
    }
}
