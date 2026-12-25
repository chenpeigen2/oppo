package com.oplus.systemui.panelanimation;

import android.content.res.Configuration;
import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.statusbar.policy.ConfigurationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusPanelAnimationExImpl$configurationListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ OplusPanelAnimationExImpl this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) throws Resources.NotFoundException {
        OplusPanelAnimationExImpl oplusPanelAnimationExImpl = this.this$0;
        oplusPanelAnimationExImpl.context.getResources().getDimension(R.dimen.threshold_for_element_appearance);
        oplusPanelAnimationExImpl.context.getResources().getDimension(R.dimen.threshold_for_first_element_appearance);
        oplusPanelAnimationExImpl.context.getResources().getDimension(R.dimen.threshold_for_notification_element_appearance);
        oplusPanelAnimationExImpl.distanceRange = oplusPanelAnimationExImpl.context.getResources().getDimension(R.dimen.separate_distance_range);
        oplusPanelAnimationExImpl.context.getResources().getDimension(R.dimen.break_collapse_threshold_for_element_appearance);
    }
}
