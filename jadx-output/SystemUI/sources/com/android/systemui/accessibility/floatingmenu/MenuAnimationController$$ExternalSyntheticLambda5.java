package com.android.systemui.accessibility.floatingmenu;

import androidx.dynamicanimation.animation.DynamicAnimation;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MenuAnimationController$$ExternalSyntheticLambda5 implements Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return ((DynamicAnimation) obj).mRunning;
    }
}
