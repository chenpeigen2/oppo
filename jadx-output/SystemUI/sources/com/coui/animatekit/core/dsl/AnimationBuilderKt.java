package com.coui.animatekit.core.dsl;

import com.coui.animatekit.curve.Curves;
import com.coui.animatekit.curve.IAnimCurve;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class AnimationBuilderKt {
    private static final IAnimCurve DefaultDslCurve = Curves.spring(0.75f, 0.2f, 0);
    private static final String LOG_TAG = "AnimationBuilder";

    public static final IAnimCurve access$resolveDslCurve(IAnimCurve iAnimCurve, IAnimCurve iAnimCurve2) {
        return iAnimCurve == null ? iAnimCurve2 == null ? DefaultDslCurve : iAnimCurve2 : iAnimCurve;
    }
}
