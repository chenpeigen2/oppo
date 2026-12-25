package com.android.systemui.statusbar;

import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import java.util.Comparator;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class StatusBarStateControllerImpl$$ExternalSyntheticLambda0 implements Predicate {
    public /* synthetic */ StatusBarStateController.StateListener f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        StatusBarStateController.StateListener stateListener = this.f$0;
        Comparator comparator = StatusBarStateControllerImpl.sComparator;
        return ((SysuiStatusBarStateController.RankedListener) obj).mListener.equals(stateListener);
    }
}
