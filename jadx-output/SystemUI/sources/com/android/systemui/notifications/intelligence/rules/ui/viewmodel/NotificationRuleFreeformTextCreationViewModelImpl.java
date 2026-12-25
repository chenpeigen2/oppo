package com.android.systemui.notifications.intelligence.rules.ui.viewmodel;

import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.systemui.notifications.intelligence.rules.domain.interactor.NotificationRulesInteractor;
import com.android.systemui.notifications.intelligence.rules.shared.model.ActionModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.ResponseModel;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleFreeformTextCreationViewModel;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NotificationRuleFreeformTextCreationViewModelImpl implements NotificationRuleFreeformTextCreationViewModel {
    private final NotificationRulesInteractor interactor;
    private final Function1 onNavigateToEditScreen;
    private final MutableState selectedAction$delegate = SnapshotStateKt.mutableStateOf(ActionModel.Highlight.INSTANCE, SnapshotStateKt.structuralEqualityPolicy());
    private final TextFieldState enteredText = new TextFieldState();
    private final MutableState processedFreeformTextResponse$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory extends NotificationRuleFreeformTextCreationViewModel.Factory {
        @Override // com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleFreeformTextCreationViewModel.Factory
        /* synthetic */ NotificationRuleFreeformTextCreationViewModel create(Function1 function1);

        @Override // com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleFreeformTextCreationViewModel.Factory
        NotificationRuleFreeformTextCreationViewModelImpl create(Function1 function1);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleFreeformTextCreationViewModelImpl$createDraftRuleFromFreeformText$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NotificationRuleFreeformTextCreationViewModelImpl.this.createDraftRuleFromFreeformText(this);
        }
    }

    public NotificationRuleFreeformTextCreationViewModelImpl(NotificationRulesInteractor notificationRulesInteractor, Function1 function1) {
        this.interactor = notificationRulesInteractor;
        this.onNavigateToEditScreen = function1;
    }

    private final ResponseModel getProcessedFreeformTextResponse() {
        return (ResponseModel) this.processedFreeformTextResponse$delegate.getValue();
    }

    private final void setProcessedFreeformTextResponse(ResponseModel responseModel) {
        this.processedFreeformTextResponse$delegate.setValue(responseModel);
    }

    public final void cancelRequest() {
        setProcessedFreeformTextResponse(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleFreeformTextCreationViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object createDraftRuleFromFreeformText(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleFreeformTextCreationViewModelImpl.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleFreeformTextCreationViewModelImpl$createDraftRuleFromFreeformText$1 r0 = (com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleFreeformTextCreationViewModelImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleFreeformTextCreationViewModelImpl$createDraftRuleFromFreeformText$1 r0 = new com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleFreeformTextCreationViewModelImpl$createDraftRuleFromFreeformText$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L53
        L29:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.notifications.intelligence.rules.shared.model.ResponseModel$Loading r6 = com.android.systemui.notifications.intelligence.rules.shared.model.ResponseModel.Loading.INSTANCE
            r5.setProcessedFreeformTextResponse(r6)
            com.android.systemui.notifications.intelligence.rules.domain.interactor.NotificationRulesInteractor r6 = r5.interactor
            com.android.systemui.notifications.intelligence.rules.shared.model.ActionModel r2 = r5.getSelectedAction()
            androidx.compose.foundation.text.input.TextFieldState r4 = r5.getEnteredText()
            java.lang.CharSequence r4 = r4.getText()
            java.lang.String r4 = r4.toString()
            r0.label = r3
            java.lang.Object r6 = r6.createDraftRuleFromFreeformText(r2, r4, r0)
            if (r6 != r1) goto L53
            return r1
        L53:
            com.android.systemui.notifications.intelligence.rules.shared.model.ResponseModel r6 = (com.android.systemui.notifications.intelligence.rules.shared.model.ResponseModel) r6
            r5.setProcessedFreeformTextResponse(r6)
            boolean r0 = r6 instanceof com.android.systemui.notifications.intelligence.rules.shared.model.ResponseModel.Success
            if (r0 == 0) goto L67
            kotlin.jvm.functions.Function1 r5 = r5.onNavigateToEditScreen
            com.android.systemui.notifications.intelligence.rules.shared.model.ResponseModel$Success r6 = (com.android.systemui.notifications.intelligence.rules.shared.model.ResponseModel.Success) r6
            java.lang.Object r6 = r6.getDraftRule()
            r5.invoke(r6)
        L67:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleFreeformTextCreationViewModelImpl.createDraftRuleFromFreeformText(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleFreeformTextCreationViewModel
    public TextFieldState getEnteredText() {
        return this.enteredText;
    }

    @Override // com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleFreeformTextCreationViewModel
    public ActionModel getSelectedAction() {
        return (ActionModel) this.selectedAction$delegate.getValue();
    }

    public final boolean isErrorVisible() {
        return getProcessedFreeformTextResponse() instanceof ResponseModel.Error;
    }

    public final boolean isLoadingIndicatorVisible() {
        return getProcessedFreeformTextResponse() instanceof ResponseModel.Loading;
    }

    @Override // com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleFreeformTextCreationViewModel
    public void setSelectedAction(ActionModel actionModel) {
        this.selectedAction$delegate.setValue(actionModel);
    }
}
