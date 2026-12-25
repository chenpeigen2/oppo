package com.android.wm.shell.common.split;

import android.app.TaskInfo;
import android.content.Context;
import android.view.DragEvent;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.View;
import com.android.wm.shell.common.TouchInterceptLayer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class OffscreenTouchZone {
    private static final String TAG = "OffscreenTouchZone";
    private GestureDetector mGestureDetector;
    private TouchInterceptLayer mInterceptLayer;
    private final boolean mIsTopLeft;
    private final Runnable mOnClickRunnable;
    private final GestureDetector.SimpleOnGestureListener mTapDetector = new GestureDetector.SimpleOnGestureListener() { // from class: com.android.wm.shell.common.split.OffscreenTouchZone.1
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            OffscreenTouchZone.this.mOnClickRunnable.run();
            return true;
        }
    };
    private final View.OnDragListener mDragListener = new View.OnDragListener() { // from class: com.android.wm.shell.common.split.OffscreenTouchZone.2
        @Override // android.view.View.OnDragListener
        public boolean onDrag(View view, DragEvent dragEvent) {
            if (dragEvent.getAction() != 5) {
                return false;
            }
            OffscreenTouchZone.this.mOnClickRunnable.run();
            return false;
        }
    };
    private final View.OnTouchListener mTouchListener = new View.OnTouchListener() { // from class: com.android.wm.shell.common.split.OffscreenTouchZone.3
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return OffscreenTouchZone.this.mGestureDetector.onTouchEvent(motionEvent);
        }
    };

    public OffscreenTouchZone(boolean z, Runnable runnable) {
        this.mIsTopLeft = z;
        this.mOnClickRunnable = runnable;
    }

    public void inflate(Context context, SurfaceControl surfaceControl, TaskInfo taskInfo) {
        this.mGestureDetector = new GestureDetector(context, this.mTapDetector);
        TouchInterceptLayer touchInterceptLayer = new TouchInterceptLayer(TAG.concat(this.mIsTopLeft ? "TopLeft" : "BottomRight"));
        this.mInterceptLayer = touchInterceptLayer;
        touchInterceptLayer.inflate(surfaceControl, taskInfo.displayId);
        this.mInterceptLayer.show(Integer.MAX_VALUE);
        this.mInterceptLayer.setTouchListener(this.mTouchListener);
        this.mInterceptLayer.setDragListener(this.mDragListener);
    }

    public boolean isTopLeft() {
        return this.mIsTopLeft;
    }

    public void release(SurfaceControl.Transaction transaction) {
        TouchInterceptLayer touchInterceptLayer = this.mInterceptLayer;
        if (touchInterceptLayer != null) {
            touchInterceptLayer.release();
            this.mInterceptLayer = null;
        }
    }
}
