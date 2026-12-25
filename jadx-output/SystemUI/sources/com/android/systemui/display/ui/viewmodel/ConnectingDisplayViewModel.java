package com.android.systemui.display.ui.viewmodel;

import android.app.Dialog;
import android.content.Context;
import android.view.accessibility.AccessibilityEvent;
import com.android.app.displaylib.ExternalDisplayConnectionType;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.R;
import com.android.systemui.display.data.repository.KioskModeRepository;
import com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor;
import com.android.systemui.display.ui.view.ExternalDisplayConnectionDialogDelegate;
import com.android.systemui.qs.pipeline.data.repository.SuperPowerSaveRepository;
import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import com.android.systemui.statusbar.phone.SystemUIBottomSheetDialog;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import com.android.systemui.statusbar.policy.AccessibilityManagerWrapper;
import com.android.systemui.util.settings.SecureSettings;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.oplus.flexiblewindow.FlexibleWindowManager;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ConnectingDisplayViewModel implements CoreStartable {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "ConnectingDisplayViewModel";
    private final AccessibilityManagerWrapper accessibilityManagerWrapper;
    private final CoroutineDispatcher bgDispatcher;
    private final SystemUIBottomSheetDialog.Factory bottomSheetDialogFactory;
    private final ConnectedDisplayInteractor connectedDisplayInteractor;
    private Boolean connectedDisplaySupported;
    private final Set<Integer> connectedDisplays = new LinkedHashSet();
    private final ConnectingDisplayViewModel$connectingExCallback$1 connectingExCallback;
    private final Context context;
    private final CoroutineContext coroutineContext;
    private final ExternalDisplayConnectionDialogDelegate.Factory delegateFactory;
    private final DesktopState desktopState;
    private Dialog dialog;
    private final SystemUIDialogFactory dialogFactory;
    private final SystemUIBottomSheetDialog.WindowLayout.ExternalDisplayDialogWindowLayout externalDisplayDialogWindowLayout;
    private final KioskModeRepository kioskModeRepository;
    private final CoroutineScope scope;
    private final SecureSettings secureSettings;
    private final SuperPowerSaveRepository superPowerSaveRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface ConnectingDisplayExActionCallback {
        void startConnect(ConnectedDisplayInteractor.PendingDisplay pendingDisplay, ExternalDisplayConnectionType externalDisplayConnectionType);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel$start$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        /* synthetic */ int I$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = ConnectingDisplayViewModel.this.new AnonymousClass1(continuation);
            anonymousClass1.I$0 = ((Number) obj).intValue();
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i = this.I$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (ConnectingDisplayViewModel.this.connectedDisplays.remove(Boxing.boxInt(i))) {
                ConnectingDisplayViewModel.this.handleA11y(false);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel$start$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function4 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(4, continuation);
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
            AnonymousClass2 anonymousClass2 = ConnectingDisplayViewModel.this.new AnonymousClass2((Continuation) obj4);
            anonymousClass2.L$0 = (ConnectedDisplayInteractor.PendingDisplay) obj;
            anonymousClass2.Z$0 = zBooleanValue;
            anonymousClass2.Z$1 = zBooleanValue2;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ConnectedDisplayInteractor.PendingDisplay pendingDisplay = (ConnectedDisplayInteractor.PendingDisplay) this.L$0;
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ConnectingDisplayViewModel connectingDisplayViewModel = ConnectingDisplayViewModel.this;
                if (pendingDisplay == null) {
                    connectingDisplayViewModel.dismissDialog$2();
                } else {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(pendingDisplay);
                    this.Z$0 = z;
                    this.Z$1 = z2;
                    this.label = 1;
                    if (ConnectingDisplayViewModel.access$handleNewPendingDisplay(connectingDisplayViewModel, pendingDisplay, z, z2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    public ConnectingDisplayViewModel(Context context, DesktopState desktopState, SecureSettings secureSettings, KioskModeRepository kioskModeRepository, ConnectedDisplayInteractor connectedDisplayInteractor, CoroutineScope coroutineScope, CoroutineContext coroutineContext, CoroutineDispatcher coroutineDispatcher, AccessibilityManagerWrapper accessibilityManagerWrapper, ExternalDisplayConnectionDialogDelegate.Factory factory, SystemUIBottomSheetDialog.Factory factory2, SystemUIBottomSheetDialog.WindowLayout.ExternalDisplayDialogWindowLayout externalDisplayDialogWindowLayout, SystemUIDialogFactory systemUIDialogFactory, SuperPowerSaveRepository superPowerSaveRepository) {
        this.context = context;
        this.desktopState = desktopState;
        this.secureSettings = secureSettings;
        this.kioskModeRepository = kioskModeRepository;
        this.connectedDisplayInteractor = connectedDisplayInteractor;
        this.scope = coroutineScope;
        this.coroutineContext = coroutineContext;
        this.bgDispatcher = coroutineDispatcher;
        this.accessibilityManagerWrapper = accessibilityManagerWrapper;
        this.delegateFactory = factory;
        this.bottomSheetDialogFactory = factory2;
        this.externalDisplayDialogWindowLayout = externalDisplayDialogWindowLayout;
        this.dialogFactory = systemUIDialogFactory;
        this.superPowerSaveRepository = superPowerSaveRepository;
        ConnectingDisplayViewModel$connectingExCallback$1 connectingDisplayViewModel$connectingExCallback$1 = new ConnectingDisplayViewModel$connectingExCallback$1();
        connectingDisplayViewModel$connectingExCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.connectingExCallback = connectingDisplayViewModel$connectingExCallback$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a3, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r12, r2, r0) != r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00d0, code lost:
    
        if (r10.ignore(r0) == r1) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$applyConnectionChoice(com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel r9, com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor.PendingDisplay r10, boolean r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) {
        /*
            Method dump skipped, instructions count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel.access$applyConnectionChoice(com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel, com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor$PendingDisplay, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final void access$enableFor(ConnectingDisplayViewModel connectingDisplayViewModel, ConnectedDisplayInteractor.PendingDisplay pendingDisplay, ExternalDisplayConnectionType externalDisplayConnectionType, boolean z) {
        CoroutineTracingKt.launchTraced$default(connectingDisplayViewModel.scope, null, connectingDisplayViewModel.bgDispatcher, null, new ConnectingDisplayViewModel$enableFor$1(z, pendingDisplay, externalDisplayConnectionType, connectingDisplayViewModel, null), 5);
        connectingDisplayViewModel.dismissDialog$2();
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00c8, code lost:
    
        if (r0 == r5) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0103, code lost:
    
        if (r1 == r5) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0143, code lost:
    
        if (r0 == r5) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x016f, code lost:
    
        if (r1 == r5) goto L60;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$handleNewPendingDisplay(com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel r16, com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor.PendingDisplay r17, boolean r18, boolean r19, kotlin.coroutines.jvm.internal.ContinuationImpl r20) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel.access$handleNewPendingDisplay(com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel, com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor$PendingDisplay, boolean, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void dismissDialog$2() {
        if (OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusConnectingDisplayEx().hideDialog()) {
            return;
        }
        Dialog dialog = this.dialog;
        if (dialog != null) {
            dialog.dismiss();
        }
        this.dialog = null;
    }

    public final void handleA11y(boolean z) {
        if (this.accessibilityManagerWrapper.mAccessibilityManager.isEnabled()) {
            int i = z ? R.string.connected_display_connection_text : R.string.connected_display_removal_text;
            AccessibilityEvent accessibilityEvent = new AccessibilityEvent(64);
            accessibilityEvent.setClassName("android.widget.Toast");
            accessibilityEvent.setPackageName(this.context.getOpPackageName());
            accessibilityEvent.getText().add(this.context.getString(i));
            this.accessibilityManagerWrapper.mAccessibilityManager.sendAccessibilityEvent(accessibilityEvent);
        }
    }

    public final void showConnectionDialog(ConnectedDisplayInteractor.PendingDisplay pendingDisplay, boolean z, boolean z2, boolean z3) {
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        dismissDialog$2();
        if (this.connectedDisplaySupported == null) {
            this.connectedDisplaySupported = Boolean.valueOf(FlexibleWindowManager.getInstance().isConnectedDisplaySupported());
        }
        boolean inSuperPowerSaveMode = this.superPowerSaveRepository.getInSuperPowerSaveMode();
        int i = 0;
        int i2 = 1;
        boolean z4 = !inSuperPowerSaveMode && (z2 || Intrinsics.areEqual(this.connectedDisplaySupported, Boolean.TRUE));
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, TAG, PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("showConnectionDialog: deviceSupportDesktop=", ", inSuperPowerSaveMode=", z4, inSuperPowerSaveMode), null, 8);
        if (OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusConnectingDisplayEx().showDialog(pendingDisplay, z4, z3, this.connectingExCallback)) {
            return;
        }
        ExternalDisplayConnectionDialogDelegate.Factory factory = this.delegateFactory;
        ConnectingDisplayViewModel$showConnectionDialog$delegate$1 connectingDisplayViewModel$showConnectionDialog$delegate$1 = new ConnectingDisplayViewModel$showConnectionDialog$delegate$1();
        connectingDisplayViewModel$showConnectionDialog$delegate$1.$saveChoice = ref$BooleanRef;
        VarHandle.storeStoreFence();
        ConnectingDisplayViewModel$showConnectionDialog$delegate$2 connectingDisplayViewModel$showConnectionDialog$delegate$2 = new ConnectingDisplayViewModel$showConnectionDialog$delegate$2(i);
        connectingDisplayViewModel$showConnectionDialog$delegate$2.this$0 = this;
        connectingDisplayViewModel$showConnectionDialog$delegate$2.$this_showConnectionDialog = pendingDisplay;
        connectingDisplayViewModel$showConnectionDialog$delegate$2.$saveChoice = ref$BooleanRef;
        VarHandle.storeStoreFence();
        ConnectingDisplayViewModel$showConnectionDialog$delegate$2 connectingDisplayViewModel$showConnectionDialog$delegate$22 = new ConnectingDisplayViewModel$showConnectionDialog$delegate$2(i2);
        connectingDisplayViewModel$showConnectionDialog$delegate$22.this$0 = this;
        connectingDisplayViewModel$showConnectionDialog$delegate$22.$this_showConnectionDialog = pendingDisplay;
        connectingDisplayViewModel$showConnectionDialog$delegate$22.$saveChoice = ref$BooleanRef;
        VarHandle.storeStoreFence();
        ConnectingDisplayViewModel$showConnectionDialog$delegate$4 connectingDisplayViewModel$showConnectionDialog$delegate$4 = new ConnectingDisplayViewModel$showConnectionDialog$delegate$4();
        connectingDisplayViewModel$showConnectionDialog$delegate$4.this$0 = this;
        connectingDisplayViewModel$showConnectionDialog$delegate$4.$this_showConnectionDialog = pendingDisplay;
        VarHandle.storeStoreFence();
        ConnectingDisplayViewModel$$ExternalSyntheticLambda0 connectingDisplayViewModel$$ExternalSyntheticLambda0 = new ConnectingDisplayViewModel$$ExternalSyntheticLambda0();
        connectingDisplayViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        SystemUIBottomSheetDialog systemUIBottomSheetDialogCreate = this.bottomSheetDialogFactory.create(factory.create(z, z4, z3, connectingDisplayViewModel$showConnectionDialog$delegate$1, connectingDisplayViewModel$showConnectionDialog$delegate$2, connectingDisplayViewModel$showConnectionDialog$delegate$22, connectingDisplayViewModel$showConnectionDialog$delegate$4, connectingDisplayViewModel$$ExternalSyntheticLambda0), this.externalDisplayDialogWindowLayout, R.style.Theme_SystemUI_Dialog);
        SystemUIDialog.registerDismissListener(systemUIBottomSheetDialogCreate, null);
        systemUIBottomSheetDialogCreate.show();
        this.dialog = systemUIBottomSheetDialogCreate;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        Flow pendingDisplay = this.connectedDisplayInteractor.getPendingDisplay();
        Flow connectedDisplayRemoval = this.connectedDisplayInteractor.getConnectedDisplayRemoval();
        StateFlow stateFlowIsInKioskMode = this.kioskModeRepository.isInKioskMode();
        Flow concurrentDisplaysInProgress = this.connectedDisplayInteractor.getConcurrentDisplaysInProgress();
        Duration.Companion companion = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        FlowKt.launchIn(FlowKt.onEach(FlowKt.m11149debounceHG0u8IE(connectedDisplayRemoval, DurationKt.toDuration(200, durationUnit)), new AnonymousClass1(null)), this.scope);
        FlowKt.launchIn(FlowKt.combine(FlowKt.m11149debounceHG0u8IE(pendingDisplay, DurationKt.toDuration(200, durationUnit)), stateFlowIsInKioskMode, concurrentDisplaysInProgress, new AnonymousClass2(null)), this.scope);
    }
}
