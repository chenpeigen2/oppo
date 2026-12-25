package com.android.systemui;

import com.android.systemui.BootCompleteCache;
import java.lang.ref.WeakReference;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BootCompleteCacheImpl$removeListener$1$1 implements Predicate {
    public /* synthetic */ BootCompleteCache.BootCompleteListener $listener;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        WeakReference weakReference = (WeakReference) obj;
        return weakReference.get() == null || weakReference.get() == this.$listener;
    }
}
