package com.android.systemui.flags;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ResourceBooleanFlag implements ResourceFlag {
    private final String name;
    private final String namespace;
    public final int resourceId;

    public ResourceBooleanFlag(String str, String str2, int i) {
        this.name = str;
        this.namespace = str2;
        this.resourceId = i;
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.namespace;
    }

    public final ResourceBooleanFlag copy(String str, String str2, int i) {
        return new ResourceBooleanFlag(str, str2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResourceBooleanFlag)) {
            return false;
        }
        ResourceBooleanFlag resourceBooleanFlag = (ResourceBooleanFlag) obj;
        return Intrinsics.areEqual(this.name, resourceBooleanFlag.name) && Intrinsics.areEqual(this.namespace, resourceBooleanFlag.namespace) && this.resourceId == resourceBooleanFlag.resourceId;
    }

    @Override // com.android.systemui.flags.ResourceFlag, com.android.systemui.flags.Flag
    public String getName() {
        return this.name;
    }

    @Override // com.android.systemui.flags.ResourceFlag, com.android.systemui.flags.Flag
    public String getNamespace() {
        return this.namespace;
    }

    @Override // com.android.systemui.flags.ResourceFlag
    public int getResourceId() {
        return this.resourceId;
    }

    @Override // com.android.systemui.flags.ResourceFlag, com.android.systemui.flags.Flag
    public boolean getTeamfood() {
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.resourceId) + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.name.hashCode() * 31, 31, this.namespace);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ResourceBooleanFlag(name=");
        sb.append(this.name);
        sb.append(", namespace=");
        sb.append(this.namespace);
        sb.append(", resourceId=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.resourceId, ')');
    }
}
