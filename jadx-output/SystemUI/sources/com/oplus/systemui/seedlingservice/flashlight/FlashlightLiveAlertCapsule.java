package com.oplus.systemui.seedlingservice.flashlight;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FlashlightLiveAlertCapsule {
    private final CapsuleData capsuleData;

    public FlashlightLiveAlertCapsule(CapsuleData capsuleData) {
        this.capsuleData = capsuleData;
    }

    public static /* synthetic */ FlashlightLiveAlertCapsule copy$default(FlashlightLiveAlertCapsule flashlightLiveAlertCapsule, CapsuleData capsuleData, int i, Object obj) {
        if ((i & 1) != 0) {
            capsuleData = flashlightLiveAlertCapsule.capsuleData;
        }
        return flashlightLiveAlertCapsule.copy(capsuleData);
    }

    public final CapsuleData component1() {
        return this.capsuleData;
    }

    public final FlashlightLiveAlertCapsule copy(CapsuleData capsuleData) {
        return new FlashlightLiveAlertCapsule(capsuleData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FlashlightLiveAlertCapsule) && Intrinsics.areEqual(this.capsuleData, ((FlashlightLiveAlertCapsule) obj).capsuleData);
    }

    public final CapsuleData getCapsuleData() {
        return this.capsuleData;
    }

    public int hashCode() {
        return this.capsuleData.hashCode();
    }

    public String toString() {
        return "FlashlightLiveAlertCapsule(capsuleData=" + this.capsuleData + ")";
    }
}
