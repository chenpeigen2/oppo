package com.android.systemui.statusbar.pipeline.audio.domain.interactor;

import com.android.systemui.statusbar.pipeline.audio.data.repository.WiredAudioDeviceRepository;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WiredAudioDeviceInteractor {
    private final Flow wiredAudioDevice;

    public WiredAudioDeviceInteractor(WiredAudioDeviceRepository wiredAudioDeviceRepository) {
        StateFlow wiredAudioDevice = wiredAudioDeviceRepository.getWiredAudioDevice();
        WiredAudioDeviceInteractor$special$$inlined$map$1 wiredAudioDeviceInteractor$special$$inlined$map$1 = new WiredAudioDeviceInteractor$special$$inlined$map$1();
        wiredAudioDeviceInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = wiredAudioDevice;
        wiredAudioDeviceInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wiredAudioDevice = wiredAudioDeviceInteractor$special$$inlined$map$1;
    }

    public final Flow getWiredAudioDevice() {
        return this.wiredAudioDevice;
    }
}
