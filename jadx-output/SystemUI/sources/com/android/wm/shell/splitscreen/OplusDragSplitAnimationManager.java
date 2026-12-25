package com.android.wm.shell.splitscreen;

import android.app.ActivityManager;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.systemui.bluetooth.qsdialog.DeviceItem$$ExternalSyntheticOutline0;
import com.oplus.zoomwindow.OplusZoomWindowManager;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class OplusDragSplitAnimationManager {
    private static final int ANIMATION_DURATION = 300;
    private static final int ANIMATION_UNIT = 1;
    public static final float DRAG_INITIAL_SCALE = 1.0f;
    public static final int DRAG_OVER_STATE = 7;
    private static final float INITIAL_SCALE = 1.0f;
    public static final int INITIAL_STATE = 0;
    private static final int MSG_HANDLE_CHANGESTATE = 1;
    private static final int MSG_HANDLE_TOUCHSTATE = 0;
    public static final int NORMAL_STATE = 1;
    public static final int REPLACE_STATE = 5;
    private static final String TAG = "OplusDragSplitAnimationManager";
    public static final int TO_DRAG_OVER_STATE = 8;
    public static final int TO_NORMAL_STATE = 2;
    public static final int TO_REPLACE_STATE = 6;
    public static final int TO_ZOOM_STATE = 4;
    public static final int ZOOM_STATE = 3;
    private DragLeashHandler mDragLeashHandler;
    private int mScreenHeight;
    private int mScreenWidth;
    private float mZoomScale;
    private int mCurrentAnimationState = 0;
    private int mBeforeUpState = 0;
    private Rect mZoomRect = new Rect();
    private Rect mSplitToZoomRect = new Rect();
    private Rect mMotionBounds = new Rect();
    private Rect mNonMotionBounds = new Rect();
    private Point mCurrentTargetPosition = new Point();
    private Point mCurrentDragPosition = new Point();
    private Rect mCurrentDragBounds = new Rect();
    private Rect mCurrentTargetBounds = new Rect();
    private float mCurrentDragSurfaceScale = 1.0f;
    private PointF mCurrentMovePosition = new PointF();
    private boolean mDetermineSupportZoomMode = false;
    private boolean mUnSupportZoomMode = false;
    private ArrayList<String> mNotAllowDragToZoomBlackList = new ArrayList<>(Arrays.asList("com.android.intentresolver/.ChooserActivity"));
    private Handler mAnimationHandler = new Handler() { // from class: com.android.wm.shell.splitscreen.OplusDragSplitAnimationManager.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                OplusDragSplitAnimationManager.this.handleTouchStateInner((SplitControlBarTouchState) message.obj);
            } else {
                if (i != 1) {
                    return;
                }
                OplusDragSplitAnimationManager.this.handleChangeStateInner(((Integer) message.obj).intValue());
            }
        }
    };
    private int mUserId = ActivityManager.getCurrentUser();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface DragLeashHandler {
        default void cancleCurrentAnimation() {
        }

        default void finishAnimation() {
        }

        default String getMotionTopActivityName() {
            return null;
        }

        default String getMotionTopAppPackageName() {
            return null;
        }

        default void moveDragLeash(SplitControlBarTouchState splitControlBarTouchState) {
        }

        default void startAnimation(Point point, Point point2, Point point3, Point point4, Rect rect, Rect rect2, Rect rect3, Rect rect4, float f, float f2, float f3, int i, int i2) {
        }

        default void vibrateWidthSpecilEffect(int i) {
        }
    }

    public OplusDragSplitAnimationManager(DragLeashHandler dragLeashHandler) {
        this.mDragLeashHandler = dragLeashHandler;
    }

    private boolean allowEnterZoomMode(String str) {
        if (str != null && this.mNotAllowDragToZoomBlackList.contains(str)) {
            return false;
        }
        if (this.mDetermineSupportZoomMode) {
            return this.mUnSupportZoomMode;
        }
        if (str == null) {
            return false;
        }
        OplusZoomWindowManager oplusZoomWindowManager = OplusZoomWindowManager.getInstance();
        int i = this.mUserId;
        String str2 = TAG;
        this.mUnSupportZoomMode = oplusZoomWindowManager.isSupportZoomMode(str, i, str2, (Bundle) null);
        this.mDetermineSupportZoomMode = true;
        StringBuilder sb = new StringBuilder("isSupportZoomMode:");
        DeviceItem$$ExternalSyntheticOutline0.m(" pkg:", str, " mUserId:", sb, this.mUnSupportZoomMode);
        Fragment$5$$ExternalSyntheticOutline0.m(this.mUserId, str2, sb);
        return this.mUnSupportZoomMode;
    }

    private int calculateCropChange(Rect rect, Rect rect2) {
        int i = rect.left - rect2.left;
        if (i <= 0) {
            i = -i;
        }
        int i2 = rect.top - rect2.top;
        if (i2 <= 0) {
            i2 = -i2;
        }
        if (i <= i2) {
            i = i2;
        }
        int i3 = rect.right - rect2.right;
        if (i3 <= 0) {
            i3 = -i3;
        }
        if (i <= i3) {
            i = i3;
        }
        int i4 = rect.bottom - rect2.bottom;
        if (i4 <= 0) {
            i4 = -i4;
        }
        return i > i4 ? i : i4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x022f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleChangeStateInner(int r21) {
        /*
            Method dump skipped, instructions count: 584
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.splitscreen.OplusDragSplitAnimationManager.handleChangeStateInner(int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleTouchStateInner(SplitControlBarTouchState splitControlBarTouchState) {
        int i;
        int i2;
        Message messageObtainMessage = this.mAnimationHandler.obtainMessage();
        messageObtainMessage.what = 1;
        String str = TAG;
        StringBuilder sb = new StringBuilder("handleTouchStateInner transfer to:");
        sb.append(splitControlBarTouchState.getTouchArea());
        sb.append(" currentAnimationState:");
        Fragment$5$$ExternalSyntheticOutline0.m(this.mCurrentAnimationState, str, sb);
        int touchArea = splitControlBarTouchState.getTouchArea();
        if (touchArea == 0) {
            int i3 = this.mCurrentAnimationState;
            if (i3 == 1 || i3 == 2) {
                return;
            }
            messageObtainMessage.obj = 1;
            this.mAnimationHandler.sendMessage(messageObtainMessage);
            return;
        }
        if (touchArea == 1) {
            int i4 = this.mCurrentAnimationState;
            if (i4 == 5 || i4 == 6) {
                return;
            }
            messageObtainMessage.obj = 5;
            this.mAnimationHandler.sendMessage(messageObtainMessage);
            return;
        }
        if (touchArea != 2) {
            if (touchArea != 3 || (i2 = this.mCurrentAnimationState) == 7 || i2 == 8) {
                return;
            }
            messageObtainMessage.obj = 7;
            this.mAnimationHandler.sendMessage(messageObtainMessage);
            return;
        }
        DragLeashHandler dragLeashHandler = this.mDragLeashHandler;
        if (dragLeashHandler == null || !allowEnterZoomMode(dragLeashHandler.getMotionTopActivityName()) || (i = this.mCurrentAnimationState) == 3 || i == 4) {
            return;
        }
        messageObtainMessage.obj = 3;
        this.mAnimationHandler.sendMessage(messageObtainMessage);
        this.mDragLeashHandler.vibrateWidthSpecilEffect(1);
    }

    public int getBeforeUpState() {
        return this.mBeforeUpState;
    }

    public int getCurrentAnimationState() {
        return this.mCurrentAnimationState;
    }

    public Rect getCurrentDragBounds() {
        return this.mCurrentDragBounds;
    }

    public float getCurrentDragSurfaceScale() {
        return this.mCurrentDragSurfaceScale;
    }

    public PointF getCurrentMovePosition() {
        return this.mCurrentMovePosition;
    }

    public Rect getCurrentTargetBounds() {
        return this.mCurrentTargetBounds;
    }

    public void handleTouchState(SplitControlBarTouchState splitControlBarTouchState) {
        this.mCurrentMovePosition.set(splitControlBarTouchState.getLastTouchPosition());
        this.mDragLeashHandler.moveDragLeash(splitControlBarTouchState);
        Message messageObtainMessage = this.mAnimationHandler.obtainMessage();
        messageObtainMessage.what = 0;
        messageObtainMessage.obj = splitControlBarTouchState;
        this.mAnimationHandler.sendMessage(messageObtainMessage);
    }

    public boolean needHideDimLayer() {
        int i = this.mBeforeUpState;
        return i == 2 || i == 6 || i == 1 || i == 5;
    }

    public void resetDragState() {
        this.mAnimationHandler.removeCallbacksAndMessages(null);
        this.mAnimationHandler = null;
        this.mDragLeashHandler = null;
    }

    public void setCurrentAnimationState(int i) {
        ExifInterface$$ExternalSyntheticOutline1.m(i, "### transferAnimation normal end to:", TAG);
        this.mCurrentAnimationState = i;
    }

    public void setCurrentDragBounds(int i, int i2, int i3, int i4) {
        this.mCurrentDragBounds.set(i, i2, i3, i4);
    }

    public void setCurrentDragPosition(int i, int i2) {
        this.mCurrentDragPosition.set(i, i2);
    }

    public void setCurrentDragSurfaceScale(float f) {
        this.mCurrentDragSurfaceScale = f;
    }

    public void setCurrentTargetBounds(int i, int i2, int i3, int i4) {
        this.mCurrentTargetBounds.set(i, i2, i3, i4);
    }

    public void setCurrentTargetPosition(int i, int i2) {
        this.mCurrentTargetPosition.set(i, i2);
    }

    public void setInitialBounds(Rect rect, Rect rect2, Rect rect3) {
        this.mMotionBounds.set(rect);
        this.mNonMotionBounds.set(rect2);
        this.mCurrentDragBounds.set(0, 0, this.mMotionBounds.width(), this.mMotionBounds.height());
        this.mCurrentTargetBounds.set(0, 0, this.mNonMotionBounds.width(), this.mNonMotionBounds.height());
        this.mSplitToZoomRect.set(rect3);
    }

    public void setScreenSize(int i, int i2) {
        this.mScreenWidth = i;
        this.mScreenHeight = i2;
    }

    public void setZoomRect(Rect rect) {
        this.mZoomRect.set(rect);
    }

    public void setZoomScale(float f) {
        this.mZoomScale = f;
    }
}
