package com.android.systemui.media.controls.shared.model;

import android.app.PendingIntent;
import android.graphics.drawable.Drawable;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.compose.gesture.NestedDraggableNode$detectDrags$2$$ExternalSyntheticOutline0;
import com.heytap.accessory.constant.AFConstants;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaDeviceData {
    public final boolean enabled;
    private final Drawable icon;
    public int iconResId;
    private Drawable iconWithoutTheme;
    private final String id;
    private final PendingIntent intent;
    private final CharSequence name;

    public /* synthetic */ MediaDeviceData(boolean z, Drawable drawable, CharSequence charSequence, PendingIntent pendingIntent, String str, int i, Drawable drawable2, int i2) {
        this(z, drawable, charSequence, (i2 & 8) != 0 ? null : pendingIntent, (i2 & 16) != 0 ? null : str, (i2 & 32) != 0 ? 0 : i, (i2 & 64) != 0 ? null : drawable2);
    }

    public final Drawable component2() {
        return this.icon;
    }

    public final CharSequence component3() {
        return this.name;
    }

    public final PendingIntent component4() {
        return this.intent;
    }

    public final String component5() {
        return this.id;
    }

    public final Drawable component7() {
        return this.iconWithoutTheme;
    }

    public final MediaDeviceData copy(boolean z, Drawable drawable, CharSequence charSequence, PendingIntent pendingIntent, String str, int i, Drawable drawable2) {
        return new MediaDeviceData(z, drawable, charSequence, pendingIntent, str, i, drawable2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaDeviceData)) {
            return false;
        }
        MediaDeviceData mediaDeviceData = (MediaDeviceData) obj;
        return this.enabled == mediaDeviceData.enabled && Intrinsics.areEqual(this.icon, mediaDeviceData.icon) && Intrinsics.areEqual(this.name, mediaDeviceData.name) && Intrinsics.areEqual(this.intent, mediaDeviceData.intent) && Intrinsics.areEqual(this.id, mediaDeviceData.id) && this.iconResId == mediaDeviceData.iconResId && Intrinsics.areEqual(this.iconWithoutTheme, mediaDeviceData.iconWithoutTheme);
    }

    public final boolean equalsWithoutIcon(MediaDeviceData mediaDeviceData) {
        return mediaDeviceData != null && this.enabled == mediaDeviceData.enabled && Intrinsics.areEqual(this.name, mediaDeviceData.name) && Intrinsics.areEqual(this.intent, mediaDeviceData.intent) && Intrinsics.areEqual(this.id, mediaDeviceData.id) && this.iconResId == mediaDeviceData.iconResId;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final Drawable getIcon() {
        return this.icon;
    }

    public final int getIconResId() {
        return this.iconResId;
    }

    public final Drawable getIconWithoutTheme() {
        return this.iconWithoutTheme;
    }

    public final String getId() {
        return this.id;
    }

    public final PendingIntent getIntent() {
        return this.intent;
    }

    public final CharSequence getName() {
        return this.name;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.enabled) * 31;
        Drawable drawable = this.icon;
        int iHashCode2 = (iHashCode + (drawable == null ? 0 : drawable.hashCode())) * 31;
        CharSequence charSequence = this.name;
        int iHashCode3 = (iHashCode2 + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        PendingIntent pendingIntent = this.intent;
        int iHashCode4 = (iHashCode3 + (pendingIntent == null ? 0 : pendingIntent.hashCode())) * 31;
        String str = this.id;
        int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.iconResId, (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31, 31);
        Drawable drawable2 = this.iconWithoutTheme;
        return iM + (drawable2 != null ? drawable2.hashCode() : 0);
    }

    public final void setIconResId(int i) {
        this.iconResId = i;
    }

    public final void setIconWithoutTheme(Drawable drawable) {
        this.iconWithoutTheme = drawable;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MediaDeviceData(");
        sb.append("enabled=" + this.enabled + ", ");
        sb.append("icon=" + this.icon + ", ");
        NestedDraggableNode$detectDrags$2$$ExternalSyntheticOutline0.m("name=", MediaDataKt.toSimpleInfo(this.name), ", ", sb);
        sb.append("intent=" + this.intent + ", ");
        NestedDraggableNode$detectDrags$2$$ExternalSyntheticOutline0.m("id=", MediaDataKt.toSimpleInfo(this.id), ", ", sb);
        sb.append("iconResId=" + this.iconResId);
        sb.append(")");
        return sb.toString();
    }

    public MediaDeviceData(boolean z, Drawable drawable, CharSequence charSequence, PendingIntent pendingIntent) {
        this(z, drawable, charSequence, pendingIntent, null, 0, null, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
    }

    public MediaDeviceData(boolean z, Drawable drawable, CharSequence charSequence, PendingIntent pendingIntent, String str) {
        this(z, drawable, charSequence, pendingIntent, str, 0, null, 96);
    }

    public MediaDeviceData(boolean z, Drawable drawable, CharSequence charSequence, PendingIntent pendingIntent, String str, int i) {
        this(z, drawable, charSequence, pendingIntent, str, i, null, 64);
    }

    public MediaDeviceData(boolean z, Drawable drawable, CharSequence charSequence, PendingIntent pendingIntent, String str, int i, Drawable drawable2) {
        this.enabled = z;
        this.icon = drawable;
        this.name = charSequence;
        this.intent = pendingIntent;
        this.id = str;
        this.iconResId = i;
        this.iconWithoutTheme = drawable2;
    }

    public MediaDeviceData(boolean z, Drawable drawable, CharSequence charSequence) {
        this(z, drawable, charSequence, null, null, 0, null, 120);
    }
}
