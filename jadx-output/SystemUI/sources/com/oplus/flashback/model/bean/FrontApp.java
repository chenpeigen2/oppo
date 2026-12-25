package com.oplus.flashback.model.bean;

import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FrontApp {
    private final String packageName;
    public final int uid;

    public FrontApp(int i, String str) {
        this.uid = i;
        this.packageName = str;
    }

    public final String component2() {
        return this.packageName;
    }

    public final FrontApp copy(int i, String str) {
        return new FrontApp(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FrontApp)) {
            return false;
        }
        FrontApp frontApp = (FrontApp) obj;
        return this.uid == frontApp.uid && Intrinsics.areEqual(this.packageName, frontApp.packageName);
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final int getUid() {
        return this.uid;
    }

    public final int hashCode() {
        return this.packageName.hashCode() + (Integer.hashCode(this.uid) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FrontApp(uid=");
        sb.append(this.uid);
        sb.append(", packageName=");
        return OpaqueKey$$ExternalSyntheticOutline0.m(sb, this.packageName, ')');
    }
}
