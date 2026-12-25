package com.android.systemui.screencapture.domain.interactor;

import android.util.Log;
import android.view.Display;
import java.util.Iterator;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class ScreenCaptureTargetDisplayInteractor$targetDisplay$2 extends SuspendLambda implements Function4 {
    /* synthetic */ int I$0;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ ScreenCaptureTargetDisplayInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenCaptureTargetDisplayInteractor$targetDisplay$2(ScreenCaptureTargetDisplayInteractor screenCaptureTargetDisplayInteractor, Continuation continuation) {
        super(4, continuation);
        this.this$0 = screenCaptureTargetDisplayInteractor;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj2).intValue();
        ScreenCaptureTargetDisplayInteractor$targetDisplay$2 screenCaptureTargetDisplayInteractor$targetDisplay$2 = new ScreenCaptureTargetDisplayInteractor$targetDisplay$2(this.this$0, (Continuation) obj4);
        screenCaptureTargetDisplayInteractor$targetDisplay$2.L$0 = (Integer) obj;
        screenCaptureTargetDisplayInteractor$targetDisplay$2.I$0 = iIntValue;
        screenCaptureTargetDisplayInteractor$targetDisplay$2.L$1 = (Set) obj3;
        return screenCaptureTargetDisplayInteractor$targetDisplay$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer num = (Integer) this.L$0;
        int iIntValue = this.I$0;
        Set set = (Set) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object obj2 = null;
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (num != null) {
            iIntValue = num.intValue();
        }
        Set set2 = set;
        Iterator it = set2.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((Display) next).getDisplayId() == iIntValue) {
                obj2 = next;
                break;
            }
        }
        Display display = (Display) obj2;
        if (display != null) {
            return display;
        }
        Log.w("ScreenCaptureTargetDisplayInteractor", "Couldn't find display for id=" + iIntValue + ". Falling back to first.");
        return (Display) CollectionsKt___CollectionsKt.firstOrNull(set2);
    }
}
