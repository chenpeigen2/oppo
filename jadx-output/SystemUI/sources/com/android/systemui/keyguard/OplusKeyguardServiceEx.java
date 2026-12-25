package com.android.systemui.keyguard;

import android.os.IBinder;
import com.android.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationController;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class OplusKeyguardServiceEx {
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    public OplusKgdTransitionAnimationController getOplusKgdTransitionAnimationController() {
        return new OplusKgdTransitionAnimationController();
    }

    public void onScreenTurnedOn() {
    }

    public void onStartedGoingToSleep(int i) {
    }

    public void onTransitionConsumed(IBinder iBinder, boolean z) {
    }

    public void performNearbyUnlockKeyguard(long j, byte[] bArr) {
    }
}
