package com.android.systemui.common.ui.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.systemui.animation.LaunchableView;
import com.android.systemui.animation.LaunchableViewDelegate;
import java.lang.invoke.VarHandle;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class LaunchableConstraintLayout extends ConstraintLayout implements LaunchableView {
    private LaunchableViewDelegate delegate;

    /* renamed from: $r8$lambda$UCBEYAIX7rxrTJ-F_bBhOaYAgU8, reason: not valid java name */
    public static Unit m5565$r8$lambda$UCBEYAIX7rxrTJF_bBhOaYAgU8(LaunchableConstraintLayout launchableConstraintLayout, int i) {
        super.setVisibility(i);
        return Unit.INSTANCE;
    }

    public LaunchableConstraintLayout(Context context) {
        super(context);
    }

    @Override // com.android.systemui.animation.LaunchableView
    public /* bridge */ /* synthetic */ Rect getPaddingForLaunchAnimation() {
        return super.getPaddingForLaunchAnimation();
    }

    @Override // com.android.systemui.animation.LaunchableView
    public void setShouldBlockVisibilityChanges(boolean z) {
        if (z && this.delegate == null) {
            LaunchableConstraintLayout$$ExternalSyntheticLambda0 launchableConstraintLayout$$ExternalSyntheticLambda0 = new LaunchableConstraintLayout$$ExternalSyntheticLambda0();
            launchableConstraintLayout$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.delegate = new LaunchableViewDelegate(this, launchableConstraintLayout$$ExternalSyntheticLambda0);
        }
        LaunchableViewDelegate launchableViewDelegate = this.delegate;
        if (launchableViewDelegate != null) {
            launchableViewDelegate.setShouldBlockVisibilityChanges(z);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        LaunchableViewDelegate launchableViewDelegate = this.delegate;
        if (launchableViewDelegate != null) {
            launchableViewDelegate.setVisibility(i);
        } else {
            super.setVisibility(i);
        }
    }

    public LaunchableConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public LaunchableConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public LaunchableConstraintLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
