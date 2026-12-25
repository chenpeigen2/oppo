package com.android.systemui.screenshot.ui.viewmodel;

import android.graphics.drawable.Drawable;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.keygesture.shared.model.KeyGestureConfirmInfo$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ActionButtonAppearance {
    private final Drawable customBackground;
    private final CharSequence description;
    private final Drawable icon;
    private final CharSequence label;
    public final boolean tint;

    public /* synthetic */ ActionButtonAppearance(Drawable drawable, CharSequence charSequence, CharSequence charSequence2, boolean z, int i) {
        this(drawable, charSequence, charSequence2, (i & 8) != 0 ? true : z, (Drawable) null);
    }

    public final Drawable component1() {
        return this.icon;
    }

    public final CharSequence component2() {
        return this.label;
    }

    public final CharSequence component3() {
        return this.description;
    }

    public final Drawable component5() {
        return this.customBackground;
    }

    public final ActionButtonAppearance copy(Drawable drawable, CharSequence charSequence, CharSequence charSequence2, boolean z, Drawable drawable2) {
        return new ActionButtonAppearance(drawable, charSequence, charSequence2, z, drawable2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActionButtonAppearance)) {
            return false;
        }
        ActionButtonAppearance actionButtonAppearance = (ActionButtonAppearance) obj;
        return Intrinsics.areEqual(this.icon, actionButtonAppearance.icon) && Intrinsics.areEqual(this.label, actionButtonAppearance.label) && Intrinsics.areEqual(this.description, actionButtonAppearance.description) && this.tint == actionButtonAppearance.tint && Intrinsics.areEqual(this.customBackground, actionButtonAppearance.customBackground);
    }

    public final Drawable getCustomBackground() {
        return this.customBackground;
    }

    public final CharSequence getDescription() {
        return this.description;
    }

    public final Drawable getIcon() {
        return this.icon;
    }

    public final CharSequence getLabel() {
        return this.label;
    }

    public final boolean getTint() {
        return this.tint;
    }

    public final int hashCode() {
        Drawable drawable = this.icon;
        int iHashCode = (drawable == null ? 0 : drawable.hashCode()) * 31;
        CharSequence charSequence = this.label;
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(KeyGestureConfirmInfo$$ExternalSyntheticOutline0.m(this.description, (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31, 31), 31, this.tint);
        Drawable drawable2 = this.customBackground;
        return iM + (drawable2 != null ? drawable2.hashCode() : 0);
    }

    public String toString() {
        Drawable drawable = this.icon;
        CharSequence charSequence = this.label;
        CharSequence charSequence2 = this.description;
        return "ActionButtonAppearance(icon=" + drawable + ", label=" + ((Object) charSequence) + ", description=" + ((Object) charSequence2) + ", tint=" + this.tint + ", customBackground=" + this.customBackground + ")";
    }

    public ActionButtonAppearance(Drawable drawable, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        this(drawable, charSequence, charSequence2, z, 16);
    }

    public ActionButtonAppearance(Drawable drawable, CharSequence charSequence, CharSequence charSequence2) {
        this(drawable, charSequence, charSequence2, false, 24);
    }

    public ActionButtonAppearance(Drawable drawable, CharSequence charSequence, CharSequence charSequence2, boolean z, Drawable drawable2) {
        this.icon = drawable;
        this.label = charSequence;
        this.description = charSequence2;
        this.tint = z;
        this.customBackground = drawable2;
    }
}
