package com.android.systemui.navigationbar.buttons;

import android.content.Context;
import android.os.Handler;
import android.view.MotionEvent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class KeyButtonViewEx {
    public void disableCameraPreview() {
    }

    public Handler getGestureUIHandler() {
        return new Handler();
    }

    public int getKeyEventDeviceId(MotionEvent motionEvent) {
        return motionEvent.getDeviceId();
    }

    public int getKeyEventFlags(int i, int i2) {
        return i;
    }

    public void onMotionEvent(MotionEvent motionEvent, int i) {
    }

    public boolean sendEvent(int i, Context context) {
        return false;
    }
}
