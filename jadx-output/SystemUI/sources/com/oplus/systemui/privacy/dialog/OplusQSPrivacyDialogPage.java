package com.oplus.systemui.privacy.dialog;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import com.oplus.systemui.media.output.page.IOplusPage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class OplusQSPrivacyDialogPage implements IOplusPage {
    private final Context context;
    private final OplusQSPrivacyDialogController dialogController;

    public OplusQSPrivacyDialogPage(Context context, OplusQSPrivacyDialogController oplusQSPrivacyDialogController) {
        this.context = context;
        this.dialogController = oplusQSPrivacyDialogController;
    }

    public final Context getContext() {
        return this.context;
    }

    public final OplusQSPrivacyDialogController getDialogController() {
        return this.dialogController;
    }

    @Override // com.oplus.systemui.media.output.page.IOplusPage
    public abstract /* synthetic */ View getView();

    @Override // com.oplus.systemui.media.output.page.IOplusPage
    public final void onBack() {
    }

    public void onConfigChanged(Configuration configuration) {
    }

    @Override // com.oplus.systemui.media.output.page.IOplusPage
    public final void onDismiss() {
    }

    @Override // com.oplus.systemui.media.output.page.IOplusPage
    public final void onShow() {
    }
}
