package com.android.systemui.keyboard.shortcut.shared.model;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AppShortcutInfo {
    private final String className;
    private final String label;
    private final String packageName;

    public AppShortcutInfo(String str, String str2, String str3) {
        this.label = str;
        this.packageName = str2;
        this.className = str3;
    }

    public final String component1() {
        return this.label;
    }

    public final String component2() {
        return this.packageName;
    }

    public final String component3() {
        return this.className;
    }

    public final AppShortcutInfo copy(String str, String str2, String str3) {
        return new AppShortcutInfo(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppShortcutInfo)) {
            return false;
        }
        AppShortcutInfo appShortcutInfo = (AppShortcutInfo) obj;
        return Intrinsics.areEqual(this.label, appShortcutInfo.label) && Intrinsics.areEqual(this.packageName, appShortcutInfo.packageName) && Intrinsics.areEqual(this.className, appShortcutInfo.className);
    }

    public final String getClassName() {
        return this.className;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final int hashCode() {
        return this.className.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.label.hashCode() * 31, 31, this.packageName);
    }

    public String toString() {
        String str = this.label;
        String str2 = this.packageName;
        return DebugInfo$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("AppShortcutInfo(label=", str, ", packageName=", str2, ", className="), this.className, ")");
    }
}
