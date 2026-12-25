package com.android.systemui.communal.ui.viewmodel;

import android.graphics.Color;
import com.android.systemui.communal.shared.model.CommunalBackgroundType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
final class CommunalTransitionViewModel$recentsBackgroundColor$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        CommunalTransitionViewModel$recentsBackgroundColor$1 communalTransitionViewModel$recentsBackgroundColor$1 = new CommunalTransitionViewModel$recentsBackgroundColor$1(4, (Continuation) obj4);
        communalTransitionViewModel$recentsBackgroundColor$1.Z$0 = zBooleanValue;
        communalTransitionViewModel$recentsBackgroundColor$1.L$0 = (Color) obj2;
        communalTransitionViewModel$recentsBackgroundColor$1.L$1 = (CommunalBackgroundType) obj3;
        return communalTransitionViewModel$recentsBackgroundColor$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        Color color = (Color) this.L$0;
        CommunalBackgroundType communalBackgroundType = (CommunalBackgroundType) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (z && communalBackgroundType.getOpaque()) {
            return color;
        }
        return null;
    }
}
