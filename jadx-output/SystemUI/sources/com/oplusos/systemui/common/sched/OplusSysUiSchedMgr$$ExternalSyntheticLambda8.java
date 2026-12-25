package com.oplusos.systemui.common.sched;

import android.os.Handler;
import com.oplusos.systemui.common.concurrency.OplusThreadFactoryImpl;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusSysUiSchedMgr$$ExternalSyntheticLambda8 implements Function0 {
    public /* synthetic */ OplusSysUiSchedMgr f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusSysUiSchedMgr oplusSysUiSchedMgr = this.f$0;
        Handler handler = new Handler(OplusThreadFactoryImpl.INSTANCE.buildNewThread("GestureBackground", -2).getLooper());
        OplusSysUiSchedMgr.AnonymousClass2 anonymousClass2 = new OplusSysUiSchedMgr.AnonymousClass2(1);
        anonymousClass2.this$0 = oplusSysUiSchedMgr;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass2);
        return handler;
    }
}
