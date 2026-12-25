package com.oplus.systemui.notification.extbutton.model;

import android.app.PendingIntent;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ExtButtonInfo {
    private final String name;
    private final PendingIntent pendingIntent;

    public ExtButtonInfo(String str, PendingIntent pendingIntent) {
        this.name = str;
        this.pendingIntent = pendingIntent;
    }

    public final String component1() {
        return this.name;
    }

    public final PendingIntent component2() {
        return this.pendingIntent;
    }

    public final ExtButtonInfo copy(String str, PendingIntent pendingIntent) {
        return new ExtButtonInfo(str, pendingIntent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExtButtonInfo)) {
            return false;
        }
        ExtButtonInfo extButtonInfo = (ExtButtonInfo) obj;
        return Intrinsics.areEqual(this.name, extButtonInfo.name) && Intrinsics.areEqual(this.pendingIntent, extButtonInfo.pendingIntent);
    }

    public final String getName() {
        return this.name;
    }

    public final PendingIntent getPendingIntent() {
        return this.pendingIntent;
    }

    public final int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        PendingIntent pendingIntent = this.pendingIntent;
        return iHashCode + (pendingIntent == null ? 0 : pendingIntent.hashCode());
    }

    public String toString() {
        return "ExtButtonInfo(name=" + this.name + ", pendingIntent=" + this.pendingIntent + ")";
    }
}
