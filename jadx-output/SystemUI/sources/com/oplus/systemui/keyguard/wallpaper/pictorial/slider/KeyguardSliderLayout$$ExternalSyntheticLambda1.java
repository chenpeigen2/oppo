package com.oplus.systemui.keyguard.wallpaper.pictorial.slider;

import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialPreloadView;
import com.oplus.systemui.keyguard.wallpaper.pictorial.slider.KeyguardSliderLayout;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class KeyguardSliderLayout$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardSliderLayout f$0;

    public /* synthetic */ KeyguardSliderLayout$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        KeyguardSliderLayout keyguardSliderLayout = this.f$0;
        switch (i) {
            case 0:
                ((ArrayList) keyguardSliderLayout.mSlidePagers).forEach(new KeyguardSliderLayout$$ExternalSyntheticLambda7(0));
                keyguardSliderLayout.setVisibility(8);
                break;
            default:
                int i2 = KeyguardSliderLayout.$r8$clinit;
                keyguardSliderLayout.updateSliderPagers(1);
                KeyguardSliderLayout.KeyguardSliderPageTransformer keyguardSliderPageTransformer = keyguardSliderLayout.mTransformer;
                if (keyguardSliderPageTransformer != null) {
                    PictorialPreloadView pictorialPreloadView = keyguardSliderLayout.mPictorialPreloadViewOnRight;
                    if (pictorialPreloadView != null) {
                        keyguardSliderPageTransformer.transformView(1.0f, pictorialPreloadView);
                    }
                    PictorialPreloadView pictorialPreloadView2 = keyguardSliderLayout.mPictorialPreloadViewOnLeft;
                    if (pictorialPreloadView2 != null) {
                        keyguardSliderLayout.mTransformer.transformView(-1.0f, pictorialPreloadView2);
                        break;
                    }
                }
                break;
        }
    }
}
