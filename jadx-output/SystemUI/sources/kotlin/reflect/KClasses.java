package kotlin.reflect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class KClasses {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> T cast(KClass kClass, Object obj) {
        if (kClass.isInstance(obj)) {
            return obj;
        }
        throw new ClassCastException("Value cannot be cast to " + kClass.getQualifiedName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> T safeCast(KClass kClass, Object obj) {
        if (kClass.isInstance(obj)) {
            return obj;
        }
        return null;
    }
}
