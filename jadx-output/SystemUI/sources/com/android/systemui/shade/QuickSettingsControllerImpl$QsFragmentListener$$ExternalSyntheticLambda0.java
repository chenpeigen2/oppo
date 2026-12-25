package com.android.systemui.shade;

import android.view.View;
import com.android.systemui.shade.QuickSettingsControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class QuickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda0 implements View.OnLayoutChangeListener {
    public /* synthetic */ QuickSettingsControllerImpl.QsFragmentListener f$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        QuickSettingsControllerImpl.QsFragmentListener qsFragmentListener = this.f$0;
        if (i4 - i2 != i8 - i6) {
            qsFragmentListener.this$0.onHeightChanged();
        }
    }
}
