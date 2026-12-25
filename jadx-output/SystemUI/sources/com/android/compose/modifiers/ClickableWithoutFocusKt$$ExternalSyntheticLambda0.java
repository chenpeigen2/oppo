package com.android.compose.modifiers;

import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ClickableWithoutFocusKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function0 f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Function0 function0 = this.f$0;
        switch (i) {
            case 0:
                ClickableWithoutFocusKt$$ExternalSyntheticLambda1 clickableWithoutFocusKt$$ExternalSyntheticLambda1 = new ClickableWithoutFocusKt$$ExternalSyntheticLambda1();
                clickableWithoutFocusKt$$ExternalSyntheticLambda1.f$0 = function0;
                VarHandle.storeStoreFence();
                SemanticsPropertiesKt.onClick((SemanticsPropertyReceiver) obj, null, clickableWithoutFocusKt$$ExternalSyntheticLambda1);
                break;
            default:
                function0.invoke();
                break;
        }
        return Unit.INSTANCE;
    }
}
