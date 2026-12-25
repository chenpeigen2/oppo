package com.android.systemui.util.kotlin;

import kotlin.Triple;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final /* synthetic */ class Utils$Companion$sample$7 extends AdaptedFunctionReference implements Function4 {
    public static final Utils$Companion$sample$7 INSTANCE = new Utils$Companion$sample$7();

    public Utils$Companion$sample$7() {
        super(4, Triple.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", 4);
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return new Triple(obj, obj2, obj3);
    }
}
