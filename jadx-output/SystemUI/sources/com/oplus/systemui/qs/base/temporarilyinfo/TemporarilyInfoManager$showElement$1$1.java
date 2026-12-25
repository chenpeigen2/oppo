package com.oplus.systemui.qs.base.temporarilyinfo;

import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class TemporarilyInfoManager$showElement$1$1 implements Runnable {
    public /* synthetic */ TemporarilyInfoView $temporarilyView;
    public /* synthetic */ TemporarilyInfoManager this$0;

    @Override // java.lang.Runnable
    public final void run() throws NoSuchFieldException {
        TemporarilyInfoManager temporarilyInfoManager = this.this$0;
        TemporarilyInfoView temporarilyInfoView = this.$temporarilyView;
        TemporarilyInfoManager$showElement$1$1$$ExternalSyntheticLambda0 temporarilyInfoManager$showElement$1$1$$ExternalSyntheticLambda0 = new TemporarilyInfoManager$showElement$1$1$$ExternalSyntheticLambda0();
        temporarilyInfoManager$showElement$1$1$$ExternalSyntheticLambda0.f$0 = temporarilyInfoManager;
        VarHandle.storeStoreFence();
        TemporarilyInfoManager.access$animateHide(temporarilyInfoManager, temporarilyInfoView, temporarilyInfoManager$showElement$1$1$$ExternalSyntheticLambda0);
    }
}
