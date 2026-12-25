package com.oplus.systemui.qs.base.tile;

import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.qs.QSTile;
import com.oplus.systemui.qs.base.tile.OplusQSHighlightTileView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusQSHighlightTileView$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ QSTile f$0;
    public /* synthetic */ Expandable f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                QSTile qSTile = this.f$0;
                Expandable expandable = this.f$1;
                OplusQSHighlightTileView.Companion companion = OplusQSHighlightTileView.Companion;
                qSTile.preloadForSecondaryClick(expandable);
                break;
            default:
                QSTile qSTile2 = this.f$0;
                Expandable expandable2 = this.f$1;
                OplusQSHighlightTileView.Companion companion2 = OplusQSHighlightTileView.Companion;
                qSTile2.releasePreloadedForSecondaryClick(expandable2);
                break;
        }
        return Unit.INSTANCE;
    }
}
