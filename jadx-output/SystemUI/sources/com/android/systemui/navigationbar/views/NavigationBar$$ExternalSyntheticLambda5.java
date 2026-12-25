package com.android.systemui.navigationbar.views;

import android.view.Display;
import android.view.View;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class NavigationBar$$ExternalSyntheticLambda5 implements View.OnLongClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NavigationBar f$0;

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        int i = this.$r8$classId;
        NavigationBar navigationBar = this.f$0;
        switch (i) {
            case 0:
                return navigationBar.onLongPressNavigationButtons(R.id.recent_apps, view);
            case 1:
                Display display = view.getDisplay();
                navigationBar.mAccessibilityManager.notifyAccessibilityButtonLongClicked(display != null ? display.getDisplayId() : navigationBar.mDisplayTracker.getDefaultDisplayId());
                return true;
            case 2:
                return navigationBar.onHomeLongClick(view);
            default:
                return navigationBar.onLongPressNavigationButtons(R.id.home, view);
        }
    }
}
