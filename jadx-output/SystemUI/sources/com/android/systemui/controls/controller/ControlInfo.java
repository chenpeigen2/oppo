package com.android.systemui.controls.controller;

import android.service.controls.Control;
import com.android.systemui.accessibility.keygesture.shared.model.KeyGestureConfirmInfo$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlInfo {
    public static final Companion Companion = new Companion();
    private static final String SEPARATOR = ":";
    private final String controlId;
    private final CharSequence controlSubtitle;
    private final CharSequence controlTitle;
    public final int deviceType;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final ControlInfo fromControl(Control control) {
            return new ControlInfo(control.getControlId(), control.getTitle(), control.getSubtitle(), control.getDeviceType());
        }
    }

    public ControlInfo(String str, CharSequence charSequence, CharSequence charSequence2, int i) {
        this.controlId = str;
        this.controlTitle = charSequence;
        this.controlSubtitle = charSequence2;
        this.deviceType = i;
    }

    public final String component1() {
        return this.controlId;
    }

    public final CharSequence component2() {
        return this.controlTitle;
    }

    public final CharSequence component3() {
        return this.controlSubtitle;
    }

    public final ControlInfo copy(String str, CharSequence charSequence, CharSequence charSequence2, int i) {
        return new ControlInfo(str, charSequence, charSequence2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ControlInfo)) {
            return false;
        }
        ControlInfo controlInfo = (ControlInfo) obj;
        return Intrinsics.areEqual(this.controlId, controlInfo.controlId) && Intrinsics.areEqual(this.controlTitle, controlInfo.controlTitle) && Intrinsics.areEqual(this.controlSubtitle, controlInfo.controlSubtitle) && this.deviceType == controlInfo.deviceType;
    }

    public final String getControlId() {
        return this.controlId;
    }

    public final CharSequence getControlSubtitle() {
        return this.controlSubtitle;
    }

    public final CharSequence getControlTitle() {
        return this.controlTitle;
    }

    public final int getDeviceType() {
        return this.deviceType;
    }

    public final int hashCode() {
        return Integer.hashCode(this.deviceType) + KeyGestureConfirmInfo$$ExternalSyntheticOutline0.m(this.controlSubtitle, KeyGestureConfirmInfo$$ExternalSyntheticOutline0.m(this.controlTitle, this.controlId.hashCode() * 31, 31), 31);
    }

    public String toString() {
        return ":" + this.controlId + ":" + ((Object) this.controlTitle) + ":" + this.deviceType;
    }
}
