package com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.ui;

import android.util.Log;
import com.android.systemui.CoreStartable;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.data.OplusShortcutStateRepository;
import com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.interactor.OplusShortcutHelperCategoriesInteractor;
import com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.interactor.OplusShortcutsUiState;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusShortcutDialogStarter implements CoreStartable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusShortcutDialogStarter";
    private final CoroutineScope applicationScope;
    private final OplusShortcutHelperCategoriesInteractor categoriesInteractor;
    private final ConfigurationController configurationController;
    private final OplusShortcutDialogStarter$configurationListener$1 configurationListener;
    private final OplusShortcutStateRepository stateRepository;
    private final OplusShortcutUIManager uiManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.ui.OplusShortcutDialogStarter$start$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements OplusOnDialogDismissListener {
        public /* synthetic */ OplusShortcutDialogStarter this$0;

        public final void onDialogDismissed() {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_KEYBOARD)) {
                Log.d("SystemUi--KeyBoard", "OplusShortcutDialogStarter-->Dialog dismissed, updating state");
            }
            this.this$0.stateRepository.hide();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.ui.OplusShortcutDialogStarter$start$3, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = OplusShortcutDialogStarter.this.new AnonymousClass3(continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((OplusShortcutsUiState) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            OplusShortcutsUiState oplusShortcutsUiState = (OplusShortcutsUiState) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (oplusShortcutsUiState instanceof OplusShortcutsUiState.Active) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_KEYBOARD)) {
                    KeyguardService$$ExternalSyntheticOutline0.m(((OplusShortcutsUiState.Active) oplusShortcutsUiState).getShortcutList().size(), "Showing keyboard shortcuts dialog, shortcutList size=", "OplusShortcutDialogStarter-->", "SystemUi--KeyBoard");
                }
                OplusShortcutsUiState.Active active = (OplusShortcutsUiState.Active) oplusShortcutsUiState;
                OplusShortcutDialogStarter.this.uiManager.showKeyboardShortcuts(active.getShortcutList(), active.getLayoutConfig(), active.getDeviceId());
            } else {
                if (!(oplusShortcutsUiState instanceof OplusShortcutsUiState.Inactive)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_KEYBOARD)) {
                    Log.d("SystemUi--KeyBoard", "OplusShortcutDialogStarter-->Hiding keyboard shortcuts dialog");
                }
                OplusShortcutDialogStarter.this.uiManager.dismissKeyboardShortcuts();
            }
            return Unit.INSTANCE;
        }
    }

    public OplusShortcutDialogStarter(CoroutineScope coroutineScope, ConfigurationController configurationController, OplusShortcutHelperCategoriesInteractor oplusShortcutHelperCategoriesInteractor, OplusShortcutStateRepository oplusShortcutStateRepository, OplusShortcutUIManager oplusShortcutUIManager) {
        this.applicationScope = coroutineScope;
        this.configurationController = configurationController;
        this.categoriesInteractor = oplusShortcutHelperCategoriesInteractor;
        this.stateRepository = oplusShortcutStateRepository;
        this.uiManager = oplusShortcutUIManager;
        OplusShortcutDialogStarter$configurationListener$1 oplusShortcutDialogStarter$configurationListener$1 = new OplusShortcutDialogStarter$configurationListener$1();
        oplusShortcutDialogStarter$configurationListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configurationListener = oplusShortcutDialogStarter$configurationListener$1;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_KEYBOARD)) {
            Log.d("SystemUi--KeyBoard", "OplusShortcutDialogStarter-->OplusShortcutDialogStarter started");
        }
        ConfigurationController configurationController = this.configurationController;
        if (configurationController != null) {
            configurationController.addCallback(this.configurationListener);
        }
        OplusShortcutUIManager oplusShortcutUIManager = this.uiManager;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        oplusShortcutUIManager.setOnDialogDismissListener(anonymousClass2);
        FlowKt.launchIn(FlowKt.onEach(this.categoriesInteractor.getDisplayUiState(), new AnonymousClass3(null)), this.applicationScope);
    }
}
