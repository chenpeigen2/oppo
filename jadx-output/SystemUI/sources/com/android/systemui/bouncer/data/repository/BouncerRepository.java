package com.android.systemui.bouncer.data.repository;

import android.content.Context;
import com.android.systemui.R;
import com.android.systemui.bouncer.shared.model.BouncerInputSide;
import com.android.systemui.bouncer.shared.model.BouncerInputSideKt;
import com.android.systemui.flags.FeatureFlagsClassic;
import com.android.systemui.flags.Flags;
import com.android.systemui.util.settings.GlobalSettings;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BouncerRepository {
    private final Context applicationContext;
    private final FeatureFlagsClassic flags;
    private final GlobalSettings globalSettings;
    private final MutableStateFlow scale = StateFlowKt.MutableStateFlow(Float.valueOf(1.0f));
    private final MutableStateFlow preferredBouncerInputSide = StateFlowKt.MutableStateFlow(getPreferredInputSideSetting());
    private final MutableStateFlow lastRecordedLockscreenTouchPosition = StateFlowKt.MutableStateFlow(null);

    public BouncerRepository(Context context, GlobalSettings globalSettings, FeatureFlagsClassic featureFlagsClassic) {
        this.applicationContext = context;
        this.globalSettings = globalSettings;
        this.flags = featureFlagsClassic;
    }

    public final MutableStateFlow getLastRecordedLockscreenTouchPosition() {
        return this.lastRecordedLockscreenTouchPosition;
    }

    public final MutableStateFlow getPreferredBouncerInputSide() {
        return this.preferredBouncerInputSide;
    }

    public final BouncerInputSide getPreferredInputSideSetting() {
        return BouncerInputSideKt.toBouncerInputSide(this.globalSettings.getInt("one_handed_keyguard_side", -1));
    }

    public final MutableStateFlow getScale() {
        return this.scale;
    }

    public final boolean isOneHandedBouncerSupportedInConfig() {
        return this.applicationContext.getResources().getBoolean(R.bool.can_use_one_handed_bouncer);
    }

    public final void isShowAccessibilityButtonOnBouncerEnabledInConfig() {
        this.applicationContext.getResources().getBoolean(R.bool.config_showAccessibilityButtonOnBouncer);
    }

    public final boolean isUserSwitcherEnabledInConfig() {
        return this.applicationContext.getResources().getBoolean(R.bool.config_enableBouncerUserSwitcher) && this.flags.isEnabled(Flags.FULL_SCREEN_USER_SWITCHER);
    }

    public final void setPreferredBouncerInputSide(BouncerInputSide bouncerInputSide) {
        this.globalSettings.putInt("one_handed_keyguard_side", bouncerInputSide.getSettingValue());
        this.preferredBouncerInputSide.setValue(bouncerInputSide);
    }
}
