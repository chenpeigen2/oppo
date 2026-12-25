package com.android.settingslib.widget;

import android.graphics.drawable.Drawable;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ListDialogItemInfo {
    private final Drawable icon;
    private final String id;
    private final String summary;
    private final String title;

    public ListDialogItemInfo(String str, String str2, String str3, Drawable drawable) {
        this.id = str;
        this.title = str2;
        this.summary = str3;
        this.icon = drawable;
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.summary;
    }

    public final Drawable component4() {
        return this.icon;
    }

    public final ListDialogItemInfo copy(String str, String str2, String str3, Drawable drawable) {
        return new ListDialogItemInfo(str, str2, str3, drawable);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ListDialogItemInfo)) {
            return false;
        }
        ListDialogItemInfo listDialogItemInfo = (ListDialogItemInfo) obj;
        return Intrinsics.areEqual(this.id, listDialogItemInfo.id) && Intrinsics.areEqual(this.title, listDialogItemInfo.title) && Intrinsics.areEqual(this.summary, listDialogItemInfo.summary) && Intrinsics.areEqual(this.icon, listDialogItemInfo.icon);
    }

    public final Drawable getIcon() {
        return this.icon;
    }

    public final String getId() {
        return this.id;
    }

    public final String getSummary() {
        return this.summary;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.title);
        String str = this.summary;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        Drawable drawable = this.icon;
        return iHashCode + (drawable != null ? drawable.hashCode() : 0);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.title;
        String str3 = this.summary;
        Drawable drawable = this.icon;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("ListDialogItemInfo(id=", str, ", title=", str2, ", summary=");
        sbM.append(str3);
        sbM.append(", icon=");
        sbM.append(drawable);
        sbM.append(")");
        return sbM.toString();
    }
}
