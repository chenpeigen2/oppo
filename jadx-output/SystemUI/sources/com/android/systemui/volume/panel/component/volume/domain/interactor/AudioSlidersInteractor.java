package com.android.systemui.volume.panel.component.volume.domain.interactor;

import com.android.settingslib.volume.data.repository.AudioSystemRepository;
import com.android.settingslib.volume.data.repository.AudioSystemRepositoryImpl;
import com.android.settingslib.volume.domain.interactor.AudioModeInteractor;
import com.android.settingslib.volume.shared.model.AudioStream;
import com.android.systemui.volume.domain.interactor.AudioSharingInteractor;
import com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputInteractor;
import com.android.systemui.volume.panel.component.volume.domain.model.SliderType;
import com.android.systemui.volume.panel.shared.model.ResultKt;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AudioSlidersInteractor {
    private final AudioSystemRepository audioSystemRepository;
    private final StateFlow volumePanelSliders;

    public AudioSlidersInteractor(CoroutineScope coroutineScope, MediaOutputInteractor mediaOutputInteractor, AudioModeInteractor audioModeInteractor, AudioSystemRepository audioSystemRepository, AudioSharingInteractor audioSharingInteractor) {
        this.audioSystemRepository = audioSystemRepository;
        this.volumePanelSliders = FlowKt.stateIn(FlowKt.combineTransform(mediaOutputInteractor.getActiveMediaDeviceSessions(), ResultKt.filterData(mediaOutputInteractor.getDefaultActiveMediaSession()), audioModeInteractor.isOngoingCall(), audioSharingInteractor.getVolume(), new AudioSlidersInteractor$volumePanelSliders$1(this, null)), coroutineScope, SharingStarted.Companion.getEagerly(), CollectionsKt__CollectionsKt.emptyList());
    }

    public static final void access$addStream(AudioSlidersInteractor audioSlidersInteractor, List list, int i) {
        if (!((AudioSystemRepositoryImpl) audioSlidersInteractor.audioSystemRepository).isSingleVolume() || i == 3) {
            AudioStream.m5395constructorimpl(i);
            list.add(new SliderType.Stream(i));
        }
    }

    public final StateFlow getVolumePanelSliders() {
        return this.volumePanelSliders;
    }
}
