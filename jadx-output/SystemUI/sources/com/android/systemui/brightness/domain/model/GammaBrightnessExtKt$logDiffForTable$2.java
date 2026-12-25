package com.android.systemui.brightness.domain.model;

import com.android.systemui.log.table.TableLogBuffer;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class GammaBrightnessExtKt$logDiffForTable$2 extends SuspendLambda implements Function3 {
    final /* synthetic */ String $columnName;
    final /* synthetic */ String $columnPrefix;
    final /* synthetic */ TableLogBuffer $tableLogBuffer;
    /* synthetic */ int I$0;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GammaBrightnessExtKt$logDiffForTable$2(TableLogBuffer tableLogBuffer, String str, String str2, Continuation continuation) {
        super(3, continuation);
        this.$tableLogBuffer = tableLogBuffer;
        this.$columnPrefix = str;
        this.$columnName = str2;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = ((GammaBrightness) obj2).value;
        GammaBrightnessExtKt$logDiffForTable$2 gammaBrightnessExtKt$logDiffForTable$2 = new GammaBrightnessExtKt$logDiffForTable$2(this.$tableLogBuffer, this.$columnPrefix, this.$columnName, (Continuation) obj3);
        gammaBrightnessExtKt$logDiffForTable$2.L$0 = (GammaBrightness) obj;
        gammaBrightnessExtKt$logDiffForTable$2.I$0 = i;
        return gammaBrightnessExtKt$logDiffForTable$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GammaBrightness gammaBrightness = (GammaBrightness) this.L$0;
        int i = this.I$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (gammaBrightness == null || gammaBrightness.value != i) {
            this.$tableLogBuffer.logChange(this.$columnPrefix, this.$columnName, Boxing.boxInt(i));
        }
        GammaBrightness gammaBrightness2 = new GammaBrightness();
        gammaBrightness2.value = i;
        VarHandle.storeStoreFence();
        return gammaBrightness2;
    }
}
