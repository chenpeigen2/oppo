package com.oplus.systemui.qs;

import android.content.Context;
import android.content.Intent;
import com.android.systemui.qs.deprecated.customize.IQSCustomizerController;
import com.oplus.systemui.qs.customize.OplusQSCustomizerController;
import com.oplusos.systemui.common.receiver.IReceiverListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusQSFooterViewController$$ExternalSyntheticLambda0 implements IReceiverListener {
    public /* synthetic */ OplusQSFooterViewController f$0;

    @Override // com.oplusos.systemui.common.receiver.IReceiverListener
    public final void onReceive(Context context, Intent intent) {
        OplusQSFooterViewController oplusQSFooterViewController = this.f$0;
        ((OplusQSFooterImpl) oplusQSFooterViewController.mView).updateEverything();
        IQSCustomizerController iQSCustomizerController = oplusQSFooterViewController.mQsPanelController.mQsCustomizerController;
        if (iQSCustomizerController != null) {
            ((OplusQSCustomizerController) iQSCustomizerController).hideCustomizer();
        }
    }
}
