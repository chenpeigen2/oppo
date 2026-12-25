package com.android.systemui.screenshot.policy;

import android.content.ComponentName;
import android.os.UserHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LegacyCaptureParameters {
    private final ComponentName component;
    private final UserHandle owner;
    private final CaptureType type;

    public LegacyCaptureParameters(CaptureType captureType, ComponentName componentName, UserHandle userHandle) {
        this.type = captureType;
        this.component = componentName;
        this.owner = userHandle;
    }

    public final CaptureType component1() {
        return this.type;
    }

    public final ComponentName component2() {
        return this.component;
    }

    public final UserHandle component3() {
        return this.owner;
    }

    public final LegacyCaptureParameters copy(CaptureType captureType, ComponentName componentName, UserHandle userHandle) {
        return new LegacyCaptureParameters(captureType, componentName, userHandle);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LegacyCaptureParameters)) {
            return false;
        }
        LegacyCaptureParameters legacyCaptureParameters = (LegacyCaptureParameters) obj;
        return Intrinsics.areEqual(this.type, legacyCaptureParameters.type) && Intrinsics.areEqual(this.component, legacyCaptureParameters.component) && Intrinsics.areEqual(this.owner, legacyCaptureParameters.owner);
    }

    public final ComponentName getComponent() {
        return this.component;
    }

    public final UserHandle getOwner() {
        return this.owner;
    }

    public final CaptureType getType() {
        return this.type;
    }

    public final int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        ComponentName componentName = this.component;
        return this.owner.hashCode() + ((iHashCode + (componentName == null ? 0 : componentName.hashCode())) * 31);
    }

    public String toString() {
        return "LegacyCaptureParameters(type=" + this.type + ", component=" + this.component + ", owner=" + this.owner + ")";
    }
}
