package com.android.systemui.qs.composefragment.viewmodel;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QSFragmentComposeViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ QSFragmentComposeViewModel f$0;

    public /* synthetic */ QSFragmentComposeViewModel$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        boolean z = false;
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.f$0;
        switch (i) {
            case 0:
                return Float.valueOf(qSFragmentComposeViewModel.getQqsMediaExpansion());
            case 1:
                return Float.valueOf(qSFragmentComposeViewModel.isSmallScreen$1() ? 1.0f : qSFragmentComposeViewModel.isInSplitShade() ? (qSFragmentComposeViewModel.isTransitioningToFullShade$1() || qSFragmentComposeViewModel.getStatusBarState() == 1) ? qSFragmentComposeViewModel.getLockscreenToShadeProgress() : qSFragmentComposeViewModel.getPanelExpansionFraction() : qSFragmentComposeViewModel.isTransitioningToFullShade$1() ? qSFragmentComposeViewModel.getLockscreenToShadeProgress() : qSFragmentComposeViewModel.getPanelExpansionFraction());
            case 2:
                return Float.valueOf(qSFragmentComposeViewModel.getConstrainedSquishinessFraction());
            case 3:
                return Float.valueOf(qSFragmentComposeViewModel.getMediaSquishiness());
            case 4:
                return Boolean.valueOf(QSFragmentComposeViewModel.$r8$lambda$t_Na7XuJF3e4HViPsbGkprYGMF0(qSFragmentComposeViewModel));
            case 5:
                return QSFragmentComposeViewModel.$r8$lambda$oQgsJgh7xcR5a64potqhAi9kKwM(qSFragmentComposeViewModel);
            case 6:
                if (qSFragmentComposeViewModel.getExpansionState().getProgress() >= 1.0f && qSFragmentComposeViewModel.isQsExpanded()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 7:
                return Float.valueOf(QSFragmentComposeViewModel.m6406$r8$lambda$WFC_DX4AgjDdznper1kawrkRgw(qSFragmentComposeViewModel));
            case 8:
                return Boolean.valueOf(QSFragmentComposeViewModel.$r8$lambda$iSU54mBMqGkTtmlId61wlSw0dHw(qSFragmentComposeViewModel));
            case 9:
                if (qSFragmentComposeViewModel.getShouldUpdateSquishinessOnMedia() || (qSFragmentComposeViewModel.isInSplitShade() && qSFragmentComposeViewModel.getStatusBarState() == 0)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 10:
                return Float.valueOf(QSFragmentComposeViewModel.$r8$lambda$YZ8jJMGqCoDthv0apiIbRdumOSw(qSFragmentComposeViewModel));
            case 11:
                return Boolean.valueOf(QSFragmentComposeViewModel.$r8$lambda$R1jP8q8SW_r0NrGC8CNwI7L8ob4(qSFragmentComposeViewModel));
            case 12:
                return Boolean.valueOf(QSFragmentComposeViewModel.m6405$r8$lambda$A3b5Pbihr1218tUBXV0AXefM44(qSFragmentComposeViewModel));
            case 13:
                return Boolean.valueOf(qSFragmentComposeViewModel.getQqsMediaInRow());
            default:
                return Boolean.valueOf(qSFragmentComposeViewModel.getQsMediaInRow());
        }
    }
}
