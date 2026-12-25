package com.android.systemui.animation.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.android.systemui.animation.LaunchableView;
import com.android.systemui.animation.LaunchableViewDelegate;
import java.lang.invoke.VarHandle;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class LaunchableImageView extends ImageView implements LaunchableView {
    private final LaunchableViewDelegate delegate;
    private String launchingTarget;
    private View mPreviewView;

    public static Unit $r8$lambda$TWE7brEbS2UPhh_U6KxdCEkIziY(LaunchableImageView launchableImageView, int i) {
        super.setVisibility(i);
        return Unit.INSTANCE;
    }

    public LaunchableImageView(Context context) {
        super(context);
        this.launchingTarget = "";
        LaunchableImageView$$ExternalSyntheticLambda0 launchableImageView$$ExternalSyntheticLambda0 = new LaunchableImageView$$ExternalSyntheticLambda0();
        launchableImageView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.delegate = new LaunchableViewDelegate(this, launchableImageView$$ExternalSyntheticLambda0);
    }

    public final String getLaunchingTarget() {
        return this.launchingTarget;
    }

    public View getMPreviewView() {
        return this.mPreviewView;
    }

    @Override // com.android.systemui.animation.LaunchableView
    public /* bridge */ /* synthetic */ Rect getPaddingForLaunchAnimation() {
        return super.getPaddingForLaunchAnimation();
    }

    public final void setLaunchingTarget(String str) {
        this.launchingTarget = str;
    }

    public void setMPreviewView(View view) {
        this.mPreviewView = view;
    }

    @Override // com.android.systemui.animation.LaunchableView
    public void setShouldBlockVisibilityChanges(boolean z) {
        this.delegate.setShouldBlockVisibilityChanges(z);
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i) {
        this.delegate.setVisibility(i);
    }

    public LaunchableImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.launchingTarget = "";
        LaunchableImageView$$ExternalSyntheticLambda0 launchableImageView$$ExternalSyntheticLambda0 = new LaunchableImageView$$ExternalSyntheticLambda0();
        launchableImageView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.delegate = new LaunchableViewDelegate(this, launchableImageView$$ExternalSyntheticLambda0);
    }

    public LaunchableImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.launchingTarget = "";
        LaunchableImageView$$ExternalSyntheticLambda0 launchableImageView$$ExternalSyntheticLambda0 = new LaunchableImageView$$ExternalSyntheticLambda0();
        launchableImageView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.delegate = new LaunchableViewDelegate(this, launchableImageView$$ExternalSyntheticLambda0);
    }

    public LaunchableImageView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.launchingTarget = "";
        LaunchableImageView$$ExternalSyntheticLambda0 launchableImageView$$ExternalSyntheticLambda0 = new LaunchableImageView$$ExternalSyntheticLambda0();
        launchableImageView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.delegate = new LaunchableViewDelegate(this, launchableImageView$$ExternalSyntheticLambda0);
    }
}
