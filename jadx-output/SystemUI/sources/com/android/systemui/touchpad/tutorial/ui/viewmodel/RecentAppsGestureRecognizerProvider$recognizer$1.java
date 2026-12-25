package com.android.systemui.touchpad.tutorial.ui.viewmodel;

import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class RecentAppsGestureRecognizerProvider$recognizer$1 extends SuspendLambda implements Function3 {
    /* synthetic */ float F$0;
    /* synthetic */ int I$0;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        float fFloatValue = ((Number) obj2).floatValue();
        RecentAppsGestureRecognizerProvider$recognizer$1 recentAppsGestureRecognizerProvider$recognizer$1 = new RecentAppsGestureRecognizerProvider$recognizer$1(3, (Continuation) obj3);
        recentAppsGestureRecognizerProvider$recognizer$1.I$0 = iIntValue;
        recentAppsGestureRecognizerProvider$recognizer$1.F$0 = fFloatValue;
        return recentAppsGestureRecognizerProvider$recognizer$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = this.I$0;
        float f = this.F$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return TuplesKt.to(Boxing.boxInt(i), Boxing.boxFloat(f));
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
