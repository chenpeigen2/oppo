package com.android.systemui.statusbar;

import com.android.systemui.CoreStartable;
import com.android.systemui.plugins.statusbar.StatusBarStateController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public interface SysuiStatusBarStateController extends StatusBarStateController, CoreStartable {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class RankedListener {
        public StatusBarStateController.StateListener mListener;
        public int mRank;
    }

    int getCurrentOrUpcomingState();

    float getInterpolatedDozeAmount();

    boolean setIsDozing(boolean z);

    boolean setIsDreaming(boolean z);

    void setKeepStayOnKeyguard(boolean z);

    void setKeyguardRequested(boolean z);

    void setLeaveOpenOnKeyguardHide(boolean z);

    void setLeaveOpenOnKeyguardHideForQS(boolean z);

    void setPulsing(boolean z);

    void setSkipActionDueToUserSwitch(boolean z);

    default boolean setState(int i) {
        return ((StatusBarStateControllerImpl) this).setState(i, false);
    }

    void setUpcomingState(int i);
}
