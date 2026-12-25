package com.oplus.pantaconnect.sdk.connection;

import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import com.oplus.pantaconnect.sdk.carambola;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class Wakeup {
    private final String action;
    private final int componentType;
    private final String pkg;

    public /* synthetic */ Wakeup(int i, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : str, str2);
    }

    public static /* synthetic */ Wakeup copy$default(Wakeup wakeup, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = wakeup.componentType;
        }
        if ((i2 & 2) != 0) {
            str = wakeup.pkg;
        }
        if ((i2 & 4) != 0) {
            str2 = wakeup.action;
        }
        return wakeup.copy(i, str, str2);
    }

    public final int component1() {
        return this.componentType;
    }

    public final String component2() {
        return this.pkg;
    }

    public final String component3() {
        return this.action;
    }

    public final Wakeup copy(int i, String str, String str2) {
        return new Wakeup(i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Wakeup)) {
            return false;
        }
        Wakeup wakeup = (Wakeup) obj;
        return this.componentType == wakeup.componentType && Intrinsics.areEqual(this.pkg, wakeup.pkg) && Intrinsics.areEqual(this.action, wakeup.action);
    }

    public final String getAction() {
        return this.action;
    }

    public final int getComponentType() {
        return this.componentType;
    }

    public final String getPkg() {
        return this.pkg;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.componentType) * 31;
        String str = this.pkg;
        return this.action.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public String toString() {
        StringBuilder sbCarambola = carambola.carambola("Wakeup(componentType=");
        sbCarambola.append(this.componentType);
        sbCarambola.append(", pkg=");
        sbCarambola.append(this.pkg);
        sbCarambola.append(", action=");
        return OpaqueKey$$ExternalSyntheticOutline0.m(sbCarambola, this.action, ')');
    }

    public Wakeup(String str) {
        this(0, null, str, 3, null);
    }

    public Wakeup(int i, String str, String str2) {
        this.componentType = i;
        this.pkg = str;
        this.action = str2;
    }

    public Wakeup(int i, String str) {
        this(i, null, str, 2, null);
    }
}
