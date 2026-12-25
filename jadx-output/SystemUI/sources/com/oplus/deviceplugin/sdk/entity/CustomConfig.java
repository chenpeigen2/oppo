package com.oplus.deviceplugin.sdk.entity;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class CustomConfig {
    public final int densityDpi;
    public final boolean isGlobalTheme;
    private final String language;
    public final int nightMode;

    public CustomConfig(int i, int i2, String str, boolean z) {
        this.nightMode = i;
        this.densityDpi = i2;
        this.language = str;
        this.isGlobalTheme = z;
    }

    public final String component3() {
        return this.language;
    }

    public final CustomConfig copy(int i, int i2, String str, boolean z) {
        return new CustomConfig(i, i2, str, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CustomConfig)) {
            return false;
        }
        CustomConfig customConfig = (CustomConfig) obj;
        return this.nightMode == customConfig.nightMode && this.densityDpi == customConfig.densityDpi && Intrinsics.areEqual(this.language, customConfig.language) && this.isGlobalTheme == customConfig.isGlobalTheme;
    }

    public final int getDensityDpi() {
        return this.densityDpi;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final int getNightMode() {
        return this.nightMode;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isGlobalTheme) + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.densityDpi, Integer.hashCode(this.nightMode) * 31, 31), 31, this.language);
    }

    public String toString() {
        String str = this.language;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("CustomConfig(nightMode=", this.nightMode, this.densityDpi, ", densityDpi=", ", language=");
        sbM.append(str);
        sbM.append(", isGlobalTheme=");
        sbM.append(this.isGlobalTheme);
        sbM.append(")");
        return sbM.toString();
    }
}
