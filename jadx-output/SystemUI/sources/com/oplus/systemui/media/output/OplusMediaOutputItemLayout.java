package com.oplus.systemui.media.output;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import com.coui.appcompat.seekbar.COUISeekBar;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaOutputItemLayout extends FrameLayout {
    public FrameLayout checkBox;
    public long downEventTime;
    public long downTime;
    public FrameLayout iconView;
    public boolean isDownOnCheckBox;
    public boolean isDownOnSeekbar;
    public boolean isDragging;
    private final Rect rect;
    public COUISeekBar seekBar;
    public float startX;
    public float startY;
    public final int touchSlop;

    public OplusMediaOutputItemLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.rect = new Rect();
        this.touchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    private final void setStartDragging(MotionEvent motionEvent) {
        this.isDragging = true;
        int i = ((FrameLayout) this).mScrollX;
        COUISeekBar cOUISeekBar = this.seekBar;
        if (cOUISeekBar == null) {
            cOUISeekBar = null;
        }
        float left = i - cOUISeekBar.getLeft();
        int i2 = ((FrameLayout) this).mScrollY;
        COUISeekBar cOUISeekBar2 = this.seekBar;
        if (cOUISeekBar2 == null) {
            cOUISeekBar2 = null;
        }
        float top = i2 - cOUISeekBar2.getTop();
        MotionEvent motionEventObtain = MotionEvent.obtain(this.downTime, this.downEventTime, 0, this.startX, this.startY, motionEvent.getMetaState());
        motionEventObtain.offsetLocation(left, top);
        COUISeekBar cOUISeekBar3 = this.seekBar;
        (cOUISeekBar3 != null ? cOUISeekBar3 : null).dispatchTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    public final boolean isDownInView(float f, float f2, View view) {
        view.getHitRect(this.rect);
        return this.rect.contains((int) f, (int) f2) && view.getVisibility() == 0 && view.isClickable();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onFinishInflate() {
        /*
            r7 = this;
            super.onFinishInflate()
            int r0 = r7.getChildCount()
            r1 = 0
        L8:
            if (r1 >= r0) goto L3c
            android.view.View r2 = r7.getChildAt(r1)
            boolean r3 = r2 instanceof com.coui.appcompat.seekbar.COUISeekBar
            if (r3 == 0) goto L17
            com.coui.appcompat.seekbar.COUISeekBar r2 = (com.coui.appcompat.seekbar.COUISeekBar) r2
            r7.seekBar = r2
            goto L39
        L17:
            boolean r3 = r2 instanceof android.widget.FrameLayout
            if (r3 == 0) goto L2a
            r4 = r2
            android.widget.FrameLayout r4 = (android.widget.FrameLayout) r4
            int r5 = r4.getId()
            r6 = 2131363387(0x7f0a063b, float:1.8346581E38)
            if (r5 != r6) goto L2a
            r7.iconView = r4
            goto L39
        L2a:
            if (r3 == 0) goto L39
            android.widget.FrameLayout r2 = (android.widget.FrameLayout) r2
            int r3 = r2.getId()
            r4 = 2131362525(0x7f0a02dd, float:1.8344833E38)
            if (r3 != r4) goto L39
            r7.checkBox = r2
        L39:
            int r1 = r1 + 1
            goto L8
        L3c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.media.output.OplusMediaOutputItemLayout.onFinishInflate():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0053  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r9) {
        /*
            r8 = this;
            float r0 = r9.getX()
            float r1 = r9.getY()
            int r2 = r9.getActionMasked()
            r3 = 0
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L5a
            if (r2 == r5) goto L53
            r6 = 2
            if (r2 == r6) goto L1b
            r0 = 3
            if (r2 == r0) goto L53
            goto L91
        L1b:
            boolean r2 = r8.isDownOnCheckBox
            if (r2 == 0) goto L20
            goto L24
        L20:
            boolean r2 = r8.isDownOnSeekbar
            if (r2 == 0) goto L25
        L24:
            return r4
        L25:
            boolean r2 = r8.isDragging
            if (r2 == 0) goto L2a
            return r5
        L2a:
            float r2 = r8.startX
            float r0 = r0 - r2
            float r0 = java.lang.Math.abs(r0)
            float r2 = r8.startY
            float r1 = r1 - r2
            float r1 = java.lang.Math.abs(r1)
            int r2 = r8.touchSlop
            float r2 = (float) r2
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 <= 0) goto L91
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L91
            com.coui.appcompat.seekbar.COUISeekBar r0 = r8.seekBar
            if (r0 != 0) goto L48
            goto L49
        L48:
            r3 = r0
        L49:
            int r0 = r3.getVisibility()
            if (r0 != 0) goto L91
            r8.setStartDragging(r9)
            return r5
        L53:
            boolean r0 = r8.isDragging
            if (r0 == 0) goto L91
            r8.isDragging = r4
            return r5
        L5a:
            r8.startX = r0
            r8.startY = r1
            long r6 = r9.getDownTime()
            r8.downTime = r6
            long r6 = r9.getEventTime()
            r8.downEventTime = r6
            r8.isDragging = r4
            android.widget.FrameLayout r2 = r8.iconView
            if (r2 != 0) goto L71
            r2 = r3
        L71:
            boolean r2 = r8.isDownInView(r0, r1, r2)
            if (r2 != 0) goto L83
            android.widget.FrameLayout r2 = r8.checkBox
            if (r2 != 0) goto L7c
            r2 = r3
        L7c:
            boolean r2 = r8.isDownInView(r0, r1, r2)
            if (r2 != 0) goto L83
            r4 = r5
        L83:
            r8.isDownOnSeekbar = r4
            android.widget.FrameLayout r2 = r8.checkBox
            if (r2 != 0) goto L8a
            goto L8b
        L8a:
            r3 = r2
        L8b:
            boolean r0 = r8.isDownInView(r0, r1, r3)
            r8.isDownOnCheckBox = r0
        L91:
            boolean r8 = super.onInterceptTouchEvent(r9)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.media.output.OplusMediaOutputItemLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.isDragging) {
            return super.onTouchEvent(motionEvent);
        }
        int i = ((FrameLayout) this).mScrollX;
        COUISeekBar cOUISeekBar = this.seekBar;
        if (cOUISeekBar == null) {
            cOUISeekBar = null;
        }
        float left = i - cOUISeekBar.getLeft();
        int i2 = ((FrameLayout) this).mScrollY;
        COUISeekBar cOUISeekBar2 = this.seekBar;
        if (cOUISeekBar2 == null) {
            cOUISeekBar2 = null;
        }
        float top = i2 - cOUISeekBar2.getTop();
        motionEvent.offsetLocation(left, top);
        COUISeekBar cOUISeekBar3 = this.seekBar;
        boolean zDispatchTouchEvent = (cOUISeekBar3 != null ? cOUISeekBar3 : null).dispatchTouchEvent(motionEvent);
        motionEvent.offsetLocation(-left, -top);
        return zDispatchTouchEvent;
    }

    public OplusMediaOutputItemLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ OplusMediaOutputItemLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public OplusMediaOutputItemLayout(Context context) {
        this(context, null, 0, 6, null);
    }
}
