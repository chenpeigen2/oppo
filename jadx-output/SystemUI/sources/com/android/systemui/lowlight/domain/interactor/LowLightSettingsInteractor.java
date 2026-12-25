package com.android.systemui.lowlight.domain.interactor;

import com.android.systemui.lowlight.data.repository.LowLightSettingsRepository;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LowLightSettingsInteractor {
    private final CoroutineScope bgScope;
    private final Flow lowLightDisplayBehavior;
    private final Flow lowLightDisplayBehaviorEnabled;
    private final LowLightSettingsRepository settingsRepository;

    public LowLightSettingsInteractor(LowLightSettingsRepository lowLightSettingsRepository, CoroutineScope coroutineScope) {
        this.settingsRepository = lowLightSettingsRepository;
        this.bgScope = coroutineScope;
        this.lowLightDisplayBehavior = lowLightSettingsRepository.getLowLightDisplayBehavior();
        this.lowLightDisplayBehaviorEnabled = lowLightSettingsRepository.getLowLightDisplayBehaviorEnabled();
    }

    public final boolean getAllowLowLightBehaviorWhenLocked() {
        return this.settingsRepository.getAllowLowLightBehaviorWhenLocked();
    }

    public final CoroutineScope getBgScope() {
        return this.bgScope;
    }

    public final Flow getLowLightDisplayBehavior() {
        return this.lowLightDisplayBehavior;
    }

    public final Flow getLowLightDisplayBehaviorEnabled() {
        return this.lowLightDisplayBehaviorEnabled;
    }
}
