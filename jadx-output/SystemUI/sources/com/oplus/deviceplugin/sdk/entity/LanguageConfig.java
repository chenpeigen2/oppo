package com.oplus.deviceplugin.sdk.entity;

import androidx.annotation.Keep;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Keep
/* loaded from: classes4.dex */
public final class LanguageConfig {
    private final float mainTextSize;
    private final float subTextSize;

    public LanguageConfig(float f, float f2) {
        this.mainTextSize = f;
        this.subTextSize = f2;
    }

    public static /* synthetic */ LanguageConfig copy$default(LanguageConfig languageConfig, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = languageConfig.mainTextSize;
        }
        if ((i & 2) != 0) {
            f2 = languageConfig.subTextSize;
        }
        return languageConfig.copy(f, f2);
    }

    public final float component1() {
        return this.mainTextSize;
    }

    public final float component2() {
        return this.subTextSize;
    }

    public final LanguageConfig copy(float f, float f2) {
        return new LanguageConfig(f, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LanguageConfig)) {
            return false;
        }
        LanguageConfig languageConfig = (LanguageConfig) obj;
        return Float.compare(this.mainTextSize, languageConfig.mainTextSize) == 0 && Float.compare(this.subTextSize, languageConfig.subTextSize) == 0;
    }

    public final float getMainTextSize() {
        return this.mainTextSize;
    }

    public final float getSubTextSize() {
        return this.subTextSize;
    }

    public int hashCode() {
        return Float.hashCode(this.subTextSize) + (Float.hashCode(this.mainTextSize) * 31);
    }

    public String toString() {
        return ListPopupWindow$$ExternalSyntheticOutline0.m("LanguageConfig(mainTextSize=", this.mainTextSize, ", subTextSize=", this.subTextSize, ")");
    }
}
