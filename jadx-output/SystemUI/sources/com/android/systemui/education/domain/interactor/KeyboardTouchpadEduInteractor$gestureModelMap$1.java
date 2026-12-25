package com.android.systemui.education.domain.interactor;

import com.android.systemui.contextualeducation.GestureType;
import com.android.systemui.education.data.model.GestureEduModel;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class KeyboardTouchpadEduInteractor$gestureModelMap$1 extends SuspendLambda implements Function5 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    /* synthetic */ Object L$3;
    int label;

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        KeyboardTouchpadEduInteractor$gestureModelMap$1 keyboardTouchpadEduInteractor$gestureModelMap$1 = new KeyboardTouchpadEduInteractor$gestureModelMap$1(5, (Continuation) obj5);
        keyboardTouchpadEduInteractor$gestureModelMap$1.L$0 = (GestureEduModel) obj;
        keyboardTouchpadEduInteractor$gestureModelMap$1.L$1 = (GestureEduModel) obj2;
        keyboardTouchpadEduInteractor$gestureModelMap$1.L$2 = (GestureEduModel) obj3;
        keyboardTouchpadEduInteractor$gestureModelMap$1.L$3 = (GestureEduModel) obj4;
        return keyboardTouchpadEduInteractor$gestureModelMap$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GestureEduModel gestureEduModel = (GestureEduModel) this.L$0;
        GestureEduModel gestureEduModel2 = (GestureEduModel) this.L$1;
        GestureEduModel gestureEduModel3 = (GestureEduModel) this.L$2;
        GestureEduModel gestureEduModel4 = (GestureEduModel) this.L$3;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return MapsKt__MapsKt.mapOf(TuplesKt.to(GestureType.BACK, gestureEduModel), TuplesKt.to(GestureType.HOME, gestureEduModel2), TuplesKt.to(GestureType.OVERVIEW, gestureEduModel3), TuplesKt.to(GestureType.ALL_APPS, gestureEduModel4));
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
