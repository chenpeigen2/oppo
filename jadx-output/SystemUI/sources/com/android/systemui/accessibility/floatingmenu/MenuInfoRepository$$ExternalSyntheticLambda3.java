package com.android.systemui.accessibility.floatingmenu;

import com.android.internal.accessibility.AccessibilityShortcutController;
import com.android.systemui.util.settings.SecureSettings;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MenuInfoRepository$$ExternalSyntheticLambda3 implements BiConsumer {
    public /* synthetic */ MenuInfoRepository f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        MenuInfoRepository menuInfoRepository = this.f$0;
        SecureSettings secureSettings = menuInfoRepository.mSecureSettings;
        secureSettings.registerContentObserverForUserSync(secureSettings.getUriFor(((AccessibilityShortcutController.FrameworkFeatureInfo) obj2).getSettingKey()), false, menuInfoRepository.mMenuTargetFeaturesContentObserver, -2);
    }
}
