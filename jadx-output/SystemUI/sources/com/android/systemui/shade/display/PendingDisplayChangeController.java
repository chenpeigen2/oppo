package com.android.systemui.shade.display;

import android.util.Log;
import com.android.systemui.CoreStartable;
import com.android.systemui.flags.RefactorFlagUtils;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.LazyKt__LazyJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PendingDisplayChangeController implements CoreStartable {
    private static final Companion Companion = new Companion();
    private static final String TAG = "PendingDispChangeContr";
    private final CoroutineScope backgroundScope;
    private final CoroutineScope mainScope;
    private final Lazy notificationShadeWindowController;
    private final kotlin.Lazy onPendingScreenTurningOn$delegate = LazyKt__LazyJVMKt.lazy(new PendingDisplayChangeController$$ExternalSyntheticLambda0());
    private final PowerInteractor powerInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public PendingDisplayChangeController(CoroutineScope coroutineScope, CoroutineScope coroutineScope2, Lazy lazy, PowerInteractor powerInteractor) {
        this.backgroundScope = coroutineScope;
        this.mainScope = coroutineScope2;
        this.notificationShadeWindowController = lazy;
        this.powerInteractor = powerInteractor;
    }

    private final MutableSharedFlow getOnPendingScreenTurningOn() {
        return (MutableSharedFlow) this.onPendingScreenTurningOn$delegate.getValue();
    }

    public final void onScreenTurningOn(int i, Runnable runnable) {
        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects com.android.window.flags.ensure_wallpaper_drawn_on_display_switch to be enabled.");
        if (i != 1) {
            runnable.run();
            return;
        }
        MutableSharedFlow onPendingScreenTurningOn = getOnPendingScreenTurningOn();
        PendingDisplayChangeController$toSingleShot$1 pendingDisplayChangeController$toSingleShot$1 = new PendingDisplayChangeController$toSingleShot$1();
        pendingDisplayChangeController$toSingleShot$1.$this_toSingleShot = runnable;
        pendingDisplayChangeController$toSingleShot$1.executed = new AtomicBoolean(false);
        VarHandle.storeStoreFence();
        if (onPendingScreenTurningOn.tryEmit(pendingDisplayChangeController$toSingleShot$1)) {
            return;
        }
        Log.e(TAG, "Could not send onComplete runnable to the flow");
        runnable.run();
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
