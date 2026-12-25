package com.android.systemui.dreams.ui.compose;

import com.android.systemui.dreams.ui.viewmodel.DreamSetupEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DreamSetupScreenKt$$ExternalSyntheticLambda6 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function1 f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Function1 function1 = this.f$0;
        switch (i) {
            case 0:
                function1.invoke(DreamSetupEvent.Dismiss.INSTANCE);
                break;
            case 1:
                function1.invoke(DreamSetupEvent.SetUp.INSTANCE);
                break;
            default:
                function1.invoke(DreamSetupEvent.NotNow.INSTANCE);
                break;
        }
        return Unit.INSTANCE;
    }
}
