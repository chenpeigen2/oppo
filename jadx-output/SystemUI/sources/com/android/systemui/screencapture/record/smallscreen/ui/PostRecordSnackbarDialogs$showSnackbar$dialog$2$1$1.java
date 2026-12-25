package com.android.systemui.screencapture.record.smallscreen.ui;

import androidx.compose.material3.SnackbarHostState;
import androidx.compose.material3.SnackbarResult;
import com.android.systemui.screencapture.record.smallscreen.ui.compose.SnackbarVisualsWithIcon;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class PostRecordSnackbarDialogs$showSnackbar$dialog$2$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ActionHandler $actionHandler;
    final /* synthetic */ SystemUIDialog $dialog;
    final /* synthetic */ SnackbarHostState $snackbarHostState;
    final /* synthetic */ SnackbarVisualsWithIcon $visuals;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostRecordSnackbarDialogs$showSnackbar$dialog$2$1$1(SnackbarHostState snackbarHostState, SnackbarVisualsWithIcon snackbarVisualsWithIcon, ActionHandler actionHandler, SystemUIDialog systemUIDialog, Continuation continuation) {
        super(2, continuation);
        this.$snackbarHostState = snackbarHostState;
        this.$visuals = snackbarVisualsWithIcon;
        this.$actionHandler = actionHandler;
        this.$dialog = systemUIDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PostRecordSnackbarDialogs$showSnackbar$dialog$2$1$1(this.$snackbarHostState, this.$visuals, this.$actionHandler, this.$dialog, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PostRecordSnackbarDialogs$showSnackbar$dialog$2$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SnackbarHostState snackbarHostState = this.$snackbarHostState;
            SnackbarVisualsWithIcon snackbarVisualsWithIcon = this.$visuals;
            this.label = 1;
            obj = snackbarHostState.showSnackbar(snackbarVisualsWithIcon, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        int iOrdinal = ((SnackbarResult) obj).ordinal();
        if (iOrdinal == 0) {
            this.$actionHandler.notifyDismiss();
        } else {
            if (iOrdinal != 1) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            this.$actionHandler.notifyAction();
        }
        this.$dialog.dismissWithoutAnimation();
        return Unit.INSTANCE;
    }
}
