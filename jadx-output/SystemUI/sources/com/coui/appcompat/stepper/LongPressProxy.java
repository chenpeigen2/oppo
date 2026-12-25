package com.coui.appcompat.stepper;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.GestureDetectorCompat;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LongPressProxy {
    public final GestureDetectorCompat mGestureDetectorCompat;
    public final AnonymousClass1 mGestureListener;
    public MyHandler mHandler = new MyHandler(Looper.getMainLooper());
    public View.OnTouchListener mOnTouchListener;
    public Runnable mRunnable;
    public View mView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MyHandler extends Handler {
        public MyHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            int i = message.what;
            LongPressProxy longPressProxy = LongPressProxy.this;
            if (i == 1) {
                longPressProxy.mRunnable.run();
            } else if (i == 2 && longPressProxy.mView.isEnabled()) {
                longPressProxy.mRunnable.run();
                sendEmptyMessageDelayed(2, 100L);
            }
        }
    }

    public LongPressProxy(View view, Runnable runnable) {
        this.mView = view;
        this.mRunnable = runnable;
        this.mGestureDetectorCompat = new GestureDetectorCompat(this.mView.getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: com.coui.appcompat.stepper.LongPressProxy.1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent motionEvent) {
                super.onLongPress(motionEvent);
                LongPressProxy.this.mHandler.sendEmptyMessage(2);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent motionEvent) {
                LongPressProxy.this.mHandler.sendEmptyMessage(1);
                return true;
            }
        });
        View view2 = this.mView;
        LongPressProxy$$ExternalSyntheticLambda0 longPressProxy$$ExternalSyntheticLambda0 = new LongPressProxy$$ExternalSyntheticLambda0();
        longPressProxy$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        view2.setOnTouchListener(longPressProxy$$ExternalSyntheticLambda0);
    }

    public final void release() {
        MyHandler myHandler = this.mHandler;
        if (myHandler != null) {
            myHandler.removeCallbacksAndMessages(null);
            this.mHandler = null;
        }
        View view = this.mView;
        if (view != null) {
            view.setOnTouchListener(null);
            this.mView.removeCallbacks(this.mRunnable);
            this.mView = null;
        }
        this.mRunnable = null;
        this.mOnTouchListener = null;
    }

    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.mOnTouchListener = onTouchListener;
    }
}
