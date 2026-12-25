package com.android.systemui.screencapture.common.domain.model;

import android.view.Display;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureDisplay implements TargetModel {
    public final int displayId;
    private final CharSequence label;
    private final String traceTag;

    public ScreenCaptureDisplay(int i, CharSequence charSequence) {
        this.displayId = i;
        this.label = charSequence;
        this.traceTag = ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Display(", ")");
    }

    public final CharSequence component2() {
        return this.label;
    }

    public final ScreenCaptureDisplay copy(int i, CharSequence charSequence) {
        return new ScreenCaptureDisplay(i, charSequence);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScreenCaptureDisplay)) {
            return false;
        }
        ScreenCaptureDisplay screenCaptureDisplay = (ScreenCaptureDisplay) obj;
        return this.displayId == screenCaptureDisplay.displayId && Intrinsics.areEqual(this.label, screenCaptureDisplay.label);
    }

    public final int getDisplayId() {
        return this.displayId;
    }

    public final CharSequence getLabel() {
        return this.label;
    }

    @Override // com.android.systemui.screencapture.common.domain.model.TargetModel
    public String getTraceTag() {
        return this.traceTag;
    }

    public final int hashCode() {
        return this.label.hashCode() + (Integer.hashCode(this.displayId) * 31);
    }

    public String toString() {
        return "ScreenCaptureDisplay(displayId=" + this.displayId + ", label=" + ((Object) this.label) + ")";
    }

    public ScreenCaptureDisplay(Display display) {
        this(display.getDisplayId(), display.getName());
    }
}
