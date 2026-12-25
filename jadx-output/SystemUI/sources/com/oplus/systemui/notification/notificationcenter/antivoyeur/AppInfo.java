package com.oplus.systemui.notification.notificationcenter.antivoyeur;

import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AppInfo {
    public boolean isEncrypted;
    private String pkg = "";
    public int uid = -1;

    public final String getPackageAndUid() {
        return PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0.m(this.uid, this.pkg, " ");
    }

    public final String getPkg() {
        return this.pkg;
    }

    public final int getUid() {
        return this.uid;
    }

    public final void setEncrypted(boolean z) {
        this.isEncrypted = z;
    }

    public final void setPkg(String str) {
        this.pkg = str;
    }

    public final void setUid(int i) {
        this.uid = i;
    }
}
