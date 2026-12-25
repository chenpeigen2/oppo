package com.oplusos.keyguard;

import android.view.MotionEvent;
import android.view.View;
import com.android.keyguard.OplusLockIconView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusLockIconViewController {
    boolean dragDownToLock(MotionEvent motionEvent, boolean z, float f);

    float getBottom();

    int getLockHeight();

    float getTop();

    View getView();

    void setAlpha(float f);

    void setBouncerHideAmount(float f);

    void setLockIconView(OplusLockIconView oplusLockIconView);

    boolean willHandleTouchWhileDozing(MotionEvent motionEvent);
}
