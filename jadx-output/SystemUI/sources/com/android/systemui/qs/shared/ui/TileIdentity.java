package com.android.systemui.qs.shared.ui;

import com.android.systemui.qs.pipeline.shared.TileSpec;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TileIdentity {
    private final TileSpec spec;

    public TileIdentity(TileSpec tileSpec) {
        this.spec = tileSpec;
    }

    public final TileSpec component1() {
        return this.spec;
    }

    public final TileIdentity copy(TileSpec tileSpec) {
        return new TileIdentity(tileSpec);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TileIdentity) && Intrinsics.areEqual(this.spec, ((TileIdentity) obj).spec);
    }

    public final TileSpec getSpec() {
        return this.spec;
    }

    public final int hashCode() {
        return this.spec.hashCode();
    }

    public String toString() {
        return "TileIdentity(spec=" + this.spec + ")";
    }
}
