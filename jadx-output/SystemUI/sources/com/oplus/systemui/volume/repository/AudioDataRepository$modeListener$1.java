package com.oplus.systemui.volume.repository;

import android.media.AudioManager;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplus.systemui.volume.repository.AudioDataRepository;
import com.oplusos.systemui.common.util.LogUtil;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AudioDataRepository$modeListener$1 implements AudioManager.OnModeChangedListener {
    public /* synthetic */ AudioDataRepository this$0;

    @Override // android.media.AudioManager.OnModeChangedListener
    public final void onModeChanged(int i) {
        boolean zCheckCallActive = this.this$0.checkCallActive();
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("Mode changed to: ", i, ", isMusicActive: ", ", isAudioCallActive: ", this.this$0.getAudioManager().isMusicActive());
        sbM.append(zCheckCallActive);
        LogUtil.i$default(LogUtil.TAG_VOLUME, AudioDataRepository.TAG, sbM.toString(), null, 8);
        MutableStateFlow mutableStateFlow = this.this$0._audioState;
        AudioDataRepository audioDataRepository = this.this$0;
        while (true) {
            Object value = mutableStateFlow.getValue();
            int i2 = i;
            if (((StateFlowImpl) mutableStateFlow).compareAndSet(value, AudioDataRepository.AudioState.copy$default((AudioDataRepository.AudioState) value, i2, audioDataRepository.getAudioManager().isMusicActive(), zCheckCallActive, false, false, 24))) {
                return;
            } else {
                i = i2;
            }
        }
    }
}
