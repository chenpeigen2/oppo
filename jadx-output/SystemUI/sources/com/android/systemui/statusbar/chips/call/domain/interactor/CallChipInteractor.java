package com.android.systemui.statusbar.chips.call.domain.interactor;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.statusbar.chips.StatusBarChipLogTags;
import com.android.systemui.statusbar.phone.ongoingcall.domain.interactor.OngoingCallInteractor;
import com.android.systemui.statusbar.phone.ongoingcall.shared.model.OngoingCallModel;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CallChipInteractor {
    private final LogBuffer logBuffer;
    private final Logger logger;
    private final StateFlow ongoingCallState;
    private final CoroutineScope scope;

    public CallChipInteractor(CoroutineScope coroutineScope, OngoingCallInteractor ongoingCallInteractor, LogBuffer logBuffer) {
        this.scope = coroutineScope;
        this.logBuffer = logBuffer;
        this.logger = new Logger(logBuffer, StatusBarChipLogTags.INSTANCE.pad("CallChip"));
        StateFlow ongoingCallState = ongoingCallInteractor.getOngoingCallState();
        CallChipInteractor$special$$inlined$map$1 callChipInteractor$special$$inlined$map$1 = new CallChipInteractor$special$$inlined$map$1();
        callChipInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = ongoingCallState;
        VarHandle.storeStoreFence();
        this.ongoingCallState = FlowKt.stateIn(FlowKt.onEach(FlowKt.distinctUntilChanged(callChipInteractor$special$$inlined$map$1), new CallChipInteractor$ongoingCallState$2(this, null)), coroutineScope, SharingStarted.Companion.getLazily(), OngoingCallModel.NoCall.INSTANCE);
    }

    public final StateFlow getOngoingCallState() {
        return this.ongoingCallState;
    }
}
