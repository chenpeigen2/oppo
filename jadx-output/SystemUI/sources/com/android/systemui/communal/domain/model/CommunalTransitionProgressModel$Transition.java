package com.android.systemui.communal.domain.model;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalTransitionProgressModel$Transition {
    public final float progress;

    public CommunalTransitionProgressModel$Transition(float f) {
        this.progress = f;
    }

    public final CommunalTransitionProgressModel$Transition copy(float f) {
        return new CommunalTransitionProgressModel$Transition(f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CommunalTransitionProgressModel$Transition) && Float.compare(this.progress, ((CommunalTransitionProgressModel$Transition) obj).progress) == 0;
    }

    public final float getProgress() {
        return this.progress;
    }

    public final int hashCode() {
        return Float.hashCode(this.progress);
    }

    public String toString() {
        return ListPopupWindow$$ExternalSyntheticOutline0.m(this.progress, "Transition(progress=", ")");
    }
}
