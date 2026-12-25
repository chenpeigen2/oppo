package kotlin.enums;

import java.io.Serializable;
import java.lang.Enum;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class EnumEntriesSerializationProxy<E extends Enum<E>> implements Serializable {
    private static final Companion Companion = new Companion();
    private static final long serialVersionUID = 0;
    private final Class<E> c;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public EnumEntriesSerializationProxy(E[] eArr) {
        Class<E> cls = (Class<E>) eArr.getClass().getComponentType();
        cls.getClass();
        this.c = cls;
    }

    private final Object readResolve() {
        return EnumEntriesKt.enumEntries(this.c.getEnumConstants());
    }
}
