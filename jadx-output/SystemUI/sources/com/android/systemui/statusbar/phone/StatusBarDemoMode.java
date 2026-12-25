package com.android.systemui.statusbar.phone;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import com.android.systemui.demomode.DemoMode;
import com.android.systemui.demomode.DemoModeCommandReceiver;
import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.navigationbar.NavigationBarController;
import com.android.systemui.navigationbar.NavigationBarControllerImpl;
import com.android.systemui.statusbar.policy.Clock;
import com.android.systemui.util.ViewController;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class StatusBarDemoMode extends ViewController implements DemoMode {
    public final Clock mClockView;
    public final DemoModeController mDemoModeController;
    public final int mDisplayId;
    public final NavigationBarController mNavigationBarController;
    public final View mOperatorNameView;
    public final PhoneStatusBarTransitions mPhoneStatusBarTransitions;

    public StatusBarDemoMode(Clock clock, View view, DemoModeController demoModeController, PhoneStatusBarTransitions phoneStatusBarTransitions, NavigationBarController navigationBarController, int i) {
        super(clock);
        this.mClockView = clock;
        this.mOperatorNameView = view;
        this.mDemoModeController = demoModeController;
        this.mPhoneStatusBarTransitions = phoneStatusBarTransitions;
        this.mNavigationBarController = navigationBarController;
        this.mDisplayId = i;
    }

    @Override // com.android.systemui.demomode.DemoMode
    public final List demoCommands() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("bars");
        arrayList.add("clock");
        arrayList.add("operator");
        return arrayList;
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void dispatchDemoCommand(String str, Bundle bundle) {
        Clock clock;
        if (str.equals("clock") && (clock = this.mClockView) != null) {
            clock.dispatchDemoCommand(str, bundle);
        }
        if (str.equals("operator")) {
            KeyEvent.Callback callback = this.mOperatorNameView;
            if (callback instanceof DemoModeCommandReceiver) {
                ((DemoModeCommandReceiver) callback).dispatchDemoCommand(str, bundle);
            }
        }
        if (str.equals("bars")) {
            String string = bundle.getString("mode");
            int i = "opaque".equals(string) ? 4 : "translucent".equals(string) ? 2 : "semi-transparent".equals(string) ? 1 : "transparent".equals(string) ? 0 : "warning".equals(string) ? 5 : -1;
            if (i != -1) {
                this.mPhoneStatusBarTransitions.transitionTo(i, true);
                ((NavigationBarControllerImpl) this.mNavigationBarController).transitionTo(this.mDisplayId, i);
            }
        }
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void onDemoModeFinished() {
        Clock clock = this.mClockView;
        if (clock != null) {
            clock.onDemoModeFinished();
        }
        KeyEvent.Callback callback = this.mOperatorNameView;
        if (callback instanceof DemoModeCommandReceiver) {
            ((DemoModeCommandReceiver) callback).onDemoModeFinished();
        }
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void onDemoModeStarted() {
        Clock clock = this.mClockView;
        if (clock != null) {
            clock.onDemoModeStarted();
        }
        KeyEvent.Callback callback = this.mOperatorNameView;
        if (callback instanceof DemoModeCommandReceiver) {
            ((DemoModeCommandReceiver) callback).onDemoModeStarted();
        }
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        this.mDemoModeController.addCallback((DemoMode) this);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        this.mDemoModeController.removeCallback((DemoMode) this);
    }
}
