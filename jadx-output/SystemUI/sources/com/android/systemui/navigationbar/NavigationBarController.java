package com.android.systemui.navigationbar;

import android.util.SparseArray;
import com.android.systemui.navigationbar.views.NavigationBar;
import com.android.systemui.navigationbar.views.NavigationBarView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface NavigationBarController {
    NavigationBar getDefaultNavigationBar();

    NavigationBarView getDefaultNavigationBarView();

    SparseArray<NavigationBar> getNavigationBars();

    TaskbarDelegate getTaskbarDelegate();
}
