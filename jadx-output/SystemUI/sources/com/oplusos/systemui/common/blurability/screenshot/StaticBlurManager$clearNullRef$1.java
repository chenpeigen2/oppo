package com.oplusos.systemui.common.blurability.screenshot;

import java.lang.ref.WeakReference;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class StaticBlurManager$clearNullRef$1 implements Predicate {
    public static final StaticBlurManager$clearNullRef$1 INSTANCE = new StaticBlurManager$clearNullRef$1();

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return ((WeakReference) obj).get() == null;
    }
}
