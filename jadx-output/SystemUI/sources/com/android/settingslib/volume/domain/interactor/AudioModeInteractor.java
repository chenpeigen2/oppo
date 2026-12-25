package com.android.settingslib.volume.domain.interactor;

import com.android.settingslib.volume.data.repository.AudioRepository;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AudioModeInteractor {
    private final Flow isOngoingCall;
    private final Set<Integer> ongoingCallModes = SetsKt__SetsKt.setOf((Object[]) new Integer[]{1, 2, 3});

    public AudioModeInteractor(AudioRepository audioRepository) {
        StateFlow mode = audioRepository.getMode();
        AudioModeInteractor$special$$inlined$map$1 audioModeInteractor$special$$inlined$map$1 = new AudioModeInteractor$special$$inlined$map$1();
        audioModeInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = mode;
        audioModeInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.isOngoingCall = audioModeInteractor$special$$inlined$map$1;
    }

    public final Flow isOngoingCall() {
        return this.isOngoingCall;
    }
}
