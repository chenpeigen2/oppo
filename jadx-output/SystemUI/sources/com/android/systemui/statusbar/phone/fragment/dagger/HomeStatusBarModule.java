package com.android.systemui.statusbar.phone.fragment.dagger;

import android.view.View;
import android.view.ViewStub;
import com.android.systemui.R;
import com.android.systemui.statusbar.phone.PhoneStatusBarTransitions;
import com.android.systemui.statusbar.phone.PhoneStatusBarView;
import com.android.systemui.statusbar.phone.PhoneStatusBarViewController;
import com.android.systemui.statusbar.phone.StatusBarLocation;
import com.android.systemui.statusbar.policy.Clock;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerImpl;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface HomeStatusBarModule {
    static View endSideContent(PhoneStatusBarView phoneStatusBarView) {
        return phoneStatusBarView.findViewById(R.id.status_bar_end_side_content);
    }

    static StatusBarLocation getStatusBarLocation() {
        return StatusBarLocation.HOME;
    }

    static Clock provideClock(PhoneStatusBarView phoneStatusBarView) {
        return (Clock) phoneStatusBarView.findViewById(R.id.clock);
    }

    static View provideLightsOutNotifView(PhoneStatusBarView phoneStatusBarView) {
        return phoneStatusBarView.findViewById(R.id.notification_lights_out);
    }

    static Optional<View> provideOperatorFrameNameView(PhoneStatusBarView phoneStatusBarView) {
        return Optional.ofNullable(phoneStatusBarView.findViewById(R.id.operator_name_frame));
    }

    static View provideOperatorNameView(PhoneStatusBarView phoneStatusBarView) {
        View viewInflate = ((ViewStub) phoneStatusBarView.findViewById(R.id.operator_name_stub)).inflate();
        viewInflate.setVisibility(8);
        return viewInflate;
    }

    static PhoneStatusBarTransitions providePhoneStatusBarTransitions(PhoneStatusBarView phoneStatusBarView, StatusBarWindowController statusBarWindowController) {
        PhoneStatusBarTransitions phoneStatusBarTransitions = new PhoneStatusBarTransitions(((StatusBarWindowControllerImpl) statusBarWindowController).getBackgroundView(), R.drawable.oplus_bg_status_bar);
        phoneStatusBarTransitions.mIconAlphaWhenOpaque = phoneStatusBarView.getContext().getResources().getFraction(R.dimen.status_bar_icon_drawing_alpha, 1, 1);
        phoneStatusBarTransitions.mStartSide = phoneStatusBarView.findViewById(R.id.status_bar_start_side_except_heads_up);
        phoneStatusBarTransitions.mStatusIcons = phoneStatusBarView.findViewById(R.id.statusIcons);
        phoneStatusBarTransitions.applyModeBackground(-1, phoneStatusBarTransitions.getMode(), false);
        phoneStatusBarTransitions.applyMode(phoneStatusBarTransitions.getMode(), false);
        VarHandle.storeStoreFence();
        return phoneStatusBarTransitions;
    }

    static PhoneStatusBarViewController providePhoneStatusBarViewController(PhoneStatusBarViewController.Factory factory, PhoneStatusBarView phoneStatusBarView) {
        return factory.create(phoneStatusBarView);
    }

    static View startSideContent(PhoneStatusBarView phoneStatusBarView) {
        return phoneStatusBarView.findViewById(R.id.status_bar_start_side_content);
    }
}
