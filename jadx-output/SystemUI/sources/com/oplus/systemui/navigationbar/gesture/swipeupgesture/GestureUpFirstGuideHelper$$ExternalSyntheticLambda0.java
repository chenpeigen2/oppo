package com.oplus.systemui.navigationbar.gesture.swipeupgesture;

import android.content.Context;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class GestureUpFirstGuideHelper$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ GestureUpFirstGuideHelper f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Context f$2;

    @Override // java.lang.Runnable
    public final void run() {
        GestureUpFirstGuideHelper gestureUpFirstGuideHelper = this.f$0;
        int i = this.f$1;
        Context context = this.f$2;
        if (i == 1 || i == 3) {
            if (gestureUpFirstGuideHelper.mDialog == null) {
                gestureUpFirstGuideHelper.mDialog = new GestureUpFirstGuideDialog(context.createConfigurationContext(context.getResources().getConfiguration()));
            }
            gestureUpFirstGuideHelper.mDialog.show();
        } else {
            GestureUpFirstGuideDialog gestureUpFirstGuideDialog = gestureUpFirstGuideHelper.mDialog;
            if (gestureUpFirstGuideDialog != null) {
                gestureUpFirstGuideDialog.dismiss();
                gestureUpFirstGuideHelper.mDialog = null;
            }
        }
    }
}
