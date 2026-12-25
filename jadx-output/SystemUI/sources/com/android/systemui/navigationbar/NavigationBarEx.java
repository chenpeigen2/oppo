package com.android.systemui.navigationbar;

import android.content.Context;
import android.graphics.Region;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.android.systemui.navigationbar.otherbusiness.circlesearch.OplusCircleToSearchManagerEx;
import com.android.systemui.navigationbar.views.NavigationBar;
import com.android.systemui.navigationbar.views.NavigationBarFrame;
import com.android.systemui.navigationbar.views.NavigationBarView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class NavigationBarEx {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnVolumeAnimStateChangeListener {
    }

    public NavigationBarEx(NavigationBar navigationBar) {
    }

    public void addChildrenModeObserver() {
    }

    public void addVolumeAnimStateChangeListener(OnVolumeAnimStateChangeListener onVolumeAnimStateChangeListener) {
    }

    public void registerSplitScreenListener() {
    }

    public void removeChildrenModeObserver() {
    }

    public void removeVolumeAnimStateChangeListener(OnVolumeAnimStateChangeListener onVolumeAnimStateChangeListener) {
    }

    public void unRegisterSplitScreenListener() {
    }

    public boolean updateInsetsTouchability(Context context, OplusCircleToSearchManagerEx oplusCircleToSearchManagerEx, NavigationBarView navigationBarView, ViewTreeObserver.InternalInsetsInfo internalInsetsInfo, Region region) {
        return false;
    }

    public void userSwitchedNavigationBarHeightInsets(NavigationBarView navigationBarView, NavigationBarFrame navigationBarFrame, WindowManager windowManager, WindowManager.LayoutParams layoutParams) {
    }
}
