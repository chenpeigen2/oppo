package com.oplus.systemui.statusbar.policy;

import com.oplus.systemui.qs.helper.QSFragmentHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusBrightnessMirrorController$beginClosingCallback$1 implements QSFragmentHelper.BeginClosingCallback {
    public /* synthetic */ OplusBrightnessMirrorController this$0;

    @Override // com.oplus.systemui.qs.helper.QSFragmentHelper.BeginClosingCallback
    public final void onClosingBegin() {
        OplusBrightnessMirrorController oplusBrightnessMirrorController = this.this$0;
        if (oplusBrightnessMirrorController.mBrightnessMirror.getVisibility() == 0) {
            oplusBrightnessMirrorController.hideMirrorDirect();
        }
    }

    @Override // com.oplus.systemui.qs.helper.QSFragmentHelper.BeginClosingCallback
    public final void onClosingEnd() {
    }
}
