package com.android.systemui.communal.ui.compose;

import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class CommunalHubKt$CommunalHub$5$1$1 extends RestrictedSuspendLambda implements Function2 {
    final /* synthetic */ BaseCommunalViewModel $viewModel;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunalHubKt$CommunalHub$5$1$1(BaseCommunalViewModel baseCommunalViewModel, Continuation continuation) {
        super(2, continuation);
        this.$viewModel = baseCommunalViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CommunalHubKt$CommunalHub$5$1$1 communalHubKt$CommunalHub$5$1$1 = new CommunalHubKt$CommunalHub$5$1$1(this.$viewModel, continuation);
        communalHubKt$CommunalHub$5$1$1.L$0 = obj;
        return communalHubKt$CommunalHub$5$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CommunalHubKt$CommunalHub$5$1$1) create((AwaitPointerEventScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0032, code lost:
    
        if (r11 != r1) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0058, code lost:
    
        if (r11 == r1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
    
        return r1;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0058 -> B:21:0x005b). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r0 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r10.label
            r3 = 2
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L25
            if (r2 == r5) goto L21
            if (r2 != r3) goto L1b
            java.lang.Object r2 = r10.L$1
            androidx.compose.ui.input.pointer.PointerInputChange r2 = (androidx.compose.ui.input.pointer.PointerInputChange) r2
            kotlin.ResultKt.throwOnFailure(r11)
            goto L5b
        L1b:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
            return r4
        L21:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L35
        L25:
            kotlin.ResultKt.throwOnFailure(r11)
        L28:
            r10.L$0 = r0
            r10.L$1 = r4
            r10.label = r5
            java.lang.Object r11 = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown$default(r0, r4, r10, r3)
            if (r11 != r1) goto L35
            goto L5a
        L35:
            androidx.compose.ui.input.pointer.PointerInputChange r11 = (androidx.compose.ui.input.pointer.PointerInputChange) r11
            com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel r2 = r10.$viewModel
            r2.onResetTouchState()
            boolean r2 = r11.isConsumed()
            if (r2 == 0) goto L47
            com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel r2 = r10.$viewModel
            r2.onHubTouchConsumed()
        L47:
            r2 = r11
        L48:
            r10.L$0 = r0
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r10.L$1 = r11
            r10.label = r3
            androidx.compose.ui.input.pointer.PointerEventPass r11 = androidx.compose.ui.input.pointer.PointerEventPass.Main
            java.lang.Object r11 = r0.awaitPointerEvent(r11, r10)
            if (r11 != r1) goto L5b
        L5a:
            return r1
        L5b:
            androidx.compose.ui.input.pointer.PointerEvent r11 = (androidx.compose.ui.input.pointer.PointerEvent) r11
            java.util.List r6 = r11.getChanges()
            java.util.Iterator r6 = r6.iterator()
        L65:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L7d
            java.lang.Object r7 = r6.next()
            androidx.compose.ui.input.pointer.PointerInputChange r7 = (androidx.compose.ui.input.pointer.PointerInputChange) r7
            boolean r7 = r7.isConsumed()
            if (r7 == 0) goto L65
            com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel r7 = r10.$viewModel
            r7.onHubTouchConsumed()
            goto L65
        L7d:
            java.util.List r11 = r11.getChanges()
            r6 = r11
            java.util.Collection r6 = (java.util.Collection) r6
            int r6 = r6.size()
            r7 = 0
        L89:
            if (r7 >= r6) goto La0
            java.lang.Object r8 = r11.get(r7)
            androidx.compose.ui.input.pointer.PointerInputChange r8 = (androidx.compose.ui.input.pointer.PointerInputChange) r8
            boolean r9 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUp(r8)
            if (r9 != 0) goto L9d
            boolean r8 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUpIgnoreConsumed(r8)
            if (r8 == 0) goto L48
        L9d:
            int r7 = r7 + 1
            goto L89
        La0:
            com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel r11 = r10.$viewModel
            r11.onResetTouchState()
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.CommunalHubKt$CommunalHub$5$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
