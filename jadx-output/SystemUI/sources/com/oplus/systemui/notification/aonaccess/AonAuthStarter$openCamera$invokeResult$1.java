package com.oplus.systemui.notification.aonaccess;

import com.oplus.systemui.notification.aon.AonAuthManager;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AonAuthStarter$openCamera$invokeResult$1 implements Runnable {
    public /* synthetic */ Function1 $onGetAonAuthResult;
    public /* synthetic */ AonAuthStarter this$0;

    @Override // java.lang.Runnable
    public final void run() {
        Function1 function1 = this.$onGetAonAuthResult;
        Boolean aonAuthResult = ((AonAuthManager) this.this$0.aonAuthManager.get()).getAonAuthResult();
        function1.invoke(Boolean.valueOf(aonAuthResult != null ? aonAuthResult.booleanValue() : false));
        this.this$0.onGetAonAuthCallbacks.remove(this);
    }
}
