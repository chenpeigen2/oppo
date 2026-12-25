package com.oplus.systemui.subdisplay.security;

import android.util.Log;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SubContinueTipController$mResetTipTitle$1 implements Runnable {
    public /* synthetic */ SubContinueTipController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        SubContinueTipController subContinueTipController = this.this$0;
        subContinueTipController.mTipsTitle = subContinueTipController.getDefaultTipTitle();
        SubContinueTipController subContinueTipController2 = this.this$0;
        subContinueTipController2.mTipsContent = subContinueTipController2.getTipContent(false);
        SubContinueTipController subContinueTipController3 = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("mResetTipTitle mTipsTitle=", subContinueTipController3.mTipsTitle, " , mTipsContent=", subContinueTipController3.mTipsContent, "SubContinueTipController-->"));
        }
        SubContinueTipController subContinueTipController4 = this.this$0;
        subContinueTipController4.notifyTipsUpdateInner(subContinueTipController4.mTipsTitle, this.this$0.mTipsContent);
    }
}
