package com.android.systemui.plugins.keyguard.ui.clocks;

import com.android.systemui.plugins.annotations.ProtectedInterface;
import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ProtectedInterface(exTypes = {})
/* loaded from: classes3.dex */
public interface ClockFaceEvents {
    void onFontSettingChanged(float f);

    void onSecondaryDisplayChanged(boolean z);

    @Deprecated
    void onTargetRegionChanged(long j);

    void onThemeChanged(ThemeConfig themeConfig);

    void onTimeTick();
}
