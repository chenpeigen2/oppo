package com.oplus.systemui.qs;

import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.widget.OplusFgsManagerController;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusQSFooterViewController$$ExternalSyntheticLambda1 implements OplusFgsManagerController.OnNumberOfPackagesChangedListener {
    public /* synthetic */ OplusQSFooterViewController f$0;

    @Override // com.oplus.systemui.qs.widget.OplusFgsManagerController.OnNumberOfPackagesChangedListener
    public final void onNumberOfPackagesChanged(int i) {
        OplusQSFooterViewController oplusQSFooterViewController = this.f$0;
        OplusQSFooterImpl oplusQSFooterImpl = (OplusQSFooterImpl) oplusQSFooterViewController.mView;
        if (oplusQSFooterImpl.mListening) {
            OplusQSFooterImpl$$ExternalSyntheticLambda1 oplusQSFooterImpl$$ExternalSyntheticLambda1 = new OplusQSFooterImpl$$ExternalSyntheticLambda1(2);
            oplusQSFooterImpl$$ExternalSyntheticLambda1.f$0 = oplusQSFooterImpl;
            VarHandle.storeStoreFence();
            oplusQSFooterImpl.post(oplusQSFooterImpl$$ExternalSyntheticLambda1);
        }
        oplusQSFooterViewController.mFgsNumPkg = i;
        oplusQSFooterViewController.mShowFgs = i > 0;
        if (LogUtil.getNormalDebug()) {
            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i, "mFgsNumberListener numbPackages = ", LogUtil.TAG_QS, "OplusQSFooterViewController");
        }
    }
}
