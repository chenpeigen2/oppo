package com.oplus.splitscreen;

import com.coui.appcompat.poplist.COUIPopupWindow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class SplitControlBarMenu$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ SplitControlBarMenu f$0;

    @Override // java.lang.Runnable
    public final void run() {
        COUIPopupWindow cOUIPopupWindow = this.f$0.mMenuPopup;
        if (cOUIPopupWindow != null) {
            cOUIPopupWindow.dismiss();
        }
    }
}
