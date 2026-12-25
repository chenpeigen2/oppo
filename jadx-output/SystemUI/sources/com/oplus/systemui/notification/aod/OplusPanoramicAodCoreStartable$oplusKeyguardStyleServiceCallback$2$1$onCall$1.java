package com.oplus.systemui.notification.aod;

import android.os.Bundle;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplus.systemui.notification.aod.OplusPanoramicAodCoreStartable;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusPanoramicAodCoreStartable$oplusKeyguardStyleServiceCallback$2$1$onCall$1 implements Runnable {
    public /* synthetic */ Bundle $bundle;
    public /* synthetic */ String $method;
    public /* synthetic */ OplusPanoramicAodCoreStartable this$0;

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        if (!Intrinsics.areEqual(this.$method, "onAODUiStateChanged") || (bundle = this.$bundle) == null) {
            return;
        }
        OplusPanoramicAodCoreStartable oplusPanoramicAodCoreStartable = this.this$0;
        oplusPanoramicAodCoreStartable.setShouldUpdateUi(bundle.getBoolean("shouldUpdateUi", true));
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "OplusPanoramicAodCoreStartable", KeyguardLogger$$ExternalSyntheticOutline0.m("onCall shouldUpdateUi  ", oplusPanoramicAodCoreStartable.getShouldUpdateUi()), null, 8);
        if (!oplusPanoramicAodCoreStartable.getSwitchAodEnable()) {
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "OplusPanoramicAodCoreStartable", "onCall:switchAodEnable  false", null, 8);
            return;
        }
        if (!oplusPanoramicAodCoreStartable.getShouldUpdateUi() && !oplusPanoramicAodCoreStartable.isPanoramicAod) {
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "OplusPanoramicAodCoreStartable", "onCall:isPanoramicAod and shouldUpdateUi all false", null, 8);
            return;
        }
        OplusPanoramicAodCoreStartable.AnonymousClass1 anonymousClass1 = new OplusPanoramicAodCoreStartable.AnonymousClass1(1);
        anonymousClass1.this$0 = oplusPanoramicAodCoreStartable;
        VarHandle.storeStoreFence();
        if (oplusPanoramicAodCoreStartable.getShouldUpdateUi()) {
            anonymousClass1.run();
        } else {
            SystemUIThreadUtil.getMainHandler().postDelayed(anonymousClass1, 200L);
        }
    }
}
