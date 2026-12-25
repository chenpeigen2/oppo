package com.android.systemui.plugins.cuebar;

import android.graphics.drawable.Drawable;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.annotations.ProvidesInterface;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ProvidesInterface(version = 1)
/* loaded from: classes6.dex */
public final class IconModel {
    public static final int VERSION = 1;
    private final String iconId;
    private final Drawable large;
    private final Drawable small;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public IconModel(Drawable drawable, Drawable drawable2, String str) {
        this.small = drawable;
        this.large = drawable2;
        this.iconId = str;
    }

    public static /* synthetic */ IconModel copy$default(IconModel iconModel, Drawable drawable, Drawable drawable2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            drawable = iconModel.small;
        }
        if ((i & 2) != 0) {
            drawable2 = iconModel.large;
        }
        if ((i & 4) != 0) {
            str = iconModel.iconId;
        }
        return iconModel.copy(drawable, drawable2, str);
    }

    public final Drawable component1() {
        return this.small;
    }

    public final Drawable component2() {
        return this.large;
    }

    public final String component3() {
        return this.iconId;
    }

    public final IconModel copy(Drawable drawable, Drawable drawable2, String str) {
        return new IconModel(drawable, drawable2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IconModel)) {
            return false;
        }
        IconModel iconModel = (IconModel) obj;
        return Intrinsics.areEqual(this.small, iconModel.small) && Intrinsics.areEqual(this.large, iconModel.large) && Intrinsics.areEqual(this.iconId, iconModel.iconId);
    }

    public final String getIconId() {
        return this.iconId;
    }

    public final Drawable getLarge() {
        return this.large;
    }

    public final Drawable getSmall() {
        return this.small;
    }

    public int hashCode() {
        return this.iconId.hashCode() + ((this.large.hashCode() + (this.small.hashCode() * 31)) * 31);
    }

    public String toString() {
        Drawable drawable = this.small;
        Drawable drawable2 = this.large;
        String str = this.iconId;
        StringBuilder sb = new StringBuilder("IconModel(small=");
        sb.append(drawable);
        sb.append(", large=");
        sb.append(drawable2);
        sb.append(", iconId=");
        return DebugInfo$$ExternalSyntheticOutline0.m(sb, str, ")");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
