package com.android.systemui.display.ui.viewmodel;

import com.android.app.displaylib.ExternalDisplayConnectionType;
import com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ConnectingDisplayViewModel$enableFor$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ExternalDisplayConnectionType $connectionType;
    final /* synthetic */ boolean $saveChoice;
    final /* synthetic */ ConnectedDisplayInteractor.PendingDisplay $this_enableFor;
    int label;
    final /* synthetic */ ConnectingDisplayViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConnectingDisplayViewModel$enableFor$1(boolean z, ConnectedDisplayInteractor.PendingDisplay pendingDisplay, ExternalDisplayConnectionType externalDisplayConnectionType, ConnectingDisplayViewModel connectingDisplayViewModel, Continuation continuation) {
        super(2, continuation);
        this.$saveChoice = z;
        this.$this_enableFor = pendingDisplay;
        this.$connectionType = externalDisplayConnectionType;
        this.this$0 = connectingDisplayViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ConnectingDisplayViewModel$enableFor$1(this.$saveChoice, this.$this_enableFor, this.$connectionType, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ConnectingDisplayViewModel$enableFor$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0064, code lost:
    
        if (com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel.access$applyConnectionChoice(r6, r1, true, r5) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0072, code lost:
    
        if (com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel.access$applyConnectionChoice(r6, r1, false, r5) == r0) goto L25;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L20
            if (r1 == r4) goto L1c
            if (r1 == r3) goto L11
            if (r1 != r2) goto L15
        L11:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L75
        L15:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L1c:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L36
        L20:
            kotlin.ResultKt.throwOnFailure(r6)
            boolean r6 = r5.$saveChoice
            if (r6 == 0) goto L36
            com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor$PendingDisplay r6 = r5.$this_enableFor
            com.android.app.displaylib.ExternalDisplayConnectionType r1 = r5.$connectionType
            r5.label = r4
            com.android.systemui.display.domain.interactor.ConnectedDisplayInteractorImpl$toInteractorPendingDisplay$1 r6 = (com.android.systemui.display.domain.interactor.ConnectedDisplayInteractorImpl$toInteractorPendingDisplay$1) r6
            java.lang.Object r6 = r6.updateConnectionPreference(r1, r5)
            if (r6 != r0) goto L36
            goto L74
        L36:
            com.android.app.displaylib.ExternalDisplayConnectionType r6 = r5.$connectionType
            int r6 = r6.ordinal()
            if (r6 == r4) goto L67
            if (r6 == r3) goto L5a
            com.android.app.displaylib.ExternalDisplayConnectionType r5 = r5.$connectionType
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "Tried to enable display for unknown mode: "
            r6.<init>(r0)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            java.lang.String r6 = "ConnectingDisplayViewModel"
            int r5 = android.util.Log.wtf(r6, r5)
            kotlin.coroutines.jvm.internal.Boxing.boxInt(r5)
            goto L75
        L5a:
            com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel r6 = r5.this$0
            com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor$PendingDisplay r1 = r5.$this_enableFor
            r5.label = r2
            java.lang.Object r5 = com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel.access$applyConnectionChoice(r6, r1, r4, r5)
            if (r5 != r0) goto L75
            goto L74
        L67:
            com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel r6 = r5.this$0
            com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor$PendingDisplay r1 = r5.$this_enableFor
            r5.label = r3
            r2 = 0
            java.lang.Object r5 = com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel.access$applyConnectionChoice(r6, r1, r2, r5)
            if (r5 != r0) goto L75
        L74:
            return r0
        L75:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel$enableFor$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
