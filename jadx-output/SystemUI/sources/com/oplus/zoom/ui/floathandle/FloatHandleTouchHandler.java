package com.oplus.zoom.ui.floathandle;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.oplus.zoom.ui.common.UiLogUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class FloatHandleTouchHandler extends GestureDetector.SimpleOnGestureListener {
    private static final int SCROLL_DO = 1;
    private static final float SCROLL_MIN_ANGEL = 0.363f;
    private static final int SCROLL_UNDO = 0;
    private static final int SCROLL_UNSET = -1;
    private static final String TAG = "FloatHandle";
    private Context mContext;
    private int mCurrentSide;
    private boolean mEventHandle;
    private FloatHandleView mFloatView;
    private GestureDetector mGestureDetector;
    private float mLiveTranslationY;
    private FloatHandleViewManager mManager;
    private int mScrollState = -1;
    private float mStartY;
    private FloatHandleStatus mStatus;
    private boolean mTouching;
    private float mWindowX;
    private float mWindowY;

    public FloatHandleTouchHandler(Context context, FloatHandleViewManager floatHandleViewManager, FloatHandleView floatHandleView, FloatHandleStatus floatHandleStatus, int i) {
        this.mContext = context;
        this.mManager = floatHandleViewManager;
        this.mFloatView = floatHandleView;
        this.mStatus = floatHandleStatus;
        this.mCurrentSide = i;
        this.mGestureDetector = new GestureDetector(this.mContext, this);
    }

    public boolean isTouching() {
        return this.mTouching;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        UiLogUtils.i("FloatHandle", "onFling");
        if (motionEvent == null || motionEvent2 == null) {
            UiLogUtils.i("FloatHandle", "onFling, motionEvent is null.");
            return false;
        }
        float fAbs = Math.abs(motionEvent2.getRawX() - motionEvent.getRawX());
        float fAbs2 = Math.abs(f);
        UiLogUtils.i("FloatHandle", "onFling, distance: " + fAbs + ", velocity: " + fAbs2);
        if (fAbs2 > this.mStatus.getVelocityOfFling() && fAbs > this.mStatus.getDistanceOfFling()) {
            this.mEventHandle = true;
            startZoomWindow();
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (this.mScrollState == -1) {
            this.mScrollState = 1;
            if (f2 != 0.0f && Math.abs(f / f2) > SCROLL_MIN_ANGEL) {
                int i = this.mCurrentSide;
                if ((i == 1 && f2 < 0.0f && f < 0.0f) || (f2 > 0.0f && f < 0.0f)) {
                    this.mScrollState = 0;
                } else if ((i == 2 && f2 < 0.0f && f > 0.0f) || (f2 > 0.0f && f > 0.0f)) {
                    this.mScrollState = 0;
                }
            }
        }
        if (this.mScrollState == 1) {
            this.mLiveTranslationY = this.mLiveTranslationY - f2;
            this.mFloatView.updateCurrentPosition(this.mWindowX, (int) (this.mStartY + r5));
            this.mFloatView.relayout();
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        UiLogUtils.i("FloatHandle", "onSingleTapUp");
        this.mEventHandle = true;
        startZoomWindow();
        return true;
    }

    public boolean processTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        motionEvent.setLocation(motionEvent.getRawX(), motionEvent.getRawY());
        this.mGestureDetector.onTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.mFloatView.clearMessage();
            this.mScrollState = -1;
            this.mStartY = this.mWindowY;
            this.mLiveTranslationY = 0.0f;
            this.mTouching = true;
            this.mEventHandle = false;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.mTouching = false;
            this.mFloatView.postDelayMsgToHalfHiddenState();
            this.mFloatView.avoidOverlappingBetweenGameBarAndFloatHandleAfterScroll();
            if (!this.mEventHandle) {
                this.mStatus.updateFloatHandlePosition(this.mCurrentSide, (int) this.mWindowX, (int) this.mWindowY);
            }
        }
        motionEvent.setLocation(x, y);
        return true;
    }

    public void setCurrentPosition(float f, float f2) {
        this.mWindowX = f;
        this.mWindowY = f2;
    }

    public void startZoomWindow() {
        this.mFloatView.removeFloatHandleViewWithAnim(true);
        this.mManager.getFloatHandleController().startZoomWindow(this.mStatus.getFloatHandleInfo());
    }
}
