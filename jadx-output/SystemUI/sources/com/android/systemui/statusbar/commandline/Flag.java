package com.android.systemui.statusbar.commandline;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.util.IndentingPrintWriter;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class Flag implements ReadOnlyProperty, Describable {
    private final String description;
    public boolean inner;
    private final String longName;
    private final String shortName;

    public Flag(String str, String str2, String str3) {
        this.shortName = str;
        this.longName = str2;
        this.description = str3;
    }

    public final String component1() {
        return this.shortName;
    }

    public final String component2() {
        return this.longName;
    }

    public final String component3() {
        return this.description;
    }

    public final Flag copy(String str, String str2, String str3) {
        return new Flag(str, str2, str3);
    }

    @Override // com.android.systemui.statusbar.commandline.Describable
    public /* bridge */ /* synthetic */ void describe(IndentingPrintWriter indentingPrintWriter) {
        super.describe(indentingPrintWriter);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Flag)) {
            return false;
        }
        Flag flag = (Flag) obj;
        return Intrinsics.areEqual(this.shortName, flag.shortName) && Intrinsics.areEqual(this.longName, flag.longName) && Intrinsics.areEqual(this.description, flag.description);
    }

    @Override // com.android.systemui.statusbar.commandline.Describable
    public String getDescription() {
        return this.description;
    }

    public final boolean getInner() {
        return this.inner;
    }

    @Override // com.android.systemui.statusbar.commandline.Describable, com.android.systemui.statusbar.commandline.CliNamed
    public String getLongName() {
        return this.longName;
    }

    @Override // com.android.systemui.statusbar.commandline.Describable, com.android.systemui.statusbar.commandline.CliNamed
    public String getShortName() {
        return this.shortName;
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public Boolean getValue(Object obj, KProperty kProperty) {
        return Boolean.valueOf(this.inner);
    }

    public final int hashCode() {
        String str = this.shortName;
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((str == null ? 0 : str.hashCode()) * 31, 31, this.longName);
        String str2 = this.description;
        return iM + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.android.systemui.statusbar.commandline.Describable, com.android.systemui.statusbar.commandline.CliNamed
    public /* bridge */ /* synthetic */ boolean matches(String str) {
        return super.matches(str);
    }

    public final void setInner(boolean z) {
        this.inner = z;
    }

    public String toString() {
        String str = this.shortName;
        String str2 = this.longName;
        return DebugInfo$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("Flag(shortName=", str, ", longName=", str2, ", description="), this.description, ")");
    }
}
