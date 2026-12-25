package com.android.systemui.statusbar.phone.fragment;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplus.transition.ShellContinuousTransitionController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class StatusBarVisibilityModel {
    public static final Companion Companion = new Companion();
    public final boolean showClock;
    public final boolean showNotificationIcons;
    public final boolean showPrimaryOngoingActivityChip;
    public final boolean showSecondaryOngoingActivityChip;
    public final boolean showSystemInfo;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final StatusBarVisibilityModel createDefaultModel() {
            return createModelFromFlags(0, 0);
        }

        public final StatusBarVisibilityModel createHiddenModel() {
            return new StatusBarVisibilityModel(false, false, false, false, false);
        }

        public final StatusBarVisibilityModel createModelFromFlags(int i, int i2) {
            boolean z;
            boolean z2;
            boolean z3 = false;
            boolean z4 = true;
            if ((8388608 & i) == 0) {
                z = false;
                z3 = true;
            } else {
                z = false;
            }
            if ((131072 & i) == 0) {
                z2 = true;
            } else {
                z2 = true;
                z4 = z;
            }
            int i3 = 67108864 & i;
            boolean z5 = z2;
            if (i3 != 0) {
                z2 = z;
            }
            boolean z6 = i3 == 0 ? z5 : z;
            if ((i & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) != 0 || (i2 & 2) != 0) {
                z5 = z;
            }
            return new StatusBarVisibilityModel(z3, z4, z2, z6, z5);
        }
    }

    public StatusBarVisibilityModel(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.showClock = z;
        this.showNotificationIcons = z2;
        this.showPrimaryOngoingActivityChip = z3;
        this.showSecondaryOngoingActivityChip = z4;
        this.showSystemInfo = z5;
    }

    public static final StatusBarVisibilityModel createDefaultModel() {
        return Companion.createDefaultModel();
    }

    public static final StatusBarVisibilityModel createHiddenModel() {
        return Companion.createHiddenModel();
    }

    public static final StatusBarVisibilityModel createModelFromFlags(int i, int i2) {
        return Companion.createModelFromFlags(i, i2);
    }

    public final StatusBarVisibilityModel copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return new StatusBarVisibilityModel(z, z2, z3, z4, z5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StatusBarVisibilityModel)) {
            return false;
        }
        StatusBarVisibilityModel statusBarVisibilityModel = (StatusBarVisibilityModel) obj;
        return this.showClock == statusBarVisibilityModel.showClock && this.showNotificationIcons == statusBarVisibilityModel.showNotificationIcons && this.showPrimaryOngoingActivityChip == statusBarVisibilityModel.showPrimaryOngoingActivityChip && this.showSecondaryOngoingActivityChip == statusBarVisibilityModel.showSecondaryOngoingActivityChip && this.showSystemInfo == statusBarVisibilityModel.showSystemInfo;
    }

    public final boolean getShowClock() {
        return this.showClock;
    }

    public final boolean getShowNotificationIcons() {
        return this.showNotificationIcons;
    }

    public final boolean getShowPrimaryOngoingActivityChip() {
        return this.showPrimaryOngoingActivityChip;
    }

    public final boolean getShowSecondaryOngoingActivityChip() {
        return this.showSecondaryOngoingActivityChip;
    }

    public final boolean getShowSystemInfo() {
        return this.showSystemInfo;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.showSystemInfo) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.showClock) * 31, 31, this.showNotificationIcons), 31, this.showPrimaryOngoingActivityChip), 31, this.showSecondaryOngoingActivityChip);
    }

    public final boolean isOngoingActivityStatusDifferentFrom(StatusBarVisibilityModel statusBarVisibilityModel) {
        return (this.showPrimaryOngoingActivityChip == statusBarVisibilityModel.showPrimaryOngoingActivityChip && this.showSecondaryOngoingActivityChip == statusBarVisibilityModel.showSecondaryOngoingActivityChip) ? false : true;
    }

    public String toString() {
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("StatusBarVisibilityModel(showClock: ", " showNotificationIcons:", " showPrimaryOngoingActivityChip:", this.showClock, this.showNotificationIcons);
        KeyguardLogger$$ExternalSyntheticOutline0.m(" showSecondaryOngoingActivityChip:", " showSystemInfo:", sbM, this.showPrimaryOngoingActivityChip, this.showSecondaryOngoingActivityChip);
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(" )", sbM, this.showSystemInfo);
    }
}
