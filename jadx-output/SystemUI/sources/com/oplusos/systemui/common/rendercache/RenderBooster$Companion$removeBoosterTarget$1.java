package com.oplusos.systemui.common.rendercache;

import java.lang.ref.WeakReference;
import java.util.function.Predicate;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class RenderBooster$Companion$removeBoosterTarget$1 implements Predicate {
    public /* synthetic */ RenderBooster $target;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        WeakReference weakReference = (WeakReference) obj;
        return Intrinsics.areEqual(weakReference.get(), this.$target) || weakReference.get() == null;
    }
}
