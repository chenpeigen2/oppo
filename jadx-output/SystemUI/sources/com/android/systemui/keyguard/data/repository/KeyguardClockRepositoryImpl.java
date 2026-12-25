package com.android.systemui.keyguard.data.repository;

import android.R;
import android.content.Context;
import com.android.keyguard.ClockEventController;
import com.android.systemui.common.ui.data.repository.ConfigurationRepository;
import com.android.systemui.flags.FeatureFlagsClassic;
import com.android.systemui.flags.Flags;
import com.android.systemui.keyguard.shared.model.ClockSize;
import com.android.systemui.keyguard.shared.model.ClockSizeSetting;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SettingsProxyExt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardClockRepositoryImpl implements KeyguardClockRepository {
    private final MutableStateFlow _clockSize;
    private final CoroutineScope applicationScope;
    private final CoroutineDispatcher backgroundDispatcher;
    private final ClockEventController clockEventController;
    private final StateFlow clockSize;
    private final Context context;
    private final StateFlow currentClock;
    private final Float currentClockFontAxesWidth;
    private final Flow currentClockId;
    private final FeatureFlagsClassic featureFlags;
    private final Flow forcedClockSize;
    private final SecureSettings secureSettings;
    private final StateFlow selectedClockSize;

    public KeyguardClockRepositoryImpl(SecureSettings secureSettings, ClockEventController clockEventController, CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope, Context context, ConfigurationRepository configurationRepository, FeatureFlagsClassic featureFlagsClassic) {
        Flow flowFlowOf;
        this.secureSettings = secureSettings;
        this.clockEventController = clockEventController;
        this.backgroundDispatcher = coroutineDispatcher;
        this.applicationScope = coroutineScope;
        this.context = context;
        this.featureFlags = featureFlagsClassic;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(ClockSize.LARGE);
        this._clockSize = MutableStateFlow;
        this.clockSize = FlowKt.asStateFlow(MutableStateFlow);
        int i = 0;
        if (featureFlagsClassic.isEnabled(Flags.LOCKSCREEN_ENABLE_LANDSCAPE)) {
            Flow onAnyConfigurationChange = configurationRepository.getOnAnyConfigurationChange();
            KeyguardClockRepositoryImpl$special$$inlined$map$1 keyguardClockRepositoryImpl$special$$inlined$map$1 = new KeyguardClockRepositoryImpl$special$$inlined$map$1(i);
            keyguardClockRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = onAnyConfigurationChange;
            keyguardClockRepositoryImpl$special$$inlined$map$1.this$0 = this;
            VarHandle.storeStoreFence();
            flowFlowOf = keyguardClockRepositoryImpl$special$$inlined$map$1;
        } else {
            flowFlowOf = FlowKt.flowOf((Object) null);
        }
        this.forcedClockSize = flowFlowOf;
        Flow flowOnStart = FlowKt.onStart(SettingsProxyExt.INSTANCE.observerFlow(secureSettings, -1, "lockscreen_use_double_line_clock"), new KeyguardClockRepositoryImpl$selectedClockSize$1(2, null));
        KeyguardClockRepositoryImpl$special$$inlined$map$1 keyguardClockRepositoryImpl$special$$inlined$map$12 = new KeyguardClockRepositoryImpl$special$$inlined$map$1(1);
        keyguardClockRepositoryImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = flowOnStart;
        keyguardClockRepositoryImpl$special$$inlined$map$12.this$0 = this;
        VarHandle.storeStoreFence();
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.selectedClockSize = FlowKt.stateIn(keyguardClockRepositoryImpl$special$$inlined$map$12, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), getClockSize());
        this.currentClockId = FlowKt.flowOf((Object[]) new String[0]);
        Flow currentClockId = getCurrentClockId();
        KeyguardClockRepositoryImpl$special$$inlined$map$1 keyguardClockRepositoryImpl$special$$inlined$map$13 = new KeyguardClockRepositoryImpl$special$$inlined$map$1(2);
        keyguardClockRepositoryImpl$special$$inlined$map$13.$this_unsafeTransform$inlined = currentClockId;
        keyguardClockRepositoryImpl$special$$inlined$map$13.this$0 = this;
        VarHandle.storeStoreFence();
        this.currentClock = FlowKt.stateIn(keyguardClockRepositoryImpl$special$$inlined$map$13, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ClockSizeSetting getClockSize() {
        return ClockSizeSetting.Companion.fromSettingValue(this.secureSettings.getIntForUser("lockscreen_use_double_line_clock", this.context.getResources().getInteger(R.integer.config_letterboxDefaultPositionForTabletopModeReachability), -2));
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardClockRepository
    public ClockEventController getClockEventController() {
        return this.clockEventController;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardClockRepository
    public StateFlow getCurrentClock() {
        return this.currentClock;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardClockRepository
    public Float getCurrentClockFontAxesWidth() {
        return this.currentClockFontAxesWidth;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardClockRepository
    public Flow getCurrentClockId() {
        return this.currentClockId;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardClockRepository
    public Flow getForcedClockSize() {
        return this.forcedClockSize;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardClockRepository
    public StateFlow getSelectedClockSize() {
        return this.selectedClockSize;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardClockRepository
    public void setClockSize(ClockSize clockSize) {
        this._clockSize.setValue(clockSize);
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardClockRepository
    /* renamed from: getClockSize, reason: collision with other method in class */
    public StateFlow mo5958getClockSize() {
        return this.clockSize;
    }
}
