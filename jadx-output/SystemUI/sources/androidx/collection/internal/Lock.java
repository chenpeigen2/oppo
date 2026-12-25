package androidx.collection.internal;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class Lock {
    public final <T> T synchronizedImpl(Function0 function0) {
        T t;
        synchronized (this) {
            t = (T) function0.invoke();
        }
        return t;
    }
}
