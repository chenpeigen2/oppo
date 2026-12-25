package kotlin.jvm.internal;

import java.io.Serializable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class Ref$ObjectRef<T> implements Serializable {
    public T element;

    public final String toString() {
        return String.valueOf(this.element);
    }
}
