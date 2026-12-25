package com.android.systemui.charging;

import android.view.View;
import android.widget.FrameLayout;
import com.android.systemui.surfaceeffects.core.ripple.RippleShader;
import com.android.systemui.surfaceeffects.view.ripple.RippleView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class WirelessChargingLayout extends FrameLayout {
    public RippleView mRippleView;
    public RippleShader.SizeAtProgress[] mSizeAtProgressArray;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.charging.WirelessChargingLayout$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnAttachStateChangeListener {
        public /* synthetic */ WirelessChargingLayout this$0;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            this.this$0.mRippleView.startRipple(null);
            this.this$0.mRippleView.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.mRippleView != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float f = measuredWidth;
            float f2 = measuredHeight;
            this.mRippleView.setCenter(f * 0.5f, 0.5f * f2);
            if (this.mRippleView.getRippleShape() == RippleShader.RippleShape.ROUNDED_BOX) {
                RippleShader.SizeAtProgress[] sizeAtProgressArr = this.mSizeAtProgressArray;
                if (sizeAtProgressArr == null) {
                    float fMax = Math.max(f, f2);
                    this.mSizeAtProgressArray = new RippleShader.SizeAtProgress[]{new RippleShader.SizeAtProgress(0.0f, 0.0f, 0.0f), new RippleShader.SizeAtProgress(0.3f, f * 0.4f, f2 * 0.4f), new RippleShader.SizeAtProgress(1.0f, fMax, fMax)};
                } else {
                    RippleShader.SizeAtProgress sizeAtProgress = sizeAtProgressArr[0];
                    sizeAtProgress.setT(0.0f);
                    sizeAtProgress.setWidth(0.0f);
                    sizeAtProgress.setHeight(0.0f);
                    RippleShader.SizeAtProgress sizeAtProgress2 = this.mSizeAtProgressArray[1];
                    sizeAtProgress2.setT(0.3f);
                    sizeAtProgress2.setWidth(f * 0.4f);
                    sizeAtProgress2.setHeight(0.4f * f2);
                    float fMax2 = Math.max(f, f2);
                    RippleShader.SizeAtProgress sizeAtProgress3 = this.mSizeAtProgressArray[2];
                    sizeAtProgress3.setT(1.0f);
                    sizeAtProgress3.setWidth(fMax2);
                    sizeAtProgress3.setHeight(fMax2);
                }
                this.mRippleView.setSizeAtProgresses(this.mSizeAtProgressArray);
            } else {
                float fMax3 = Math.max(measuredWidth, measuredHeight);
                this.mRippleView.getRippleShader().getRippleSize().setMaxSize(fMax3, fMax3);
            }
        }
        super.onLayout(z, i, i2, i3, i4);
    }
}
