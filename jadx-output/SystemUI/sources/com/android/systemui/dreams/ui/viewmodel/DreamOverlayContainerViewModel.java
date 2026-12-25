package com.android.systemui.dreams.ui.viewmodel;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.systemui.R;
import com.android.systemui.dreams.domain.interactor.DreamInteractor;
import com.android.systemui.dreams.shared.model.AccessibilityActionModel;
import com.android.systemui.dreams.touch.DreamSwipeDelegate;
import com.android.systemui.dreams.ui.DreamSwitcherDialogDelegate;
import com.android.systemui.dreams.ui.viewmodel.DreamEdgeSwipeViewModel;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DreamOverlayContainerViewModel extends HydratedActivatable implements DreamDialogController {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "DreamOverlayContainerViewModel";
    private SystemUIDialog currentDialog;
    private final Lazy dialogDelegate$delegate;
    private final DreamSwitcherDialogDelegate.Factory dialogDelegateFactory;
    private final MutableState dialogShowing$delegate;
    private final AccessibilityActionModel dreamSwitcherAction;
    private final Lazy edgeSwipeViewModel$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        DreamOverlayContainerViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.dreams.ui.viewmodel.DreamOverlayContainerViewModel$onActivated$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DreamOverlayContainerViewModel.this.onActivated(this);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DreamOverlayContainerViewModel(DreamInteractor dreamInteractor, DreamSwitcherDialogDelegate.Factory factory, DreamEdgeSwipeViewModel.Factory factory2) {
        int i = 2;
        super(i, null, true);
        this.dialogDelegateFactory = factory;
        DreamOverlayContainerViewModel$$ExternalSyntheticLambda0 dreamOverlayContainerViewModel$$ExternalSyntheticLambda0 = new DreamOverlayContainerViewModel$$ExternalSyntheticLambda0(0);
        dreamOverlayContainerViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.dialogDelegate$delegate = LazyKt__LazyJVMKt.lazy(dreamOverlayContainerViewModel$$ExternalSyntheticLambda0);
        this.dialogShowing$delegate = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
        DreamOverlayContainerViewModel$$ExternalSyntheticLambda0 dreamOverlayContainerViewModel$$ExternalSyntheticLambda02 = new DreamOverlayContainerViewModel$$ExternalSyntheticLambda0(1 == true ? 1 : 0);
        dreamOverlayContainerViewModel$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.dreamSwitcherAction = new AccessibilityActionModel(R.string.dreams_switcher_accessibility_action, dreamOverlayContainerViewModel$$ExternalSyntheticLambda02);
        DreamOverlayContainerViewModel$$ExternalSyntheticLambda0 dreamOverlayContainerViewModel$$ExternalSyntheticLambda03 = new DreamOverlayContainerViewModel$$ExternalSyntheticLambda0(i);
        dreamOverlayContainerViewModel$$ExternalSyntheticLambda03.f$0 = factory2;
        VarHandle.storeStoreFence();
        this.edgeSwipeViewModel$delegate = LazyKt__LazyJVMKt.lazy(dreamOverlayContainerViewModel$$ExternalSyntheticLambda03);
    }

    private final DreamSwitcherDialogDelegate getDialogDelegate() {
        return (DreamSwitcherDialogDelegate) this.dialogDelegate$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDialogShowing(boolean z) {
        this.dialogShowing$delegate.setValue(Boolean.valueOf(z));
    }

    public final void dismissDialog() {
        SystemUIDialog systemUIDialog = this.currentDialog;
        if (systemUIDialog != null) {
            systemUIDialog.dismiss();
        }
    }

    public final boolean getDialogShowing() {
        return ((Boolean) this.dialogShowing$delegate.getValue()).booleanValue();
    }

    public final AccessibilityActionModel getDreamSwitcherAction() {
        return this.dreamSwitcherAction;
    }

    public final DreamEdgeSwipeViewModel getEdgeSwipeViewModel() {
        return (DreamEdgeSwipeViewModel) this.edgeSwipeViewModel$delegate.getValue();
    }

    public final DreamSwipeDelegate getSwipeDelegate() {
        return getEdgeSwipeViewModel();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.HydratedActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object onActivated(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.dreams.ui.viewmodel.DreamOverlayContainerViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.dreams.ui.viewmodel.DreamOverlayContainerViewModel$onActivated$1 r0 = (com.android.systemui.dreams.ui.viewmodel.DreamOverlayContainerViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.dreams.ui.viewmodel.DreamOverlayContainerViewModel$onActivated$1 r0 = new com.android.systemui.dreams.ui.viewmodel.DreamOverlayContainerViewModel$onActivated$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 == r4) goto L2c
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L2c:
            java.lang.Object r5 = r0.L$0
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L52
        L34:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.dreams.ui.viewmodel.DreamOverlayContainerViewModel$onActivated$$inlined$coroutineScopeTraced$1 r6 = new com.android.systemui.dreams.ui.viewmodel.DreamOverlayContainerViewModel$onActivated$$inlined$coroutineScopeTraced$1
            java.lang.String r2 = "DreamOverlayContainerViewModel#onActivated"
            r6.<init>(r3, r2, r5)
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$0 = r5
            r5 = 0
            r0.I$0 = r5
            r0.I$1 = r5
            r0.label = r4
            java.lang.Object r5 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r6, r0)
            if (r5 != r1) goto L52
            return r1
        L52:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.dreams.ui.viewmodel.DreamOverlayContainerViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onDeactivated(Continuation continuation) {
        dismissDialog();
        return Unit.INSTANCE;
    }

    public final boolean showDialog() {
        if (this.currentDialog != null) {
            return false;
        }
        SystemUIDialog systemUIDialogCreateDialog = getDialogDelegate().createDialog();
        DreamOverlayContainerViewModel$showDialog$1$1 dreamOverlayContainerViewModel$showDialog$1$1 = new DreamOverlayContainerViewModel$showDialog$1$1();
        dreamOverlayContainerViewModel$showDialog$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        systemUIDialogCreateDialog.setOnShowListener(dreamOverlayContainerViewModel$showDialog$1$1);
        DreamOverlayContainerViewModel$showDialog$1$2 dreamOverlayContainerViewModel$showDialog$1$2 = new DreamOverlayContainerViewModel$showDialog$1$2();
        dreamOverlayContainerViewModel$showDialog$1$2.this$0 = this;
        VarHandle.storeStoreFence();
        systemUIDialogCreateDialog.setOnDismissListener(dreamOverlayContainerViewModel$showDialog$1$2);
        systemUIDialogCreateDialog.show();
        this.currentDialog = systemUIDialogCreateDialog;
        return true;
    }
}
