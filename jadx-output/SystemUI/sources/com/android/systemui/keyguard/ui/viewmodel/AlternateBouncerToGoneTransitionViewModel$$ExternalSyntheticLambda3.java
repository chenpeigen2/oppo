package com.android.systemui.keyguard.ui.viewmodel;

import android.util.MathUtils;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ Ref$BooleanRef f$0;
    public /* synthetic */ Ref$FloatRef f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return this.f$0.element ? Float.valueOf(1.0f) : Float.valueOf(MathUtils.lerp(this.f$1.element, 0.0f, ((Float) obj).floatValue()));
    }
}
