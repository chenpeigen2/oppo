package com.android.systemui.communal.domain.interactor;

import com.android.systemui.communal.data.model.SuppressionReason;
import com.android.systemui.communal.data.repository.CommunalSettingsRepository;
import com.android.systemui.process.domain.interactor.ProcessInteractor;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.util.List;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class CommunalSettingsInteractor {
    private final Flow allowedForCurrentUserByDevicePolicy;
    private final StateFlow autoOpenEnabled;
    private final CoroutineDispatcher bgDispatcher;
    private final Executor bgExecutor;
    private final CoroutineScope bgScope;
    private final Flow communalBackground;
    private final StateFlow isCommunalEnabled;
    private final StateFlow manualOpenEnabled;
    private final ProcessInteractor processInteractor;
    private final CommunalSettingsRepository repository;
    private final Flow settingEnabledForCurrentUser;
    private final UserTracker userTracker;
    private final Flow whenToStartHub;
    private final StateFlow workProfileUserDisallowedByDevicePolicy;
    private final Flow workProfileUserInfoCallbackFlow;

    public CommunalSettingsInteractor(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, Executor executor, CommunalSettingsRepository communalSettingsRepository, ProcessInteractor processInteractor, SelectedUserInteractor selectedUserInteractor, UserTracker userTracker) {
        this.bgScope = coroutineScope;
        this.bgDispatcher = coroutineDispatcher;
        this.bgExecutor = executor;
        this.repository = communalSettingsRepository;
        this.processInteractor = processInteractor;
        this.userTracker = userTracker;
        Flow flowIsEnabled = communalSettingsRepository.isEnabled(4);
        SharingStarted.Companion companion = SharingStarted.Companion;
        SharingStarted eagerly = companion.getEagerly();
        Boolean bool = Boolean.FALSE;
        this.isCommunalEnabled = FlowKt.stateIn(flowIsEnabled, coroutineScope, eagerly, bool);
        this.manualOpenEnabled = FlowKt.stateIn(communalSettingsRepository.isEnabled(2), coroutineScope, companion.getEagerly(), bool);
        this.autoOpenEnabled = FlowKt.stateIn(communalSettingsRepository.isEnabled(1), coroutineScope, companion.getEagerly(), bool);
        this.whenToStartHub = communalSettingsRepository.getWhenToStartHubState();
        this.allowedForCurrentUserByDevicePolicy = LatestConflatedKt.flatMapLatestConflated(selectedUserInteractor.getSelectedUserInfo(), new CommunalSettingsInteractor$allowedForCurrentUserByDevicePolicy$1(this, null));
        this.settingEnabledForCurrentUser = communalSettingsRepository.getSettingEnabledByUser();
        this.communalBackground = FlowKt.flowOn(communalSettingsRepository.getBackground(), coroutineDispatcher);
        Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new CommunalSettingsInteractor$workProfileUserInfoCallbackFlow$1(this, null));
        this.workProfileUserInfoCallbackFlow = flowConflatedCallbackFlow;
        this.workProfileUserDisallowedByDevicePolicy = FlowKt.stateIn(FlowKt.transformLatest(flowConflatedCallbackFlow, new CommunalSettingsInteractor$special$$inlined$flatMapLatest$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
    }

    public final Flow getAllowedForCurrentUserByDevicePolicy() {
        return this.allowedForCurrentUserByDevicePolicy;
    }

    public final StateFlow getAutoOpenEnabled() {
        return this.autoOpenEnabled;
    }

    public final Flow getCommunalBackground() {
        return this.communalBackground;
    }

    public final StateFlow getManualOpenEnabled() {
        return this.manualOpenEnabled;
    }

    public final Flow getSettingEnabledForCurrentUser() {
        return this.settingEnabledForCurrentUser;
    }

    public final Flow getWhenToStartHub() {
        return this.whenToStartHub;
    }

    public final StateFlow getWorkProfileUserDisallowedByDevicePolicy() {
        return this.workProfileUserDisallowedByDevicePolicy;
    }

    public final StateFlow isCommunalEnabled() {
        return this.isCommunalEnabled;
    }

    public final boolean isCommunalFlagEnabled() {
        return this.repository.getFlagEnabled();
    }

    public final boolean isV2FlagEnabled() {
        return this.repository.getV2FlagEnabled();
    }

    public final void setSuppressionReasons(List<? extends SuppressionReason> list) {
        this.repository.setSuppressionReasons(list);
    }
}
