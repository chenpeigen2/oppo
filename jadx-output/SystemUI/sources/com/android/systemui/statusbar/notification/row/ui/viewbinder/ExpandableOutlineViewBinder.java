package com.android.systemui.statusbar.notification.row.ui.viewbinder;

import com.android.systemui.statusbar.notification.row.ExpandableOutlineView;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.ExpandableOutlineViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ExpandableOutlineViewBinder {
    public static final ExpandableOutlineViewBinder INSTANCE = new ExpandableOutlineViewBinder();

    public final void bind(ExpandableOutlineViewModel expandableOutlineViewModel, ExpandableOutlineView expandableOutlineView) {
        ExpandableViewBinder.INSTANCE.bind(expandableOutlineViewModel, expandableOutlineView);
    }
}
