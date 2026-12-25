package com.android.systemui.volume.panel.component.mediaoutput.domain.interactor;

import android.content.Context;
import com.android.settingslib.volume.domain.interactor.AudioModeInteractor;
import com.android.systemui.volume.domain.interactor.AudioOutputInteractor;
import com.android.systemui.volume.domain.interactor.AudioSharingInteractor;
import com.android.systemui.volume.panel.shared.model.Result;
import com.android.systemui.volume.panel.shared.model.ResultKt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MediaOutputComponentInteractor {
    private final Context context;
    private final CoroutineScope coroutineScope;
    private final Flow currentAudioDevice;
    private final MediaDeviceSessionInteractor mediaDeviceSessionInteractor;
    private final StateFlow mediaOutputModel;
    private final StateFlow sessionWithPlaybackState;

    public MediaOutputComponentInteractor(Context context, CoroutineScope coroutineScope, MediaDeviceSessionInteractor mediaDeviceSessionInteractor, AudioOutputInteractor audioOutputInteractor, AudioModeInteractor audioModeInteractor, MediaOutputInteractor mediaOutputInteractor, AudioSharingInteractor audioSharingInteractor) {
        this.context = context;
        this.coroutineScope = coroutineScope;
        this.mediaDeviceSessionInteractor = mediaDeviceSessionInteractor;
        Flow flowWrapInResult = ResultKt.wrapInResult(FlowKt.transformLatest(ResultKt.filterData(mediaOutputInteractor.getDefaultActiveMediaSession()), new MediaOutputComponentInteractor$special$$inlined$flatMapLatest$1(this, null)));
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.sessionWithPlaybackState = FlowKt.stateIn(flowWrapInResult, coroutineScope, companion.getEagerly(), new Result.Loading());
        StateFlow currentAudioDevice = audioOutputInteractor.getCurrentAudioDevice();
        MediaOutputComponentInteractor$special$$inlined$filter$1 mediaOutputComponentInteractor$special$$inlined$filter$1 = new MediaOutputComponentInteractor$special$$inlined$filter$1();
        mediaOutputComponentInteractor$special$$inlined$filter$1.$this_unsafeTransform$inlined = currentAudioDevice;
        VarHandle.storeStoreFence();
        this.currentAudioDevice = mediaOutputComponentInteractor$special$$inlined$filter$1;
        this.mediaOutputModel = FlowKt.stateIn(ResultKt.wrapInResult(FlowKt.transformLatest(FlowKt.combine(audioSharingInteractor.isInAudioSharing(), audioModeInteractor.isOngoingCall(), mediaOutputComponentInteractor$special$$inlined$filter$1, new MediaOutputComponentInteractor$mediaOutputModel$1(this, null)), new MediaOutputComponentInteractor$special$$inlined$flatMapLatest$2(3, null))), coroutineScope, companion.getEagerly(), new Result.Loading());
    }

    public final StateFlow getMediaOutputModel() {
        return this.mediaOutputModel;
    }
}
