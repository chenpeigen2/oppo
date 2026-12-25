package com.android.wm.shell.desktopmode;

import kotlin.Unit;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WindowDecorCaptionRepository {
    private final MutableSharedFlow _appToWebUsageFlow;
    private final MutableSharedFlow _captionStateFlow;
    private final MutableSharedFlow appToWebUsageFlow;
    private final MutableSharedFlow captionStateFlow;

    public WindowDecorCaptionRepository() {
        MutableSharedFlow MutableSharedFlow = SharedFlowKt.MutableSharedFlow(2, 5, BufferOverflow.DROP_OLDEST);
        this._captionStateFlow = MutableSharedFlow;
        this.captionStateFlow = MutableSharedFlow;
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        this._appToWebUsageFlow = mutableSharedFlowMutableSharedFlow$default;
        this.appToWebUsageFlow = mutableSharedFlowMutableSharedFlow$default;
    }

    public final MutableSharedFlow getAppToWebUsageFlow() {
        return this.appToWebUsageFlow;
    }

    public final MutableSharedFlow getCaptionStateFlow() {
        return this.captionStateFlow;
    }

    public final void notifyCaptionChanged(CaptionState captionState) {
        this._captionStateFlow.tryEmit(captionState);
    }

    public final void onAppToWebUsage() {
        this._appToWebUsageFlow.tryEmit(Unit.INSTANCE);
    }
}
