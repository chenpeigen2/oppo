package com.android.systemui.statusbar.quickactions.av.ui.compose;

import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.SensorActivityViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SensorActivityDrillInKt$$ExternalSyntheticLambda9 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                ((SensorActivityViewModel) this.f$0).closeApp((String) this.f$1);
                return Unit.INSTANCE;
            case 1:
                ((SensorActivityViewModel) this.f$0).manageApp((String) this.f$1);
                return Unit.INSTANCE;
            default:
                return ((SensorActivityViewModel.Factory) this.f$0).create((Function1) this.f$1);
        }
    }
}
