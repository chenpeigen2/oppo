package com.oplus.systemui.navigationbar.gesture.swipeupgesture;

import android.content.Context;
import android.hardware.input.InputManagerGlobal;
import android.os.Handler;
import android.view.KeyEvent;
import android.widget.Toast;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SwipeUpGesturePostProcess {
    public SwipeUpGesturePostProcess$$ExternalSyntheticLambda1 mBackEventRunnable;
    public Handler mBackgroundHandler;
    public Context mContext;
    public long mDownTime;
    public boolean mHasSwipeOnceInMisTouch;
    public SwipeUpGesturePostProcess$$ExternalSyntheticLambda1 mHomeEventRunnable;
    public ArrayList mMisTouchAppWhiteList;
    public SwipeUpGesturePostProcess$$ExternalSyntheticLambda1 mMisTouchRunnable;
    public boolean mMistouchEnable;
    public Toast mNotifyMisTouchToast;
    public SwipeUpGestureManager mSwipeUpGestureManager;
    public SwipeUpGesturePostProcess$$ExternalSyntheticLambda0 mUpGestureMistouchStateListener;

    public final void sendEvent(int i, int i2, long j) {
        int i3;
        int i4;
        long j2;
        if (LogUtil.getNormalDebug()) {
            i3 = i;
            i4 = i2;
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("sendEvent action:", i4, i3, ",code:", ",flags:0,when:");
            j2 = j;
            sbM.append(j2);
            LogUtil.d(LogUtil.TAG_NAVBAR, "SwipeUpGesturePostProcess", sbM.toString());
        } else {
            i3 = i;
            i4 = i2;
            j2 = j;
        }
        InputManagerGlobal.getInstance().injectInputEvent(new KeyEvent(this.mDownTime, j2, i4, i3, 0, 0, -1, 0, 72, 257), 0);
    }
}
