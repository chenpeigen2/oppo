package com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.model;

import android.graphics.drawable.Drawable;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusStringDrawableContainer {
    private Drawable shortcutDrawable;
    private String shortcutSubTitle;
    private String shortcutText;

    public OplusStringDrawableContainer(String str, Drawable drawable, String str2) {
        this.shortcutText = str;
        this.shortcutDrawable = drawable;
        this.shortcutSubTitle = str2;
    }

    public final String component1() {
        return this.shortcutText;
    }

    public final Drawable component2() {
        return this.shortcutDrawable;
    }

    public final String component3() {
        return this.shortcutSubTitle;
    }

    public final OplusStringDrawableContainer copy(String str, Drawable drawable, String str2) {
        return new OplusStringDrawableContainer(str, drawable, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OplusStringDrawableContainer)) {
            return false;
        }
        OplusStringDrawableContainer oplusStringDrawableContainer = (OplusStringDrawableContainer) obj;
        return Intrinsics.areEqual(this.shortcutText, oplusStringDrawableContainer.shortcutText) && Intrinsics.areEqual(this.shortcutDrawable, oplusStringDrawableContainer.shortcutDrawable) && Intrinsics.areEqual(this.shortcutSubTitle, oplusStringDrawableContainer.shortcutSubTitle);
    }

    public final Drawable getShortcutDrawable() {
        return this.shortcutDrawable;
    }

    public final String getShortcutSubTitle() {
        return this.shortcutSubTitle;
    }

    public final String getShortcutText() {
        return this.shortcutText;
    }

    public final int hashCode() {
        int iHashCode = this.shortcutText.hashCode() * 31;
        Drawable drawable = this.shortcutDrawable;
        int iHashCode2 = (iHashCode + (drawable == null ? 0 : drawable.hashCode())) * 31;
        String str = this.shortcutSubTitle;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final void setShortcutDrawable(Drawable drawable) {
        this.shortcutDrawable = drawable;
    }

    public final void setShortcutSubTitle(String str) {
        this.shortcutSubTitle = str;
    }

    public final void setShortcutText(String str) {
        this.shortcutText = str;
    }

    public String toString() {
        String str = this.shortcutText;
        Drawable drawable = this.shortcutDrawable;
        String str2 = this.shortcutSubTitle;
        StringBuilder sb = new StringBuilder("OplusStringDrawableContainer(shortcutText=");
        sb.append(str);
        sb.append(", shortcutDrawable=");
        sb.append(drawable);
        sb.append(", shortcutSubTitle=");
        return DebugInfo$$ExternalSyntheticOutline0.m(sb, str2, ")");
    }
}
