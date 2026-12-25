package com.oplus.splitscreen;

import android.content.res.Configuration;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.oplus.splitscreen.SplitScreenGuideManager;
import com.oplus.splitscreen.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class SplitScreenGuideManager$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ SplitScreenGuideManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((SplitScreenGuideManager) this.f$0).mFingerGuideDialog.dismissDialog((String) this.f$1);
                break;
            default:
                SplitScreenGuideManager.AnonymousClass1 anonymousClass1 = (SplitScreenGuideManager.AnonymousClass1) this.f$0;
                Configuration configuration = (Configuration) this.f$1;
                SplitScreenFingerGuideDialog splitScreenFingerGuideDialog = anonymousClass1.this$0.mFingerGuideDialog;
                boolean z = (splitScreenFingerGuideDialog.mContext.getResources().getConfiguration().uiMode & 48) == 32;
                StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("handleConfigChange    new=", ",old=", z);
                sbM.append(splitScreenFingerGuideDialog.mNightMode);
                sbM.append(",dialog=");
                sbM.append(splitScreenFingerGuideDialog.mBottomSheetDialog);
                sbM.append(",config=");
                sbM.append(configuration);
                LogUtil.d("com.oplus.splitscreen.SplitScreenGuideManager_finger", sbM.toString());
                if (splitScreenFingerGuideDialog.mBottomSheetDialog != null && z != splitScreenFingerGuideDialog.mNightMode) {
                    splitScreenFingerGuideDialog.dismissDialog("DarkModeChange");
                    splitScreenFingerGuideDialog.createGuideDialogAndShow();
                    break;
                }
                break;
        }
    }
}
