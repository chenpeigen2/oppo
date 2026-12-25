package com.android.systemui.flags;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ResourceStringFlag implements ResourceFlag {
    private final String name;
    private final String namespace;
    public final int resourceId;
    public final boolean teamfood;

    public ResourceStringFlag(String str, String str2, int i, boolean z) {
        this.name = str;
        this.namespace = str2;
        this.resourceId = i;
        this.teamfood = z;
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.namespace;
    }

    public final ResourceStringFlag copy(String str, String str2, int i, boolean z) {
        return new ResourceStringFlag(str, str2, i, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResourceStringFlag)) {
            return false;
        }
        ResourceStringFlag resourceStringFlag = (ResourceStringFlag) obj;
        return Intrinsics.areEqual(this.name, resourceStringFlag.name) && Intrinsics.areEqual(this.namespace, resourceStringFlag.namespace) && this.resourceId == resourceStringFlag.resourceId && this.teamfood == resourceStringFlag.teamfood;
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
        return this.teamfood;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.teamfood) + MonoSpline$$ExternalSyntheticOutline0.m(this.resourceId, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.name.hashCode() * 31, 31, this.namespace), 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ResourceStringFlag(name=");
        sb.append(this.name);
        sb.append(", namespace=");
        sb.append(this.namespace);
        sb.append(", resourceId=");
        sb.append(this.resourceId);
        sb.append(", teamfood=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.teamfood, ')');
    }
}
