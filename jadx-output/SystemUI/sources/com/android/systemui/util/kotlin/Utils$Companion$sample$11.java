package com.android.systemui.util.kotlin;

import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final /* synthetic */ class Utils$Companion$sample$11 extends AdaptedFunctionReference implements Function5 {
    public static final Utils$Companion$sample$11 INSTANCE = new Utils$Companion$sample$11();

    public Utils$Companion$sample$11() {
        super(5, Quad.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", 4);
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return new Quad(obj, obj2, obj3, obj4);
    }
}
