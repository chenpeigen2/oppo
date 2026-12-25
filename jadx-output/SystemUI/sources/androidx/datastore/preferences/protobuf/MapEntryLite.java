package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.PreferencesProto$Value;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MapEntryLite {
    public Object key;
    public Metadata metadata;
    public PreferencesProto$Value value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Metadata {
        public PreferencesProto$Value defaultValue;
        public WireFormat$FieldType keyType;
        public WireFormat$FieldType valueType;
    }

    public Object getKey() {
        return this.key;
    }

    public Metadata getMetadata() {
        return this.metadata;
    }

    public Object getValue() {
        return this.value;
    }
}
