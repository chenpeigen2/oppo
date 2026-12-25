package com.android.systemui.statusbar.notification.headsup;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HeadsUpAnimationEvent {
    public final boolean hasStatusBarChip;
    public final boolean isHeadsUpAppearance;
    private final ExpandableNotificationRow row;

    public HeadsUpAnimationEvent(ExpandableNotificationRow expandableNotificationRow, boolean z, boolean z2) {
        this.row = expandableNotificationRow;
        this.isHeadsUpAppearance = z;
        this.hasStatusBarChip = z2;
    }

    public final ExpandableNotificationRow component1() {
        return this.row;
    }

    public final HeadsUpAnimationEvent copy(ExpandableNotificationRow expandableNotificationRow, boolean z, boolean z2) {
        return new HeadsUpAnimationEvent(expandableNotificationRow, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HeadsUpAnimationEvent)) {
            return false;
        }
        HeadsUpAnimationEvent headsUpAnimationEvent = (HeadsUpAnimationEvent) obj;
        return Intrinsics.areEqual(this.row, headsUpAnimationEvent.row) && this.isHeadsUpAppearance == headsUpAnimationEvent.isHeadsUpAppearance && this.hasStatusBarChip == headsUpAnimationEvent.hasStatusBarChip;
    }

    public final boolean getHasStatusBarChip() {
        return this.hasStatusBarChip;
    }

    public final ExpandableNotificationRow getRow() {
        return this.row;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.hasStatusBarChip) + ChangeSize$$ExternalSyntheticOutline0.m(this.row.hashCode() * 31, 31, this.isHeadsUpAppearance);
    }

    public String toString() {
        ExpandableNotificationRow expandableNotificationRow = this.row;
        StringBuilder sb = new StringBuilder("HeadsUpAnimationEvent(row=");
        sb.append(expandableNotificationRow);
        sb.append(", isHeadsUpAppearance=");
        sb.append(this.isHeadsUpAppearance);
        sb.append(", hasStatusBarChip=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, this.hasStatusBarChip);
    }
}
