package com.oplus.systemui.keyguard.oneshot;

import android.os.Handler;
import com.oplus.systemui.keyguard.oneshot.OneShotSurfaceHelper;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OneShotSurfaceHelper$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ Handler f$1;
    public /* synthetic */ OneShotSurfaceHelper f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Function0 function0 = this.f$0;
        Handler handler = this.f$1;
        OneShotSurfaceHelper oneShotSurfaceHelper = this.f$2;
        OneShotSurfaceHelper.Companion companion = OneShotSurfaceHelper.Companion;
        function0.invoke();
        OneShotSurfaceHelper$reparentToLauncher$2$1 oneShotSurfaceHelper$reparentToLauncher$2$1 = new OneShotSurfaceHelper$reparentToLauncher$2$1(0);
        oneShotSurfaceHelper$reparentToLauncher$2$1.this$0 = oneShotSurfaceHelper;
        VarHandle.storeStoreFence();
        handler.postDelayed(oneShotSurfaceHelper$reparentToLauncher$2$1, 24L);
        return Unit.INSTANCE;
    }
}
