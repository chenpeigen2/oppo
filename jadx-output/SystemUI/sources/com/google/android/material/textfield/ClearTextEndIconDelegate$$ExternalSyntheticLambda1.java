package com.google.android.material.textfield;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ClearTextEndIconDelegate$$ExternalSyntheticLambda1 implements View.OnFocusChangeListener {
    public /* synthetic */ ClearTextEndIconDelegate f$0;

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        ClearTextEndIconDelegate clearTextEndIconDelegate = this.f$0;
        clearTextEndIconDelegate.animateIcon(clearTextEndIconDelegate.shouldBeVisible());
    }
}
