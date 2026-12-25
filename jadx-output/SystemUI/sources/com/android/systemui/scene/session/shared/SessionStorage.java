package com.android.systemui.scene.session.shared;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import java.util.HashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SessionStorage {
    private final MutableState _storage$delegate = SnapshotStateKt.mutableStateOf(new HashMap(), SnapshotStateKt.structuralEqualityPolicy());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class StorageEntry {
        private final Object[] keys;
        private Object stored;

        public StorageEntry(Object[] objArr, Object obj) {
            this.keys = objArr;
            this.stored = obj;
        }

        public final Object[] getKeys() {
            return this.keys;
        }

        public final Object getStored() {
            return this.stored;
        }

        public final void setStored(Object obj) {
            this.stored = obj;
        }
    }

    private final HashMap<String, StorageEntry> get_storage() {
        return (HashMap) this._storage$delegate.getValue();
    }

    private final void set_storage(HashMap<String, StorageEntry> map) {
        this._storage$delegate.setValue(map);
    }

    public final Map<String, StorageEntry> getStorage() {
        return get_storage();
    }
}
