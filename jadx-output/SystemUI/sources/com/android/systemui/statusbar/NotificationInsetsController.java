package com.android.systemui.statusbar;

import android.util.Pair;
import android.view.DisplayCutout;
import android.view.WindowInsets;
import com.android.systemui.scene.ui.view.WindowRootView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class NotificationInsetsController implements WindowRootView.LayoutInsetsController {
    @Override // com.android.systemui.scene.ui.view.WindowRootView.LayoutInsetsController
    public abstract /* synthetic */ Pair getinsets(WindowInsets windowInsets, DisplayCutout displayCutout);
}
