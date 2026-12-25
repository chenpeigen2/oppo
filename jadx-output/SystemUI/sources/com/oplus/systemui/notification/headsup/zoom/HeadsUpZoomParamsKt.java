package com.oplus.systemui.notification.headsup.zoom;

import android.widget.ImageView;
import com.android.systemui.statusbar.notification.animation.RowAnimationStateEx;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class HeadsUpZoomParamsKt {
    public static final RowAnimationStateEx getRowAnimationStateEx(ExpandableView expandableView) {
        OplusExpandableViewStateEx oplusExpandableViewStateEx = expandableView.getViewState().mExpandableViewStateEx;
        if (oplusExpandableViewStateEx != null) {
            return oplusExpandableViewStateEx.getRowAnimationStateEx();
        }
        return null;
    }

    public static final boolean isSupportZoom(ExpandableNotificationRow expandableNotificationRow) {
        ImageView dragView = expandableNotificationRow.mRowEx.getDragView();
        return dragView != null && dragView.getVisibility() == 0;
    }
}
