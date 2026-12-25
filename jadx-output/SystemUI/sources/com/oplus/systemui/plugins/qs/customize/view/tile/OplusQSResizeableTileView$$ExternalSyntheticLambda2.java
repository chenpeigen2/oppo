package com.oplus.systemui.plugins.qs.customize.view.tile;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class OplusQSResizeableTileView$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusQSResizeableTileView f$0;

    public /* synthetic */ OplusQSResizeableTileView$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        OplusQSResizeableTileView oplusQSResizeableTileView = this.f$0;
        switch (i) {
            case 0:
                int i2 = OplusQSResizeableTileView.$r8$clinit;
                return new OplusQSHighlightTileViewAccessibilityHelper(oplusQSResizeableTileView);
            case 1:
                int i3 = OplusQSResizeableTileView.$r8$clinit;
                return oplusQSResizeableTileView.initializeLabelColorManager();
            case 2:
                int i4 = OplusQSResizeableTileView.$r8$clinit;
                return oplusQSResizeableTileView.initializeIconFrame();
            case 3:
                int i5 = OplusQSResizeableTileView.$r8$clinit;
                return oplusQSResizeableTileView.initializeBgView();
            case 4:
                int i6 = OplusQSResizeableTileView.$r8$clinit;
                return oplusQSResizeableTileView.initializeLeftView();
            default:
                int i7 = OplusQSResizeableTileView.$r8$clinit;
                return oplusQSResizeableTileView.initializePadLockView();
        }
    }
}
