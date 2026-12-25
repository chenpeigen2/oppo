package com.android.systemui.keyguard.domain.interactor;

import kotlin.Pair;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final /* synthetic */ class KeyguardInteractor$dismissAlpha$3 extends AdaptedFunctionReference implements Function3 {
    public static final KeyguardInteractor$dismissAlpha$3 INSTANCE = new KeyguardInteractor$dismissAlpha$3();

    public KeyguardInteractor$dismissAlpha$3() {
        super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return new Pair(Boxing.boxFloat(((Number) obj).floatValue()), Boxing.boxBoolean(((Boolean) obj2).booleanValue()));
    }
}
