package com.android.systemui.statusbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.Button;
import com.android.systemui.animation.LaunchableView;
import com.android.systemui.animation.LaunchableViewDelegate;
import java.lang.invoke.VarHandle;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class AlphaOptimizedButton extends Button implements LaunchableView {
    public final LaunchableViewDelegate mDelegate;

    /* renamed from: $r8$lambda$Lb2Gbc-N9LM2UnIz4YKjbm0rnFQ, reason: not valid java name */
    public static /* synthetic */ Unit m6688$r8$lambda$Lb2GbcN9LM2UnIz4YKjbm0rnFQ(AlphaOptimizedButton alphaOptimizedButton, Integer num) {
        super.setVisibility(num.intValue());
        return Unit.INSTANCE;
    }

    public AlphaOptimizedButton(Context context) {
        super(context);
        AlphaOptimizedButton$$ExternalSyntheticLambda0 alphaOptimizedButton$$ExternalSyntheticLambda0 = new AlphaOptimizedButton$$ExternalSyntheticLambda0();
        alphaOptimizedButton$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mDelegate = new LaunchableViewDelegate(this, alphaOptimizedButton$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.animation.LaunchableView
    public /* bridge */ /* synthetic */ Rect getPaddingForLaunchAnimation() {
        return super.getPaddingForLaunchAnimation();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // com.android.systemui.animation.LaunchableView
    public void setShouldBlockVisibilityChanges(boolean z) {
        this.mDelegate.setShouldBlockVisibilityChanges(z);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        this.mDelegate.setVisibility(i);
    }

    public AlphaOptimizedButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AlphaOptimizedButton$$ExternalSyntheticLambda0 alphaOptimizedButton$$ExternalSyntheticLambda0 = new AlphaOptimizedButton$$ExternalSyntheticLambda0();
        alphaOptimizedButton$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mDelegate = new LaunchableViewDelegate(this, alphaOptimizedButton$$ExternalSyntheticLambda0);
    }

    public AlphaOptimizedButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        AlphaOptimizedButton$$ExternalSyntheticLambda0 alphaOptimizedButton$$ExternalSyntheticLambda0 = new AlphaOptimizedButton$$ExternalSyntheticLambda0();
        alphaOptimizedButton$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mDelegate = new LaunchableViewDelegate(this, alphaOptimizedButton$$ExternalSyntheticLambda0);
    }

    public AlphaOptimizedButton(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        AlphaOptimizedButton$$ExternalSyntheticLambda0 alphaOptimizedButton$$ExternalSyntheticLambda0 = new AlphaOptimizedButton$$ExternalSyntheticLambda0();
        alphaOptimizedButton$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mDelegate = new LaunchableViewDelegate(this, alphaOptimizedButton$$ExternalSyntheticLambda0);
    }
}
