package com.android.systemui.statusbar.notification.row.ui.viewmodel;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SingleIcon extends ConversationAvatar {
    private final Drawable iconDrawable;

    public SingleIcon(Drawable drawable) {
        this.iconDrawable = drawable;
    }

    public final Drawable component1() {
        return this.iconDrawable;
    }

    public final SingleIcon copy(Drawable drawable) {
        return new SingleIcon(drawable);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SingleIcon) && Intrinsics.areEqual(this.iconDrawable, ((SingleIcon) obj).iconDrawable);
    }

    public final Drawable getIconDrawable() {
        return this.iconDrawable;
    }

    public final int hashCode() {
        Drawable drawable = this.iconDrawable;
        if (drawable == null) {
            return 0;
        }
        return drawable.hashCode();
    }

    public String toString() {
        return "SingleIcon(iconDrawable=" + this.iconDrawable + ")";
    }
}
