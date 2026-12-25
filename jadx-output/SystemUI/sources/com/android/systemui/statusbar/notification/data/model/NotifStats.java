package com.android.systemui.statusbar.notification.data.model;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.settingslib.media.DynamicRouteAttributes$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotifStats {
    public static final Companion Companion = new Companion();
    private static final NotifStats empty = new NotifStats(false, false, false, false);
    public final boolean hasClearableAlertingNotifs;
    public final boolean hasClearableSilentNotifs;
    public final boolean hasNonClearableAlertingNotifs;
    public final boolean hasNonClearableSilentNotifs;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public static /* synthetic */ void getEmpty$annotations() {
        }

        public final NotifStats getEmpty() {
            return NotifStats.empty;
        }
    }

    public NotifStats(boolean z, boolean z2, boolean z3, boolean z4) {
        this.hasNonClearableAlertingNotifs = z;
        this.hasClearableAlertingNotifs = z2;
        this.hasNonClearableSilentNotifs = z3;
        this.hasClearableSilentNotifs = z4;
    }

    public static final NotifStats getEmpty() {
        return Companion.getEmpty();
    }

    public final NotifStats copy(boolean z, boolean z2, boolean z3, boolean z4) {
        return new NotifStats(z, z2, z3, z4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotifStats)) {
            return false;
        }
        NotifStats notifStats = (NotifStats) obj;
        return this.hasNonClearableAlertingNotifs == notifStats.hasNonClearableAlertingNotifs && this.hasClearableAlertingNotifs == notifStats.hasClearableAlertingNotifs && this.hasNonClearableSilentNotifs == notifStats.hasNonClearableSilentNotifs && this.hasClearableSilentNotifs == notifStats.hasClearableSilentNotifs;
    }

    public final boolean getHasClearableAlertingNotifs() {
        return this.hasClearableAlertingNotifs;
    }

    public final boolean getHasClearableSilentNotifs() {
        return this.hasClearableSilentNotifs;
    }

    public final boolean getHasNonClearableAlertingNotifs() {
        return this.hasNonClearableAlertingNotifs;
    }

    public final boolean getHasNonClearableSilentNotifs() {
        return this.hasNonClearableSilentNotifs;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.hasClearableSilentNotifs) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.hasNonClearableAlertingNotifs) * 31, 31, this.hasClearableAlertingNotifs), 31, this.hasNonClearableSilentNotifs);
    }

    public String toString() {
        return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", hasClearableSilentNotifs=", ")", TextFieldImplKt$$ExternalSyntheticOutline0.m("NotifStats(hasNonClearableAlertingNotifs=", ", hasClearableAlertingNotifs=", ", hasNonClearableSilentNotifs=", this.hasNonClearableAlertingNotifs, this.hasClearableAlertingNotifs), this.hasNonClearableSilentNotifs, this.hasClearableSilentNotifs);
    }
}
