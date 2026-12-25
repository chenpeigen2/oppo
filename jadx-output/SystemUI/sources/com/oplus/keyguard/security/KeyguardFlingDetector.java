package com.oplus.keyguard.security;

import android.content.Context;
import android.content.res.Resources;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardFlingDetector {
    private final Context context;
    private GestureDetector mGestureDetector;
    public final int mMinFlingSlopSquare;
    private KeyguardFlingDetectorListener mlistener;

    public KeyguardFlingDetector(Context context, KeyguardFlingDetectorListener keyguardFlingDetectorListener) throws Resources.NotFoundException {
        this.context = context;
        this.mlistener = keyguardFlingDetectorListener;
        this.mGestureDetector = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: com.oplus.keyguard.security.KeyguardFlingDetector.1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
                KeyguardFlingDetector.this.mlistener.onDoubleClickEventDetector(motionEvent);
                return super.onDoubleTapEvent(motionEvent);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                KeyguardFlingDetector keyguardFlingDetector = KeyguardFlingDetector.this;
                if (motionEvent != null && motionEvent2 != null) {
                    float x = motionEvent2.getX() - motionEvent.getX();
                    float y = motionEvent2.getY() - motionEvent.getY();
                    if ((y * y) + (x * x) > keyguardFlingDetector.mMinFlingSlopSquare) {
                        KeyguardFlingDetector.this.mlistener.onFlingDetector(f, f2, motionEvent);
                    }
                }
                return super.onFling(motionEvent, motionEvent2, f, f2);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                KeyguardFlingDetector.this.mlistener.onClickEventDetector(motionEvent);
                return super.onSingleTapConfirmed(motionEvent);
            }
        });
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.kgd_min_fling_slop);
        this.mMinFlingSlopSquare = dimensionPixelOffset * dimensionPixelOffset;
    }

    public final Context getContext() {
        return this.context;
    }

    public final void onTouchEvent(MotionEvent motionEvent) {
        this.mGestureDetector.onTouchEvent(MotionEvent.obtain(motionEvent));
    }
}
