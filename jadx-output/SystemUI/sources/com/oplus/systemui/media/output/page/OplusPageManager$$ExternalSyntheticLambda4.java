package com.oplus.systemui.media.output.page;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusPageManager$$ExternalSyntheticLambda4 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ View f$1;

    public /* synthetic */ OplusPageManager$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return OplusPageManager.$r8$lambda$Hnkf9zMeSvEhcNodK7MhAObtL4Q((OplusPageManager) this.f$0, this.f$1);
            default:
                View view = this.f$1;
                View view2 = (View) this.f$0;
                view.setVisibility(8);
                view2.setVisibility(0);
                return Unit.INSTANCE;
        }
    }
}
