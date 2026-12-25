package com.android.systemui.volume.panel.component.mediaoutput.domain.interactor;

import android.content.pm.PackageManager;
import android.media.session.MediaController;
import android.media.session.PlaybackState;
import android.util.Log;
import com.android.settingslib.volume.data.repository.MediaControllerRepository;
import com.android.systemui.util.concurrency.Execution;
import com.android.systemui.util.concurrency.ExecutionImpl;
import com.android.systemui.volume.panel.component.mediaoutput.data.repository.LocalMediaRepositoryFactory;
import com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaDeviceSessions;
import com.android.systemui.volume.panel.component.mediaoutput.shared.model.MediaDeviceSession;
import com.android.systemui.volume.panel.shared.model.Result;
import com.android.systemui.volume.panel.shared.model.ResultKt;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MediaOutputInteractor {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "MediaOutputInteractor";
    private final Flow activeMediaControllers;
    private final Flow activeMediaDeviceSessions;
    private final CoroutineContext backgroundCoroutineContext;
    private final CoroutineScope coroutineScope;
    private final Flow currentConnectedDevice;
    private final StateFlow defaultActiveMediaSession;
    private final Execution execution;
    private final Flow localMediaRepository;
    private final LocalMediaRepositoryFactory localMediaRepositoryFactory;
    private final MediaControllerInteractor mediaControllerInteractor;
    private final PackageManager packageManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MediaControllers {
        private final MediaController local;
        private final MediaController remote;

        public MediaControllers(MediaController mediaController, MediaController mediaController2) {
            this.local = mediaController;
            this.remote = mediaController2;
        }

        public final MediaController component1() {
            return this.local;
        }

        public final MediaController component2() {
            return this.remote;
        }

        public final MediaControllers copy(MediaController mediaController, MediaController mediaController2) {
            return new MediaControllers(mediaController, mediaController2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MediaControllers)) {
                return false;
            }
            MediaControllers mediaControllers = (MediaControllers) obj;
            return Intrinsics.areEqual(this.local, mediaControllers.local) && Intrinsics.areEqual(this.remote, mediaControllers.remote);
        }

        public final MediaController getLocal() {
            return this.local;
        }

        public final MediaController getRemote() {
            return this.remote;
        }

        public final int hashCode() {
            MediaController mediaController = this.local;
            int iHashCode = (mediaController == null ? 0 : mediaController.hashCode()) * 31;
            MediaController mediaController2 = this.remote;
            return iHashCode + (mediaController2 != null ? mediaController2.hashCode() : 0);
        }

        public String toString() {
            return "MediaControllers(local=" + this.local + ", remote=" + this.remote + ")";
        }
    }

    public MediaOutputInteractor(LocalMediaRepositoryFactory localMediaRepositoryFactory, PackageManager packageManager, CoroutineScope coroutineScope, CoroutineContext coroutineContext, MediaControllerRepository mediaControllerRepository, MediaControllerInteractor mediaControllerInteractor, Execution execution) {
        this.localMediaRepositoryFactory = localMediaRepositoryFactory;
        this.packageManager = packageManager;
        this.coroutineScope = coroutineScope;
        this.backgroundCoroutineContext = coroutineContext;
        this.mediaControllerInteractor = mediaControllerInteractor;
        this.execution = execution;
        Flow flowTransformLatest = FlowKt.transformLatest(mediaControllerRepository.getActiveSessions(), new MediaOutputInteractor$special$$inlined$flatMapLatest$1(this, null));
        int i = 0;
        MediaOutputInteractor$special$$inlined$map$1 mediaOutputInteractor$special$$inlined$map$1 = new MediaOutputInteractor$special$$inlined$map$1(i);
        mediaOutputInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowTransformLatest;
        mediaOutputInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowFlowOn = FlowKt.flowOn(mediaOutputInteractor$special$$inlined$map$1, coroutineContext);
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowFlowOn, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), new MediaControllers(null, null));
        this.activeMediaControllers = stateFlowStateIn;
        MediaOutputInteractor$special$$inlined$map$2 mediaOutputInteractor$special$$inlined$map$2 = new MediaOutputInteractor$special$$inlined$map$2(i);
        mediaOutputInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = stateFlowStateIn;
        mediaOutputInteractor$special$$inlined$map$2.this$0 = this;
        VarHandle.storeStoreFence();
        this.activeMediaDeviceSessions = FlowKt.stateIn(FlowKt.flowOn(mediaOutputInteractor$special$$inlined$map$2, coroutineContext), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), new MediaDeviceSessions(null, null));
        MediaOutputInteractor$special$$inlined$map$2 mediaOutputInteractor$special$$inlined$map$22 = new MediaOutputInteractor$special$$inlined$map$2(1);
        mediaOutputInteractor$special$$inlined$map$22.$this_unsafeTransform$inlined = stateFlowStateIn;
        mediaOutputInteractor$special$$inlined$map$22.this$0 = this;
        VarHandle.storeStoreFence();
        StateFlow stateFlowStateIn2 = FlowKt.stateIn(FlowKt.flowOn(ResultKt.wrapInResult(mediaOutputInteractor$special$$inlined$map$22), coroutineContext), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), new Result.Loading());
        this.defaultActiveMediaSession = stateFlowStateIn2;
        Flow flowFilterData = ResultKt.filterData(stateFlowStateIn2);
        MediaOutputInteractor$special$$inlined$map$4 mediaOutputInteractor$special$$inlined$map$4 = new MediaOutputInteractor$special$$inlined$map$4();
        mediaOutputInteractor$special$$inlined$map$4.$this_unsafeTransform$inlined = flowFilterData;
        VarHandle.storeStoreFence();
        Flow flowTransformLatest2 = FlowKt.transformLatest(FlowKt.distinctUntilChanged(mediaOutputInteractor$special$$inlined$map$4), new MediaOutputInteractor$localMediaRepository$2(this, null));
        this.localMediaRepository = flowTransformLatest2;
        this.currentConnectedDevice = FlowKt.distinctUntilChanged(FlowKt.transformLatest(flowTransformLatest2, new MediaOutputInteractor$special$$inlined$flatMapLatest$2(3, null)));
    }

    public static final MediaController access$chooseController(MediaOutputInteractor mediaOutputInteractor, MediaController mediaController, MediaController mediaController2) {
        if (((ExecutionImpl) mediaOutputInteractor.execution).mainLooper.isCurrentThread()) {
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
            return null;
        }
        if (mediaController != null) {
            PlaybackState playbackState = mediaController2.getPlaybackState();
            boolean z = false;
            boolean z2 = playbackState != null && playbackState.isActive();
            PlaybackState playbackState2 = mediaController.getPlaybackState();
            if (playbackState2 != null && playbackState2.isActive()) {
                z = true;
            }
            if (!z2 || z) {
                return mediaController;
            }
        }
        return mediaController2;
    }

    public static final MediaDeviceSession access$mediaDeviceSession(MediaOutputInteractor mediaOutputInteractor, MediaController mediaController) {
        CharSequence charSequenceLoadLabel;
        if (((ExecutionImpl) mediaOutputInteractor.execution).mainLooper.isCurrentThread()) {
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
            return null;
        }
        try {
            charSequenceLoadLabel = mediaOutputInteractor.packageManager.getApplicationInfo(mediaController.getPackageName(), 4194816).loadLabel(mediaOutputInteractor.packageManager);
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e(TAG, "Unable to find info for package: " + mediaController.getPackageName());
            charSequenceLoadLabel = null;
        }
        if (charSequenceLoadLabel == null) {
            return null;
        }
        return new MediaDeviceSession(charSequenceLoadLabel, mediaController.getPackageName(), mediaController.getSessionToken(), mediaController.getPlaybackInfo().getVolumeControl() != 0);
    }

    public static final Flow access$stateChanges(MediaOutputInteractor mediaOutputInteractor, MediaController mediaController) {
        if (mediaController == null) {
            mediaOutputInteractor.getClass();
            return FlowKt.flowOf((Object) null);
        }
        Flow flowStateChanges = mediaOutputInteractor.mediaControllerInteractor.stateChanges(mediaController);
        MediaOutputInteractor$special$$inlined$map$1 mediaOutputInteractor$special$$inlined$map$1 = new MediaOutputInteractor$special$$inlined$map$1(2);
        mediaOutputInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowStateChanges;
        mediaOutputInteractor$special$$inlined$map$1.this$0 = mediaController;
        VarHandle.storeStoreFence();
        return FlowKt.onStart(mediaOutputInteractor$special$$inlined$map$1, new MediaOutputInteractor$stateChanges$2(mediaController, null));
    }

    public final Flow getActiveMediaDeviceSessions() {
        return this.activeMediaDeviceSessions;
    }

    public final Flow getCurrentConnectedDevice() {
        return this.currentConnectedDevice;
    }

    public final StateFlow getDefaultActiveMediaSession() {
        return this.defaultActiveMediaSession;
    }
}
