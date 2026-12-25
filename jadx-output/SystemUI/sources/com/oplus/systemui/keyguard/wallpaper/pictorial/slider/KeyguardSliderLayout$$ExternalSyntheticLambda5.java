package com.oplus.systemui.keyguard.wallpaper.pictorial.slider;

import com.android.systemui.keyboard.backlight.ui.view.KeyboardBacklightDialog$RootProperties$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class KeyguardSliderLayout$$ExternalSyntheticLambda5 implements Function0 {
    public /* synthetic */ KeyguardSliderLayout f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        KeyguardSliderLayout keyguardSliderLayout = this.f$0;
        float f = this.f$1;
        int i = this.f$2;
        int i2 = KeyguardSliderLayout.$r8$clinit;
        StringBuilder sbM = KeyboardBacklightDialog$RootProperties$$ExternalSyntheticOutline0.m(f, i, "transformNotificationPanel offset = ", ", positionOffsetPixels = ", ", mTouchSlop = ");
        sbM.append(keyguardSliderLayout.mTouchSlop);
        sbM.append(", mIsTouchMoving = ");
        sbM.append(keyguardSliderLayout.mIsTouchMoving);
        return sbM.toString();
    }
}
