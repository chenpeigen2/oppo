package com.oplus.systemui.statusbar.pipeline.shared.ui.binder;

import android.view.View;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.StatusBarVisibilityChangeListener;
import com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusHomeStatusBarViewBinder {
    void bind(int i, View view, OplusHomeStatusBarViewModel oplusHomeStatusBarViewModel, Function1 function1, Function1 function12, StatusBarVisibilityChangeListener statusBarVisibilityChangeListener);
}
