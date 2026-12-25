package com.oplus.systemui.keyguard.clockstyle;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl;
import com.oplus.systemui.keyguard.watcher.OplusKeyguardWatcher;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardStyleClockControllerImpl$oplusKeyguardWatcherObserver$1 implements OplusKeyguardWatcher.Observer {
    public /* synthetic */ KeyguardStyleClockControllerImpl this$0;

    @Override // com.oplus.systemui.keyguard.watcher.OplusKeyguardWatcher.Observer
    public final void onOplusKeyguardLoad(boolean z) {
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("onOplusKeyguardLoad success = ", "KeyguardStyleClockController", z);
        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
        Handler handler = keyguardStyleClockControllerImpl.mainHandler;
        KeyguardStyleClockControllerImpl.AnonymousClass5 anonymousClass5 = new KeyguardStyleClockControllerImpl.AnonymousClass5(11);
        anonymousClass5.this$0 = keyguardStyleClockControllerImpl;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass5);
    }

    @Override // com.oplus.systemui.keyguard.watcher.OplusKeyguardWatcher.Observer
    public /* bridge */ /* synthetic */ void onSetBackground(Drawable drawable) {
        super.onSetBackground(drawable);
    }
}
