package com.android.systemui.statusbar.policy;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ShouldShowForDisplay {
    public final int displayId;
    public final boolean isMainDisplay;
    public final boolean showDate;
    public final boolean showDynamic;
    public final boolean showNotify;
    public final boolean showPanel;
    public final boolean showPrivacy;
    public final boolean showPrompt;
    public final boolean showSeedling;
    public final boolean showStatusBarChip;

    public ShouldShowForDisplay(int i) {
        this.displayId = i;
        boolean z = i == 0;
        this.isMainDisplay = z;
        this.showDate = z;
        this.showPrompt = z;
        this.showNotify = z;
        this.showSeedling = z;
        this.showPrivacy = z;
        this.showDynamic = z;
        this.showPanel = z;
        this.showStatusBarChip = z;
    }

    public final ShouldShowForDisplay copy(int i) {
        return new ShouldShowForDisplay(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ShouldShowForDisplay) && this.displayId == ((ShouldShowForDisplay) obj).displayId;
    }

    public final int getDisplayId() {
        return this.displayId;
    }

    public final boolean getShowClock() {
        return true;
    }

    public final boolean getShowDate() {
        return this.showDate;
    }

    public final boolean getShowDynamic() {
        return this.showDynamic;
    }

    public final boolean getShowNotify() {
        return this.showNotify;
    }

    public final boolean getShowPanel() {
        return this.showPanel;
    }

    public final boolean getShowPrivacy() {
        return this.showPrivacy;
    }

    public final boolean getShowPrompt() {
        return this.showPrompt;
    }

    public final boolean getShowSeedling() {
        return this.showSeedling;
    }

    public final boolean getShowStatusBarChip() {
        return this.showStatusBarChip;
    }

    public final boolean getShowSystemIcons() {
        return true;
    }

    public final int hashCode() {
        return Integer.hashCode(this.displayId);
    }

    public String toString() {
        return ActionsConstraints$$ExternalSyntheticOutline0.m(this.displayId, "ShouldShowForDisplay(displayId=", ")");
    }
}
