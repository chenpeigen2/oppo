package com.oplus.systemui.privacy.dialog;

import android.view.View;
import com.oplus.systemui.privacy.dialog.OplusQSPrivacyDialogController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQSPrivacyDialogSubPageAdapter$clickListener$1 implements View.OnClickListener {
    public /* synthetic */ OplusQSPrivacyDialogController.Callback $call;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object tag = view.getTag();
        PrivacyGroupElement privacyGroupElement = tag instanceof PrivacyGroupElement ? (PrivacyGroupElement) tag : null;
        if (privacyGroupElement != null) {
            ((OplusQSPrivacyDialogController$callBack$1) this.$call).startActivity(privacyGroupElement.getPackageName(), privacyGroupElement.getUserId(), privacyGroupElement.getNavigationIntent(), view);
        }
    }
}
