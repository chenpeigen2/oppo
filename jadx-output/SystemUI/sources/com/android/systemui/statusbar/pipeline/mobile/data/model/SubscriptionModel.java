package com.android.systemui.statusbar.pipeline.mobile.data.model;

import android.os.ParcelUuid;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SubscriptionModel {
    private final String carrierName;
    private final ParcelUuid groupUuid;
    public final boolean isExclusivelyNonTerrestrial;
    public final boolean isOpportunistic;
    public final int phoneId;
    public final int profileClass;
    public final int subscriptionId;

    public /* synthetic */ SubscriptionModel(int i, boolean z, boolean z2, ParcelUuid parcelUuid, String str, int i2, int i3, int i4) {
        this(i, z, (i4 & 4) != 0 ? false : z2, (i4 & 8) != 0 ? null : parcelUuid, str, i2, (i4 & 64) != 0 ? -1 : i3);
    }

    public final ParcelUuid component4() {
        return this.groupUuid;
    }

    public final String component5() {
        return this.carrierName;
    }

    public final SubscriptionModel copy(int i, boolean z, boolean z2, ParcelUuid parcelUuid, String str, int i2, int i3) {
        return new SubscriptionModel(i, z, z2, parcelUuid, str, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubscriptionModel)) {
            return false;
        }
        SubscriptionModel subscriptionModel = (SubscriptionModel) obj;
        return this.subscriptionId == subscriptionModel.subscriptionId && this.isOpportunistic == subscriptionModel.isOpportunistic && this.isExclusivelyNonTerrestrial == subscriptionModel.isExclusivelyNonTerrestrial && Intrinsics.areEqual(this.groupUuid, subscriptionModel.groupUuid) && Intrinsics.areEqual(this.carrierName, subscriptionModel.carrierName) && this.profileClass == subscriptionModel.profileClass && this.phoneId == subscriptionModel.phoneId;
    }

    public final String getCarrierName() {
        return this.carrierName;
    }

    public final ParcelUuid getGroupUuid() {
        return this.groupUuid;
    }

    public final int getPhoneId() {
        return this.phoneId;
    }

    public final int getProfileClass() {
        return this.profileClass;
    }

    public final int getSubscriptionId() {
        return this.subscriptionId;
    }

    public final int hashCode() {
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Integer.hashCode(this.subscriptionId) * 31, 31, this.isOpportunistic), 31, this.isExclusivelyNonTerrestrial);
        ParcelUuid parcelUuid = this.groupUuid;
        return Integer.hashCode(this.phoneId) + MonoSpline$$ExternalSyntheticOutline0.m(this.profileClass, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iM + (parcelUuid == null ? 0 : parcelUuid.hashCode())) * 31, 31, this.carrierName), 31);
    }

    public String toString() {
        ParcelUuid parcelUuid = this.groupUuid;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("subscriptionId=", this.subscriptionId, ", isOpportunistic=", ", isExclusivelyNonTerrestrial=", this.isOpportunistic);
        sbM.append(this.isExclusivelyNonTerrestrial);
        sbM.append(", groupUuid=");
        sbM.append(parcelUuid);
        sbM.append(", profileClass=");
        return Fragment$5$$ExternalSyntheticOutline0.m(sbM, this.profileClass, this.phoneId, ", phoneId=");
    }

    public SubscriptionModel(int i, boolean z, boolean z2, ParcelUuid parcelUuid, String str, int i2, int i3) {
        this.subscriptionId = i;
        this.isOpportunistic = z;
        this.isExclusivelyNonTerrestrial = z2;
        this.groupUuid = parcelUuid;
        this.carrierName = str;
        this.profileClass = i2;
        this.phoneId = i3;
    }
}
