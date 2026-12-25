package com.android.systemui.navigationbar.views;

import android.view.MotionEvent;
import android.view.View;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.phone.AutoHideController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class NavigationBar$$ExternalSyntheticLambda9 implements View.OnTouchListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NavigationBar f$0;

    public /* synthetic */ NavigationBar$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i = this.$r8$classId;
        NavigationBar navigationBar = this.f$0;
        switch (i) {
            case 0:
                AutoHideController autoHideController = navigationBar.mAutoHideController;
                if (autoHideController != null) {
                    autoHideController.checkUserAutoHide(motionEvent);
                }
                return false;
            case 1:
                CommandQueue commandQueue = navigationBar.mCommandQueue;
                int action = motionEvent.getAction() & 255;
                if (action == 0) {
                    commandQueue.preloadRecentApps();
                } else if (action == 3) {
                    commandQueue.cancelPreloadRecentApps();
                } else if (action == 1 && !view.isPressed()) {
                    commandQueue.cancelPreloadRecentApps();
                }
                return false;
            default:
                return navigationBar.onHomeTouch(view, motionEvent);
        }
    }
}
