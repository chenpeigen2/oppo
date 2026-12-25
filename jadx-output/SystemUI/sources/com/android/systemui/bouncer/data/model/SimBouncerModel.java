package com.android.systemui.bouncer.data.model;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SimBouncerModel {
    public final boolean isSimPukLocked;
    public final int subscriptionId;

    public SimBouncerModel(boolean z, int i) {
        this.isSimPukLocked = z;
        this.subscriptionId = i;
    }

    public final SimBouncerModel copy(boolean z, int i) {
        return new SimBouncerModel(z, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SimBouncerModel)) {
            return false;
        }
        SimBouncerModel simBouncerModel = (SimBouncerModel) obj;
        return this.isSimPukLocked == simBouncerModel.isSimPukLocked && this.subscriptionId == simBouncerModel.subscriptionId;
    }

    public final int getSubscriptionId() {
        return this.subscriptionId;
    }

    public final int hashCode() {
        return Integer.hashCode(this.subscriptionId) + (Boolean.hashCode(this.isSimPukLocked) * 31);
    }

    public String toString() {
        return "SimBouncerModel(isSimPukLocked=" + this.isSimPukLocked + ", subscriptionId=" + this.subscriptionId + ")";
    }
}
