package com.oplus.systemui.statusbar.phone;

import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.phone.KeyguardClockPositionAlgorithm;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class KeyguardClockPositionAlgorithmExImpl$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ KeyguardClockPositionAlgorithmExImpl f$0;
    public /* synthetic */ KeyguardClockPositionAlgorithm f$1;
    public /* synthetic */ KeyguardClockPositionAlgorithm.Result f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        KeyguardClockPositionAlgorithmExImpl keyguardClockPositionAlgorithmExImpl = this.f$0;
        KeyguardClockPositionAlgorithm keyguardClockPositionAlgorithm = this.f$1;
        KeyguardClockPositionAlgorithm.Result result = this.f$2;
        boolean canScaleFadePanel = keyguardClockPositionAlgorithmExImpl.getCanScaleFadePanel();
        float originalPanelExpansion = keyguardClockPositionAlgorithmExImpl.getOriginalPanelExpansion();
        float finalPanelExpansion = keyguardClockPositionAlgorithmExImpl.getFinalPanelExpansion();
        boolean z = keyguardClockPositionAlgorithmExImpl.isQsVisible;
        int i = keyguardClockPositionAlgorithm.mUnlockedStackScrollerPadding;
        int i2 = result.stackScrollerPadding;
        int i3 = result.stackScrollerPaddingExpanded;
        float emptyDragAmount = keyguardClockPositionAlgorithmExImpl.getEmptyDragAmount();
        boolean z2 = keyguardClockPositionAlgorithmExImpl.isHintAnimationRunning;
        StringBuilder sbM = NotificationPanelViewController$$ExternalSyntheticOutline0.m("ClockPosition, canScaleFadePanel:", canScaleFadePanel, ", originalPanelExpansion:", originalPanelExpansion, ", finalPanelExpansion:");
        sbM.append(finalPanelExpansion);
        sbM.append(", isQsVisible:");
        sbM.append(z);
        sbM.append(", mUnlockedStackScrollerPadding:");
        RectList$$ExternalSyntheticOutline0.m(i, i2, ", stackScrollerPadding:", ", stackScrollerPaddingExpanded:", sbM);
        IconProvider$$ExternalSyntheticOutline0.m(emptyDragAmount, i3, ", emptyDragAmount:", ", hintRunning:", sbM);
        sbM.append(z2);
        return sbM.toString();
    }
}
