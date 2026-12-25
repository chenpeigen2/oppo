package com.oplus.systemui.plugins.qs.customize.view.tile;

import android.view.View;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.qs.QSTile;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class OplusQSResizeableTileView$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ View f$0;
    public /* synthetic */ QSTile f$1;
    public /* synthetic */ Expandable f$2;

    public /* synthetic */ OplusQSResizeableTileView$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                View view = this.f$0;
                QSTile qSTile = this.f$1;
                Expandable expandable = this.f$2;
                int i = OplusQSResizeableTileView.$r8$clinit;
                if (view.isClickable()) {
                    qSTile.preloadForSecondaryClick(expandable);
                }
                break;
            default:
                View view2 = this.f$0;
                QSTile qSTile2 = this.f$1;
                Expandable expandable2 = this.f$2;
                int i2 = OplusQSResizeableTileView.$r8$clinit;
                if (view2.isClickable()) {
                    qSTile2.releasePreloadedForSecondaryClick(expandable2);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
