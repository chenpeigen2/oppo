package com.oplus.systemui.notification.material;

import android.content.Context;
import android.content.res.Configuration;
import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.coui.appcompat.COUIMaterialStateManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NotificationSpotLightEffectManager$configurationListener$1 implements ConfigurationController.ConfigurationListener {
    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        COUIMaterialStateManager.INSTANCE.onConfigurationChange((Context) DependencyEx.sDependency.getDependency(Context.class));
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onUiModeChanged() {
        NotificationSpotLightEffectManager.access$notifyUiModeChanged(NotificationSpotLightEffectManager.INSTANCE);
    }
}
