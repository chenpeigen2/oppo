package com.oplus.systemui.keyguard.wallpaper.pictorial.slider;

import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class KeyguardSliderLayout$$ExternalSyntheticLambda7 implements Consumer {
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        IKeyguardSliderPager iKeyguardSliderPager = (IKeyguardSliderPager) obj;
        switch (this.$r8$classId) {
            case 0:
                int i = KeyguardSliderLayout.$r8$clinit;
                iKeyguardSliderPager.hide();
                break;
            default:
                iKeyguardSliderPager.show();
                break;
        }
    }
}
