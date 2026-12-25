package com.google.android.material.button;

import android.view.MenuItem;
import android.widget.Button;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MaterialButtonGroup$$ExternalSyntheticLambda1 implements MenuItem.OnMenuItemClickListener {
    public /* synthetic */ Button f$0;

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        Button button = this.f$0;
        Object obj = MaterialButtonGroup.OVERFLOW_BUTTON_TAG;
        button.performClick();
        return true;
    }
}
