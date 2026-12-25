package com.android.systemui.ambient.touch.scrim;

import android.os.PowerManager;
import android.os.SystemClock;
import com.android.systemui.shade.ShadeExpansionChangeEvent;
import com.android.systemui.unfold.util.CallbackController;
import java.lang.invoke.VarHandle;
import java.util.HashSet;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class BouncerlessScrimController implements ScrimController, CallbackController {
    public final HashSet mCallbacks = new HashSet();
    public final Executor mExecutor;
    public final PowerManager mPowerManager;

    public BouncerlessScrimController(Executor executor, PowerManager powerManager) {
        this.mExecutor = executor;
        this.mPowerManager = powerManager;
    }

    @Override // com.android.systemui.ambient.touch.scrim.ScrimController
    public final void expand(ShadeExpansionChangeEvent shadeExpansionChangeEvent) {
        if (shadeExpansionChangeEvent.getExpanded()) {
            this.mPowerManager.wakeUp(SystemClock.uptimeMillis(), 4, "com.android.systemui:SwipeUp");
            Executor executor = this.mExecutor;
            BouncerlessScrimController$$ExternalSyntheticLambda0 bouncerlessScrimController$$ExternalSyntheticLambda0 = new BouncerlessScrimController$$ExternalSyntheticLambda0();
            bouncerlessScrimController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(bouncerlessScrimController$$ExternalSyntheticLambda0);
            return;
        }
        Executor executor2 = this.mExecutor;
        BouncerlessScrimController$$ExternalSyntheticLambda2 bouncerlessScrimController$$ExternalSyntheticLambda2 = new BouncerlessScrimController$$ExternalSyntheticLambda2(2);
        bouncerlessScrimController$$ExternalSyntheticLambda2.f$0 = this;
        bouncerlessScrimController$$ExternalSyntheticLambda2.f$1 = shadeExpansionChangeEvent;
        VarHandle.storeStoreFence();
        executor2.execute(bouncerlessScrimController$$ExternalSyntheticLambda2);
    }
}
