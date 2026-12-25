package com.android.systemui.globalactions;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.helper.widget.Flow;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.HardwareBgDrawable;
import com.android.systemui.R;
import java.util.HashSet;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class GlobalActionsLayoutLite extends GlobalActionsLayout {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final Set mCurrentIds;
    public View mLastView;

    public GlobalActionsLayoutLite(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mCurrentIds = new HashSet();
        setOnClickListener(new GlobalActionsLayoutLite$$ExternalSyntheticLambda0());
    }

    @Override // com.android.systemui.globalactions.GlobalActionsLayout
    public final void addToListView(View view, boolean z) {
        super.addToListView(view, z);
        if (view.getId() == -1 || this.mCurrentIds.contains(Integer.valueOf(view.getId()))) {
            view.setId(View.generateViewId());
        }
        this.mCurrentIds.add(Integer.valueOf(view.getId()));
        ((Flow) findViewById(R.id.list_flow)).addView(view);
        View view2 = this.mLastView;
        if (view2 != null) {
            view2.setNextFocusForwardId(view.getId());
        }
        this.mLastView = view;
    }

    @VisibleForTesting
    public float getAnimationDistance() {
        return getGridItemSize() / 2.0f;
    }

    @Override // com.android.systemui.MultiListLayout
    public float getAnimationOffsetX() {
        return getAnimationDistance();
    }

    @Override // com.android.systemui.MultiListLayout
    public float getAnimationOffsetY() {
        return 0.0f;
    }

    @Override // com.android.systemui.globalactions.GlobalActionsLayout
    public final HardwareBgDrawable getBackgroundDrawable(int i) {
        return null;
    }

    @VisibleForTesting
    public float getGridItemSize() {
        return getContext().getResources().getDimension(R.dimen.global_actions_grid_item_height);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ViewGroup listView = getListView();
        boolean z2 = false;
        for (int i5 = 0; i5 < listView.getChildCount(); i5++) {
            View childAt = listView.getChildAt(i5);
            if (childAt instanceof GlobalActionsItem) {
                z2 = z2 || ((GlobalActionsItem) childAt).isTruncated();
            }
        }
        if (z2) {
            for (int i6 = 0; i6 < listView.getChildCount(); i6++) {
                View childAt2 = listView.getChildAt(i6);
                if (childAt2 instanceof GlobalActionsItem) {
                    ((GlobalActionsItem) childAt2).setMarquee(true);
                }
            }
        }
    }

    @Override // com.android.systemui.globalactions.GlobalActionsLayout, com.android.systemui.MultiListLayout
    public final void onUpdateList() throws Resources.NotFoundException {
        super.onUpdateList();
        int integer = getResources().getInteger(R.integer.power_menu_lite_max_columns);
        if (getListView().getChildCount() - 1 == integer + 1 && integer > 2) {
            integer--;
        }
        ((Flow) findViewById(R.id.list_flow)).setMaxElementsWrap(integer);
    }

    @Override // com.android.systemui.MultiListLayout
    public final void removeAllListViews() {
        View viewFindViewById = findViewById(R.id.list_flow);
        super.removeAllListViews();
        super.addToListView(viewFindViewById, false);
        this.mLastView = null;
        this.mCurrentIds.clear();
    }

    @Override // com.android.systemui.globalactions.GlobalActionsLayout
    @VisibleForTesting
    public boolean shouldReverseListItems() {
        return false;
    }
}
