package com.oplus.systemui.qs.fake;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSFakeStatusController$layoutChangedListener$1 implements View.OnLayoutChangeListener {
    public /* synthetic */ OplusQSFakeStatusController this$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i == i5 && i3 == i7) {
            return;
        }
        this.this$0.updateElementTranslation();
    }
}
