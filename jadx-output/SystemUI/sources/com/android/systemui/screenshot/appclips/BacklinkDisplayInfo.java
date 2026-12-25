package com.android.systemui.screenshot.appclips;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BacklinkDisplayInfo {
    private final Drawable appIcon;
    private String displayLabel;

    public BacklinkDisplayInfo(Drawable drawable, String str) {
        this.appIcon = drawable;
        this.displayLabel = str;
    }

    public final Drawable component1() {
        return this.appIcon;
    }

    public final String component2() {
        return this.displayLabel;
    }

    public final BacklinkDisplayInfo copy(Drawable drawable, String str) {
        return new BacklinkDisplayInfo(drawable, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BacklinkDisplayInfo)) {
            return false;
        }
        BacklinkDisplayInfo backlinkDisplayInfo = (BacklinkDisplayInfo) obj;
        return Intrinsics.areEqual(this.appIcon, backlinkDisplayInfo.appIcon) && Intrinsics.areEqual(this.displayLabel, backlinkDisplayInfo.displayLabel);
    }

    public final Drawable getAppIcon() {
        return this.appIcon;
    }

    public final String getDisplayLabel() {
        return this.displayLabel;
    }

    public final int hashCode() {
        return this.displayLabel.hashCode() + (this.appIcon.hashCode() * 31);
    }

    public final void setDisplayLabel(String str) {
        this.displayLabel = str;
    }

    public String toString() {
        return "BacklinkDisplayInfo(appIcon=" + this.appIcon + ", displayLabel=" + this.displayLabel + ")";
    }
}
