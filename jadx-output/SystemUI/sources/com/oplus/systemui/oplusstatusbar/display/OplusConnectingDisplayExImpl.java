package com.oplus.systemui.oplusstatusbar.display;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.Window;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertDialog;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.display.OplusConnectingDisplayEx;
import com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor;
import com.android.systemui.display.domain.interactor.ConnectedDisplayInteractorImpl$toInteractorPendingDisplay$1;
import com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.dialog.adapter.ChoiceListAdapter;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusConnectingDisplayExImpl extends OplusConnectingDisplayEx implements ConfigurationController.ConfigurationListener {
    public static final Companion Companion = new Companion();
    private static final String DEMO_MODE_CONNECTING_DISPLAY_DIALOG = "connecting_display_dialog";
    private static final String TAG = "OplusConnectingDisplayExImpl";
    private final CoroutineDispatcher bgDispatcher;
    public volatile boolean clearData;
    private ConnectingDisplayViewModel.ConnectingDisplayExActionCallback connectingExCallback;
    private final Context context;
    private volatile ConnectedDisplayInteractor.PendingDisplay currentPendingDisplay;
    private final Flow demoCommandStream;
    private Dialog dialog;
    public volatile boolean isDesktopModeSupported;
    public volatile boolean isInKioskMode;
    private final Flow isShowConnectingDisplayDialog;
    public volatile boolean linkedEventReported;
    private final CoroutineScope scope;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.oplusstatusbar.display.OplusConnectingDisplayExImpl$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.oplusstatusbar.display.OplusConnectingDisplayExImpl$1$1, reason: invalid class name and collision with other inner class name */
        public final class C07861 implements FlowCollector {
            public /* synthetic */ OplusConnectingDisplayExImpl this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                LogUtil.i$default(LogUtil.TAG_STATUSBAR, OplusConnectingDisplayExImpl.TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("isShowConnectingDisplayDialog: ", zBooleanValue), null, 8);
                OplusConnectingDisplayExImpl oplusConnectingDisplayExImpl = this.this$0;
                if (zBooleanValue) {
                    oplusConnectingDisplayExImpl.showDialog(oplusConnectingDisplayExImpl.currentPendingDisplay, this.this$0.isDesktopModeSupported, this.this$0.isInKioskMode, this.this$0.connectingExCallback);
                } else {
                    oplusConnectingDisplayExImpl.hideDialog();
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OplusConnectingDisplayExImpl.this.new AnonymousClass1(continuation);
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
                Flow flow = OplusConnectingDisplayExImpl.this.isShowConnectingDisplayDialog;
                OplusConnectingDisplayExImpl oplusConnectingDisplayExImpl = OplusConnectingDisplayExImpl.this;
                C07861 c07861 = new C07861();
                c07861.this$0 = oplusConnectingDisplayExImpl;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flow.collect(c07861, this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.oplusstatusbar.display.OplusConnectingDisplayExImpl$showDialog$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C21281 extends SuspendLambda implements Function2 {
        int label;

        public C21281(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OplusConnectingDisplayExImpl.this.new C21281(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C21281) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ConnectedDisplayInteractor.PendingDisplay pendingDisplay = OplusConnectingDisplayExImpl.this.currentPendingDisplay;
                if (pendingDisplay != null) {
                    this.label = 1;
                    if (((ConnectedDisplayInteractorImpl$toInteractorPendingDisplay$1) pendingDisplay).enable(this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.oplusstatusbar.display.OplusConnectingDisplayExImpl$showDialog$3, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass3 implements Runnable {
        public /* synthetic */ AlertDialog $singleChoiceDialog;
        public /* synthetic */ OplusConnectingDisplayExImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.this$0.dialog == null || this.this$0.dialog == this.$singleChoiceDialog) {
                OplusConnectingDisplayExImpl oplusConnectingDisplayExImpl = this.this$0;
                if (oplusConnectingDisplayExImpl.clearData) {
                    oplusConnectingDisplayExImpl.reportLinked("0");
                }
            }
        }
    }

    public OplusConnectingDisplayExImpl(Context context, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, ConfigurationController configurationController, DemoModeController demoModeController) {
        this.context = context;
        this.scope = coroutineScope;
        this.bgDispatcher = coroutineDispatcher;
        Flow flowDemoFlowForCommand = demoModeController.demoFlowForCommand("status");
        this.demoCommandStream = flowDemoFlowForCommand;
        OplusConnectingDisplayExImpl$special$$inlined$map$1 oplusConnectingDisplayExImpl$special$$inlined$map$1 = new OplusConnectingDisplayExImpl$special$$inlined$map$1();
        oplusConnectingDisplayExImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowDemoFlowForCommand;
        oplusConnectingDisplayExImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.isShowConnectingDisplayDialog = FlowKt.filterNotNull(oplusConnectingDisplayExImpl$special$$inlined$map$1);
        this.clearData = true;
        configurationController.addCallback(this);
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(null), 3);
    }

    @Override // com.android.systemui.display.OplusConnectingDisplayEx
    public final boolean hideDialog() {
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, TAG, "hideDialog", null, 8);
        Dialog dialog = this.dialog;
        if (dialog != null) {
            dialog.dismiss();
        }
        this.dialog = null;
        if (!this.clearData) {
            return true;
        }
        this.connectingExCallback = null;
        this.currentPendingDisplay = null;
        return true;
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public void onConfigChanged(Configuration configuration) {
        Dialog dialog = this.dialog;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, TAG, "onConfigChanged , reshow dialog", null, 8);
        Executor mainExecutor = this.context.getMainExecutor();
        OplusConnectingDisplayExImpl$reshowDialog$1 oplusConnectingDisplayExImpl$reshowDialog$1 = new OplusConnectingDisplayExImpl$reshowDialog$1();
        oplusConnectingDisplayExImpl$reshowDialog$1.this$0 = this;
        VarHandle.storeStoreFence();
        mainExecutor.execute(oplusConnectingDisplayExImpl$reshowDialog$1);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onUiModeChanged() {
        Dialog dialog = this.dialog;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, TAG, "ui mode changed , reshow dialog", null, 8);
        Executor mainExecutor = this.context.getMainExecutor();
        OplusConnectingDisplayExImpl$reshowDialog$1 oplusConnectingDisplayExImpl$reshowDialog$1 = new OplusConnectingDisplayExImpl$reshowDialog$1();
        oplusConnectingDisplayExImpl$reshowDialog$1.this$0 = this;
        VarHandle.storeStoreFence();
        mainExecutor.execute(oplusConnectingDisplayExImpl$reshowDialog$1);
    }

    public final void reportLinked(String str) {
        if (this.linkedEventReported) {
            return;
        }
        this.linkedEventReported = true;
        ConnectedDisplayStatisticHelper.onLinked(this.context, str);
    }

    @Override // com.android.systemui.display.OplusConnectingDisplayEx
    public boolean showDialog(ConnectedDisplayInteractor.PendingDisplay pendingDisplay, boolean z, boolean z2, ConnectingDisplayViewModel.ConnectingDisplayExActionCallback connectingDisplayExActionCallback) {
        COUIAlertDialogBuilder cOUIAlertDialogBuilder;
        this.currentPendingDisplay = pendingDisplay;
        this.isDesktopModeSupported = z;
        this.isInKioskMode = z2;
        this.connectingExCallback = connectingDisplayExActionCallback;
        FeatureOption.INSTANCE.getClass();
        int i = 2;
        int i2 = 1;
        if (FeatureOption.isFactoryMode()) {
            LogUtil.i$default(LogUtil.TAG_STATUSBAR, TAG, "not show dp dialog in factory mode", null, 8);
            BuildersKt.launch$default(this.scope, this.bgDispatcher, null, new C21281(null), 2);
            return true;
        }
        Dialog dialog = this.dialog;
        if (dialog != null && dialog.isShowing()) {
            LogUtil.i$default(LogUtil.TAG_STATUSBAR, TAG, "already show dialog", null, 8);
            return true;
        }
        if (pendingDisplay == null || connectingDisplayExActionCallback == null) {
            LogUtil.i$default(LogUtil.TAG_STATUSBAR, TAG, "pendingDisplay or connectingExCallback is null", null, 8);
            return true;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("showDialog isDesktopModeSupported: ", ", isInKioskMode: ", "OplusConnectingDisplayExImpl-->", z, z2));
        }
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(new ContextThemeWrapper(this.context, COUIDarkModeUtil.isNightMode(this.context) ? R.style.Theme_COUI_Main_Dark : R.style.Theme_COUI_Main), R.style.COUIAlertDialog_BottomAssignment);
        COUIThemeOverlay.getInstance().applyThemeOverlays(contextThemeWrapper);
        int i3 = 0;
        if (z) {
            String[] strArr = {this.context.getString(R.string.oplus_connected_display_choice_title_one), this.context.getString(R.string.oplus_connected_display_choice_title_two)};
            String[] strArr2 = {this.context.getString(R.string.oplus_connected_display_choice_summary_one), this.context.getString(R.string.oplus_connected_display_choice_summary_two)};
            boolean[] zArr = {false, this.isInKioskMode};
            int[] iArr = new int[1];
            OplusConnectingDisplayExImpl$createDesktopDialogBuilder$singleChoiceListItemClickListener$1 oplusConnectingDisplayExImpl$createDesktopDialogBuilder$singleChoiceListItemClickListener$1 = new OplusConnectingDisplayExImpl$createDesktopDialogBuilder$singleChoiceListItemClickListener$1();
            oplusConnectingDisplayExImpl$createDesktopDialogBuilder$singleChoiceListItemClickListener$1.$radioIndex = iArr;
            VarHandle.storeStoreFence();
            ChoiceListAdapter choiceListAdapter = new ChoiceListAdapter(contextThemeWrapper, R.layout.coui_select_dialog_singlechoice, strArr, strArr2, new boolean[]{true, false}, zArr, false);
            cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(contextThemeWrapper, R.style.COUIAlertDialog_BottomAssignment);
            cOUIAlertDialogBuilder.setTitle(R.string.oplus_connected_display_dialog_title);
            cOUIAlertDialogBuilder.m8903setSingleChoiceItems((ListAdapter) choiceListAdapter, 0, (DialogInterface.OnClickListener) oplusConnectingDisplayExImpl$createDesktopDialogBuilder$singleChoiceListItemClickListener$1);
            OplusConnectingDisplayExImpl$createMirrorDialogBuilder$builder$1$1 oplusConnectingDisplayExImpl$createMirrorDialogBuilder$builder$1$1 = new OplusConnectingDisplayExImpl$createMirrorDialogBuilder$builder$1$1(i2);
            oplusConnectingDisplayExImpl$createMirrorDialogBuilder$builder$1$1.$pendingDisplay = pendingDisplay;
            oplusConnectingDisplayExImpl$createMirrorDialogBuilder$builder$1$1.this$0 = this;
            VarHandle.storeStoreFence();
            cOUIAlertDialogBuilder.setNegativeButton$1(R.string.oplus_connected_display_choice_dialog_cancel, oplusConnectingDisplayExImpl$createMirrorDialogBuilder$builder$1$1);
            OplusConnectingDisplayExImpl$createDesktopDialogBuilder$builder$1$2 oplusConnectingDisplayExImpl$createDesktopDialogBuilder$builder$1$2 = new OplusConnectingDisplayExImpl$createDesktopDialogBuilder$builder$1$2();
            oplusConnectingDisplayExImpl$createDesktopDialogBuilder$builder$1$2.$radioIndex = iArr;
            oplusConnectingDisplayExImpl$createDesktopDialogBuilder$builder$1$2.this$0 = this;
            oplusConnectingDisplayExImpl$createDesktopDialogBuilder$builder$1$2.$pendingDisplay = pendingDisplay;
            VarHandle.storeStoreFence();
            cOUIAlertDialogBuilder.setPositiveButton$1(R.string.oplus_connected_display_choice_dialog_confirm, oplusConnectingDisplayExImpl$createDesktopDialogBuilder$builder$1$2);
            cOUIAlertDialogBuilder.setWindowType(FlexibleUtils.FLEXIBLE_TASK_CLOSE_EVENT);
            cOUIAlertDialogBuilder.setBlurBackgroundDrawable(true);
        } else {
            COUIAlertDialogBuilder cOUIAlertDialogBuilder2 = new COUIAlertDialogBuilder(contextThemeWrapper, R.style.COUIAlertDialog_BottomAssignment);
            cOUIAlertDialogBuilder2.setTitle(R.string.oplus_connected_display_dialog_title);
            cOUIAlertDialogBuilder2.setMessage(R.string.oplus_connected_display_dialog_start_mirroring);
            OplusConnectingDisplayExImpl$createMirrorDialogBuilder$builder$1$1 oplusConnectingDisplayExImpl$createMirrorDialogBuilder$builder$1$12 = new OplusConnectingDisplayExImpl$createMirrorDialogBuilder$builder$1$1(i3);
            oplusConnectingDisplayExImpl$createMirrorDialogBuilder$builder$1$12.$pendingDisplay = pendingDisplay;
            oplusConnectingDisplayExImpl$createMirrorDialogBuilder$builder$1$12.this$0 = this;
            VarHandle.storeStoreFence();
            cOUIAlertDialogBuilder2.setNegativeButton$1(R.string.oplus_connected_display_choice_dialog_cancel, oplusConnectingDisplayExImpl$createMirrorDialogBuilder$builder$1$12);
            OplusConnectingDisplayExImpl$createMirrorDialogBuilder$builder$1$1 oplusConnectingDisplayExImpl$createMirrorDialogBuilder$builder$1$13 = new OplusConnectingDisplayExImpl$createMirrorDialogBuilder$builder$1$1(i);
            oplusConnectingDisplayExImpl$createMirrorDialogBuilder$builder$1$13.this$0 = this;
            oplusConnectingDisplayExImpl$createMirrorDialogBuilder$builder$1$13.$pendingDisplay = pendingDisplay;
            VarHandle.storeStoreFence();
            cOUIAlertDialogBuilder2.setPositiveButton$1(R.string.oplus_connected_display_choice_dialog_confirm, oplusConnectingDisplayExImpl$createMirrorDialogBuilder$builder$1$13);
            cOUIAlertDialogBuilder2.setWindowType(FlexibleUtils.FLEXIBLE_TASK_CLOSE_EVENT);
            cOUIAlertDialogBuilder2.setBlurBackgroundDrawable(true);
            cOUIAlertDialogBuilder = cOUIAlertDialogBuilder2;
        }
        AlertDialog alertDialogCreate = cOUIAlertDialogBuilder.create();
        alertDialogCreate.setCanceledOnTouchOutside(false);
        this.linkedEventReported = false;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        anonymousClass3.$singleChoiceDialog = alertDialogCreate;
        VarHandle.storeStoreFence();
        SystemUIDialog.registerDismissListener(alertDialogCreate, anonymousClass3);
        alertDialogCreate.show();
        cOUIAlertDialogBuilder.updateViewAfterShown();
        Window window = alertDialogCreate.getWindow();
        if (window != null) {
            window.addPrivateFlags(16);
        }
        this.dialog = alertDialogCreate;
        return true;
    }
}
