package com.android.systemui.animation.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.android.systemui.animation.LaunchableView;
import com.android.systemui.animation.LaunchableViewDelegate;
import java.lang.invoke.VarHandle;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class LaunchableFrameLayout extends FrameLayout implements LaunchableView {
    private LaunchableViewDelegate delegate;

    public static Unit $r8$lambda$0xOVaKIIAHJ5v5k9QO2KsjVkujo(LaunchableFrameLayout launchableFrameLayout, int i) {
        super.setVisibility(i);
        return Unit.INSTANCE;
    }

    public LaunchableFrameLayout(Context context) {
        super(context);
    }

    public /* bridge */ /* synthetic */ Rect getPaddingForLaunchAnimation() {
        return super.getPaddingForLaunchAnimation();
    }

    @Override // com.android.systemui.animation.LaunchableView
    public void setShouldBlockVisibilityChanges(boolean z) {
        if (z && this.delegate == null) {
            LaunchableFrameLayout$$ExternalSyntheticLambda0 launchableFrameLayout$$ExternalSyntheticLambda0 = new LaunchableFrameLayout$$ExternalSyntheticLambda0();
            launchableFrameLayout$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.delegate = new LaunchableViewDelegate(this, launchableFrameLayout$$ExternalSyntheticLambda0);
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

    public LaunchableFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public LaunchableFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public LaunchableFrameLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
