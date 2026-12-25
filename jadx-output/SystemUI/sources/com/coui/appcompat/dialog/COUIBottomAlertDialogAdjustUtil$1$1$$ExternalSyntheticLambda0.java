package com.coui.appcompat.dialog;

import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.android.systemui.R;
import com.coui.appcompat.uiutil.FollowHandManager;
import java.util.WeakHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class COUIBottomAlertDialogAdjustUtil$1$1$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ Window f$0;
    public /* synthetic */ View f$1;
    public /* synthetic */ Point f$2;
    public /* synthetic */ Point f$3;

    @Override // java.lang.Runnable
    public final void run() {
        Point pointCalculatePosition;
        Window window = this.f$0;
        View view = this.f$1;
        Point point = this.f$2;
        Point point2 = this.f$3;
        if (view != null || point == null) {
            Resources resources = window.getDecorView().getResources();
            int dimensionPixelOffset = resources != null ? resources.getDimensionPixelOffset(R.dimen.coui_alert_dialog_layout_anchor_view_padding_top) : 0;
            View viewFindViewById = window.findViewById(R.id.parentPanel);
            if (point == null) {
                pointCalculatePosition = FollowHandManager.calculatePosition(viewFindViewById.getMeasuredWidth(), viewFindViewById.getMeasuredHeight() + dimensionPixelOffset, view.getContext());
                if (pointCalculatePosition.y < FollowHandManager.getClickPositionYInWindow()) {
                    pointCalculatePosition.y += Math.round(TypedValue.applyDimension(1, 8.0f, view.getContext().getResources().getDisplayMetrics()));
                }
            } else {
                pointCalculatePosition = FollowHandManager.calculatePosition(viewFindViewById.getMeasuredWidth(), viewFindViewById.getMeasuredHeight() + dimensionPixelOffset, view.getContext());
            }
            int i = pointCalculatePosition.y - FollowHandManager.getDecorViewRectInWindow().top;
            pointCalculatePosition.y = i;
            if (point2 != null) {
                pointCalculatePosition.x += point2.x;
                pointCalculatePosition.y = i + point2.y;
            }
            if (viewFindViewById instanceof LinearLayout) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewFindViewById.getLayoutParams();
                layoutParams.topMargin = pointCalculatePosition.y + dimensionPixelOffset;
                Rect rect = new Rect();
                if (FollowHandManager.getWindowLocationOnScreen()[0] == 0) {
                    view.getWindowVisibleDisplayFrame(rect);
                }
                WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                if (view.getLayoutDirection() == 1) {
                    layoutParams.setMarginStart(((FollowHandManager.getDecorViewRectInWindow().width() - pointCalculatePosition.x) - viewFindViewById.getMeasuredWidth()) + rect.left);
                } else {
                    layoutParams.setMarginStart(pointCalculatePosition.x - rect.left);
                }
                viewFindViewById.setLayoutParams(layoutParams);
            }
        } else {
            int i2 = point.x;
            int i3 = point.y;
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.x = i2;
            attributes.y = i3;
            window.setAttributes(attributes);
        }
        window.getDecorView().setVisibility(0);
    }
}
