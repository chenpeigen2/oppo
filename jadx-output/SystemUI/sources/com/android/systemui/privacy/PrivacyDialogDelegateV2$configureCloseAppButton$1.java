package com.android.systemui.privacy;

import android.view.View;
import com.android.systemui.privacy.PrivacyDialogDelegateV2;
import com.android.systemui.statusbar.phone.SystemUIDialog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PrivacyDialogDelegateV2$configureCloseAppButton$1 implements View.OnClickListener {
    public /* synthetic */ SystemUIDialog $dialog;
    public /* synthetic */ PrivacyDialogDelegateV2 this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object tag = view.getTag();
        if (tag != null) {
            PrivacyDialogDelegateV2 privacyDialogDelegateV2 = this.this$0;
            SystemUIDialog systemUIDialog = this.$dialog;
            PrivacyDialogDelegateV2.PrivacyElement privacyElement = (PrivacyDialogDelegateV2.PrivacyElement) tag;
            privacyDialogDelegateV2.closeApp.invoke(privacyElement.getPackageName(), Integer.valueOf(privacyElement.getUserId()));
            PrivacyDialogDelegateV2.access$closeAppTransition(privacyDialogDelegateV2, systemUIDialog, privacyElement.getPackageName(), privacyElement.getUserId());
        }
    }
}
