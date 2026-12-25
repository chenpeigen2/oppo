package com.android.personalcontext.ace.visualizer.templates.message;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MessageAnimatedListItemVisibilityKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ List f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ Function3 f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        List list = this.f$0;
        Function1 function1 = this.f$1;
        Function1 function12 = this.f$2;
        String str = this.f$3;
        Function3 function3 = this.f$4;
        int i = this.f$5;
        int i2 = this.f$6;
        ((Integer) obj2).intValue();
        MessageAnimatedListItemVisibilityKt.MessageAnimatedListItemVisibility(list, function1, function12, str, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
