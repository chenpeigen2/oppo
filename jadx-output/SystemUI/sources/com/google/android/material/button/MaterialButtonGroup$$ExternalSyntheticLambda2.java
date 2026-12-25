package com.google.android.material.button;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MaterialButtonGroup$$ExternalSyntheticLambda2 implements View.OnClickListener {
    public /* synthetic */ MaterialButtonGroup f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MaterialButtonGroup materialButtonGroup = this.f$0;
        Object obj = MaterialButtonGroup.OVERFLOW_BUTTON_TAG;
        materialButtonGroup.updateOverflowMenuItemsState();
        materialButtonGroup.popupMenu.mPopup.show();
    }
}
