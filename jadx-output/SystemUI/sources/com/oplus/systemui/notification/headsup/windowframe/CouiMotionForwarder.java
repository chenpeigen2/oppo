package com.oplus.systemui.notification.headsup.windowframe;

import android.view.MotionEvent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface CouiMotionForwarder {
    void forwardMotionEvent(MotionEvent motionEvent);

    void setDragYCallback(HeadsUpDragYCallback headsUpDragYCallback);
}
