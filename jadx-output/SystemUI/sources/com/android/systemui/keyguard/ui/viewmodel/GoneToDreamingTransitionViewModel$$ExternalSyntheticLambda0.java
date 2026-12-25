package com.android.systemui.keyguard.ui.viewmodel;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class GoneToDreamingTransitionViewModel$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Ref$BooleanRef f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Float.valueOf(this.f$0.element ? 0.0f : 1.0f - ((Float) obj).floatValue());
    }
}
