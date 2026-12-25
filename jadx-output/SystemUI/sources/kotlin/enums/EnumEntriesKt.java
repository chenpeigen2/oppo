package kotlin.enums;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class EnumEntriesKt {
    public static final <E extends Enum<E>> EnumEntries enumEntries(Function0 function0) {
        return new EnumEntriesList((Enum[]) function0.invoke());
    }

    public static final <E extends Enum<E>> EnumEntries enumEntries(E[] eArr) {
        return new EnumEntriesList(eArr);
    }
}
