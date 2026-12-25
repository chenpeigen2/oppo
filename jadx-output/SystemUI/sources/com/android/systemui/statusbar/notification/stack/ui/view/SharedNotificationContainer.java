package com.android.systemui.statusbar.notification.stack.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SharedNotificationContainer extends ConstraintLayout {
    public static final /* synthetic */ int $r8$clinit = 0;
    private final ConstraintSet baseConstraintSet;

    public SharedNotificationContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ConstraintSet constraintSet = new ConstraintSet();
        this.baseConstraintSet = constraintSet;
        setClipChildren(false);
        setClipToPadding(false);
        setOptimizationLevel(getOptimizationLevel() | 64);
        constraintSet.create(R.id.nssl_guideline, 1);
        constraintSet.setGuidelinePercent(R.id.nssl_guideline, 0.5f);
        constraintSet.applyTo(this);
    }

    public final void addNotificationStackScrollLayout(View view) {
        addView(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            updateConstraints(SharedNotificationContainerViewModel.HorizontalPosition.EdgeToEdge.INSTANCE, 0, marginLayoutParams.topMargin, 0, marginLayoutParams.bottomMargin, view.getAlpha(), true);
        }
    }

    public final void updateConstraints(SharedNotificationContainerViewModel.HorizontalPosition horizontalPosition, int i, int i2, int i3, int i4, float f, boolean z) {
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(this.baseConstraintSet);
        int i5 = horizontalPosition instanceof SharedNotificationContainerViewModel.HorizontalPosition.MiddleToEdge ? R.id.nssl_guideline : 0;
        constraintSet.setAlpha(R.id.notification_stack_scroller, f);
        constraintSet.connect(R.id.notification_stack_scroller, 6, i5, 6, i);
        constraintSet.connect(R.id.notification_stack_scroller, 7, 0, 7, i3);
        constraintSet.connect(R.id.notification_stack_scroller, 4, 0, 4, i4);
        constraintSet.connect(R.id.notification_stack_scroller, 3, 0, 3, i2);
        if (z) {
            constraintSet.setVisibilityMode(R.id.notification_stack_scroller, 1);
        }
        constraintSet.applyTo(this);
    }
}
