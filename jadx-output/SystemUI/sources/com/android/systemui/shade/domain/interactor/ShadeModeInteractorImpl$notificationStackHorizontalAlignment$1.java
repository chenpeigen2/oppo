package com.android.systemui.shade.domain.interactor;

import androidx.compose.ui.Alignment;
import com.android.systemui.shade.shared.model.ShadeMode;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class ShadeModeInteractorImpl$notificationStackHorizontalAlignment$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        ShadeModeInteractorImpl$notificationStackHorizontalAlignment$1 shadeModeInteractorImpl$notificationStackHorizontalAlignment$1 = new ShadeModeInteractorImpl$notificationStackHorizontalAlignment$1(4, (Continuation) obj4);
        shadeModeInteractorImpl$notificationStackHorizontalAlignment$1.L$0 = (ShadeMode) obj;
        shadeModeInteractorImpl$notificationStackHorizontalAlignment$1.Z$0 = zBooleanValue;
        shadeModeInteractorImpl$notificationStackHorizontalAlignment$1.Z$1 = zBooleanValue2;
        return shadeModeInteractorImpl$notificationStackHorizontalAlignment$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ShadeMode shadeMode = (ShadeMode) this.L$0;
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (shadeMode instanceof ShadeMode.Single) {
            return Alignment.Companion.getCenterHorizontally();
        }
        if (shadeMode instanceof ShadeMode.Split) {
            return Alignment.Companion.getEnd();
        }
        if (shadeMode instanceof ShadeMode.Dual) {
            return z ? Alignment.Companion.getCenterHorizontally() : z2 ? Alignment.Companion.getEnd() : Alignment.Companion.getStart();
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
