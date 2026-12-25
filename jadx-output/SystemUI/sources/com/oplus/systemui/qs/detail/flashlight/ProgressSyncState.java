package com.oplus.systemui.qs.detail.flashlight;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ProgressSyncState {
    public final float horizontalProgress;
    private final ProgressRenderMode renderMode;
    public final float verticalProgress;

    public ProgressSyncState(float f, float f2, ProgressRenderMode progressRenderMode) {
        this.horizontalProgress = f;
        this.verticalProgress = f2;
        this.renderMode = progressRenderMode;
    }

    public final ProgressRenderMode component3() {
        return this.renderMode;
    }

    public final ProgressSyncState copy(float f, float f2, ProgressRenderMode progressRenderMode) {
        return new ProgressSyncState(f, f2, progressRenderMode);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProgressSyncState)) {
            return false;
        }
        ProgressSyncState progressSyncState = (ProgressSyncState) obj;
        return Float.compare(this.horizontalProgress, progressSyncState.horizontalProgress) == 0 && Float.compare(this.verticalProgress, progressSyncState.verticalProgress) == 0 && Intrinsics.areEqual(this.renderMode, progressSyncState.renderMode);
    }

    public final float getHorizontalProgress() {
        return this.horizontalProgress;
    }

    public final ProgressRenderMode getRenderMode() {
        return this.renderMode;
    }

    public final float getVerticalProgress() {
        return this.verticalProgress;
    }

    public final int hashCode() {
        return this.renderMode.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.verticalProgress, Float.hashCode(this.horizontalProgress) * 31, 31);
    }

    public String toString() {
        ProgressRenderMode progressRenderMode = this.renderMode;
        StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("ProgressSyncState(horizontalProgress=", this.horizontalProgress, ", verticalProgress=", this.verticalProgress, ", renderMode=");
        sbM.append(progressRenderMode);
        sbM.append(")");
        return sbM.toString();
    }
}
