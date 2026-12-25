package com.android.systemui.statusbar.core;

import com.android.systemui.CoreStartable;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepository;
import com.android.systemui.statusbar.phone.PhoneStatusBarTransitions;
import com.android.systemui.statusbar.phone.PhoneStatusBarViewController;
import com.android.systemui.statusbar.phone.fragment.dagger.HomeStatusBarComponent;
import com.android.systemui.statusbar.pipeline.shared.ui.composable.StatusBarRootFactory;
import com.android.systemui.statusbar.window.StatusBarWindowController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface StatusBarInitializer extends CoreStartable {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        StatusBarInitializer create(int i, StatusBarWindowController statusBarWindowController, StatusBarModePerDisplayRepository statusBarModePerDisplayRepository, StatusBarRootFactory statusBarRootFactory, HomeStatusBarComponent.Factory factory);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnStatusBarViewUpdatedListener {
        void onStatusBarViewUpdated(PhoneStatusBarViewController phoneStatusBarViewController, PhoneStatusBarTransitions phoneStatusBarTransitions);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface StatusBarViewLifecycleListener {
        default void onStatusBarViewDestroyed(HomeStatusBarComponent homeStatusBarComponent) {
        }

        void onStatusBarViewInitialized(HomeStatusBarComponent homeStatusBarComponent);
    }

    OnStatusBarViewUpdatedListener getStatusBarViewUpdatedListener();

    void setStatusBarViewUpdatedListener(OnStatusBarViewUpdatedListener onStatusBarViewUpdatedListener);
}
