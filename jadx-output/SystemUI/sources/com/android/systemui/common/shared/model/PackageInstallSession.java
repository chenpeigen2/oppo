package com.android.systemui.common.shared.model;

import android.graphics.Bitmap;
import android.os.UserHandle;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PackageInstallSession {
    private final Bitmap icon;
    private final String packageName;
    public final int sessionId;
    private final UserHandle user;

    public PackageInstallSession(int i, String str, Bitmap bitmap, UserHandle userHandle) {
        this.sessionId = i;
        this.packageName = str;
        this.icon = bitmap;
        this.user = userHandle;
    }

    public final String component2() {
        return this.packageName;
    }

    public final Bitmap component3() {
        return this.icon;
    }

    public final UserHandle component4() {
        return this.user;
    }

    public final PackageInstallSession copy(int i, String str, Bitmap bitmap, UserHandle userHandle) {
        return new PackageInstallSession(i, str, bitmap, userHandle);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PackageInstallSession)) {
            return false;
        }
        PackageInstallSession packageInstallSession = (PackageInstallSession) obj;
        return this.sessionId == packageInstallSession.sessionId && Intrinsics.areEqual(this.packageName, packageInstallSession.packageName) && Intrinsics.areEqual(this.icon, packageInstallSession.icon) && Intrinsics.areEqual(this.user, packageInstallSession.user);
    }

    public final Bitmap getIcon() {
        return this.icon;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final int getSessionId() {
        return this.sessionId;
    }

    public final UserHandle getUser() {
        return this.user;
    }

    public final int hashCode() {
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(Integer.hashCode(this.sessionId) * 31, 31, this.packageName);
        Bitmap bitmap = this.icon;
        return this.user.hashCode() + ((iM + (bitmap == null ? 0 : bitmap.hashCode())) * 31);
    }

    public String toString() {
        String str = this.packageName;
        Bitmap bitmap = this.icon;
        UserHandle userHandle = this.user;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(this.sessionId, "PackageInstallSession(sessionId=", ", packageName=", str, ", icon=");
        sbM.append(bitmap);
        sbM.append(", user=");
        sbM.append(userHandle);
        sbM.append(")");
        return sbM.toString();
    }
}
