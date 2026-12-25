package com.android.systemui.biometrics.shared.model;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FallbackOptionModel {
    private final IconType iconType;
    private final CharSequence text;

    public FallbackOptionModel(CharSequence charSequence, IconType iconType) {
        this.text = charSequence;
        this.iconType = iconType;
    }

    public final CharSequence component1() {
        return this.text;
    }

    public final IconType component2() {
        return this.iconType;
    }

    public final FallbackOptionModel copy(CharSequence charSequence, IconType iconType) {
        return new FallbackOptionModel(charSequence, iconType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FallbackOptionModel)) {
            return false;
        }
        FallbackOptionModel fallbackOptionModel = (FallbackOptionModel) obj;
        return Intrinsics.areEqual(this.text, fallbackOptionModel.text) && this.iconType == fallbackOptionModel.iconType;
    }

    public final IconType getIconType() {
        return this.iconType;
    }

    public final CharSequence getText() {
        return this.text;
    }

    public final int hashCode() {
        return this.iconType.hashCode() + (this.text.hashCode() * 31);
    }

    public String toString() {
        CharSequence charSequence = this.text;
        return "FallbackOptionModel(text=" + ((Object) charSequence) + ", iconType=" + this.iconType + ")";
    }
}
