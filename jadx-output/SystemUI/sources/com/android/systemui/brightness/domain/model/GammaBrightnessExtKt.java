package com.android.systemui.brightness.domain.model;

import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.util.kotlin.FlowKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class GammaBrightnessExtKt {
    /* renamed from: logDiffForTable-MDRYU-Y, reason: not valid java name */
    public static final Flow m5537logDiffForTableMDRYUY(Flow flow, TableLogBuffer tableLogBuffer, String str, String str2, GammaBrightness gammaBrightness) {
        GammaBrightnessExtKt$$ExternalSyntheticLambda0 gammaBrightnessExtKt$$ExternalSyntheticLambda0 = new GammaBrightnessExtKt$$ExternalSyntheticLambda0();
        gammaBrightnessExtKt$$ExternalSyntheticLambda0.f$0 = tableLogBuffer;
        gammaBrightnessExtKt$$ExternalSyntheticLambda0.f$1 = str;
        gammaBrightnessExtKt$$ExternalSyntheticLambda0.f$2 = str2;
        gammaBrightnessExtKt$$ExternalSyntheticLambda0.f$3 = gammaBrightness;
        VarHandle.storeStoreFence();
        return FlowKt.pairwiseBy(flow, (Function1) new GammaBrightnessExtKt$logDiffForTable$1(1, gammaBrightnessExtKt$$ExternalSyntheticLambda0, Intrinsics.Kotlin.class, "suspendConversion0", "logDiffForTable_MDRYU_Y$suspendConversion0(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0), (Function3) new GammaBrightnessExtKt$logDiffForTable$2(tableLogBuffer, str, str2, null));
    }
}
