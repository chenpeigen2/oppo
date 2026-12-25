package com.android.systemui.flags;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SysPropBooleanFlag implements SysPropFlag {

    /* renamed from: default, reason: not valid java name */
    public final boolean f68default;
    private final String name;
    private final String namespace;

    public SysPropBooleanFlag(String str, String str2, boolean z) {
        this.name = str;
        this.namespace = str2;
        this.f68default = z;
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.namespace;
    }

    public final SysPropBooleanFlag copy(String str, String str2, boolean z) {
        return new SysPropBooleanFlag(str, str2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SysPropBooleanFlag)) {
            return false;
        }
        SysPropBooleanFlag sysPropBooleanFlag = (SysPropBooleanFlag) obj;
        return Intrinsics.areEqual(this.name, sysPropBooleanFlag.name) && Intrinsics.areEqual(this.namespace, sysPropBooleanFlag.namespace) && this.f68default == sysPropBooleanFlag.f68default;
    }

    @Override // com.android.systemui.flags.SysPropFlag
    public Boolean getDefault() {
        return Boolean.valueOf(this.f68default);
    }

    @Override // com.android.systemui.flags.SysPropFlag, com.android.systemui.flags.Flag
    public String getName() {
        return this.name;
    }

    @Override // com.android.systemui.flags.SysPropFlag, com.android.systemui.flags.Flag
    public String getNamespace() {
        return this.namespace;
    }

    @Override // com.android.systemui.flags.SysPropFlag, com.android.systemui.flags.Flag
    public boolean getTeamfood() {
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f68default) + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.name.hashCode() * 31, 31, this.namespace);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SysPropBooleanFlag(name=");
        sb.append(this.name);
        sb.append(", namespace=");
        sb.append(this.namespace);
        sb.append(", default=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.f68default, ')');
    }
}
