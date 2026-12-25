package com.android.systemui.keyguard.data.repository;

import android.app.ActivityManager;
import com.android.keyguard.logging.KeyguardLogger;
import com.android.systemui.keyguard.data.model.OcclusionEventModel;
import com.android.systemui.keyguard.data.model.ShowWhenLockedActivityInfoModel;
import com.android.wm.shell.keyguard.KeyguardTransitions;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardOcclusionRepositoryImpl implements KeyguardOcclusionRepository {
    private static final Companion Companion = new Companion();
    private static final ShowWhenLockedActivityInfoModel INITIAL_STATE = new ShowWhenLockedActivityInfoModel(false, null);
    private final CoroutineScope applicationScope;
    private final Channel externalEvents;
    private final KeyguardTransitions keyguardTransitions;
    private final KeyguardLogger logger;
    private final StateFlow showWhenLockedActivityInfo;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public KeyguardOcclusionRepositoryImpl(KeyguardTransitions keyguardTransitions, KeyguardLogger keyguardLogger, CoroutineScope coroutineScope) {
        this.keyguardTransitions = keyguardTransitions;
        this.logger = keyguardLogger;
        this.applicationScope = coroutineScope;
        Channel channelChannel$default = ChannelKt.Channel$default(-2, 6, null);
        this.externalEvents = channelChannel$default;
        Flow flowMerge = FlowKt.merge(FlowKt.receiveAsFlow(channelChannel$default), getWmShellEvents());
        ShowWhenLockedActivityInfoModel showWhenLockedActivityInfoModel = INITIAL_STATE;
        this.showWhenLockedActivityInfo = FlowKt.stateIn(FlowKt.scan(flowMerge, showWhenLockedActivityInfoModel, new KeyguardOcclusionRepositoryImpl$showWhenLockedActivityInfo$1(this, null)), coroutineScope, SharingStarted.Companion.getEagerly(), showWhenLockedActivityInfoModel);
    }

    private final Flow getWmShellEvents() {
        return FlowKt.emptyFlow();
    }

    public final CoroutineScope getApplicationScope() {
        return this.applicationScope;
    }

    public final KeyguardTransitions getKeyguardTransitions() {
        return this.keyguardTransitions;
    }

    public final KeyguardLogger getLogger() {
        return this.logger;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardOcclusionRepository
    public StateFlow getShowWhenLockedActivityInfo() {
        return this.showWhenLockedActivityInfo;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardOcclusionRepository
    public void setOccludedFromRemoteAnimation(boolean z, ActivityManager.RunningTaskInfo runningTaskInfo) {
        this.externalEvents.mo11133trySendJP2dKIU(new OcclusionEventModel.StartedRemoteAnimation(z, runningTaskInfo));
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardOcclusionRepository
    public void setOccludedFromWm(boolean z) {
        this.externalEvents.mo11133trySendJP2dKIU(new OcclusionEventModel.OccludedFromWm(z));
    }
}
