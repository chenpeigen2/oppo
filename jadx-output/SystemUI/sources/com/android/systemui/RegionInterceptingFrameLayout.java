package com.android.systemui;

import android.content.Context;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class RegionInterceptingFrameLayout extends FrameLayout {
    public final ViewTreeObserver.OnComputeInternalInsetsListener mInsetsListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface RegionInterceptableView {
        Region getInterceptRegion();

        boolean shouldInterceptTouch();
    }

    /* renamed from: $r8$lambda$poBU2FDiEZ-WE5dImWPjK06PXco, reason: not valid java name */
    public static /* synthetic */ void m5423$r8$lambda$poBU2FDiEZWE5dImWPjK06PXco(RegionInterceptingFrameLayout regionInterceptingFrameLayout, ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
        Region interceptRegion;
        internalInsetsInfo.setTouchableInsets(3);
        internalInsetsInfo.touchableRegion.setEmpty();
        for (int i = 0; i < regionInterceptingFrameLayout.getChildCount(); i++) {
            KeyEvent.Callback childAt = regionInterceptingFrameLayout.getChildAt(i);
            if (childAt instanceof RegionInterceptableView) {
                RegionInterceptableView regionInterceptableView = (RegionInterceptableView) childAt;
                if (regionInterceptableView.shouldInterceptTouch() && (interceptRegion = regionInterceptableView.getInterceptRegion()) != null) {
                    internalInsetsInfo.touchableRegion.op(interceptRegion, Region.Op.UNION);
                }
            }
        }
    }

    public RegionInterceptingFrameLayout(Context context) {
        super(context);
        RegionInterceptingFrameLayout$$ExternalSyntheticLambda0 regionInterceptingFrameLayout$$ExternalSyntheticLambda0 = new RegionInterceptingFrameLayout$$ExternalSyntheticLambda0();
        regionInterceptingFrameLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mInsetsListener = regionInterceptingFrameLayout$$ExternalSyntheticLambda0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnComputeInternalInsetsListener(this.mInsetsListener);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnComputeInternalInsetsListener(this.mInsetsListener);
    }

    public RegionInterceptingFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        RegionInterceptingFrameLayout$$ExternalSyntheticLambda0 regionInterceptingFrameLayout$$ExternalSyntheticLambda0 = new RegionInterceptingFrameLayout$$ExternalSyntheticLambda0();
        regionInterceptingFrameLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mInsetsListener = regionInterceptingFrameLayout$$ExternalSyntheticLambda0;
    }

    public RegionInterceptingFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        RegionInterceptingFrameLayout$$ExternalSyntheticLambda0 regionInterceptingFrameLayout$$ExternalSyntheticLambda0 = new RegionInterceptingFrameLayout$$ExternalSyntheticLambda0();
        regionInterceptingFrameLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mInsetsListener = regionInterceptingFrameLayout$$ExternalSyntheticLambda0;
    }

    public RegionInterceptingFrameLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        RegionInterceptingFrameLayout$$ExternalSyntheticLambda0 regionInterceptingFrameLayout$$ExternalSyntheticLambda0 = new RegionInterceptingFrameLayout$$ExternalSyntheticLambda0();
        regionInterceptingFrameLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mInsetsListener = regionInterceptingFrameLayout$$ExternalSyntheticLambda0;
    }
}
