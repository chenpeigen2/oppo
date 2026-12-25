package com.oplus.glcomponent.utils;

import android.opengl.GLSurfaceView;
import android.os.Looper;
import android.view.Choreographer;
import com.oplus.glcomponent.math.MathUtils;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FPSThrottler implements Choreographer.FrameCallback {
    public static final Companion Companion = new Companion(null);
    public static final int HIGH_FPS = 60;
    private static final long INVALIDATE_LONG = -1;
    public static final int LOWER_FPS = 14;
    public static final int LOWEST_FPS = 4;
    public static final int LOW_FPS = 18;
    public static final int MED_FPS = 30;
    public static final int MIN_FPS = 1;
    private static final long NANOS_PER_SECOND = 1000000000;
    public static final int POWER_SAVE_FPS = 5;
    private static final String TAG = "FPSThrottler";
    private GLSurfaceView mGLSurfaceView;
    private boolean mIsPowerSaveMode;
    private int mFps = 60;
    private volatile long mFrameTimeNanos = 16666666;
    private final AtomicBoolean mContinuousRendering = new AtomicBoolean(true);
    private final AtomicBoolean mIsDrawing = new AtomicBoolean(false);
    private final AtomicBoolean mRequestRender = new AtomicBoolean(false);
    private long mLastFrameTimeNanos = -1;

    private final boolean isMainThread() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    private final void updateFrameTime() {
        int i = this.mContinuousRendering.get() ? this.mFps : 60;
        Debugger debugger = Debugger.INSTANCE;
        if (debugger.isDevelopMode()) {
            debugger.d(Intrinsics.stringPlus(Integer.valueOf(i), "FPSThrottler:: updateFrameTime: "));
        }
        this.mFrameTimeNanos = NANOS_PER_SECOND / i;
    }

    public final void beginFrame() {
        this.mIsDrawing.set(true);
    }

    public final void destroy() {
        pause();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        if (this.mLastFrameTimeNanos == -1) {
            this.mLastFrameTimeNanos = j;
            requestRendering();
        } else if (!this.mIsDrawing.get() && j - this.mLastFrameTimeNanos >= this.mFrameTimeNanos) {
            if (this.mContinuousRendering.get() || this.mRequestRender.get()) {
                requestRendering();
                this.mRequestRender.compareAndSet(true, false);
            }
            this.mLastFrameTimeNanos += this.mFrameTimeNanos;
        }
        Choreographer.getInstance().postFrameCallback(this);
    }

    public final void endFrame(int i) {
        if (this.mIsPowerSaveMode) {
            i /= 2;
        }
        if (this.mFps != i) {
            this.mFps = MathUtils.INSTANCE.clamp(i, 1, 60);
            updateFrameTime();
        }
        this.mIsDrawing.set(false);
    }

    public final void pause() {
        Debugger debugger = Debugger.INSTANCE;
        if (debugger.isDevelopMode()) {
            debugger.d("FPSThrottler::pause");
        }
        if (!isMainThread()) {
            a$$ExternalSyntheticBUOutline0.m("FPSThrottler.pause(). Must run in UIThread.");
            return;
        }
        GLSurfaceView gLSurfaceView = this.mGLSurfaceView;
        if (gLSurfaceView != null) {
            gLSurfaceView.getClass();
            gLSurfaceView.setRenderMode(1);
            this.mGLSurfaceView = null;
        }
        Choreographer.getInstance().removeFrameCallback(this);
        requestRendering();
    }

    public final void requestRendering(boolean z) {
        if (!this.mContinuousRendering.get()) {
            this.mRequestRender.set(true);
        }
        if (z) {
            requestRendering();
        }
    }

    public final void resume(GLSurfaceView gLSurfaceView) {
        Debugger debugger = Debugger.INSTANCE;
        if (debugger.isDevelopMode()) {
            debugger.d("FPSThrottler:: resume");
        }
        if (!isMainThread()) {
            a$$ExternalSyntheticBUOutline0.m("FPSThrottler.resume(). Must run in UIThread.");
            return;
        }
        this.mGLSurfaceView = gLSurfaceView;
        if (gLSurfaceView != null) {
            gLSurfaceView.getClass();
            gLSurfaceView.setRenderMode(0);
        }
        this.mRequestRender.set(false);
        this.mIsDrawing.set(false);
        updateFrameTime();
        Choreographer.getInstance().removeFrameCallback(this);
        this.mLastFrameTimeNanos = -1L;
        Choreographer.getInstance().postFrameCallback(this);
    }

    public final void setContinuousRendering(boolean z) {
        Debugger debugger = Debugger.INSTANCE;
        if (debugger.isDevelopMode()) {
            debugger.d(Intrinsics.stringPlus(Boolean.valueOf(z), "FPSThrottler:: setContinuousRendering: "));
        }
        this.mContinuousRendering.set(z);
    }

    public final void setPowerSaveMode(boolean z) {
        this.mIsPowerSaveMode = z;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private final void requestRendering() {
        GLSurfaceView gLSurfaceView = this.mGLSurfaceView;
        if (gLSurfaceView != null) {
            gLSurfaceView.getClass();
            gLSurfaceView.requestRender();
        }
    }
}
