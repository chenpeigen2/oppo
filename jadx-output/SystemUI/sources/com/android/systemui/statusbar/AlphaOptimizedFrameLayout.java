package com.android.systemui.statusbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.android.systemui.animation.LaunchableView;
import com.android.systemui.animation.LaunchableViewDelegate;
import java.lang.invoke.VarHandle;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class AlphaOptimizedFrameLayout extends FrameLayout implements LaunchableView {
    public final LaunchableViewDelegate mLaunchableViewDelegate;

    public static /* synthetic */ Unit $r8$lambda$rAl_2oS5ZJUxCdwum8_jgd2txzs(AlphaOptimizedFrameLayout alphaOptimizedFrameLayout, Integer num) {
        super.setVisibility(num.intValue());
        return Unit.INSTANCE;
    }

    public AlphaOptimizedFrameLayout(Context context) {
        super(context);
        AlphaOptimizedFrameLayout$$ExternalSyntheticLambda0 alphaOptimizedFrameLayout$$ExternalSyntheticLambda0 = new AlphaOptimizedFrameLayout$$ExternalSyntheticLambda0();
        alphaOptimizedFrameLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mLaunchableViewDelegate = new LaunchableViewDelegate(this, alphaOptimizedFrameLayout$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.animation.LaunchableView
    public /* bridge */ /* synthetic */ Rect getPaddingForLaunchAnimation() {
        return super.getPaddingForLaunchAnimation();
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // com.android.systemui.animation.LaunchableView
    public void setShouldBlockVisibilityChanges(boolean z) {
        this.mLaunchableViewDelegate.setShouldBlockVisibilityChanges(z);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        this.mLaunchableViewDelegate.setVisibility(i);
    }

    public AlphaOptimizedFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AlphaOptimizedFrameLayout$$ExternalSyntheticLambda0 alphaOptimizedFrameLayout$$ExternalSyntheticLambda0 = new AlphaOptimizedFrameLayout$$ExternalSyntheticLambda0();
        alphaOptimizedFrameLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mLaunchableViewDelegate = new LaunchableViewDelegate(this, alphaOptimizedFrameLayout$$ExternalSyntheticLambda0);
    }

    public AlphaOptimizedFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        AlphaOptimizedFrameLayout$$ExternalSyntheticLambda0 alphaOptimizedFrameLayout$$ExternalSyntheticLambda0 = new AlphaOptimizedFrameLayout$$ExternalSyntheticLambda0();
        alphaOptimizedFrameLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mLaunchableViewDelegate = new LaunchableViewDelegate(this, alphaOptimizedFrameLayout$$ExternalSyntheticLambda0);
    }

    public AlphaOptimizedFrameLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        AlphaOptimizedFrameLayout$$ExternalSyntheticLambda0 alphaOptimizedFrameLayout$$ExternalSyntheticLambda0 = new AlphaOptimizedFrameLayout$$ExternalSyntheticLambda0();
        alphaOptimizedFrameLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mLaunchableViewDelegate = new LaunchableViewDelegate(this, alphaOptimizedFrameLayout$$ExternalSyntheticLambda0);
    }
}
