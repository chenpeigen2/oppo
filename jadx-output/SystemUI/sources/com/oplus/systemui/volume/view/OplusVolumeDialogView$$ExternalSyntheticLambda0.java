package com.oplus.systemui.volume.view;

import android.content.res.Resources;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class OplusVolumeDialogView$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusVolumeDialogView f$0;

    public /* synthetic */ OplusVolumeDialogView$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Resources.NotFoundException {
        int i = this.$r8$classId;
        OplusVolumeDialogView oplusVolumeDialogView = this.f$0;
        switch (i) {
            case 0:
                return oplusVolumeDialogView.blurHostHelper.panelBackgroundDrawable();
            case 1:
                oplusVolumeDialogView.updateAppVolumeAdjust();
                return Unit.INSTANCE;
            case 2:
                oplusVolumeDialogView.flushRowAndIconParent();
                return Unit.INSTANCE;
            case 3:
                return Boolean.valueOf(oplusVolumeDialogView.flushSideStructuralUpdateIfReady());
            case 4:
                return Boolean.valueOf(oplusVolumeDialogView.flushSideStructuralUpdateIfReady());
            case 5:
                return oplusVolumeDialogView.mDialogView;
            case 6:
                oplusVolumeDialogView.flushRowAndIconParent();
                return Unit.INSTANCE;
            case 7:
                return Boolean.valueOf(oplusVolumeDialogView.mIsDefaultVolumeTheme);
            case 8:
                return Boolean.valueOf(OplusVolumeDialogView.$r8$lambda$1BFdyl26VaukWNmNIpFbwyq2h0E(oplusVolumeDialogView));
            case 9:
                return OplusVolumeDialogView.m10614$r8$lambda$5hMb88bCr1DOf6UnBJA7J1RGg0(oplusVolumeDialogView);
            case 10:
                return oplusVolumeDialogView.mVerticalRowIconParent;
            case 11:
                return OplusVolumeDialogView.$r8$lambda$3TLQ4uLzK5Lh9hj4X1udsgcbcCs(oplusVolumeDialogView);
            default:
                oplusVolumeDialogView.updateAppVolumeAdjust();
                return Unit.INSTANCE;
        }
    }
}
