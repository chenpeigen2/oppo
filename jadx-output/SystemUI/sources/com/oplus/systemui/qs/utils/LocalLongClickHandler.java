package com.oplus.systemui.qs.utils;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LocalLongClickHandler {
    public static final Companion Companion = new Companion();
    private final Runnable countDownRunnable;
    public float mLastMotionX;
    public float mLastMotionY;
    private final AtomicBoolean mIsEnabled = new AtomicBoolean(false);
    private final AtomicBoolean mIsRelease = new AtomicBoolean(true);
    private final AtomicReference<View.OnLongClickListener> mLongClickListener = new AtomicReference<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public LocalLongClickHandler() {
        LocalLongClickHandler$countDownRunnable$1 localLongClickHandler$countDownRunnable$1 = new LocalLongClickHandler$countDownRunnable$1();
        localLongClickHandler$countDownRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.countDownRunnable = localLongClickHandler$countDownRunnable$1;
    }

    private final void setMotionEvent(MotionEvent motionEvent) {
        this.mLastMotionX = motionEvent.getX();
        this.mLastMotionY = motionEvent.getY();
    }

    public final View.OnLongClickListener getLongClickListener() {
        return this.mLongClickListener.get();
    }

    public final void onTouch(View view, MotionEvent motionEvent) {
        if (this.mIsEnabled.get()) {
            int action = motionEvent.getAction();
            if (action == 0) {
                setMotionEvent(motionEvent);
                this.mIsRelease.set(false);
                view.removeCallbacks(this.countDownRunnable);
                view.postDelayed(this.countDownRunnable, ViewConfiguration.getLongPressTimeout());
                return;
            }
            if (action != 1) {
                if (action == 2) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    if (Math.abs(this.mLastMotionX - x) > 20.0f || Math.abs(this.mLastMotionY - y) > 20.0f) {
                        this.mIsRelease.set(true);
                        return;
                    }
                    return;
                }
                if (action != 3) {
                    return;
                }
            }
            this.mIsRelease.set(true);
        }
    }

    public final boolean setEnable(boolean z) {
        return this.mIsEnabled.compareAndSet(!z, z);
    }

    public final void setLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.mLongClickListener.set(onLongClickListener);
    }
}
