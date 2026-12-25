package com.android.systemui.keyguard.ui.viewmodel;

import android.util.MathUtils;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$FloatRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class AlternateBouncerToLockscreenTransitionViewModel$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Ref$FloatRef f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Ref$FloatRef ref$FloatRef = this.f$0;
        return Float.valueOf(MathUtils.lerp(ref$FloatRef.element, 1.0f, ((Float) obj).floatValue()));
    }
}
