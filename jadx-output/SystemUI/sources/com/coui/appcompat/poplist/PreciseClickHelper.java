package com.coui.appcompat.poplist;

import android.view.MotionEvent;
import android.view.View;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class PreciseClickHelper {
    public final float[] mLastTouchDownXY = new float[2];
    public final AnonymousClass2 mOnClickListener;
    public final OnPreciseClickListener mOnPreciseClickListener;
    public final AnonymousClass1 mOnTouchListener;
    public final View mTarget;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.poplist.PreciseClickHelper$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnTouchListener {
        public /* synthetic */ PreciseClickHelper this$0;

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getActionMasked() == 0) {
                this.this$0.mLastTouchDownXY[0] = motionEvent.getX();
                this.this$0.mLastTouchDownXY[1] = motionEvent.getY();
            }
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.poplist.PreciseClickHelper$2, reason: invalid class name */
    public final class AnonymousClass2 implements View.OnClickListener {
        public /* synthetic */ PreciseClickHelper this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (!COUIAccessibilityUtil.isTalkbackEnabled(view.getContext())) {
                float[] fArr = this.this$0.mLastTouchDownXY;
                float f = fArr[0];
                if (f != 0.0f || fArr[1] != 0.0f) {
                    this.this$0.mOnPreciseClickListener.onClick(view, Math.round(f), Math.round(this.this$0.mLastTouchDownXY[1]));
                    return;
                }
            }
            this.this$0.mOnPreciseClickListener.onClick(view, view.getWidth() / 2, view.getHeight() / 2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnPreciseClickListener {
        void onClick(View view, int i, int i2);
    }

    public PreciseClickHelper(View view, OnPreciseClickListener onPreciseClickListener) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnTouchListener = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnClickListener = anonymousClass2;
        this.mTarget = view;
        this.mOnPreciseClickListener = onPreciseClickListener;
    }

    public View getTargetView() {
        return this.mTarget;
    }

    public final void setup() {
        this.mTarget.setOnTouchListener(this.mOnTouchListener);
        this.mTarget.setOnClickListener(this.mOnClickListener);
    }

    public final void unSet() {
        this.mTarget.setOnClickListener(null);
        this.mTarget.setOnTouchListener(null);
    }
}
