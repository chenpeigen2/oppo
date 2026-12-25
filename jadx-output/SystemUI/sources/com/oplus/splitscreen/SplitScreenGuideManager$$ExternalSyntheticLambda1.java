package com.oplus.splitscreen;

import android.util.Log;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.oplus.splitscreen.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class SplitScreenGuideManager$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ SplitScreenGuideManager f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        SplitScreenFingerGuideDialog splitScreenFingerGuideDialog = this.f$0.mFingerGuideDialog;
        splitScreenFingerGuideDialog.getClass();
        try {
            COUIBottomSheetDialog cOUIBottomSheetDialog = splitScreenFingerGuideDialog.mBottomSheetDialog;
            if (cOUIBottomSheetDialog == null) {
                splitScreenFingerGuideDialog.createGuideDialogAndShow();
                i = 1;
            } else if (cOUIBottomSheetDialog.isShowing()) {
                i = 2;
            } else {
                splitScreenFingerGuideDialog.mBottomSheetDialog.show();
                i = 3;
            }
        } catch (Exception e) {
            Log.w("com.oplus.splitscreen.SplitScreenGuideManager_finger", "showDialog failed !");
            e.printStackTrace();
            i = 0;
        }
        LogUtil.d("com.oplus.splitscreen.SplitScreenGuideManager_finger", "showGuideDialog status=" + i);
    }
}
