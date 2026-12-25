package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.animation.RowAnimationStateEx;
import com.android.systemui.statusbar.notification.row.ExpandableView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class OplusExpandableViewStateExKt {
    public static final RowAnimationStateEx getRowAnimationStateEx(ExpandableView expandableView) {
        OplusExpandableViewStateEx oplusExpandableViewStateEx = expandableView.getViewState().mExpandableViewStateEx;
        if (oplusExpandableViewStateEx != null) {
            return oplusExpandableViewStateEx.getRowAnimationStateEx();
        }
        return null;
    }
}
