package androidx.compose.runtime.snapshots;

import androidx.collection.ArraySet$$ExternalSyntheticBUOutline0;
import androidx.media3.common.Timeline$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.jvm.internal.markers.KMutableMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class StateMapMutableEntriesIterator extends StateMapMutableIterator implements Iterator, KMappedMarker {
    public StateMapMutableEntriesIterator(SnapshotStateMap snapshotStateMap, Iterator<? extends Map.Entry<Object, Object>> it) {
        super(snapshotStateMap, it);
    }

    @Override // java.util.Iterator
    public Map.Entry<Object, Object> next() {
        advance$1();
        if (getCurrent() == null) {
            Timeline$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        Map.Entry<Object, Object> current = getCurrent();
        current.getClass();
        anonymousClass1.key = current.getKey();
        Map.Entry<Object, Object> current2 = getCurrent();
        current2.getClass();
        anonymousClass1.value = current2.getValue();
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.runtime.snapshots.StateMapMutableEntriesIterator$next$1, reason: invalid class name */
    public final class AnonymousClass1 implements Map.Entry, KMutableMap.Entry {
        public Object key;
        public /* synthetic */ StateMapMutableEntriesIterator this$0;
        public Object value;

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.key;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.value;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            StateMapMutableEntriesIterator stateMapMutableEntriesIterator = this.this$0;
            if (stateMapMutableEntriesIterator.getMap().getModification$runtime() != stateMapMutableEntriesIterator.modification) {
                ArraySet$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            Object value = getValue();
            stateMapMutableEntriesIterator.getMap().put(getKey(), obj);
            setValue(obj);
            return value;
        }

        @Override // java.util.Map.Entry
        public void setValue(Object obj) {
            this.value = obj;
        }
    }
}
