package com.oplus.systemui.privacy.dialog;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsPrivacyDialogSubPage$createPageView$1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusQsPrivacyDialogSubPage this$0;

    public /* synthetic */ OplusQsPrivacyDialogSubPage$createPageView$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                ((OplusQSPrivacyDialogController$callBack$1) this.this$0.getDialogController().getCallBack()).closeApp(this.this$0.getPrivacyElement().getPackageName(), this.this$0.getPrivacyElement().getUserId(), this.this$0.getPrivacyElement().getApplicationName());
                break;
            default:
                ((OplusQSPrivacyDialogController$callBack$1) this.this$0.getDialogController().getCallBack()).startActivity(this.this$0.getPrivacyElement().getPackageName(), this.this$0.getPrivacyElement().getUserId(), this.this$0.getPrivacyElement().getNavigationIntent(), view);
                break;
        }
    }
}
