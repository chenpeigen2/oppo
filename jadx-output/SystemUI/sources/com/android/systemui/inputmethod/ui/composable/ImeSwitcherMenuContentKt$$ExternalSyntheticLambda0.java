package com.android.systemui.inputmethod.ui.composable;

import android.content.Context;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ImeSwitcherMenuContentKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return (ImeSwitcherMenuViewModel) ((Function1) this.f$0).invoke((Context) this.f$1);
            default:
                Function0 function0 = (Function0) this.f$0;
                Function0 function02 = (Function0) this.f$1;
                function0.invoke();
                function02.invoke();
                return Unit.INSTANCE;
        }
    }
}
