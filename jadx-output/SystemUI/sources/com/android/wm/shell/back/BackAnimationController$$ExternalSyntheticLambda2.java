package com.android.wm.shell.back;

import android.hardware.input.InputManager;
import android.hardware.input.KeyGestureEvent;
import android.os.IBinder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class BackAnimationController$$ExternalSyntheticLambda2 implements InputManager.KeyGestureEventHandler {
    public /* synthetic */ BackAnimationController f$0;

    public final void handleKeyGestureEvent(KeyGestureEvent keyGestureEvent, IBinder iBinder) {
        this.f$0.lambda$registerBackGestureDelegate$7(keyGestureEvent, iBinder);
    }
}
