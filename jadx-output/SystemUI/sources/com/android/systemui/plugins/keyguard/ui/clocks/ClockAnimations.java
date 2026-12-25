package com.android.systemui.plugins.keyguard.ui.clocks;

import com.android.systemui.plugins.annotations.ProtectedInterface;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ProtectedInterface(exTypes = {})
/* loaded from: classes3.dex */
public interface ClockAnimations {
    void charge();

    void doze(float f);

    void enter();

    void fold(float f);

    void onFidgetTap(float f, float f2);

    void onFontAxesChanged(ClockAxisStyle clockAxisStyle);

    void onPickerCarouselSwiping(float f);

    void onPositionAnimated(ClockPositionAnimationArgs clockPositionAnimationArgs);
}
