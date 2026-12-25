package com.android.wm.shell.dagger;

import com.android.internal.policy.DesktopModeCompatPolicy;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.LockTaskChangeListener;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.windowdecor.common.CaptionVisibilityHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideCaptionVisibilityHelperFactory implements Factory {
    private final Provider bubbleControllerProvider;
    private final Provider desktopModeCompatPolicyProvider;
    private final Provider desktopStateProvider;
    private final Provider displayControllerProvider;
    private final Provider lockTaskChangeListenerProvider;

    private WMShellModule_ProvideCaptionVisibilityHelperFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.displayControllerProvider = provider;
        this.desktopModeCompatPolicyProvider = provider2;
        this.desktopStateProvider = provider3;
        this.bubbleControllerProvider = provider4;
        this.lockTaskChangeListenerProvider = provider5;
    }

    public static WMShellModule_ProvideCaptionVisibilityHelperFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new WMShellModule_ProvideCaptionVisibilityHelperFactory(provider, provider2, provider3, provider4, provider5);
    }

    public static CaptionVisibilityHelper provideCaptionVisibilityHelper(DisplayController displayController, DesktopModeCompatPolicy desktopModeCompatPolicy, DesktopState desktopState, Optional<BubbleController> optional, LockTaskChangeListener lockTaskChangeListener) {
        CaptionVisibilityHelper captionVisibilityHelperProvideCaptionVisibilityHelper = WMShellModule.provideCaptionVisibilityHelper(displayController, desktopModeCompatPolicy, desktopState, optional, lockTaskChangeListener);
        captionVisibilityHelperProvideCaptionVisibilityHelper.getClass();
        return captionVisibilityHelperProvideCaptionVisibilityHelper;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public CaptionVisibilityHelper get() {
        return provideCaptionVisibilityHelper((DisplayController) this.displayControllerProvider.get(), (DesktopModeCompatPolicy) this.desktopModeCompatPolicyProvider.get(), (DesktopState) this.desktopStateProvider.get(), (Optional) this.bubbleControllerProvider.get(), (LockTaskChangeListener) this.lockTaskChangeListenerProvider.get());
    }
}
