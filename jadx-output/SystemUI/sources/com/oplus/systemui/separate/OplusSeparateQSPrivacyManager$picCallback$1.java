package com.oplus.systemui.separate;

import com.android.systemui.privacy.PrivacyItemController;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusSeparateQSPrivacyManager$picCallback$1 implements PrivacyItemController.Callback {
    public /* synthetic */ OplusSeparateQSPrivacyManager this$0;

    @Override // com.android.systemui.privacy.PrivacyItemController.Callback
    public final void onPrivacyItemsChanged(List list) {
        OplusSeparateQSPrivacyManager oplusSeparateQSPrivacyManager = this.this$0;
        Executor executor = oplusSeparateQSPrivacyManager.backgroundExecutor;
        OplusSeparateQSPrivacyManager$picCallback$1$onPrivacyItemsChanged$1 oplusSeparateQSPrivacyManager$picCallback$1$onPrivacyItemsChanged$1 = new OplusSeparateQSPrivacyManager$picCallback$1$onPrivacyItemsChanged$1();
        oplusSeparateQSPrivacyManager$picCallback$1$onPrivacyItemsChanged$1.$privacyItems = list;
        oplusSeparateQSPrivacyManager$picCallback$1$onPrivacyItemsChanged$1.this$0 = oplusSeparateQSPrivacyManager;
        VarHandle.storeStoreFence();
        executor.execute(oplusSeparateQSPrivacyManager$picCallback$1$onPrivacyItemsChanged$1);
    }
}
