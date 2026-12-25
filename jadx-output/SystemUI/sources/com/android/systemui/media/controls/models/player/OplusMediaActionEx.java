package com.android.systemui.media.controls.models.player;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusMediaActionEx {
    public final boolean enabled;
    private final Boolean hasHeartFromRating;
    private final Icon icon;
    private final Drawable iconForAod;
    private final String intentUriKey;
    public boolean isActivityAction;
    public boolean isStandardAction;
    private final Uri uri;

    public /* synthetic */ OplusMediaActionEx(boolean z, Icon icon, Drawable drawable, Uri uri, boolean z2, Boolean bool, boolean z3, String str, int i) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? null : icon, (i & 4) != 0 ? null : drawable, (i & 8) != 0 ? null : uri, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? null : bool, (i & 64) != 0 ? false : z3, (i & 128) != 0 ? null : str);
    }

    public final Icon component2() {
        return this.icon;
    }

    public final Drawable component3() {
        return this.iconForAod;
    }

    public final Uri component4() {
        return this.uri;
    }

    public final Boolean component6() {
        return this.hasHeartFromRating;
    }

    public final String component8() {
        return this.intentUriKey;
    }

    public final OplusMediaActionEx copy(boolean z, Icon icon, Drawable drawable, Uri uri, boolean z2, Boolean bool, boolean z3, String str) {
        return new OplusMediaActionEx(z, icon, drawable, uri, z2, bool, z3, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OplusMediaActionEx)) {
            return false;
        }
        OplusMediaActionEx oplusMediaActionEx = (OplusMediaActionEx) obj;
        return this.enabled == oplusMediaActionEx.enabled && Intrinsics.areEqual(this.icon, oplusMediaActionEx.icon) && Intrinsics.areEqual(this.iconForAod, oplusMediaActionEx.iconForAod) && Intrinsics.areEqual(this.uri, oplusMediaActionEx.uri) && this.isActivityAction == oplusMediaActionEx.isActivityAction && Intrinsics.areEqual(this.hasHeartFromRating, oplusMediaActionEx.hasHeartFromRating) && this.isStandardAction == oplusMediaActionEx.isStandardAction && Intrinsics.areEqual(this.intentUriKey, oplusMediaActionEx.intentUriKey);
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final Boolean getHasHeartFromRating() {
        return this.hasHeartFromRating;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final Drawable getIconForAod() {
        return this.iconForAod;
    }

    public final String getIntentUriKey() {
        return this.intentUriKey;
    }

    public final Uri getUri() {
        return this.uri;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.enabled) * 31;
        Icon icon = this.icon;
        int iHashCode2 = (iHashCode + (icon == null ? 0 : icon.hashCode())) * 31;
        Drawable drawable = this.iconForAod;
        int iHashCode3 = (iHashCode2 + (drawable == null ? 0 : drawable.hashCode())) * 31;
        Uri uri = this.uri;
        int iM = ChangeSize$$ExternalSyntheticOutline0.m((iHashCode3 + (uri == null ? 0 : uri.hashCode())) * 31, 31, this.isActivityAction);
        Boolean bool = this.hasHeartFromRating;
        int iM2 = ChangeSize$$ExternalSyntheticOutline0.m((iM + (bool == null ? 0 : bool.hashCode())) * 31, 31, this.isStandardAction);
        String str = this.intentUriKey;
        return iM2 + (str != null ? str.hashCode() : 0);
    }

    public final void setActivityAction(boolean z) {
        this.isActivityAction = z;
    }

    public final void setStandardAction(boolean z) {
        this.isStandardAction = z;
    }

    public String toString() {
        return "OplusMediaActionEx(enabled=" + this.enabled + ", icon=" + this.icon + ", iconForAod=" + this.iconForAod + ", uri=" + this.uri + ", isActivityAction=" + this.isActivityAction + ", hasHeartFromRating=" + this.hasHeartFromRating + ", isStandardAction=" + this.isStandardAction + ", intentUriKey=" + this.intentUriKey + ")";
    }

    public OplusMediaActionEx(boolean z, Icon icon, Drawable drawable, Uri uri, boolean z2, Boolean bool, boolean z3, String str) {
        this.enabled = z;
        this.icon = icon;
        this.iconForAod = drawable;
        this.uri = uri;
        this.isActivityAction = z2;
        this.hasHeartFromRating = bool;
        this.isStandardAction = z3;
        this.intentUriKey = str;
    }
}
