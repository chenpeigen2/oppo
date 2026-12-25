package com.android.systemui.communal.widgets;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.os.BuildCompat;
import com.android.systemui.R;
import com.android.systemui.communal.util.DensityUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RoundedCornerEnforcement {
    public static final RoundedCornerEnforcement INSTANCE = new RoundedCornerEnforcement();

    public static void accumulateViewsWithId(View view, List list) {
        if (view.getId() == R.id.background) {
            list.add(view);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                accumulateViewsWithId(viewGroup.getChildAt(i), list);
            }
        }
    }

    public static View findUndefinedBackground(View view) {
        View view2 = null;
        if (view.getVisibility() == 0) {
            if (view.getVisibility() == 0 && !(view.willNotDraw() && view.getForeground() == null && view.getBackground() == null)) {
                return view;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View viewFindUndefinedBackground = findUndefinedBackground(viewGroup.getChildAt(i));
                    if (viewFindUndefinedBackground != null) {
                        if (view2 != null) {
                            return view;
                        }
                        view2 = viewFindUndefinedBackground;
                    }
                }
            }
        }
        return view2;
    }

    public final float computeEnforcedRadius(Context context) throws Resources.NotFoundException {
        BuildCompat buildCompat = BuildCompat.INSTANCE;
        return Math.min(DensityUtils.Companion.getScalingAdjustment() * context.getResources().getDimension(R.dimen.communal_enforced_rounded_corner_max_radius), context.getResources().getDimension(android.R.dimen.system_app_widget_background_radius));
    }

    public final void computeRoundedRectangle(View view, View view2, Rect rect) {
        rect.left = 0;
        rect.right = view2.getWidth();
        rect.top = 0;
        rect.bottom = view2.getHeight();
        while (view2 != view) {
            rect.offset(view2.getLeft(), view2.getTop());
            view2 = (View) view2.getParent();
        }
    }

    public final View findBackground(View view) {
        ArrayList arrayList = new ArrayList();
        accumulateViewsWithId(view, arrayList);
        if (arrayList.size() == 1) {
            return (View) arrayList.get(0);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() > 0) {
                return findUndefinedBackground(viewGroup.getChildAt(0));
            }
        }
        return view;
    }

    public final boolean hasAppWidgetOptedOut(View view, View view2) {
        return view2.getId() == R.id.background && view2.getClipToOutline();
    }
}
