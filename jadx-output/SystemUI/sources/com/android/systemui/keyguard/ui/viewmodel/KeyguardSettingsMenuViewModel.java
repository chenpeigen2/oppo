package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.R;
import com.android.systemui.accessibility.domain.interactor.AccessibilityInteractor;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTouchHandlingInteractor;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardSettingsMenuViewModel {
    private final KeyguardTouchHandlingInteractor interactor;
    private final Flow isVisible;
    private final Flow shouldAddClickListenerForA11y;
    private final Flow shouldOpenSettings;
    private final Flow textSize;
    private final Icon icon = new Icon.Resource(R.drawable.ic_palette, null);
    private final Text text = new Text.Resource(R.string.lock_screen_settings);

    public KeyguardSettingsMenuViewModel(KeyguardTouchHandlingInteractor keyguardTouchHandlingInteractor, ConfigurationInteractor configurationInteractor, AccessibilityInteractor accessibilityInteractor) {
        this.interactor = keyguardTouchHandlingInteractor;
        this.isVisible = keyguardTouchHandlingInteractor.isMenuVisible();
        this.shouldOpenSettings = keyguardTouchHandlingInteractor.getShouldOpenSettings();
        this.shouldAddClickListenerForA11y = accessibilityInteractor.isEnabled();
        this.textSize = configurationInteractor.dimensionPixelSize(17105832);
    }

    public final void clickKeyguardSettingsPopupMenu() {
        this.interactor.onMenuTouchGestureEnded(true);
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final Flow getShouldAddClickListenerForA11y() {
        return this.shouldAddClickListenerForA11y;
    }

    public final Flow getShouldOpenSettings() {
        return this.shouldOpenSettings;
    }

    public final Text getText() {
        return this.text;
    }

    public final Flow getTextSize() {
        return this.textSize;
    }

    public final Flow isVisible() {
        return this.isVisible;
    }

    public final void onSettingsShown() {
        this.interactor.onSettingsShown();
    }

    public final void onTouchGestureEnded(boolean z) {
        this.interactor.onMenuTouchGestureEnded(z);
    }

    public final void onTouchGestureStarted() {
        this.interactor.cancelAutomaticMenuHiding();
    }

    public final void openKeyguardSettingsPopupMenu() {
        this.interactor.onLongPress();
    }
}
