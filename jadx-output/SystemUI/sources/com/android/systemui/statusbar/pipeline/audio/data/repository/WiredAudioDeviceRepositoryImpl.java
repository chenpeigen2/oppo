package com.android.systemui.statusbar.pipeline.audio.data.repository;

import android.media.AudioManager;
import android.os.Handler;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WiredAudioDeviceRepositoryImpl implements WiredAudioDeviceRepository {
    public static final Companion Companion = new Companion();
    private static final String TAG = "WiredAudioDeviceRepository";
    private final AudioManager audioManager;
    private final Handler handler;
    private final Logger logger;
    private final CoroutineScope scope;
    private final StateFlow wiredAudioDevice;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public WiredAudioDeviceRepositoryImpl(AudioManager audioManager, Handler handler, CoroutineScope coroutineScope, LogBuffer logBuffer) {
        this.audioManager = audioManager;
        this.handler = handler;
        this.scope = coroutineScope;
        this.logger = new Logger(logBuffer, TAG);
        Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new WiredAudioDeviceRepositoryImpl$wiredAudioDevice$1(this, null));
        WiredAudioDeviceRepositoryImpl$special$$inlined$map$1 wiredAudioDeviceRepositoryImpl$special$$inlined$map$1 = new WiredAudioDeviceRepositoryImpl$special$$inlined$map$1();
        wiredAudioDeviceRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowConflatedCallbackFlow;
        wiredAudioDeviceRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wiredAudioDevice = FlowKt.stateIn(wiredAudioDeviceRepositoryImpl$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), CollectionsKt__CollectionsKt.emptyList());
    }

    @Override // com.android.systemui.statusbar.pipeline.audio.data.repository.WiredAudioDeviceRepository
    public StateFlow getWiredAudioDevice() {
        return this.wiredAudioDevice;
    }
}
