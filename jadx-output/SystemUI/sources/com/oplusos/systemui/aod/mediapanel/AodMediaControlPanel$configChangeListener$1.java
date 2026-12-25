package com.oplusos.systemui.aod.mediapanel;

import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.systemui.aod.utils.AodUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AodMediaControlPanel$configChangeListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ AodMediaControlPanel this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onDensityOrFontScaleChanged() {
        AodMediaControlPanel aodMediaControlPanel = this.this$0;
        aodMediaControlPanel.context = AodUtils.getFixContext(aodMediaControlPanel.context);
    }
}
