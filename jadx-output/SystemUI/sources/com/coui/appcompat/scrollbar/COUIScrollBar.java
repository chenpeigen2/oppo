package com.coui.appcompat.scrollbar;

import android.R;
import android.content.Context;
import android.graphics.Interpolator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AnimationUtils;
import android.widget.AbsListView;
import androidx.core.view.ViewCompat;
import com.android.systemui.controls.management.StructureAdapter$StructureHolder$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.util.Locale;
import java.util.WeakHashMap;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class COUIScrollBar {
    public COUIScrollable mCOUIScrollable;
    public float mDownY;
    public boolean mIfShowWhenStateChange;
    public boolean mIsDragging;
    public boolean mIsRTL;
    public ScrollabilityCache mScrollCache;
    public Drawable mThumbDrawable;
    public boolean mThumbDynamicHeight;
    public int mThumbMinHeight;
    public Rect mThumbRect;
    public View mView;
    public static final int[] DRAWABLE_STATE_PRESSED = {R.attr.state_pressed};
    public static final int[] DRAWABLE_STATE_DEFAULT = new int[0];

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public final COUIScrollable couiScrollable;
        public final int height;
        public final int scrollbar_drawable_default_inset;
        public final int scrollbar_drawable_pressed_inset;
        public int scroller_margin_bottom;
        public int scroller_margin_top;
        public Drawable thumbDrawable;
        public final int thumbNormalColor;
        public final int thumbPressedColor;
        public final int width;

        public Builder(COUIScrollable cOUIScrollable) {
            this.couiScrollable = cOUIScrollable;
            this.width = cOUIScrollable.getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(com.android.systemui.R.dimen.coui_scrollbar_wight);
            this.height = cOUIScrollable.getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(com.android.systemui.R.dimen.coui_scrollbar_min_height);
            this.scroller_margin_top = cOUIScrollable.getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(com.android.systemui.R.dimen.coui_scrollbar_margin_top);
            this.scroller_margin_bottom = cOUIScrollable.getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(com.android.systemui.R.dimen.coui_scrollbar_margin_bottom);
            this.scrollbar_drawable_default_inset = cOUIScrollable.getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(com.android.systemui.R.dimen.coui_scrollbar_drawable_default_inset);
            this.scrollbar_drawable_pressed_inset = cOUIScrollable.getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(com.android.systemui.R.dimen.coui_scrollbar_drawable_pressed_inset);
            this.thumbNormalColor = cOUIScrollable.getCOUIScrollableView().getContext().getColor(com.android.systemui.R.color.coui_scrollbar_color);
            this.thumbPressedColor = cOUIScrollable.getCOUIScrollableView().getContext().getColor(com.android.systemui.R.color.coui_scrollbar_color);
        }

        public final COUIScrollBar build() {
            Drawable drawable = this.thumbDrawable;
            int i = this.width;
            if (drawable == null) {
                StateListDrawable stateListDrawable = new StateListDrawable();
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(this.thumbPressedColor);
                float f = i / 2.0f;
                gradientDrawable.setCornerRadius(f);
                int i2 = this.scroller_margin_top;
                int i3 = this.scroller_margin_bottom;
                int i4 = this.scrollbar_drawable_pressed_inset;
                stateListDrawable.addState(COUIScrollBar.DRAWABLE_STATE_PRESSED, new InsetDrawable((Drawable) gradientDrawable, i4, i2, i4, i3));
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setColor(this.thumbNormalColor);
                gradientDrawable2.setCornerRadius(f);
                int i5 = this.scroller_margin_top;
                int i6 = this.scroller_margin_bottom;
                int i7 = this.scrollbar_drawable_default_inset;
                stateListDrawable.addState(COUIScrollBar.DRAWABLE_STATE_DEFAULT, new InsetDrawable((Drawable) gradientDrawable2, i7, i5, i7, i6));
                this.thumbDrawable = stateListDrawable;
            }
            Drawable drawable2 = this.thumbDrawable;
            COUIScrollBar cOUIScrollBar = new COUIScrollBar();
            cOUIScrollBar.mIsDragging = false;
            cOUIScrollBar.mIsRTL = false;
            cOUIScrollBar.mIfShowWhenStateChange = true;
            COUIScrollable cOUIScrollable = this.couiScrollable;
            View cOUIScrollableView = cOUIScrollable.getCOUIScrollableView();
            cOUIScrollBar.mView = cOUIScrollableView;
            cOUIScrollableView.setVerticalScrollBarEnabled(false);
            cOUIScrollBar.mView.setForceDarkAllowed(false);
            Context context = cOUIScrollBar.mView.getContext();
            cOUIScrollBar.mIsRTL = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
            float f2 = context.getResources().getDisplayMetrics().density;
            cOUIScrollBar.mThumbMinHeight = StructureAdapter$StructureHolder$$ExternalSyntheticOutline0.m(com.android.systemui.R.dimen.coui_scrollbar_min_height, cOUIScrollBar.mView);
            cOUIScrollBar.mThumbRect = new Rect(0, 0, i, this.height);
            cOUIScrollBar.mThumbDrawable = drawable2;
            cOUIScrollBar.mCOUIScrollable = cOUIScrollable;
            ViewConfiguration.get(context);
            View view = cOUIScrollBar.mView;
            ScrollabilityCache scrollabilityCache = new ScrollabilityCache();
            scrollabilityCache.scrollBarInterpolator = new Interpolator(1, 2);
            scrollabilityCache.state = 0;
            scrollabilityCache.scrollBarDefaultDelayBeforeFade = ViewConfiguration.getScrollDefaultDelay();
            scrollabilityCache.scrollBarFadeDuration = ViewConfiguration.getScrollBarFadeDuration();
            scrollabilityCache.host = view;
            VarHandle.storeStoreFence();
            cOUIScrollBar.mScrollCache = scrollabilityCache;
            cOUIScrollBar.mThumbDynamicHeight = true;
            VarHandle.storeStoreFence();
            return cOUIScrollBar;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface COUIScrollable {
        COUIScrollBar getCOUIScrollDelegate();

        View getCOUIScrollableView();

        void setNewCOUIScrollDelegate(COUIScrollBar cOUIScrollBar);

        int superComputeVerticalScrollExtent();

        int superComputeVerticalScrollOffset();

        int superComputeVerticalScrollRange();

        void superOnTouchEvent(MotionEvent motionEvent);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnCOUIScrollListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ScrollabilityCache implements Runnable {
        public static final float[] OPAQUE = {255.0f};
        public static final float[] TRANSPARENT = {0.0f};
        public long fadeStartTime;
        public View host;
        public float[] interpolatorValues;
        public int scrollBarDefaultDelayBeforeFade;
        public int scrollBarFadeDuration;
        public Interpolator scrollBarInterpolator;
        public int state;

        @Override // java.lang.Runnable
        public final void run() {
            View view;
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            long j = this.fadeStartTime;
            if (jCurrentAnimationTimeMillis < j) {
                if (Math.abs(jCurrentAnimationTimeMillis - j) >= 50 || (view = this.host) == null) {
                    return;
                }
                view.post(this);
                return;
            }
            int i = (int) jCurrentAnimationTimeMillis;
            Interpolator interpolator = this.scrollBarInterpolator;
            interpolator.setKeyFrame(0, i, OPAQUE);
            interpolator.setKeyFrame(1, i + this.scrollBarFadeDuration, TRANSPARENT);
            this.state = 2;
            this.host.invalidate();
        }
    }

    private void setPressedThumb(boolean z) {
        this.mThumbDrawable.setState(z ? DRAWABLE_STATE_PRESSED : DRAWABLE_STATE_DEFAULT);
        this.mView.invalidate();
    }

    public final void awakenScrollBars(long j) {
        ScrollabilityCache scrollabilityCache = this.mScrollCache;
        View view = this.mView;
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        view.postInvalidateOnAnimation();
        if (this.mIsDragging) {
            return;
        }
        if (scrollabilityCache.state == 0) {
            j = Math.max(750L, j);
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis() + j;
        scrollabilityCache.fadeStartTime = jCurrentAnimationTimeMillis;
        scrollabilityCache.state = 1;
        this.mView.removeCallbacks(scrollabilityCache);
        this.mView.postDelayed(scrollabilityCache, jCurrentAnimationTimeMillis - AnimationUtils.currentAnimationTimeMillis());
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void dispatchDrawOver(android.graphics.Canvas r9) {
        /*
            r8 = this;
            boolean r0 = r8.mIsDragging
            r1 = 255(0xff, float:3.57E-43)
            r2 = 0
            if (r0 == 0) goto Ld
            android.graphics.drawable.Drawable r0 = r8.mThumbDrawable
            r0.setAlpha(r1)
            goto L40
        Ld:
            com.coui.appcompat.scrollbar.COUIScrollBar$ScrollabilityCache r0 = r8.mScrollCache
            int r3 = r0.state
            if (r3 != 0) goto L14
            goto L72
        L14:
            r4 = 2
            if (r3 != r4) goto L3b
            float[] r1 = r0.interpolatorValues
            r3 = 1
            if (r1 != 0) goto L20
            float[] r1 = new float[r3]
            r0.interpolatorValues = r1
        L20:
            float[] r1 = r0.interpolatorValues
            android.graphics.Interpolator r4 = r0.scrollBarInterpolator
            android.graphics.Interpolator$Result r4 = r4.timeToValues(r1)
            android.graphics.Interpolator$Result r5 = android.graphics.Interpolator.Result.FREEZE_END
            if (r4 != r5) goto L2f
            r0.state = r2
            goto L41
        L2f:
            android.graphics.drawable.Drawable r0 = r8.mThumbDrawable
            r1 = r1[r2]
            int r1 = java.lang.Math.round(r1)
            r0.setAlpha(r1)
            goto L41
        L3b:
            android.graphics.drawable.Drawable r0 = r8.mThumbDrawable
            r0.setAlpha(r1)
        L40:
            r3 = r2
        L41:
            boolean r0 = r8.updateThumbRect(r2)
            if (r0 == 0) goto L6b
            android.view.View r0 = r8.mView
            int r0 = r0.getScrollY()
            android.view.View r1 = r8.mView
            int r1 = r1.getScrollX()
            android.graphics.drawable.Drawable r2 = r8.mThumbDrawable
            android.graphics.Rect r4 = r8.mThumbRect
            int r5 = r4.left
            int r5 = r5 + r1
            int r6 = r4.top
            int r6 = r6 + r0
            int r7 = r4.right
            int r7 = r7 + r1
            int r1 = r4.bottom
            int r1 = r1 + r0
            r2.setBounds(r5, r6, r7, r1)
            android.graphics.drawable.Drawable r0 = r8.mThumbDrawable
            r0.draw(r9)
        L6b:
            if (r3 == 0) goto L72
            android.view.View r8 = r8.mView
            r8.invalidate()
        L72:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.scrollbar.COUIScrollBar.dispatchDrawOver(android.graphics.Canvas):void");
    }

    public View getView() {
        return this.mView;
    }

    public final void onAttachedToWindow() {
        if (this.mIfShowWhenStateChange) {
            awakenScrollBars(this.mScrollCache.scrollBarDefaultDelayBeforeFade * 4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEventInternal(android.view.MotionEvent r10) {
        /*
            r9 = this;
            com.coui.appcompat.scrollbar.COUIScrollBar$COUIScrollable r0 = r9.mCOUIScrollable
            com.coui.appcompat.scrollbar.COUIScrollBar$ScrollabilityCache r1 = r9.mScrollCache
            int r2 = r10.getActionMasked()
            float r3 = r10.getY()
            r4 = 3
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L3d
            if (r2 == r5) goto L2e
            r10 = 2
            if (r2 == r10) goto L1a
            if (r2 == r4) goto L2e
            goto L8c
        L1a:
            boolean r10 = r9.mIsDragging
            if (r10 == 0) goto L8c
            float r10 = r9.mDownY
            float r10 = r3 - r10
            int r10 = java.lang.Math.round(r10)
            if (r10 == 0) goto L8c
            r9.updateThumbRect(r10)
            r9.mDownY = r3
            goto L8c
        L2e:
            boolean r10 = r9.mIsDragging
            if (r10 == 0) goto L8c
            r9.setPressedThumb(r6)
            r9.mIsDragging = r6
            r0 = 2000(0x7d0, double:9.88E-321)
            r9.awakenScrollBars(r0)
            goto L8c
        L3d:
            int r2 = r1.state
            if (r2 != 0) goto L44
            r9.mIsDragging = r6
            return r6
        L44:
            boolean r2 = r9.mIsDragging
            if (r2 != 0) goto L8c
            r9.updateThumbRect(r6)
            float r2 = r10.getX()
            android.graphics.Rect r7 = r9.mThumbRect
            int r8 = r7.top
            float r8 = (float) r8
            int r8 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r8 < 0) goto L8c
            int r8 = r7.bottom
            float r8 = (float) r8
            int r8 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r8 > 0) goto L8c
            int r8 = r7.left
            float r8 = (float) r8
            int r8 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r8 < 0) goto L8c
            int r7 = r7.right
            float r7 = (float) r7
            int r2 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r2 > 0) goto L8c
            r9.mIsDragging = r5
            r9.mDownY = r3
            r0.superOnTouchEvent(r10)
            android.view.MotionEvent r10 = android.view.MotionEvent.obtain(r10)
            r10.setAction(r4)
            r0.superOnTouchEvent(r10)
            r10.recycle()
            r9.setPressedThumb(r5)
            r9.updateThumbRect(r6)
            android.view.View r10 = r9.mView
            r10.removeCallbacks(r1)
        L8c:
            boolean r10 = r9.mIsDragging
            if (r10 == 0) goto L9f
            android.view.View r10 = r9.mView
            r10.invalidate()
            android.view.View r9 = r9.mView
            android.view.ViewParent r9 = r9.getParent()
            r9.requestDisallowInterceptTouchEvent(r5)
            return r5
        L9f:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.scrollbar.COUIScrollBar.onTouchEventInternal(android.view.MotionEvent):boolean");
    }

    public final void onVisibilityChanged(int i) {
        if (this.mIfShowWhenStateChange && i == 0) {
            View view = this.mView;
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            if (view.isAttachedToWindow()) {
                awakenScrollBars(this.mScrollCache.scrollBarDefaultDelayBeforeFade * 4);
            }
        }
    }

    public final void refreshScrollBarColor() {
        Drawable drawable = this.mThumbDrawable;
        if (drawable instanceof StateListDrawable) {
            StateListDrawable stateListDrawable = (StateListDrawable) drawable;
            if (stateListDrawable.getStateCount() < 1) {
                return;
            }
            int color = this.mView.getContext().getColor(com.android.systemui.R.color.coui_scrollbar_color);
            Drawable stateDrawable = stateListDrawable.getStateDrawable(0);
            if (stateDrawable instanceof InsetDrawable) {
                Drawable drawable2 = ((InsetDrawable) stateDrawable).getDrawable();
                if (drawable2 instanceof GradientDrawable) {
                    ((GradientDrawable) drawable2).setColor(color);
                }
            }
            int color2 = this.mView.getContext().getColor(com.android.systemui.R.color.coui_scrollbar_color);
            Drawable stateDrawable2 = stateListDrawable.getStateDrawable(1);
            if (stateDrawable2 instanceof InsetDrawable) {
                Drawable drawable3 = ((InsetDrawable) stateDrawable2).getDrawable();
                if (drawable3 instanceof GradientDrawable) {
                    ((GradientDrawable) drawable3).setColor(color2);
                }
            }
        }
    }

    public void setIfShowWhenStateChange(boolean z) {
        this.mIfShowWhenStateChange = z;
    }

    public void setOnCOUIScrollListener(OnCOUIScrollListener onCOUIScrollListener) {
    }

    public void setThumbDrawable(Drawable drawable) {
        if (drawable == null) {
            Path$$ExternalSyntheticBUOutline0.m("setThumbDrawable must NOT be NULL");
        } else {
            this.mThumbDrawable = drawable;
            updateThumbRect(0);
        }
    }

    public void setThumbDynamicHeight(boolean z) {
        if (this.mThumbDynamicHeight != z) {
            this.mThumbDynamicHeight = z;
            updateThumbRect(0);
        }
    }

    public void setThumbSize(int i) {
        Rect rect = this.mThumbRect;
        rect.left = rect.right - i;
        updateThumbRect(0);
    }

    public final boolean updateThumbRect(int i) {
        COUIScrollable cOUIScrollable = this.mCOUIScrollable;
        int iWidth = this.mThumbRect.width();
        Rect rect = this.mThumbRect;
        boolean z = this.mIsRTL;
        rect.right = z ? iWidth : this.mView.getWidth();
        Rect rect2 = this.mThumbRect;
        rect2.left = z ? 0 : rect2.right - iWidth;
        int iSuperComputeVerticalScrollRange = cOUIScrollable.superComputeVerticalScrollRange();
        if (iSuperComputeVerticalScrollRange > 0) {
            int iSuperComputeVerticalScrollOffset = cOUIScrollable.superComputeVerticalScrollOffset();
            int iSuperComputeVerticalScrollExtent = cOUIScrollable.superComputeVerticalScrollExtent();
            int i2 = iSuperComputeVerticalScrollRange - iSuperComputeVerticalScrollExtent;
            if (i2 > 0) {
                float f = i2;
                float f2 = (iSuperComputeVerticalScrollOffset * 1.0f) / f;
                float f3 = (iSuperComputeVerticalScrollExtent * 1.0f) / iSuperComputeVerticalScrollRange;
                int height = this.mView.getHeight();
                boolean z2 = this.mThumbDynamicHeight;
                int iMax = this.mThumbMinHeight;
                if (z2) {
                    iMax = Math.max(iMax, Math.round(f3 * height));
                }
                Rect rect3 = this.mThumbRect;
                rect3.bottom = rect3.top + iMax;
                int i3 = height - iMax;
                float f4 = i3;
                int iRound = Math.round(f2 * f4);
                Rect rect4 = this.mThumbRect;
                rect4.offsetTo(rect4.left, iRound);
                if (i == 0) {
                    return true;
                }
                int i4 = iRound + i;
                if (i4 <= i3) {
                    i3 = i4 < 0 ? 0 : i4;
                }
                int iRound2 = Math.round(((i3 * 1.0f) / f4) * f) - iSuperComputeVerticalScrollOffset;
                View view = this.mView;
                if (view instanceof AbsListView) {
                    ((AbsListView) view).smoothScrollBy(iRound2, 0);
                    return true;
                }
                view.scrollBy(0, iRound2);
                return true;
            }
        }
        return false;
    }
}
