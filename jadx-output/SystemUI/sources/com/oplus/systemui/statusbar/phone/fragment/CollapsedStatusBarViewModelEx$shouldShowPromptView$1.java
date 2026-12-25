package com.oplus.systemui.statusbar.phone.fragment;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class CollapsedStatusBarViewModelEx$shouldShowPromptView$1 extends SuspendLambda implements Function2 {
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CollapsedStatusBarViewModelEx$shouldShowPromptView$1 collapsedStatusBarViewModelEx$shouldShowPromptView$1 = new CollapsedStatusBarViewModelEx$shouldShowPromptView$1(2, continuation);
        collapsedStatusBarViewModelEx$shouldShowPromptView$1.Z$0 = ((Boolean) obj).booleanValue();
        return collapsedStatusBarViewModelEx$shouldShowPromptView$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((CollapsedStatusBarViewModelEx$shouldShowPromptView$1) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("setShouldShowPromptView: value=", "CollapsedStatusBarViewModelEx-->", "SystemUi--Statusbar", z);
        }
        return Unit.INSTANCE;
    }
}
