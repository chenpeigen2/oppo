package com.android.systemui.application.impl;

import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusSystemUIApplicationEx$getCustomSystemUIServices$sortedStartables$1 implements Function {
    public static final OplusSystemUIApplicationEx$getCustomSystemUIServices$sortedStartables$1 INSTANCE = new OplusSystemUIApplicationEx$getCustomSystemUIServices$sortedStartables$1();

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return ((Class) obj).getName();
    }
}
