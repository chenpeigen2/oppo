package com.android.systemui.flags;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ReleasedFlag extends BooleanFlag {
    private final String name;
    private final String namespace;
    public final boolean overridden;

    public ReleasedFlag(String str, String str2, boolean z) {
        super(str, str2, true, false, z);
        this.name = str;
        this.namespace = str2;
        this.overridden = z;
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.namespace;
    }

    public final ReleasedFlag copy(String str, String str2, boolean z) {
        return new ReleasedFlag(str, str2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReleasedFlag)) {
            return false;
        }
        ReleasedFlag releasedFlag = (ReleasedFlag) obj;
        return Intrinsics.areEqual(this.name, releasedFlag.name) && Intrinsics.areEqual(this.namespace, releasedFlag.namespace) && this.overridden == releasedFlag.overridden;
    }

    @Override // com.android.systemui.flags.BooleanFlag, com.android.systemui.flags.ParcelableFlag, com.android.systemui.flags.Flag
    public String getName() {
        return this.name;
    }

    @Override // com.android.systemui.flags.BooleanFlag, com.android.systemui.flags.ParcelableFlag, com.android.systemui.flags.Flag
    public String getNamespace() {
        return this.namespace;
    }

    @Override // com.android.systemui.flags.BooleanFlag, com.android.systemui.flags.ParcelableFlag
    public boolean getOverridden() {
        return this.overridden;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.overridden) + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.name.hashCode() * 31, 31, this.namespace);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ReleasedFlag(name=");
        sb.append(this.name);
        sb.append(", namespace=");
        sb.append(this.namespace);
        sb.append(", overridden=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.overridden, ')');
    }
}
