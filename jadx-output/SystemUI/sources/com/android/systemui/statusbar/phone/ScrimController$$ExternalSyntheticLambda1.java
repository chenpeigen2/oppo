package com.android.systemui.statusbar.phone;

import com.android.systemui.statusbar.phone.ScrimController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ScrimController$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScrimController f$0;

    public /* synthetic */ ScrimController$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        ScrimController scrimController = this.f$0;
        switch (i) {
            case 0:
                ScrimController.Callback callback = scrimController.mCallback;
                int i2 = 1;
                if (callback != null) {
                    callback.onDisplayBlanked();
                    scrimController.mScreenBlankingCallbackCalled = true;
                }
                ScrimController$$ExternalSyntheticLambda1 scrimController$$ExternalSyntheticLambda1 = new ScrimController$$ExternalSyntheticLambda1(i2);
                scrimController$$ExternalSyntheticLambda1.f$0 = scrimController;
                VarHandle.storeStoreFence();
                scrimController.mBlankingTransitionRunnable = scrimController$$ExternalSyntheticLambda1;
                int i3 = scrimController.mScreenOn ? 32 : 500;
                ScrimController.debugLog$1("Fading out scrims with delay: " + i3);
                scrimController.mHandler.postDelayed(scrimController.mBlankingTransitionRunnable, (long) i3);
                break;
            default:
                scrimController.mBlankingTransitionRunnable = null;
                scrimController.mPendingFrameCallback = null;
                scrimController.mBlankScreen = false;
                scrimController.updateScrims();
                break;
        }
    }
}
