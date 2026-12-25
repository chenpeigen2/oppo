package com.oplus.systemui.statusbar.pipeline.ui.viewmodel;

import com.android.systemui.statusbar.pipeline.mobile.domain.model.OplusNetworkTypeTextModel;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusStackedMobileIconViewModelImpl$_isIconVisible$1$3 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object this$0;

    public /* synthetic */ OplusStackedMobileIconViewModelImpl$_isIconVisible$1$3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(((OplusStackedMobileIconViewModelImpl) this.this$0).stackedMobileIconViewModel.isIconVisible());
            case 1:
                return new Boolean[((Flow[]) this.this$0).length];
            default:
                return new OplusNetworkTypeTextModel[((Flow[]) this.this$0).length];
        }
    }
}
