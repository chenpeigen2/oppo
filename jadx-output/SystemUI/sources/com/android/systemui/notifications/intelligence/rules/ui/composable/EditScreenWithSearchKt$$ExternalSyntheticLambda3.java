package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditScreenWithSearchKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ String f$0;
    public /* synthetic */ List f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ int f$11;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ List f$4;
    public /* synthetic */ Function2 f$5;
    public /* synthetic */ Function1 f$6;
    public /* synthetic */ Function1 f$7;
    public /* synthetic */ Function3 f$8;
    public /* synthetic */ Function1 f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = this.f$0;
        List list = this.f$1;
        Function1 function1 = this.f$2;
        Function0 function0 = this.f$3;
        List list2 = this.f$4;
        Function2 function2 = this.f$5;
        Function1 function12 = this.f$6;
        Function1 function13 = this.f$7;
        Function3 function3 = this.f$8;
        Function1 function14 = this.f$9;
        int i = this.f$10;
        int i2 = this.f$11;
        ((Integer) obj2).intValue();
        EditScreenWithSearchKt.EditScreenWithSearch(str, list, function1, function0, list2, function2, function12, function13, function3, function14, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
