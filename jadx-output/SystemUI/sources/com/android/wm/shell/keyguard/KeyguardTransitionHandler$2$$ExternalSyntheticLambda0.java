package com.android.wm.shell.keyguard;

import android.os.IBinder;
import android.window.TransitionInfo;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.keyguard.KeyguardTransitionHandler;
import com.android.wm.shell.transition.Transitions;
import java.lang.reflect.InvocationTargetException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class KeyguardTransitionHandler$2$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ KeyguardTransitionHandler.AnonymousClass2 f$0;
    public /* synthetic */ IBinder f$1;
    public /* synthetic */ WindowContainerTransaction f$2;
    public /* synthetic */ TransitionInfo f$3;
    public /* synthetic */ Transitions.TransitionFinishCallback f$4;

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.f$0.lambda$onTransitionFinished$0(this.f$1, this.f$2, this.f$3, this.f$4);
    }
}
