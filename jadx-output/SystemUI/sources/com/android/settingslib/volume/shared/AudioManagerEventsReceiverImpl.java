package com.android.settingslib.volume.shared;

import android.content.Context;
import android.os.Handler;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AudioManagerEventsReceiverImpl implements AudioManagerEventsReceiver {
    private final Handler backgroundHandler;
    private final Context context;
    private final SharedFlow events;

    public AudioManagerEventsReceiverImpl(Context context, CoroutineScope coroutineScope, CoroutineContext coroutineContext, Handler handler) {
        this.context = context;
        this.backgroundHandler = handler;
        Flow flowFilterNotNull = FlowKt.filterNotNull(FlowKt.callbackFlow(new AudioManagerEventsReceiverImpl$events$1(this, null)));
        AudioManagerEventsReceiverImpl$special$$inlined$filter$1 audioManagerEventsReceiverImpl$special$$inlined$filter$1 = new AudioManagerEventsReceiverImpl$special$$inlined$filter$1(0);
        audioManagerEventsReceiverImpl$special$$inlined$filter$1.$this_unsafeTransform$inlined = flowFilterNotNull;
        audioManagerEventsReceiverImpl$special$$inlined$filter$1.this$0 = this;
        VarHandle.storeStoreFence();
        AudioManagerEventsReceiverImpl$special$$inlined$filter$1 audioManagerEventsReceiverImpl$special$$inlined$filter$12 = new AudioManagerEventsReceiverImpl$special$$inlined$filter$1(1);
        audioManagerEventsReceiverImpl$special$$inlined$filter$12.$this_unsafeTransform$inlined = audioManagerEventsReceiverImpl$special$$inlined$filter$1;
        audioManagerEventsReceiverImpl$special$$inlined$filter$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.events = FlowKt.shareIn(FlowKt.flowOn(audioManagerEventsReceiverImpl$special$$inlined$filter$12, coroutineContext), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Collection<String> getAllActions() {
        return SetsKt__SetsKt.setOf((Object[]) new String[]{"android.media.STREAM_MUTE_CHANGED_ACTION", "android.media.MASTER_MUTE_CHANGED_ACTION", "android.media.VOLUME_CHANGED_ACTION", "android.media.INTERNAL_RINGER_MODE_CHANGED_ACTION", "android.media.STREAM_DEVICES_CHANGED_ACTION", "android.media.VOLUME_CHANGED_ACTION"});
    }

    @Override // com.android.settingslib.volume.shared.AudioManagerEventsReceiver
    public SharedFlow getEvents() {
        return this.events;
    }
}
