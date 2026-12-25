package com.android.systemui.media.controls.shared.model;

import android.graphics.drawable.Drawable;
import com.android.compose.gesture.NestedDraggableNode$detectDrags$2$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.models.player.OplusMediaActionEx;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaAction {
    private Runnable action;
    private Drawable background;
    private CharSequence contentDescription;
    private Drawable icon;
    private final OplusMediaActionEx mediaActionEx;
    private final Integer rebindId;

    public /* synthetic */ MediaAction(Drawable drawable, Runnable runnable, CharSequence charSequence, Drawable drawable2, Integer num, OplusMediaActionEx oplusMediaActionEx, int i) {
        this(drawable, runnable, charSequence, drawable2, (i & 16) != 0 ? null : num, (i & 32) != 0 ? new OplusMediaActionEx(false, null, null, null, false, null, false, null, 255) : oplusMediaActionEx);
    }

    public final Drawable component1() {
        return this.icon;
    }

    public final Runnable component2() {
        return this.action;
    }

    public final CharSequence component3() {
        return this.contentDescription;
    }

    public final Drawable component4() {
        return this.background;
    }

    public final Integer component5() {
        return this.rebindId;
    }

    public final OplusMediaActionEx component6() {
        return this.mediaActionEx;
    }

    public final MediaAction copy(Drawable drawable, Runnable runnable, CharSequence charSequence, Drawable drawable2, Integer num, OplusMediaActionEx oplusMediaActionEx) {
        return new MediaAction(drawable, runnable, charSequence, drawable2, num, oplusMediaActionEx);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaAction)) {
            return false;
        }
        MediaAction mediaAction = (MediaAction) obj;
        return Intrinsics.areEqual(this.icon, mediaAction.icon) && Intrinsics.areEqual(this.action, mediaAction.action) && Intrinsics.areEqual(this.contentDescription, mediaAction.contentDescription) && Intrinsics.areEqual(this.background, mediaAction.background) && Intrinsics.areEqual(this.rebindId, mediaAction.rebindId) && Intrinsics.areEqual(this.mediaActionEx, mediaAction.mediaActionEx);
    }

    public final Runnable getAction() {
        return this.action;
    }

    public final Drawable getBackground() {
        return this.background;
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

    public final Integer getRebindId() {
        return this.rebindId;
    }

    public final int hashCode() {
        Drawable drawable = this.icon;
        int iHashCode = (drawable == null ? 0 : drawable.hashCode()) * 31;
        Runnable runnable = this.action;
        int iHashCode2 = (iHashCode + (runnable == null ? 0 : runnable.hashCode())) * 31;
        CharSequence charSequence = this.contentDescription;
        int iHashCode3 = (iHashCode2 + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        Drawable drawable2 = this.background;
        int iHashCode4 = (iHashCode3 + (drawable2 == null ? 0 : drawable2.hashCode())) * 31;
        Integer num = this.rebindId;
        return this.mediaActionEx.hashCode() + ((iHashCode4 + (num != null ? num.hashCode() : 0)) * 31);
    }

    public final void setAction(Runnable runnable) {
        this.action = runnable;
    }

    public final void setBackground(Drawable drawable) {
        this.background = drawable;
    }

    public final void setContentDescription(CharSequence charSequence) {
        this.contentDescription = charSequence;
    }

    public final void setIcon(Drawable drawable) {
        this.icon = drawable;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MediaAction(");
        sb.append("icon=" + this.icon + ", ");
        sb.append("action=" + this.action + ", ");
        NestedDraggableNode$detectDrags$2$$ExternalSyntheticOutline0.m("contentDescription=", MediaDataKt.toSimpleInfo(this.contentDescription), ", ", sb);
        sb.append("background=" + this.background + ", ");
        sb.append("rebindId=" + this.rebindId + ", ");
        sb.append("mediaActionEx=" + this.mediaActionEx);
        sb.append(")");
        return sb.toString();
    }

    public MediaAction(Drawable drawable, Runnable runnable, CharSequence charSequence, Drawable drawable2, Integer num, OplusMediaActionEx oplusMediaActionEx) {
        this.icon = drawable;
        this.action = runnable;
        this.contentDescription = charSequence;
        this.background = drawable2;
        this.rebindId = num;
        this.mediaActionEx = oplusMediaActionEx;
    }
}
