package com.android.systemui.keyguard.ui.viewmodel;

import android.util.MathUtils;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class LockscreenToOccludedTransitionViewModel$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ Ref$FloatRef f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Boolean) obj2).booleanValue() ? Float.valueOf(0.0f) : Float.valueOf(MathUtils.lerp(this.f$0.element, 0.0f, ((Float) obj).floatValue()));
    }
}
