package androidx.compose.runtime;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface SnapshotMutationPolicy {
    boolean equivalent(Object obj, Object obj2);

    default Object merge(Object obj, Object obj2, Object obj3) {
        return null;
    }
}
