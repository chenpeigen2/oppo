package com.android.systemui.security.data.model;

import android.graphics.drawable.Drawable;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.SecurityController;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SecurityModel {
    public static final Companion Companion = new Companion();
    private final Drawable deviceAdminIcon;
    private final String deviceOwnerOrganizationName;
    public final boolean hasCACertInCurrentUser;
    public final boolean hasCACertInWorkProfile;
    public final boolean hasWorkProfile;
    public final boolean isDeviceManaged;
    public final boolean isNetworkLoggingEnabled;
    public final boolean isParentalControlsEnabled;
    public final boolean isProfileOwnerOfOrganizationOwnedDevice;
    public final boolean isVpnBranded;
    public final boolean isWorkProfileOn;
    private final String primaryVpnName;
    private final String workProfileOrganizationName;
    private final String workProfileVpnName;

    public SecurityModel(boolean z, boolean z2, boolean z3, boolean z4, String str, String str2, boolean z5, boolean z6, String str3, String str4, boolean z7, boolean z8, boolean z9, Drawable drawable) {
        this.isDeviceManaged = z;
        this.hasWorkProfile = z2;
        this.isWorkProfileOn = z3;
        this.isProfileOwnerOfOrganizationOwnedDevice = z4;
        this.deviceOwnerOrganizationName = str;
        this.workProfileOrganizationName = str2;
        this.isNetworkLoggingEnabled = z5;
        this.isVpnBranded = z6;
        this.primaryVpnName = str3;
        this.workProfileVpnName = str4;
        this.hasCACertInCurrentUser = z7;
        this.hasCACertInWorkProfile = z8;
        this.isParentalControlsEnabled = z9;
        this.deviceAdminIcon = drawable;
    }

    public static final SecurityModel create(SecurityController securityController) {
        return Companion.create(securityController);
    }

    public final String component10() {
        return this.workProfileVpnName;
    }

    public final Drawable component14() {
        return this.deviceAdminIcon;
    }

    public final String component5() {
        return this.deviceOwnerOrganizationName;
    }

    public final String component6() {
        return this.workProfileOrganizationName;
    }

    public final String component9() {
        return this.primaryVpnName;
    }

    public final SecurityModel copy(boolean z, boolean z2, boolean z3, boolean z4, String str, String str2, boolean z5, boolean z6, String str3, String str4, boolean z7, boolean z8, boolean z9, Drawable drawable) {
        return new SecurityModel(z, z2, z3, z4, str, str2, z5, z6, str3, str4, z7, z8, z9, drawable);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SecurityModel)) {
            return false;
        }
        SecurityModel securityModel = (SecurityModel) obj;
        return this.isDeviceManaged == securityModel.isDeviceManaged && this.hasWorkProfile == securityModel.hasWorkProfile && this.isWorkProfileOn == securityModel.isWorkProfileOn && this.isProfileOwnerOfOrganizationOwnedDevice == securityModel.isProfileOwnerOfOrganizationOwnedDevice && Intrinsics.areEqual(this.deviceOwnerOrganizationName, securityModel.deviceOwnerOrganizationName) && Intrinsics.areEqual(this.workProfileOrganizationName, securityModel.workProfileOrganizationName) && this.isNetworkLoggingEnabled == securityModel.isNetworkLoggingEnabled && this.isVpnBranded == securityModel.isVpnBranded && Intrinsics.areEqual(this.primaryVpnName, securityModel.primaryVpnName) && Intrinsics.areEqual(this.workProfileVpnName, securityModel.workProfileVpnName) && this.hasCACertInCurrentUser == securityModel.hasCACertInCurrentUser && this.hasCACertInWorkProfile == securityModel.hasCACertInWorkProfile && this.isParentalControlsEnabled == securityModel.isParentalControlsEnabled && Intrinsics.areEqual(this.deviceAdminIcon, securityModel.deviceAdminIcon);
    }

    public final Drawable getDeviceAdminIcon() {
        return this.deviceAdminIcon;
    }

    public final String getDeviceOwnerOrganizationName() {
        return this.deviceOwnerOrganizationName;
    }

    public final boolean getHasCACertInCurrentUser() {
        return this.hasCACertInCurrentUser;
    }

    public final boolean getHasCACertInWorkProfile() {
        return this.hasCACertInWorkProfile;
    }

    public final boolean getHasWorkProfile() {
        return this.hasWorkProfile;
    }

    public final String getPrimaryVpnName() {
        return this.primaryVpnName;
    }

    public final String getWorkProfileOrganizationName() {
        return this.workProfileOrganizationName;
    }

    public final String getWorkProfileVpnName() {
        return this.workProfileVpnName;
    }

    public final int hashCode() {
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isDeviceManaged) * 31, 31, this.hasWorkProfile), 31, this.isWorkProfileOn), 31, this.isProfileOwnerOfOrganizationOwnedDevice);
        String str = this.deviceOwnerOrganizationName;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.workProfileOrganizationName;
        int iM2 = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.isNetworkLoggingEnabled), 31, this.isVpnBranded);
        String str3 = this.primaryVpnName;
        int iHashCode2 = (iM2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.workProfileVpnName;
        int iM3 = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.hasCACertInCurrentUser), 31, this.hasCACertInWorkProfile), 31, this.isParentalControlsEnabled);
        Drawable drawable = this.deviceAdminIcon;
        return iM3 + (drawable != null ? drawable.hashCode() : 0);
    }

    public String toString() {
        String str = this.deviceOwnerOrganizationName;
        String str2 = this.workProfileOrganizationName;
        String str3 = this.primaryVpnName;
        String str4 = this.workProfileVpnName;
        Drawable drawable = this.deviceAdminIcon;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("SecurityModel(isDeviceManaged=", ", hasWorkProfile=", ", isWorkProfileOn=", this.isDeviceManaged, this.hasWorkProfile);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", isProfileOwnerOfOrganizationOwnedDevice=", ", deviceOwnerOrganizationName=", sbM, this.isWorkProfileOn, this.isProfileOwnerOfOrganizationOwnedDevice);
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, str, ", workProfileOrganizationName=", str2, ", isNetworkLoggingEnabled=");
        KeyguardLogger$$ExternalSyntheticOutline0.m(", isVpnBranded=", ", primaryVpnName=", sbM, this.isNetworkLoggingEnabled, this.isVpnBranded);
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, str3, ", workProfileVpnName=", str4, ", hasCACertInCurrentUser=");
        KeyguardLogger$$ExternalSyntheticOutline0.m(", hasCACertInWorkProfile=", ", isParentalControlsEnabled=", sbM, this.hasCACertInCurrentUser, this.hasCACertInWorkProfile);
        sbM.append(this.isParentalControlsEnabled);
        sbM.append(", deviceAdminIcon=");
        sbM.append(drawable);
        sbM.append(")");
        return sbM.toString();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class Companion {
        /* JADX WARN: Removed duplicated region for block: B:29:0x007d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.android.systemui.security.data.model.SecurityModel create(com.android.systemui.statusbar.policy.SecurityController r19) throws android.content.pm.PackageManager.NameNotFoundException {
            /*
                r18 = this;
                r0 = r19
                com.android.systemui.statusbar.policy.SecurityControllerImpl r0 = (com.android.systemui.statusbar.policy.SecurityControllerImpl) r0
                boolean r1 = r0.isParentalControlsEnabled()
                r2 = 0
                if (r1 == 0) goto L10
                android.app.admin.DeviceAdminInfo r1 = r0.getDeviceAdminInfo()
                goto L11
            L10:
                r1 = r2
            L11:
                if (r1 != 0) goto L16
                r17 = r2
                goto L1e
            L16:
                android.content.pm.PackageManager r3 = r0.mPackageManager
                android.graphics.drawable.Drawable r1 = r1.loadIcon(r3)
                r17 = r1
            L1e:
                com.android.systemui.security.data.model.SecurityModel r3 = new com.android.systemui.security.data.model.SecurityModel
                android.app.admin.DevicePolicyManager r1 = r0.mDevicePolicyManager
                boolean r4 = r1.isDeviceManaged()
                int r1 = r0.mCurrentUserId
                int r1 = r0.getWorkProfileUserId(r1)
                r5 = -10000(0xffffffffffffd8f0, float:NaN)
                r6 = 1
                r7 = 0
                if (r1 == r5) goto L34
                r5 = r6
                goto L35
            L34:
                r5 = r7
            L35:
                int r1 = r0.mCurrentUserId
                int r1 = r0.getWorkProfileUserId(r1)
                android.os.UserHandle r1 = android.os.UserHandle.of(r1)
                if (r1 == 0) goto L4b
                android.os.UserManager r8 = r0.mUserManager
                boolean r1 = r8.isQuietModeEnabled(r1)
                if (r1 != 0) goto L4b
                r1 = r6
                goto L4d
            L4b:
                r1 = r6
                r6 = r7
            L4d:
                android.app.admin.DevicePolicyManager r8 = r0.mDevicePolicyManager
                boolean r8 = r8.isOrganizationOwnedDeviceWithManagedProfile()
                java.lang.CharSequence r9 = r0.getDeviceOwnerOrganizationName()
                if (r9 == 0) goto L5e
                java.lang.String r9 = r9.toString()
                goto L5f
            L5e:
                r9 = r2
            L5f:
                java.lang.CharSequence r10 = r0.getWorkProfileOrganizationName()
                if (r10 == 0) goto L6a
                java.lang.String r10 = r10.toString()
                goto L6b
            L6a:
                r10 = r2
            L6b:
                android.app.admin.DevicePolicyManager r11 = r0.mDevicePolicyManager
                boolean r11 = r11.isNetworkLoggingEnabled(r2)
                android.util.SparseArray r12 = r0.mCurrentVpns
                int r13 = r0.mVpnUserId
                java.lang.Object r12 = r12.get(r13)
                com.android.internal.net.VpnConfig r12 = (com.android.internal.net.VpnConfig) r12
                if (r12 != 0) goto L7f
            L7d:
                r2 = r7
                goto La6
            L7f:
                boolean r13 = r12.legacy
                if (r13 == 0) goto L84
                goto L86
            L84:
                java.lang.String r2 = r12.user
            L86:
                if (r2 != 0) goto L89
                goto L7d
            L89:
                android.content.pm.PackageManager r12 = r0.mPackageManager     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7d
                r13 = 128(0x80, float:1.8E-43)
                android.content.pm.ApplicationInfo r2 = r12.getApplicationInfo(r2, r13)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7d
                if (r2 == 0) goto L7d
                android.os.Bundle r12 = r2.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7d
                if (r12 == 0) goto L7d
                boolean r12 = r2.isSystemApp()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7d
                if (r12 != 0) goto L9e
                goto L7d
            L9e:
                android.os.Bundle r2 = r2.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7d
                java.lang.String r12 = "com.android.systemui.IS_BRANDED"
                boolean r2 = r2.getBoolean(r12, r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7d
            La6:
                java.lang.String r12 = r0.getPrimaryVpnName()
                java.lang.String r13 = r0.getWorkProfileVpnName()
                android.util.ArrayMap r14 = r0.mHasCACerts
                int r15 = r0.mCurrentUserId
                java.lang.Integer r15 = java.lang.Integer.valueOf(r15)
                java.lang.Object r14 = r14.get(r15)
                java.lang.Boolean r14 = (java.lang.Boolean) r14
                if (r14 == 0) goto Lc6
                boolean r14 = r14.booleanValue()
                if (r14 == 0) goto Lc6
                r14 = r1
                goto Lc7
            Lc6:
                r14 = r7
            Lc7:
                boolean r15 = r0.hasCACertInWorkProfile()
                boolean r16 = r0.isParentalControlsEnabled()
                r7 = r8
                r8 = r9
                r9 = r10
                r10 = r11
                r11 = r2
                r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.security.data.model.SecurityModel.Companion.create(com.android.systemui.statusbar.policy.SecurityController):com.android.systemui.security.data.model.SecurityModel");
        }

        public final Object create(SecurityController securityController, CoroutineDispatcher coroutineDispatcher, Continuation continuation) {
            return BuildersKt.withContext(coroutineDispatcher, new SecurityModel$Companion$create$2(securityController, null), continuation);
        }
    }
}
