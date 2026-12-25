package com.oplus.systemui.keyguard.gesture;

import com.oplus.osense.OsenseResClient;
import com.oplusos.systemui.common.multiuser.MultiUserManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusBlackScreenGestureDoubleTapController$init$1 implements Runnable {
    public /* synthetic */ OplusBlackScreenGestureDoubleTapController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        OplusBlackScreenGestureDoubleTapController oplusBlackScreenGestureDoubleTapController = this.this$0;
        oplusBlackScreenGestureDoubleTapController.hasFeatureFace = oplusBlackScreenGestureDoubleTapController.context.getPackageManager().hasSystemFeature("android.hardware.biometrics.face");
        MultiUserManager.Companion.getInstance().addListener(this.this$0.mMultiUserListener);
        OplusBlackScreenGestureDoubleTapController.access$registerSettingsObserver(this.this$0);
        OplusBlackScreenGestureDoubleTapController.access$adjustDoubleClickEnabled(this.this$0, -2);
        this.this$0.osenseResClient = OsenseResClient.get(OplusBlackScreenGestureDoubleTapController.class);
    }
}
