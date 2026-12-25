package com.android.systemui.ambient.statusbar.ui;

import android.view.View;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AmbientStatusBarView$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ AmbientStatusBarView f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        AmbientStatusBarView ambientStatusBarView = this.f$0;
        View view = (View) obj;
        int i = AmbientStatusBarView.$r8$clinit;
        view.setFocusable(true);
        view.setImportantForAccessibility(1);
        ambientStatusBarView.mExtraSystemStatusViewGroup.addView(view);
    }
}
