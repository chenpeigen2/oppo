package com.oplus.systemui.separate;

import android.content.res.Configuration;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.oplus.systemui.separate.QsCenterModeSelectDialogController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class QsCenterModeSelectDialogController$mConfigurationListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ QsCenterModeSelectDialogController this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        QsCenterModeSelectDialogController qsCenterModeSelectDialogController = this.this$0;
        QsCenterModeSelectDialogController.Companion companion = QsCenterModeSelectDialogController.Companion;
        if (qsCenterModeSelectDialogController.isPhoneLandscape()) {
            LogUtil.i$default(LogUtil.TAG_QS, "QsCenterModeSelectDialogController", "onConfigChanged :isLandSplitMode", null, 8);
            QsCenterModeSelectDialogController.access$handleDialogDismiss(qsCenterModeSelectDialogController);
        }
        boolean z = (qsCenterModeSelectDialogController.context.getResources().getConfiguration().uiMode & 48) == 32;
        boolean z2 = qsCenterModeSelectDialogController.mNightMode;
        COUIBottomSheetDialog cOUIBottomSheetDialog = qsCenterModeSelectDialogController.mBottomSheetDialog;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("onConfigChanged: new = ", ", old = ", ", dialog = ", z, z2);
        sbM.append(cOUIBottomSheetDialog);
        sbM.append(", config = ");
        sbM.append(configuration);
        LogUtil.i$default(LogUtil.TAG_QS, "QsCenterModeSelectDialogController", sbM.toString(), null, 8);
        if (z != qsCenterModeSelectDialogController.mNightMode) {
            qsCenterModeSelectDialogController.mNightMode = z;
            qsCenterModeSelectDialogController.reShowDialog();
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onSmallestScreenWidthChanged() {
        LogUtil.i$default(LogUtil.TAG_QS, "QsCenterModeSelectDialogController", "onSmallestScreenWidthChanged", null, 8);
        this.this$0.reShowDialog();
    }
}
