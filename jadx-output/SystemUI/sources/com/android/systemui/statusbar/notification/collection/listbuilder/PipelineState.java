package com.android.systemui.statusbar.notification.collection.listbuilder;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.wm.shell.pip.PipTransitionState$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PipelineState {
    public int mState;

    public static String getStateName(int i) {
        switch (i) {
            case 0:
                return "STATE_IDLE";
            case 1:
                return "STATE_BUILD_STARTED";
            case 2:
                return "STATE_RESETTING";
            case 3:
                return "STATE_PRE_GROUP_FILTERING";
            case 4:
                return "STATE_GROUPING";
            case 5:
                return "STATE_TRANSFORMING";
            case 6:
                return "STATE_GROUP_STABILIZING";
            case 7:
                return "STATE_SORTING";
            case 8:
                return "STATE_FINALIZE_FILTERING";
            case 9:
                return "STATE_FINALIZING";
            default:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(i, "STATE:");
        }
    }

    public int getState() {
        return this.mState;
    }

    public final void incrementTo(int i) {
        if (this.mState == i - 1) {
            this.mState = i;
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1(Fragment$5$$ExternalSyntheticOutline0.m(new StringBuilder("Cannot increment from state "), this.mState, i, " to state "));
        }
    }

    public final void requireState() {
        if (this.mState == 0) {
            return;
        }
        PipTransitionState$$ExternalSyntheticBUOutline0.m(this.mState, "Required state is <0 but actual state is ");
    }

    public void setState(int i) {
        this.mState = i;
    }

    public String getStateName() {
        return getStateName(this.mState);
    }
}
