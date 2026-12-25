package com.oplus.systemui.privacy.dialog;

import android.view.View;
import com.android.systemui.privacy.OplusPrivacyDialogEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusPrivacyDialogExImpl implements OplusPrivacyDialogEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusPrivacyDialogExImpl";
    private final OplusQSPrivacyDialogController oplusQSPrivacyDialogController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusPrivacyDialogExImpl(OplusQSPrivacyDialogController oplusQSPrivacyDialogController) {
        this.oplusQSPrivacyDialogController = oplusQSPrivacyDialogController;
    }

    @Override // com.android.systemui.privacy.OplusPrivacyDialogEx
    public void showDialog(View view) {
        this.oplusQSPrivacyDialogController.showDialog(view);
    }
}
