package com.android.systemui.util.composable.kairos;

import androidx.compose.runtime.MutableState;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class HydratedComposeStateOfKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ MutableState f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        this.f$0.setValue(obj2);
        return Unit.INSTANCE;
    }
}
