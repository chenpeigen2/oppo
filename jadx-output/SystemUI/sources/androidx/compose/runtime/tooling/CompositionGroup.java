package androidx.compose.runtime.tooling;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface CompositionGroup extends CompositionData {
    @Override // androidx.compose.runtime.tooling.CompositionData
    /* bridge */ /* synthetic */ default CompositionGroup find(Object obj) {
        return super.find(obj);
    }

    @Override // androidx.compose.runtime.tooling.CompositionData
    /* synthetic */ Iterable getCompositionGroups();

    Iterable<Object> getData();

    default int getGroupSize() {
        return 0;
    }

    default Object getIdentity() {
        return null;
    }

    Object getKey();

    Object getNode();

    default int getSlotsSize() {
        return 0;
    }

    String getSourceInfo();
}
