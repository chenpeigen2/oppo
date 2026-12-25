package com.android.systemui.scene.domain.interactor;

import android.util.Log;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class DualShadeEducationInteractor$repeatWhenUserSelected$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function2 $cancellable;
    /* synthetic */ int I$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DualShadeEducationInteractor$repeatWhenUserSelected$3(Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.$cancellable = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DualShadeEducationInteractor$repeatWhenUserSelected$3 dualShadeEducationInteractor$repeatWhenUserSelected$3 = new DualShadeEducationInteractor$repeatWhenUserSelected$3(this.$cancellable, continuation);
        dualShadeEducationInteractor$repeatWhenUserSelected$3.I$0 = ((Number) obj).intValue();
        return dualShadeEducationInteractor$repeatWhenUserSelected$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DualShadeEducationInteractor$repeatWhenUserSelected$3) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = this.I$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (Log.isLoggable("DualShadeEducation", 3)) {
                ExifInterface$$ExternalSyntheticOutline1.m(i, "Selected user changed to ", "DualShadeEducation");
            }
            Function2 function2 = this.$cancellable;
            Integer numBoxInt = Boxing.boxInt(i);
            this.I$0 = i;
            this.label = 1;
            if (function2.invoke(numBoxInt, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
