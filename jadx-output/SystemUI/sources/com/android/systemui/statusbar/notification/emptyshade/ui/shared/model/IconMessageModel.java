package com.android.systemui.statusbar.notification.emptyshade.ui.shared.model;

import com.android.systemui.common.shared.model.Icon;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class IconMessageModel {
    private final Icon icon;
    private final String message;

    public IconMessageModel(Icon icon, String str) {
        this.icon = icon;
        this.message = str;
    }

    public final Icon component1() {
        return this.icon;
    }

    public final String component2() {
        return this.message;
    }

    public final IconMessageModel copy(Icon icon, String str) {
        return new IconMessageModel(icon, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IconMessageModel)) {
            return false;
        }
        IconMessageModel iconMessageModel = (IconMessageModel) obj;
        return Intrinsics.areEqual(this.icon, iconMessageModel.icon) && Intrinsics.areEqual(this.message, iconMessageModel.message);
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final String getMessage() {
        return this.message;
    }

    public final int hashCode() {
        return this.message.hashCode() + (this.icon.hashCode() * 31);
    }

    public String toString() {
        return "IconMessageModel(icon=" + this.icon + ", message=" + this.message + ")";
    }
}
