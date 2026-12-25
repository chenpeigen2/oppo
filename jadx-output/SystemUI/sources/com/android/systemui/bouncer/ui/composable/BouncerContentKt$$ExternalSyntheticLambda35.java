package com.android.systemui.bouncer.ui.composable;

import com.android.systemui.bouncer.shared.model.BouncerActionButtonModel;
import com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BouncerContentKt$$ExternalSyntheticLambda35 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BouncerOverlayContentViewModel f$0;
    public /* synthetic */ BouncerActionButtonModel f$1;

    public /* synthetic */ BouncerContentKt$$ExternalSyntheticLambda35(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.onActionButtonLongClicked(this.f$1);
                break;
            default:
                this.f$0.onActionButtonClicked(this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
