package com.android.mechanics.spec;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SemanticKey {
    private final String debugLabel;
    private final Object identity;

    public /* synthetic */ SemanticKey(String str) {
        this(str, new Object());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SemanticKey) {
            return Intrinsics.areEqual(this.identity, ((SemanticKey) obj).identity);
        }
        return false;
    }

    public final String getDebugLabel() {
        return this.debugLabel;
    }

    public final Object getIdentity() {
        return this.identity;
    }

    public final int hashCode() {
        return this.identity.hashCode();
    }

    public String toString() {
        return Bundler$$ExternalSyntheticOutline0.m("Semantics(", this.debugLabel, ")");
    }

    public SemanticKey(String str, Object obj) {
        this.debugLabel = str;
        this.identity = obj;
    }
}
