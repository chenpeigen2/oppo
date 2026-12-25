package com.android.systemui.brightness.data.model;

import com.android.systemui.log.table.TableLogBuffer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class LinearBrightnessExtKt$logDiffForTable$2 extends SuspendLambda implements Function3 {
    final /* synthetic */ String $columnName;
    final /* synthetic */ String $columnPrefix;
    final /* synthetic */ TableLogBuffer $tableLogBuffer;
    /* synthetic */ float F$0;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinearBrightnessExtKt$logDiffForTable$2(TableLogBuffer tableLogBuffer, String str, String str2, Continuation continuation) {
        super(3, continuation);
        this.$tableLogBuffer = tableLogBuffer;
        this.$columnPrefix = str;
        this.$columnName = str2;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        float f = ((LinearBrightness) obj2).floatValue;
        LinearBrightnessExtKt$logDiffForTable$2 linearBrightnessExtKt$logDiffForTable$2 = new LinearBrightnessExtKt$logDiffForTable$2(this.$tableLogBuffer, this.$columnPrefix, this.$columnName, (Continuation) obj3);
        linearBrightnessExtKt$logDiffForTable$2.L$0 = (LinearBrightness) obj;
        linearBrightnessExtKt$logDiffForTable$2.F$0 = f;
        return linearBrightnessExtKt$logDiffForTable$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LinearBrightness linearBrightness = (LinearBrightness) this.L$0;
        float f = this.F$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (linearBrightness == null || Float.compare(linearBrightness.floatValue, f) != 0) {
            this.$tableLogBuffer.logChange(this.$columnPrefix, this.$columnName, LinearBrightness.m5525getLoggableStringimpl(f));
        }
        return LinearBrightness.m5524boximpl(f);
    }
}
