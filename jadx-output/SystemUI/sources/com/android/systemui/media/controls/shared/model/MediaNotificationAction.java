package com.android.systemui.media.controls.shared.model;

import android.app.PendingIntent;
import android.graphics.drawable.Drawable;
import com.android.systemui.media.controls.models.player.OplusMediaActionEx;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaNotificationAction {
    private final PendingIntent actionIntent;
    private final CharSequence contentDescription;
    private final Drawable icon;
    public final boolean isAuthenticationRequired;
    private final OplusMediaActionEx mediaActionEx;

    public MediaNotificationAction(boolean z, PendingIntent pendingIntent, Drawable drawable, CharSequence charSequence, OplusMediaActionEx oplusMediaActionEx) {
        this.isAuthenticationRequired = z;
        this.actionIntent = pendingIntent;
        this.icon = drawable;
        this.contentDescription = charSequence;
        this.mediaActionEx = oplusMediaActionEx;
    }

    public final PendingIntent component2() {
        return this.actionIntent;
    }

    public final Drawable component3() {
        return this.icon;
    }

    public final CharSequence component4() {
        return this.contentDescription;
    }

    public final OplusMediaActionEx component5() {
        return this.mediaActionEx;
    }

    public final MediaNotificationAction copy(boolean z, PendingIntent pendingIntent, Drawable drawable, CharSequence charSequence, OplusMediaActionEx oplusMediaActionEx) {
        return new MediaNotificationAction(z, pendingIntent, drawable, charSequence, oplusMediaActionEx);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaNotificationAction)) {
            return false;
        }
        MediaNotificationAction mediaNotificationAction = (MediaNotificationAction) obj;
        return this.isAuthenticationRequired == mediaNotificationAction.isAuthenticationRequired && Intrinsics.areEqual(this.actionIntent, mediaNotificationAction.actionIntent) && Intrinsics.areEqual(this.icon, mediaNotificationAction.icon) && Intrinsics.areEqual(this.contentDescription, mediaNotificationAction.contentDescription) && Intrinsics.areEqual(this.mediaActionEx, mediaNotificationAction.mediaActionEx);
    }

    public final PendingIntent getActionIntent() {
        return this.actionIntent;
    }

    public final CharSequence getContentDescription() {
        return this.contentDescription;
    }

    public final Drawable getIcon() {
        return this.icon;
    }

    public final OplusMediaActionEx getMediaActionEx() {
        return this.mediaActionEx;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.isAuthenticationRequired) * 31;
        PendingIntent pendingIntent = this.actionIntent;
        int iHashCode2 = (iHashCode + (pendingIntent == null ? 0 : pendingIntent.hashCode())) * 31;
        Drawable drawable = this.icon;
        int iHashCode3 = (iHashCode2 + (drawable == null ? 0 : drawable.hashCode())) * 31;
        CharSequence charSequence = this.contentDescription;
        return this.mediaActionEx.hashCode() + ((iHashCode3 + (charSequence != null ? charSequence.hashCode() : 0)) * 31);
    }

    public String toString() {
        PendingIntent pendingIntent = this.actionIntent;
        Drawable drawable = this.icon;
        CharSequence charSequence = this.contentDescription;
        return "MediaNotificationAction(isAuthenticationRequired=" + this.isAuthenticationRequired + ", actionIntent=" + pendingIntent + ", icon=" + drawable + ", contentDescription=" + ((Object) charSequence) + ", mediaActionEx=" + this.mediaActionEx + ")";
    }
}
