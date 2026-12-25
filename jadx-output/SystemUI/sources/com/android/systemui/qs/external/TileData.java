package com.android.systemui.qs.external;

import android.graphics.drawable.Icon;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.keygesture.shared.model.KeyGestureConfirmInfo$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TileData {
    private final CharSequence appName;
    public final int callingUid;
    private final Icon icon;
    private final CharSequence label;
    private final String packageName;

    public TileData(int i, CharSequence charSequence, CharSequence charSequence2, Icon icon, String str) {
        this.callingUid = i;
        this.appName = charSequence;
        this.label = charSequence2;
        this.icon = icon;
        this.packageName = str;
    }

    public final CharSequence component2() {
        return this.appName;
    }

    public final CharSequence component3() {
        return this.label;
    }

    public final Icon component4() {
        return this.icon;
    }

    public final String component5() {
        return this.packageName;
    }

    public final TileData copy(int i, CharSequence charSequence, CharSequence charSequence2, Icon icon, String str) {
        return new TileData(i, charSequence, charSequence2, icon, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TileData)) {
            return false;
        }
        TileData tileData = (TileData) obj;
        return this.callingUid == tileData.callingUid && Intrinsics.areEqual(this.appName, tileData.appName) && Intrinsics.areEqual(this.label, tileData.label) && Intrinsics.areEqual(this.icon, tileData.icon) && Intrinsics.areEqual(this.packageName, tileData.packageName);
    }

    public final CharSequence getAppName() {
        return this.appName;
    }

    public final int getCallingUid() {
        return this.callingUid;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final CharSequence getLabel() {
        return this.label;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final int hashCode() {
        int iM = KeyGestureConfirmInfo$$ExternalSyntheticOutline0.m(this.label, KeyGestureConfirmInfo$$ExternalSyntheticOutline0.m(this.appName, Integer.hashCode(this.callingUid) * 31, 31), 31);
        Icon icon = this.icon;
        return this.packageName.hashCode() + ((iM + (icon == null ? 0 : icon.hashCode())) * 31);
    }

    public String toString() {
        CharSequence charSequence = this.appName;
        CharSequence charSequence2 = this.label;
        Icon icon = this.icon;
        String str = this.packageName;
        StringBuilder sb = new StringBuilder("TileData(callingUid=");
        sb.append(this.callingUid);
        sb.append(", appName=");
        sb.append((Object) charSequence);
        sb.append(", label=");
        sb.append((Object) charSequence2);
        sb.append(", icon=");
        sb.append(icon);
        sb.append(", packageName=");
        return DebugInfo$$ExternalSyntheticOutline0.m(sb, str, ")");
    }
}
