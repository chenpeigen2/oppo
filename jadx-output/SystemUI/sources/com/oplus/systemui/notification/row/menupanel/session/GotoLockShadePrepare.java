package com.oplus.systemui.notification.row.menupanel.session;

import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class GotoLockShadePrepare implements OverlayMenuPrepare {
    public boolean cancelled;
    private final ILockScreenExtStateController lockScreenExtStateController;
    private final Function0 onStartSideEffect;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.row.menupanel.session.GotoLockShadePrepare$start$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ OverlayMenuPrepareCallback $callback;
        public /* synthetic */ GotoLockShadePrepare this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.this$0.cancelled) {
                return;
            }
            this.$callback.onReady();
        }
    }

    public GotoLockShadePrepare(ILockScreenExtStateController iLockScreenExtStateController, Function0 function0) {
        this.lockScreenExtStateController = iLockScreenExtStateController;
        this.onStartSideEffect = function0;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPrepare
    public final void cancel() {
        this.cancelled = true;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPrepare
    public void start(OverlayMenuPrepareCallback overlayMenuPrepareCallback) {
        this.cancelled = false;
        this.onStartSideEffect.invoke();
        ILockScreenExtStateController iLockScreenExtStateController = this.lockScreenExtStateController;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$callback = overlayMenuPrepareCallback;
        VarHandle.storeStoreFence();
        ILockScreenExtStateController.tryGotoShadeLockState$default(iLockScreenExtStateController, "LongPressRowOnLockScreen", 0.0f, anonymousClass1, 20);
    }
}
