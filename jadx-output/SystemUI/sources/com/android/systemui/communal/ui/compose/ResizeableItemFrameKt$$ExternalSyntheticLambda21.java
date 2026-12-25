package com.android.systemui.communal.ui.compose;

import com.android.systemui.communal.ui.viewmodel.ResizeHandle;
import com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ResizeableItemFrameKt$$ExternalSyntheticLambda21 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ResizeableItemFrameViewModel f$0;
    public /* synthetic */ ResizeHandle f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.toggleAccessibilityResizeHandle(this.f$1);
                break;
            case 1:
                this.f$0.expand(this.f$1);
                break;
            default:
                this.f$0.shrink(this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
