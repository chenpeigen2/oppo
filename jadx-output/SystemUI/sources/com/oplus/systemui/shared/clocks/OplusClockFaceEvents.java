package com.oplus.systemui.shared.clocks;

import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceEvents;
import com.android.systemui.plugins.keyguard.ui.clocks.ThemeConfig;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class OplusClockFaceEvents implements ClockFaceEvents {
    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceEvents
    public final void onFontSettingChanged(float f) {
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceEvents
    public final void onSecondaryDisplayChanged(boolean z) {
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceEvents
    public /* bridge */ /* synthetic */ void onTargetRegionChanged(long j) {
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceEvents
    public void onThemeChanged(ThemeConfig themeConfig) {
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceEvents
    public void onTimeTick() {
    }
}
