package com.android.systemui.shade.domain.interactor;

import com.android.systemui.flags.RefactorFlagUtils;
import com.android.systemui.shade.display.domain.interactor.ShadeExpansionTargetDisplayInteractor;
import com.android.systemui.shade.domain.interactor.ShadeExpandedStateInteractor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DisplayAwareShadeElementToggleInteractor {
    private final ShadeDisplaysInteractor shadeDisplaysInteractor;
    private final ShadeExpansionTargetDisplayInteractor shadeExpansionTargetDisplayInteractor;
    private final ShadeInteractor shadeInteractor;

    public DisplayAwareShadeElementToggleInteractor(ShadeInteractor shadeInteractor, ShadeExpansionTargetDisplayInteractor shadeExpansionTargetDisplayInteractor, ShadeDisplaysInteractor shadeDisplaysInteractor) {
        this.shadeInteractor = shadeInteractor;
        this.shadeExpansionTargetDisplayInteractor = shadeExpansionTargetDisplayInteractor;
        this.shadeDisplaysInteractor = shadeDisplaysInteractor;
    }

    private final void setExpansionIntentForNotificationElement(int i) {
        this.shadeExpansionTargetDisplayInteractor.setExpansionIntentForNotificationElement(i);
    }

    private final void setExpansionIntentForQsElement(int i) {
        this.shadeExpansionTargetDisplayInteractor.setExpansionIntentForQsElement(i);
    }

    public final void toggleShadeElement(ShadeExpandedStateInteractor.ShadeElement shadeElement, int i) {
        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
    }
}
