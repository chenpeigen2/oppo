package com.oplus.systemui.preventmode;

import android.app.WindowConfiguration;
import android.content.res.Configuration;
import android.graphics.Rect;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusPreventModeExImpl$configurationChangeListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ OplusPreventModeExImpl this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        WindowConfiguration windowConfiguration;
        KgdLogUtil.i(OplusPreventModeExImpl.TAG, "onConfigChanged");
        OplusPreventModeExImpl oplusPreventModeExImpl = this.this$0;
        Rect maxBounds = oplusPreventModeExImpl.context.getResources().getConfiguration().windowConfiguration.getMaxBounds();
        Rect maxBounds2 = (configuration == null || (windowConfiguration = configuration.windowConfiguration) == null) ? null : windowConfiguration.getMaxBounds();
        oplusPreventModeExImpl.setBoundsChangedByRotation(!Intrinsics.areEqual(maxBounds, maxBounds2) && maxBounds2 != null && maxBounds.width() == maxBounds2.height() && maxBounds.height() == maxBounds2.width());
        if (configuration != null) {
            oplusPreventModeExImpl.context = oplusPreventModeExImpl.originContext.createConfigurationContext(configuration);
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onDensityOrFontScaleChanged() {
        KgdLogUtil.i(OplusPreventModeExImpl.TAG, "onDensityOrFontScaleChanged");
        OplusPreventModeExImpl.access$rebuildController(this.this$0);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onFontChanged(Configuration configuration) {
        KgdLogUtil.i(OplusPreventModeExImpl.TAG, "onFontChanged");
        OplusPreventModeExImpl.access$rebuildController(this.this$0);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onLocaleListChanged() {
        KgdLogUtil.i(OplusPreventModeExImpl.TAG, "onLocaleListChanged");
        OplusPreventModeExImpl.access$rebuildController(this.this$0);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onMaxBoundsChanged() {
        OplusPreventModeExImpl oplusPreventModeExImpl = this.this$0;
        KgdLogUtil.i(OplusPreventModeExImpl.TAG, "onMaxBoundsChanged, isRotation: " + oplusPreventModeExImpl.getBoundsChangedByRotation());
        if (oplusPreventModeExImpl.getBoundsChangedByRotation()) {
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isTablet()) {
                return;
            }
        }
        OplusPreventModeExImpl.access$rebuildController(oplusPreventModeExImpl);
    }
}
