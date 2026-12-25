package com.oplus.systemui.oplusstatusbar.display;

import android.content.DialogInterface;
import com.android.app.displaylib.ExternalDisplayConnectionType;
import com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor;
import com.android.systemui.display.domain.interactor.ConnectedDisplayInteractorImpl$toInteractorPendingDisplay$1;
import com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel;
import com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel$connectingExCallback$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusConnectingDisplayExImpl$createMirrorDialogBuilder$builder$1$1 implements DialogInterface.OnClickListener {
    public /* synthetic */ ConnectedDisplayInteractor.PendingDisplay $pendingDisplay;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusConnectingDisplayExImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.oplusstatusbar.display.OplusConnectingDisplayExImpl$createMirrorDialogBuilder$builder$1$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ConnectedDisplayInteractor.PendingDisplay $pendingDisplay;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ConnectedDisplayInteractor.PendingDisplay pendingDisplay, Continuation continuation) {
            super(2, continuation);
            this.$pendingDisplay = pendingDisplay;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$pendingDisplay, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ConnectedDisplayInteractor.PendingDisplay pendingDisplay = this.$pendingDisplay;
                this.label = 1;
                if (((ConnectedDisplayInteractorImpl$toInteractorPendingDisplay$1) pendingDisplay).ignore(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public /* synthetic */ OplusConnectingDisplayExImpl$createMirrorDialogBuilder$builder$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$r8$classId) {
            case 0:
                BuildersKt.launch$default(this.this$0.scope, this.this$0.bgDispatcher, null, new AnonymousClass1(this.$pendingDisplay, null), 2);
                this.this$0.hideDialog();
                break;
            case 1:
                BuildersKt.launch$default(this.this$0.scope, this.this$0.bgDispatcher, null, new OplusConnectingDisplayExImpl$createDesktopDialogBuilder$builder$1$1$1(this.$pendingDisplay, null), 2);
                this.this$0.hideDialog();
                break;
            default:
                this.this$0.reportLinked("1");
                ConnectingDisplayViewModel.ConnectingDisplayExActionCallback connectingDisplayExActionCallback = this.this$0.connectingExCallback;
                if (connectingDisplayExActionCallback != null) {
                    ((ConnectingDisplayViewModel$connectingExCallback$1) connectingDisplayExActionCallback).startConnect(this.$pendingDisplay, ExternalDisplayConnectionType.MIRROR);
                    break;
                }
                break;
        }
    }
}
