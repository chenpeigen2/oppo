package com.android.systemui.shade;

import android.graphics.Insets;
import android.view.View;
import android.view.WindowInsets;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class NotificationPanelViewController$$ExternalSyntheticLambda18 implements View.OnApplyWindowInsetsListener {
    public /* synthetic */ NotificationPanelViewController f$0;

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        NotificationPanelViewController notificationPanelViewController = this.f$0;
        boolean z = NotificationPanelViewController.DEBUG_LOGCAT;
        Insets insetsIgnoringVisibility = windowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
        notificationPanelViewController.mDisplayTopInset = insetsIgnoringVisibility.top;
        int i = insetsIgnoringVisibility.right;
        notificationPanelViewController.mDisplayRightInset = i;
        int i2 = insetsIgnoringVisibility.left;
        notificationPanelViewController.mDisplayLeftInset = i2;
        QuickSettingsControllerImpl quickSettingsControllerImpl = notificationPanelViewController.mQsController;
        quickSettingsControllerImpl.mDisplayLeftInset = i2;
        quickSettingsControllerImpl.mDisplayRightInset = i;
        notificationPanelViewController.mNavigationBarBottomHeight = windowInsets.getStableInsetBottom();
        notificationPanelViewController.updateMaxHeadsUpTranslation();
        return windowInsets;
    }
}
