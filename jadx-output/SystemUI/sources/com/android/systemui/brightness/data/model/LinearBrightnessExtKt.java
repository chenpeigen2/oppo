package com.android.systemui.brightness.data.model;

import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.util.kotlin.FlowKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class LinearBrightnessExtKt {
    /* renamed from: logDiffForTable-rC3HZHE, reason: not valid java name */
    public static final Flow m5527logDiffForTablerC3HZHE(Flow flow, TableLogBuffer tableLogBuffer, String str, String str2, LinearBrightness linearBrightness) {
        LinearBrightnessExtKt$$ExternalSyntheticLambda0 linearBrightnessExtKt$$ExternalSyntheticLambda0 = new LinearBrightnessExtKt$$ExternalSyntheticLambda0();
        linearBrightnessExtKt$$ExternalSyntheticLambda0.f$0 = tableLogBuffer;
        linearBrightnessExtKt$$ExternalSyntheticLambda0.f$1 = str;
        linearBrightnessExtKt$$ExternalSyntheticLambda0.f$2 = str2;
        linearBrightnessExtKt$$ExternalSyntheticLambda0.f$3 = linearBrightness;
        VarHandle.storeStoreFence();
        return FlowKt.pairwiseBy(flow, (Function1) new LinearBrightnessExtKt$logDiffForTable$1(1, linearBrightnessExtKt$$ExternalSyntheticLambda0, Intrinsics.Kotlin.class, "suspendConversion0", "logDiffForTable_rC3HZHE$suspendConversion0(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0), (Function3) new LinearBrightnessExtKt$logDiffForTable$2(tableLogBuffer, str, str2, null));
    }
}
