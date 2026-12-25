package com.android.systemui.volume.panel.component.mediainput.data.repository;

import android.content.Context;
import android.media.AudioManager;
import com.android.settingslib.media.InfoMediaManager;
import com.android.settingslib.media.InputRouteManager;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MediaInputComponentRepositoryImpl implements MediaInputComponentRepository {
    private final CoroutineScope coroutineScope;
    private final StateFlow currentInputDevice;
    private final InputRouteManager inputRouteManager;

    public MediaInputComponentRepositoryImpl(Context context, CoroutineScope coroutineScope, AudioManager audioManager, InfoMediaManager infoMediaManager) {
        this.coroutineScope = coroutineScope;
        this.inputRouteManager = new InputRouteManager(context, audioManager, infoMediaManager);
        this.currentInputDevice = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new MediaInputComponentRepositoryImpl$currentInputDevice$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), null);
    }

    @Override // com.android.systemui.volume.panel.component.mediainput.data.repository.MediaInputComponentRepository
    public StateFlow getCurrentInputDevice() {
        return this.currentInputDevice;
    }
}
