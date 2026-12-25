package com.android.mechanics.spec;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SemanticValue {
    private final SemanticKey key;
    public final Object value;

    public SemanticValue(SemanticKey semanticKey, Object obj) {
        this.key = semanticKey;
        this.value = obj;
    }

    public final SemanticKey component1() {
        return this.key;
    }

    public final SemanticValue copy(SemanticKey semanticKey, Object obj) {
        return new SemanticValue(semanticKey, obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SemanticValue)) {
            return false;
        }
        SemanticValue semanticValue = (SemanticValue) obj;
        return Intrinsics.areEqual(this.key, semanticValue.key) && Intrinsics.areEqual(this.value, semanticValue.value);
    }

    public final SemanticKey getKey() {
        return this.key;
    }

    public final Object getValue() {
        return this.value;
    }

    public final int hashCode() {
        int iHashCode = this.key.hashCode() * 31;
        Object obj = this.value;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "SemanticValue(key=" + this.key + ", value=" + this.value + ")";
    }
}
