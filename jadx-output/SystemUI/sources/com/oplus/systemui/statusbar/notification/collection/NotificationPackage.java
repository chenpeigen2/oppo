package com.oplus.systemui.statusbar.notification.collection;

import android.graphics.drawable.Drawable;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationPackage {
    private String label;
    private Drawable packageIcon;
    public int targetSdk;

    public NotificationPackage(int i, String str, Drawable drawable) {
        this.targetSdk = i;
        this.label = str;
        this.packageIcon = drawable;
    }

    public final String component2() {
        return this.label;
    }

    public final Drawable component3() {
        return this.packageIcon;
    }

    public final NotificationPackage copy(int i, String str, Drawable drawable) {
        return new NotificationPackage(i, str, drawable);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotificationPackage)) {
            return false;
        }
        NotificationPackage notificationPackage = (NotificationPackage) obj;
        return this.targetSdk == notificationPackage.targetSdk && Intrinsics.areEqual(this.label, notificationPackage.label) && Intrinsics.areEqual(this.packageIcon, notificationPackage.packageIcon);
    }

    public final String getLabel() {
        return this.label;
    }

    public final Drawable getPackageIcon() {
        return this.packageIcon;
    }

    public final int getTargetSdk() {
        return this.targetSdk;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.targetSdk) * 31;
        String str = this.label;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Drawable drawable = this.packageIcon;
        return iHashCode2 + (drawable != null ? drawable.hashCode() : 0);
    }

    public final void setLabel(String str) {
        this.label = str;
    }

    public final void setPackageIcon(Drawable drawable) {
        this.packageIcon = drawable;
    }

    public final void setTargetSdk(int i) {
        this.targetSdk = i;
    }

    public String toString() {
        int i = this.targetSdk;
        String str = this.label;
        Drawable drawable = this.packageIcon;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(i, "NotificationPackage(targetSdk=", ", label=", str, ", packageIcon=");
        sbM.append(drawable);
        sbM.append(")");
        return sbM.toString();
    }
}
