package com.android.systemui.statusbar.phone.fragment.dagger;

import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.statusbar.layout.StatusBarBoundsProvider;
import com.android.systemui.statusbar.phone.HeadsUpAppearanceController;
import com.android.systemui.statusbar.phone.PhoneStatusBarTransitions;
import com.android.systemui.statusbar.phone.PhoneStatusBarView;
import com.android.systemui.statusbar.phone.PhoneStatusBarViewController;
import com.android.systemui.statusbar.phone.PhoneStatusBarViewEx;
import com.android.systemui.statusbar.phone.StatusBarDemoMode;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface HomeStatusBarComponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        HomeStatusBarComponent create(PhoneStatusBarView phoneStatusBarView, StatusBarWindowController statusBarWindowController);
    }

    StatusBarBoundsProvider getBoundsProvider();

    DarkIconDispatcher getDarkIconDispatcher();

    int getDisplayId();

    HeadsUpAppearanceController getHeadsUpAppearanceController();

    OplusHomeStatusBarExInitializer getOplusHomeStatusBarExInitializer();

    PhoneStatusBarTransitions getPhoneStatusBarTransitions();

    PhoneStatusBarView getPhoneStatusBarView();

    PhoneStatusBarViewController getPhoneStatusBarViewController();

    PhoneStatusBarViewEx getPhoneStatusBarViewEx();

    Set<StatusBarBoundsProvider> getStartables();

    StatusBarDemoMode getStatusBarDemoMode();

    void init();
}
