package com.android.systemui.media.taptotransfer.common;

import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.shared.model.TintedIcon;
import com.android.systemui.media.taptotransfer.common.MediaTttIcon;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class IconInfo {
    private final ContentDescription contentDescription;
    private final MediaTttIcon icon;
    public final boolean isAppIcon;
    private final Integer tint;

    public IconInfo(ContentDescription contentDescription, MediaTttIcon mediaTttIcon, Integer num, boolean z) {
        this.contentDescription = contentDescription;
        this.icon = mediaTttIcon;
        this.tint = num;
        this.isAppIcon = z;
    }

    public static /* synthetic */ IconInfo copy$default(IconInfo iconInfo, ContentDescription.Loaded loaded, MediaTttIcon.Loaded loaded2, int i) {
        ContentDescription contentDescription = loaded;
        if ((i & 1) != 0) {
            contentDescription = iconInfo.contentDescription;
        }
        MediaTttIcon mediaTttIcon = loaded2;
        if ((i & 2) != 0) {
            mediaTttIcon = iconInfo.icon;
        }
        return iconInfo.copy(contentDescription, mediaTttIcon, iconInfo.tint, (i & 8) != 0 ? iconInfo.isAppIcon : true);
    }

    public final ContentDescription component1() {
        return this.contentDescription;
    }

    public final MediaTttIcon component2() {
        return this.icon;
    }

    public final Integer component3() {
        return this.tint;
    }

    public final IconInfo copy(ContentDescription contentDescription, MediaTttIcon mediaTttIcon, Integer num, boolean z) {
        return new IconInfo(contentDescription, mediaTttIcon, num, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IconInfo)) {
            return false;
        }
        IconInfo iconInfo = (IconInfo) obj;
        return Intrinsics.areEqual(this.contentDescription, iconInfo.contentDescription) && Intrinsics.areEqual(this.icon, iconInfo.icon) && Intrinsics.areEqual(this.tint, iconInfo.tint) && this.isAppIcon == iconInfo.isAppIcon;
    }

    public final ContentDescription getContentDescription() {
        return this.contentDescription;
    }

    public final MediaTttIcon getIcon() {
        return this.icon;
    }

    public final Integer getTint() {
        return this.tint;
    }

    public final int hashCode() {
        int iHashCode = (this.icon.hashCode() + (this.contentDescription.hashCode() * 31)) * 31;
        Integer num = this.tint;
        return Boolean.hashCode(this.isAppIcon) + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31);
    }

    public String toString() {
        return "IconInfo(contentDescription=" + this.contentDescription + ", icon=" + this.icon + ", tint=" + this.tint + ", isAppIcon=" + this.isAppIcon + ")";
    }

    public final TintedIcon toTintedIcon() {
        Icon resource;
        MediaTttIcon mediaTttIcon = this.icon;
        if (mediaTttIcon instanceof MediaTttIcon.Loaded) {
            resource = new Icon.Loaded(((MediaTttIcon.Loaded) mediaTttIcon).getDrawable(), this.contentDescription, (Integer) null, 12);
        } else {
            if (!(mediaTttIcon instanceof MediaTttIcon.Resource)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            resource = new Icon.Resource(((MediaTttIcon.Resource) mediaTttIcon).getRes(), this.contentDescription);
        }
        return new TintedIcon(resource, this.tint);
    }
}
