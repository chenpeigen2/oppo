package com.android.systemui.supervision.data.model;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SupervisionModel {
    private final CharSequence disclaimerText;
    private final CharSequence footerText;
    private final Drawable icon;
    public final boolean isSupervisionEnabled;
    private final CharSequence label;

    public SupervisionModel(boolean z, CharSequence charSequence, Drawable drawable, CharSequence charSequence2, CharSequence charSequence3) {
        this.isSupervisionEnabled = z;
        this.label = charSequence;
        this.icon = drawable;
        this.footerText = charSequence2;
        this.disclaimerText = charSequence3;
    }

    public final CharSequence component2() {
        return this.label;
    }

    public final Drawable component3() {
        return this.icon;
    }

    public final CharSequence component4() {
        return this.footerText;
    }

    public final CharSequence component5() {
        return this.disclaimerText;
    }

    public final SupervisionModel copy(boolean z, CharSequence charSequence, Drawable drawable, CharSequence charSequence2, CharSequence charSequence3) {
        return new SupervisionModel(z, charSequence, drawable, charSequence2, charSequence3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SupervisionModel)) {
            return false;
        }
        SupervisionModel supervisionModel = (SupervisionModel) obj;
        return this.isSupervisionEnabled == supervisionModel.isSupervisionEnabled && Intrinsics.areEqual(this.label, supervisionModel.label) && Intrinsics.areEqual(this.icon, supervisionModel.icon) && Intrinsics.areEqual(this.footerText, supervisionModel.footerText) && Intrinsics.areEqual(this.disclaimerText, supervisionModel.disclaimerText);
    }

    public final CharSequence getDisclaimerText() {
        return this.disclaimerText;
    }

    public final CharSequence getFooterText() {
        return this.footerText;
    }

    public final Drawable getIcon() {
        return this.icon;
    }

    public final CharSequence getLabel() {
        return this.label;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.isSupervisionEnabled) * 31;
        CharSequence charSequence = this.label;
        int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        Drawable drawable = this.icon;
        int iHashCode3 = (iHashCode2 + (drawable == null ? 0 : drawable.hashCode())) * 31;
        CharSequence charSequence2 = this.footerText;
        int iHashCode4 = (iHashCode3 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
        CharSequence charSequence3 = this.disclaimerText;
        return iHashCode4 + (charSequence3 != null ? charSequence3.hashCode() : 0);
    }

    public String toString() {
        CharSequence charSequence = this.label;
        return "SupervisionModel(isSupervisionEnabled=" + this.isSupervisionEnabled + ", label=" + ((Object) charSequence) + ", icon=" + this.icon + ", footerText=" + ((Object) this.footerText) + ", disclaimerText=" + ((Object) this.disclaimerText) + ")";
    }
}
