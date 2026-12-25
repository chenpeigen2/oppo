package com.android.compose.animation;

import androidx.compose.runtime.MutableState;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ExpandableControllerKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ ExpandableController f$0;
    public /* synthetic */ MutableState f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ExpandableController expandableController = this.f$0;
        MutableState mutableState = this.f$1;
        ExpandableControllerKt$rememberExpandableController_T042LqI$lambda$9$lambda$8$$inlined$onDispose$1 expandableControllerKt$rememberExpandableController_T042LqI$lambda$9$lambda$8$$inlined$onDispose$1 = new ExpandableControllerKt$rememberExpandableController_T042LqI$lambda$9$lambda$8$$inlined$onDispose$1();
        expandableControllerKt$rememberExpandableController_T042LqI$lambda$9$lambda$8$$inlined$onDispose$1.$controller$inlined = expandableController;
        expandableControllerKt$rememberExpandableController_T042LqI$lambda$9$lambda$8$$inlined$onDispose$1.$isComposed$delegate$inlined = mutableState;
        VarHandle.storeStoreFence();
        return expandableControllerKt$rememberExpandableController_T042LqI$lambda$9$lambda$8$$inlined$onDispose$1;
    }
}
