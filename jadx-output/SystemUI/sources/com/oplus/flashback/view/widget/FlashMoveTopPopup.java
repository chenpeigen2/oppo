package com.oplus.flashback.view.widget;

import android.widget.PopupWindow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FlashMoveTopPopup extends PopupWindow {
    public FlashMoveTopView mPopupView;
    public boolean showing;

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.showing = false;
    }

    public void setTop(boolean z) {
        this.mPopupView.setTop(z);
    }

    public void setVisibility(int i) {
        this.mPopupView.setVisibility(i);
    }
}
