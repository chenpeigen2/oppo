package com.oplus.systemui.privacy.dialog;

import android.util.Log;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.oplus.systemui.media.output.page.OplusPageManager;
import com.oplus.systemui.privacy.dialog.OplusQSPrivacyDialogController;
import com.oplusos.systemui.common.util.LogUtil;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQSPrivacyDialogController$callBack$1 implements OplusQSPrivacyDialogController.Callback, OplusPageManager.OnPageChangedListener {
    public /* synthetic */ OplusQSPrivacyDialogController this$0;

    @Override // com.oplus.systemui.privacy.dialog.OplusQSPrivacyDialogController.Callback
    public void closeApp(String str, int i, CharSequence charSequence) {
        OplusQSPrivacyDialogController oplusQSPrivacyDialogController = this.this$0;
        OplusPageManager oplusPageManager = oplusQSPrivacyDialogController.pagesManager;
        if (oplusPageManager == null || !oplusPageManager.isRunning()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "closeApp packageName: ", str, "  userId: ", "  applicationName: ");
                sbM4621m.append((Object) charSequence);
                Log.d("SystemUi--QuickSettings", "QSPrivacyDialogController-->".concat(sbM4621m.toString()));
            }
            OplusQSPrivacyDialogController.access$collapseQs(oplusQSPrivacyDialogController);
            BuildersKt.launch$default(oplusQSPrivacyDialogController.scope, null, null, new OplusQSPrivacyDialogController$callBack$1$closeApp$2(i, str, null), 3);
            Toast.makeText(oplusQSPrivacyDialogController.context, oplusQSPrivacyDialogController.context.getString(R.string.oplus_qs_privacy_sub_dialog_close_app_toast, charSequence), 0).show();
        }
    }

    @Override // com.oplus.systemui.media.output.page.OplusPageManager.OnPageChangedListener
    public void onPageChanged(Object obj, Object obj2) {
        OplusQSPrivacyDialogController oplusQSPrivacyDialogController = this.this$0;
        Flow detailHeightFlow = oplusQSPrivacyDialogController.getDetailHeightFlow();
        MutableStateFlow mutableStateFlow = detailHeightFlow instanceof MutableStateFlow ? (MutableStateFlow) detailHeightFlow : null;
        if (mutableStateFlow != null) {
            mutableStateFlow.setValue(Integer.valueOf(oplusQSPrivacyDialogController.customHeight()));
        }
    }

    @Override // com.oplus.systemui.privacy.dialog.OplusQSPrivacyDialogController.Callback
    public void showSubDialog(QSPrivacyDialogElement qSPrivacyDialogElement) {
        OplusQSPrivacyDialogController.access$showSubDialogInner(this.this$0, qSPrivacyDialogElement);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
    @Override // com.oplus.systemui.privacy.dialog.OplusQSPrivacyDialogController.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void startActivity(java.lang.String r8, int r9, android.content.Intent r10, android.view.View r11) {
        /*
            r7 = this;
            com.oplus.systemui.privacy.dialog.OplusQSPrivacyDialogController r7 = r7.this$0
            com.oplus.systemui.media.output.page.OplusPageManager r0 = com.oplus.systemui.privacy.dialog.OplusQSPrivacyDialogController.access$getPagesManager$p(r7)
            if (r0 == 0) goto L10
            boolean r0 = r0.isRunning()
            r1 = 1
            if (r0 != r1) goto L10
            return
        L10:
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r0 == 0) goto L71
            java.lang.String r0 = "QuickSettings"
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r0)
            if (r0 == 0) goto L71
            if (r10 == 0) goto L44
            android.os.Bundle r0 = r10.getExtras()
            if (r0 == 0) goto L44
            java.util.Set r0 = r0.keySet()
            if (r0 == 0) goto L44
            r1 = r0
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            com.oplus.systemui.privacy.dialog.OplusQSPrivacyDialogController$callBack$1$$ExternalSyntheticLambda0 r5 = new com.oplus.systemui.privacy.dialog.OplusQSPrivacyDialogController$callBack$1$$ExternalSyntheticLambda0
            r5.<init>()
            r5.f$0 = r10
            java.lang.invoke.VarHandle.storeStoreFence()
            r6 = 31
            r2 = 0
            r3 = 0
            r4 = 0
            java.lang.String r0 = kotlin.collections.CollectionsKt___CollectionsKt.joinToString$default(r1, r2, r3, r4, r5, r6)
            if (r0 != 0) goto L47
        L44:
            java.lang.String r0 = "null"
        L47:
            java.lang.String r1 = "  userId: "
            java.lang.String r2 = "  navigationIntent: "
            java.lang.String r3 = "startActivity packageName: "
            java.lang.StringBuilder r1 = androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0.m4621m(r9, r3, r8, r1, r2)
            r1.append(r10)
            java.lang.String r2 = "  "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = " "
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "QSPrivacyDialogController-->"
            java.lang.String r0 = r1.concat(r0)
            java.lang.String r1 = "SystemUi--QuickSettings"
            android.util.Log.d(r1, r0)
        L71:
            com.android.systemui.plugins.qs.QSPrivary r7 = r7.getQsPrivary()
            r7.startActivity(r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.privacy.dialog.OplusQSPrivacyDialogController$callBack$1.startActivity(java.lang.String, int, android.content.Intent, android.view.View):void");
    }
}
