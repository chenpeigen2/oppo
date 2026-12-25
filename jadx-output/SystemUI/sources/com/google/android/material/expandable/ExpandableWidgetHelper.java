package com.google.android.material.expandable;

import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ExpandableWidgetHelper {
    public boolean expanded;
    public int expandedComponentIdHint;
    public FloatingActionButton widget;

    public int getExpandedComponentIdHint() {
        return this.expandedComponentIdHint;
    }

    public boolean setExpanded(boolean z) {
        if (this.expanded == z) {
            return false;
        }
        this.expanded = z;
        FloatingActionButton floatingActionButton = this.widget;
        ViewParent parent = floatingActionButton.getParent();
        if (!(parent instanceof CoordinatorLayout)) {
            return true;
        }
        ((CoordinatorLayout) parent).dispatchDependentViewsChanged(floatingActionButton);
        return true;
    }

    public void setExpandedComponentIdHint(int i) {
        this.expandedComponentIdHint = i;
    }
}
