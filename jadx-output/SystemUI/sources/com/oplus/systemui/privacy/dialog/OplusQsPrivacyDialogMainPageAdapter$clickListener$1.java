package com.oplus.systemui.privacy.dialog;

import android.view.View;
import com.oplus.systemui.privacy.dialog.OplusQSPrivacyDialogController;
import com.oplusos.systemui.common.feature.FeatureOption;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsPrivacyDialogMainPageAdapter$clickListener$1 implements View.OnClickListener {
    public /* synthetic */ OplusQSPrivacyDialogController.Callback $call;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object tag = view.getTag();
        QSPrivacyDialogElement qSPrivacyDialogElement = tag instanceof QSPrivacyDialogElement ? (QSPrivacyDialogElement) tag : null;
        if (qSPrivacyDialogElement != null) {
            OplusQSPrivacyDialogController.Callback callback = this.$call;
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isExpRegion()) {
                ((OplusQSPrivacyDialogController$callBack$1) callback).showSubDialog(qSPrivacyDialogElement);
            } else {
                ((OplusQSPrivacyDialogController$callBack$1) callback).startActivity(qSPrivacyDialogElement.getPackageName(), qSPrivacyDialogElement.getUserId(), qSPrivacyDialogElement.getNavigationIntent(), view);
            }
        }
    }
}
