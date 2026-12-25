package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import androidx.core.widget.NestedScrollView;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class SpringBackScrollView extends NestedScrollView {
    public static final /* synthetic */ int $r8$clinit = 0;
    public int mChildOriginVisibleHeight;
    public float mEventY;
    public View mInner;
    public int mLastOverOffset;
    public final Rect mNormal;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.view.SpringBackScrollView$1, reason: invalid class name */
    public final class AnonymousClass1 implements Animation.AnimationListener {
        public /* synthetic */ SpringBackScrollView this$0;

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            int i = SpringBackScrollView.$r8$clinit;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnScrollOverOffsetListener {
    }

    public SpringBackScrollView(Context context) {
        super(context);
        this.mNormal = new Rect();
        this.mChildOriginVisibleHeight = 0;
        this.mLastOverOffset = 0;
    }

    private int getContentHeight() {
        return Math.max(0, (getHeight() - getPaddingTop()) - getPaddingBottom());
    }

    public final void animation() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, this.mInner.getTop() - this.mNormal.top, 0.0f);
        translateAnimation.setDuration(200L);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        translateAnimation.setAnimationListener(anonymousClass1);
        this.mInner.startAnimation(translateAnimation);
        View view = this.mInner;
        Rect rect = this.mNormal;
        view.layout(rect.left, rect.top, rect.right, rect.bottom);
        this.mNormal.setEmpty();
    }

    public int getChildScrollOverOffset() {
        if (this.mInner == null) {
            return 0;
        }
        Rect rect = new Rect();
        this.mInner.getGlobalVisibleRect(rect);
        return this.mChildOriginVisibleHeight - rect.height();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        if (getChildCount() > 0) {
            this.mInner = getChildAt(0);
            SpringBackScrollView$$ExternalSyntheticLambda0 springBackScrollView$$ExternalSyntheticLambda0 = new SpringBackScrollView$$ExternalSyntheticLambda0(0);
            springBackScrollView$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            post(springBackScrollView$$ExternalSyntheticLambda0);
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.mInner != null) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action == 2) {
                        float f = this.mEventY;
                        float y = motionEvent.getY();
                        int i = ((int) (f - y)) / 4;
                        boolean z = y - f < 0.0f;
                        this.mEventY = y;
                        int measuredHeight = this.mInner.getMeasuredHeight() - getContentHeight();
                        int scrollY = getScrollY();
                        boolean z2 = measuredHeight > 0 ? scrollY == 0 ? !z : scrollY == measuredHeight ? z : false : true;
                        Rect rect = this.mNormal;
                        if (z2) {
                            if (rect.isEmpty()) {
                                this.mNormal.set(this.mInner.getLeft(), this.mInner.getTop(), this.mInner.getRight(), this.mInner.getBottom());
                            } else {
                                int childScrollOverOffset = getChildScrollOverOffset();
                                int i2 = childScrollOverOffset - this.mLastOverOffset;
                                this.mLastOverOffset = childScrollOverOffset;
                                View view = this.mInner;
                                view.layout(view.getLeft(), this.mInner.getTop() - i, this.mInner.getRight(), this.mInner.getBottom() - i);
                            }
                        } else if (!rect.isEmpty()) {
                            animation();
                        }
                    }
                } else if (!this.mNormal.isEmpty()) {
                    animation();
                }
            } else {
                this.mEventY = motionEvent.getY();
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setInnerOffsetY(int i) {
        if (this.mInner == null || this.mNormal.isEmpty()) {
            return;
        }
        View view = this.mInner;
        Rect rect = this.mNormal;
        view.layout(rect.left, rect.top + i, rect.right, rect.bottom + i);
    }

    public void setOnScrollOverTopListener(OnScrollOverOffsetListener onScrollOverOffsetListener) {
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2, i3, i4);
        updateInnerMinHeight();
    }

    public final void updateInnerMinHeight() {
        if (this.mInner == null || getContentHeight() <= 0) {
            return;
        }
        this.mInner.setMinimumHeight(getContentHeight() + 2);
    }

    public SpringBackScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mNormal = new Rect();
        this.mChildOriginVisibleHeight = 0;
        this.mLastOverOffset = 0;
    }

    public SpringBackScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mNormal = new Rect();
        this.mChildOriginVisibleHeight = 0;
        this.mLastOverOffset = 0;
    }
}
