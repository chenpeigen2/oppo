package com.android.systemui.user.data.source;

import android.content.pm.UserInfo;
import android.graphics.Bitmap;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.RestrictedLockUtils;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class UserRecord {
    public static final Companion Companion = new Companion();
    public final RestrictedLockUtils.EnforcedAdmin enforcedAdmin;
    public final UserInfo info;
    public final boolean isAddSupervisedUser;
    public final boolean isAddUser;
    public final boolean isCurrent;
    public final boolean isGuest;
    public final boolean isManageUsers;
    public final boolean isRestricted;
    public final boolean isSwitchToEnabled;
    public final Bitmap picture;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final UserRecord createForGuest() {
            return new UserRecord(null, null, true, false, false, false, false, false, null, false, 1019);
        }
    }

    public /* synthetic */ UserRecord(UserInfo userInfo, Bitmap bitmap, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, RestrictedLockUtils.EnforcedAdmin enforcedAdmin, boolean z7, int i) {
        this((i & 1) != 0 ? null : userInfo, (i & 2) != 0 ? null : bitmap, z, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? false : z3, (i & 32) != 0 ? false : z4, (i & 64) != 0 ? false : z5, (i & 128) != 0 ? false : z6, (i & 256) != 0 ? null : enforcedAdmin, (i & 512) != 0 ? false : z7);
    }

    public static final UserRecord createForGuest() {
        return Companion.createForGuest();
    }

    public final UserInfo component1() {
        return this.info;
    }

    public final Bitmap component2() {
        return this.picture;
    }

    public final RestrictedLockUtils.EnforcedAdmin component9() {
        return this.enforcedAdmin;
    }

    public final UserRecord copy(UserInfo userInfo, Bitmap bitmap, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, RestrictedLockUtils.EnforcedAdmin enforcedAdmin, boolean z7) {
        return new UserRecord(userInfo, bitmap, z, z2, z3, z4, z5, z6, enforcedAdmin, z7);
    }

    public final UserRecord copyWithIsCurrent(boolean z) {
        return copy(this.info, this.picture, this.isGuest, z, this.isAddUser, this.isRestricted, this.isSwitchToEnabled, this.isAddSupervisedUser, this.enforcedAdmin, this.isManageUsers);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserRecord)) {
            return false;
        }
        UserRecord userRecord = (UserRecord) obj;
        return Intrinsics.areEqual(this.info, userRecord.info) && Intrinsics.areEqual(this.picture, userRecord.picture) && this.isGuest == userRecord.isGuest && this.isCurrent == userRecord.isCurrent && this.isAddUser == userRecord.isAddUser && this.isRestricted == userRecord.isRestricted && this.isSwitchToEnabled == userRecord.isSwitchToEnabled && this.isAddSupervisedUser == userRecord.isAddSupervisedUser && Intrinsics.areEqual(this.enforcedAdmin, userRecord.enforcedAdmin) && this.isManageUsers == userRecord.isManageUsers;
    }

    public final int hashCode() {
        UserInfo userInfo = this.info;
        int iHashCode = (userInfo == null ? 0 : userInfo.hashCode()) * 31;
        Bitmap bitmap = this.picture;
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31, 31, this.isGuest), 31, this.isCurrent), 31, this.isAddUser), 31, this.isRestricted), 31, this.isSwitchToEnabled), 31, this.isAddSupervisedUser);
        RestrictedLockUtils.EnforcedAdmin enforcedAdmin = this.enforcedAdmin;
        return Boolean.hashCode(this.isManageUsers) + ((iM + (enforcedAdmin != null ? enforcedAdmin.hashCode() : 0)) * 31);
    }

    public String toString() {
        UserInfo userInfo = this.info;
        Bitmap bitmap = this.picture;
        RestrictedLockUtils.EnforcedAdmin enforcedAdmin = this.enforcedAdmin;
        StringBuilder sb = new StringBuilder("UserRecord(info=");
        sb.append(userInfo);
        sb.append(", picture=");
        sb.append(bitmap);
        sb.append(", isGuest=");
        KeyguardLogger$$ExternalSyntheticOutline0.m(", isCurrent=", ", isAddUser=", sb, this.isGuest, this.isCurrent);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", isRestricted=", ", isSwitchToEnabled=", sb, this.isAddUser, this.isRestricted);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", isAddSupervisedUser=", ", enforcedAdmin=", sb, this.isSwitchToEnabled, this.isAddSupervisedUser);
        sb.append(enforcedAdmin);
        sb.append(", isManageUsers=");
        sb.append(this.isManageUsers);
        sb.append(")");
        return sb.toString();
    }

    public UserRecord(UserInfo userInfo, Bitmap bitmap, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, RestrictedLockUtils.EnforcedAdmin enforcedAdmin, boolean z7) {
        this.info = userInfo;
        this.picture = bitmap;
        this.isGuest = z;
        this.isCurrent = z2;
        this.isAddUser = z3;
        this.isRestricted = z4;
        this.isSwitchToEnabled = z5;
        this.isAddSupervisedUser = z6;
        this.enforcedAdmin = enforcedAdmin;
        this.isManageUsers = z7;
    }
}
