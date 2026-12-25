package com.android.systemui.shade;

import android.animation.ValueAnimator;
import com.android.systemui.shade.QuickSettingsControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class QuickSettingsControllerImpl$$ExternalSyntheticLambda3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ QuickSettingsControllerImpl f$0;

    public /* synthetic */ QuickSettingsControllerImpl$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.$r8$classId;
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.f$0;
        switch (i) {
            case 0:
                quickSettingsControllerImpl.setExpansionHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                QuickSettingsControllerImpl.ExpansionHeightSetToMaxListener expansionHeightSetToMaxListener = quickSettingsControllerImpl.mExpansionHeightSetToMaxListener;
                if (expansionHeightSetToMaxListener != null) {
                    ((NotificationPanelViewController$$ExternalSyntheticLambda3) expansionHeightSetToMaxListener).onExpansionHeightSetToMax(true);
                }
                quickSettingsControllerImpl.mQs.setHeightOverride(((Integer) quickSettingsControllerImpl.mSizeChangeAnimator.getAnimatedValue()).intValue());
                break;
        }
    }
}
