package com.android.systemui.keyguard.ui.viewmodel;

import android.util.MathUtils;
import android.view.animation.PathInterpolator;
import com.android.app.animation.Interpolators;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$FloatRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                return Float.valueOf(MathUtils.lerp(((Ref$FloatRef) obj2).element, 0.0f, ((PathInterpolator) Interpolators.FAST_OUT_SLOW_IN).getInterpolation(((Float) obj).floatValue())));
            case 1:
                return Float.valueOf(MathUtils.lerp(((Ref$FloatRef) obj2).element, 1.0f, ((Float) obj).floatValue()));
            case 2:
                return Float.valueOf(MathUtils.lerp(((Ref$FloatRef) obj2).element, 0.0f, ((PathInterpolator) Interpolators.FAST_OUT_SLOW_IN).getInterpolation(((Float) obj).floatValue())));
            default:
                Float f = (Float) obj;
                f.getClass();
                return ((AodToLockscreenTransitionViewModel) obj2).isShadeExpanded ? Float.valueOf(1.0f) : f;
        }
    }
}
