package com.oplusos.systemui.aod.mediapanel.viewstate;

import android.content.res.Configuration;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.systemui.aod.utils.AodUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AodMediaViewStateHolderBase$configChangeListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ AodMediaViewStateHolderBase this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        AodMediaViewStateHolderBase aodMediaViewStateHolderBase = this.this$0;
        aodMediaViewStateHolderBase.setContext(AodUtils.getFixContext(aodMediaViewStateHolderBase.getContext()));
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onDensityOrFontScaleChanged() {
        this.this$0.setShouldReloadRes(true);
    }
}
