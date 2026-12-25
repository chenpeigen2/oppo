package com.android.systemui.lifecycle;

import android.os.Trace;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class SysUiViewModelKt$rememberViewModel$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Object $instance;
    final /* synthetic */ String $traceName;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    int I$6;
    int I$7;
    long J$0;
    long J$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SysUiViewModelKt$rememberViewModel$1$1(String str, Object obj, Continuation continuation) {
        super(2, continuation);
        this.$traceName = str;
        this.$instance = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SysUiViewModelKt$rememberViewModel$1$1 sysUiViewModelKt$rememberViewModel$1$1 = new SysUiViewModelKt$rememberViewModel$1$1(this.$traceName, this.$instance, continuation);
        sysUiViewModelKt$rememberViewModel$1$1.L$0 = obj;
        return sysUiViewModelKt$rememberViewModel$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SysUiViewModelKt$rememberViewModel$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        String str;
        long j;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String str2 = this.$traceName;
            Object obj2 = this.$instance;
            int iNextInt = Trace.isEnabled() ? ThreadLocalRandom.current().nextInt(1, Integer.MAX_VALUE) : -1;
            if (iNextInt != -1) {
                Trace.asyncTraceForTrackBegin(4096L, "SystemUI.rememberViewModel", str2, iNextInt);
            }
            try {
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable("SystemUI.rememberViewModel");
                this.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                this.L$3 = SpillingKt.nullOutSpilledVariable("SystemUI.rememberViewModel");
                this.L$4 = SpillingKt.nullOutSpilledVariable(str2);
                this.L$5 = "SystemUI.rememberViewModel";
                this.L$6 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$7 = SpillingKt.nullOutSpilledVariable(str2);
                this.L$8 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$9 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.I$0 = 0;
                this.J$0 = 4096L;
                this.I$1 = 0;
                this.J$1 = 4096L;
                this.I$2 = 0;
                this.I$3 = iNextInt;
                this.I$4 = 0;
                this.I$5 = 0;
                this.I$6 = 0;
                this.I$7 = 0;
                this.label = 1;
                if (((Activatable) obj2).activate(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i = iNextInt;
                str = "SystemUI.rememberViewModel";
                j = 4096;
            } catch (Throwable th) {
                th = th;
                i = iNextInt;
                str = "SystemUI.rememberViewModel";
                j = 4096;
                throw th;
            }
        } else {
            if (i2 != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.I$3;
            j = this.J$1;
            str = (String) this.L$5;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    if (i != -1) {
                        Trace.asyncTraceForTrackEnd(j, str, i);
                    }
                    throw th3;
                }
            }
        }
        throw new KotlinNothingValueException();
    }
}
