package com.android.systemui.shade.data.repository;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.common.ui.data.repository.ConfigurationRepository;
import com.android.systemui.flags.FeatureFlagsClassic;
import com.android.systemui.shared.settings.data.repository.SecureSettingsRepository;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ShadeConfigRepository {
    private final CoroutineDispatcher backgroundDispatcher;
    private final ConfigurationRepository configurationRepository;
    private final Flow legacyUseSplitShade;
    private final Resources resources;
    private final Flow isFullWidthShade = booleanConfigFlow(R.bool.config_isFullWidthShade, false);
    private final Flow isDualShadeEnabledByDefault = booleanConfigFlow(R.bool.config_dualShadeEnabledByDefault, true);
    private final Flow isDualShadeSettingEnabled = FlowKt.flowOf(Boolean.FALSE);
    private final Flow useDualShadeSetting = booleanConfigFlow(R.bool.config_useDualShadeSetting, true);
    private final Flow isNotificationShadeOnTopEnd = booleanConfigFlow(R.bool.config_notificationShadeOnTopEnd, true);

    public ShadeConfigRepository(CoroutineDispatcher coroutineDispatcher, Resources resources, ConfigurationRepository configurationRepository, SecureSettingsRepository secureSettingsRepository, FeatureFlagsClassic featureFlagsClassic) {
        this.backgroundDispatcher = coroutineDispatcher;
        this.resources = resources;
        this.configurationRepository = configurationRepository;
        Flow flowOnStart = FlowKt.onStart(configurationRepository.getOnConfigurationChange(), new ShadeConfigRepository$special$$inlined$emitOnStart$1(2, null));
        ShadeConfigRepository$special$$inlined$map$1 shadeConfigRepository$special$$inlined$map$1 = new ShadeConfigRepository$special$$inlined$map$1();
        shadeConfigRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
        shadeConfigRepository$special$$inlined$map$1.this$0 = this;
        shadeConfigRepository$special$$inlined$map$1.$featureFlags$inlined = featureFlagsClassic;
        VarHandle.storeStoreFence();
        this.legacyUseSplitShade = FlowKt.distinctUntilChanged(shadeConfigRepository$special$$inlined$map$1);
    }

    public final Flow booleanConfigFlow(int i, boolean z) {
        if (z) {
            return FlowKt.flowOf(Boolean.FALSE);
        }
        Flow flowOnStart = FlowKt.onStart(this.configurationRepository.getOnConfigurationChange(), new ShadeConfigRepository$booleanConfigFlow$$inlined$emitOnStart$1(2, null));
        ShadeConfigRepository$booleanConfigFlow$$inlined$map$1 shadeConfigRepository$booleanConfigFlow$$inlined$map$1 = new ShadeConfigRepository$booleanConfigFlow$$inlined$map$1();
        shadeConfigRepository$booleanConfigFlow$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
        shadeConfigRepository$booleanConfigFlow$$inlined$map$1.this$0 = this;
        shadeConfigRepository$booleanConfigFlow$$inlined$map$1.$resID$inlined = i;
        VarHandle.storeStoreFence();
        return FlowKt.distinctUntilChanged(FlowKt.flowOn(shadeConfigRepository$booleanConfigFlow$$inlined$map$1, this.backgroundDispatcher));
    }

    public final Flow getLegacyUseSplitShade() {
        return this.legacyUseSplitShade;
    }

    public final Flow getUseDualShadeSetting() {
        return this.useDualShadeSetting;
    }

    public final Flow isDualShadeEnabledByDefault() {
        return this.isDualShadeEnabledByDefault;
    }

    public final Flow isDualShadeSettingEnabled() {
        return this.isDualShadeSettingEnabled;
    }

    /* renamed from: isFullWidthShade, reason: collision with other method in class */
    public final boolean m6666isFullWidthShade() {
        return this.resources.getBoolean(R.bool.config_isFullWidthShade);
    }

    public final Flow isNotificationShadeOnTopEnd() {
        return this.isNotificationShadeOnTopEnd;
    }

    public final Flow isFullWidthShade() {
        return this.isFullWidthShade;
    }
}
