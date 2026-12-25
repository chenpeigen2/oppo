package com.android.mechanics.spec;

import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SegmentSemanticValues {
    private final SemanticKey key;
    private final List<Object> values;

    public SegmentSemanticValues(SemanticKey semanticKey, List<Object> list) {
        this.key = semanticKey;
        this.values = list;
    }

    public final SemanticValue get(int i) {
        return new SemanticValue(this.key, this.values.get(i));
    }

    public final SemanticKey getKey() {
        return this.key;
    }

    public final List<Object> getValues() {
        return this.values;
    }

    public String toString() {
        return "Semantics(" + this.key + "): [" + this.values + "]";
    }
}
