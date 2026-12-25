package com.oplus.systemui.keyguard.wallpaper.pictorial.slider;

import java.util.Comparator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class KeyguardSliderLayout$$ExternalSyntheticLambda6 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = KeyguardSliderLayout.$r8$clinit;
        int iDirection = ((IKeyguardSliderPager) obj).direction() - ((IKeyguardSliderPager) obj2).direction();
        if (iDirection > 0) {
            return 1;
        }
        return iDirection < 0 ? -1 : 0;
    }
}
