package com.android.systemui.statusbar.policy.profile.shared.model;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ProfileInfo {
    private final String contentDescription;
    public final int iconResId;
    public final int userId;

    public ProfileInfo(int i, int i2, String str) {
        this.userId = i;
        this.iconResId = i2;
        this.contentDescription = str;
    }

    public final String component3() {
        return this.contentDescription;
    }

    public final ProfileInfo copy(int i, int i2, String str) {
        return new ProfileInfo(i, i2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileInfo)) {
            return false;
        }
        ProfileInfo profileInfo = (ProfileInfo) obj;
        return this.userId == profileInfo.userId && this.iconResId == profileInfo.iconResId && Intrinsics.areEqual(this.contentDescription, profileInfo.contentDescription);
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final int getIconResId() {
        return this.iconResId;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final int hashCode() {
        int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.iconResId, Integer.hashCode(this.userId) * 31, 31);
        String str = this.contentDescription;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return DebugInfo$$ExternalSyntheticOutline0.m(FloatList$$ExternalSyntheticOutline0.m("ProfileInfo(userId=", this.userId, this.iconResId, ", iconResId=", ", contentDescription="), this.contentDescription, ")");
    }
}
