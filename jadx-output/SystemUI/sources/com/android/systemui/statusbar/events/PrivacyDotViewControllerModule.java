package com.android.systemui.statusbar.events;

import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent;
import com.android.systemui.statusbar.events.PrivacyDotViewControllerImpl;
import com.android.systemui.statusbar.policy.ConfigurationController;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PrivacyDotViewControllerModule {
    public static final PrivacyDotViewControllerModule INSTANCE = new PrivacyDotViewControllerModule();

    public final PrivacyDotViewController controller(PrivacyDotViewControllerImpl.Factory factory, CoroutineScope coroutineScope, ConfigurationController configurationController, PerDisplayRepository perDisplayRepository) {
        Object obj = perDisplayRepository.get(0);
        obj.getClass();
        SystemUIDisplaySubcomponent systemUIDisplaySubcomponent = (SystemUIDisplaySubcomponent) obj;
        return factory.create(coroutineScope, configurationController, systemUIDisplaySubcomponent.getStatusBarContentInsetsProvider(), 0, systemUIDisplaySubcomponent.getSystemStatusAnimationScheduler(), systemUIDisplaySubcomponent.getAvControlsChipInteractor());
    }
}
