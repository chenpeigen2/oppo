package com.android.systemui.inputmethod.ui.view;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.IndentingPrintWriter;
import android.util.Slog;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.inputmethod.ui.ImeSwitcherMenuUi;
import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt;
import com.android.systemui.util.Assert;
import com.oplus.flexibletask.utils.FlexibleUtils;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ImeSwitcherMenuDialogDelegate implements SystemUIDialog.Delegate, ImeSwitcherMenuUi {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ImeSwitcherMenuDialog";
    private static final String WINDOW_TITLE = "IME Switcher Menu";
    private final Context context;
    private SystemUIDialog currentDialog;
    private final SystemUIDialogFactory sysuiDialogFactory;
    private final Function1 viewModelFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory extends ImeSwitcherMenuUi.Factory {
        @Override // com.android.systemui.inputmethod.ui.ImeSwitcherMenuUi.Factory
        /* synthetic */ ImeSwitcherMenuUi create(Context context, int i, Function1 function1);

        @Override // com.android.systemui.inputmethod.ui.ImeSwitcherMenuUi.Factory
        ImeSwitcherMenuDialogDelegate create(Context context, int i, Function1 function1);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.inputmethod.ui.view.ImeSwitcherMenuDialogDelegate$createDialog$3, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass3 implements DefaultLifecycleObserver {
        public /* synthetic */ ImeSwitcherMenuDialogDelegate this$0;

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* bridge */ /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
            super.onCreate(lifecycleOwner);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* bridge */ /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
            super.onDestroy(lifecycleOwner);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* bridge */ /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
            super.onPause(lifecycleOwner);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* bridge */ /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
            super.onResume(lifecycleOwner);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* bridge */ /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
            super.onStart(lifecycleOwner);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public final void onStop(LifecycleOwner lifecycleOwner) {
            Assert.isMainThread();
            this.this$0.currentDialog = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Unit $r8$lambda$LCQ2tfoYp1RzwEBhANEIASdgoXc(com.android.systemui.inputmethod.ui.view.ImeSwitcherMenuDialogDelegate r3, com.android.systemui.statusbar.phone.SystemUIDialog r4, androidx.compose.runtime.Composer r5, int r6) {
        /*
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lf
            r0 = -1
            java.lang.String r1 = "com.android.systemui.inputmethod.ui.view.ImeSwitcherMenuDialogDelegate.createDialog.<anonymous> (ImeSwitcherMenuDialogDelegate.kt:61)"
            r2 = 2088484624(0x7c7bbf10, float:5.228567E36)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r6, r0, r1)
        Lf:
            kotlin.jvm.functions.Function1 r3 = r3.viewModelFactory
            boolean r6 = r5.changedInstance(r4)
            java.lang.Object r0 = r5.rememberedValue()
            if (r6 != 0) goto L23
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r0 != r6) goto L30
        L23:
            com.android.systemui.inputmethod.ui.view.ImeSwitcherMenuDialogDelegate$$ExternalSyntheticLambda1 r0 = new com.android.systemui.inputmethod.ui.view.ImeSwitcherMenuDialogDelegate$$ExternalSyntheticLambda1
            r0.<init>()
            r0.f$0 = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.updateRememberedValue(r0)
        L30:
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r4 = 0
            com.android.systemui.inputmethod.ui.composable.ImeSwitcherMenuContentKt.ImeSwitcherMenuContent(r3, r0, r5, r4)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L3f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L3f:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputmethod.ui.view.ImeSwitcherMenuDialogDelegate.$r8$lambda$LCQ2tfoYp1RzwEBhANEIASdgoXc(com.android.systemui.inputmethod.ui.view.ImeSwitcherMenuDialogDelegate, com.android.systemui.statusbar.phone.SystemUIDialog, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    public ImeSwitcherMenuDialogDelegate(Context context, int i, Function1 function1, SystemUIDialogFactory systemUIDialogFactory) {
        this.context = context;
        this.viewModelFactory = function1;
        this.sysuiDialogFactory = systemUIDialogFactory;
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void beforeCreate(Dialog dialog, Bundle bundle) {
        super.beforeCreate(dialog, bundle);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void beforeDismiss(Dialog dialog) {
        super.beforeDismiss(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate
    public SystemUIDialog createDialog() {
        Assert.isMainThread();
        SystemUIDialog systemUIDialog = this.currentDialog;
        if (systemUIDialog != null) {
            Slog.w(TAG, "Dialog is already open, dismissing it and creating a new one");
            systemUIDialog.dismiss();
        }
        SystemUIDialogFactory systemUIDialogFactory = this.sysuiDialogFactory;
        Context context = this.context;
        ImeSwitcherMenuDialogDelegate$$ExternalSyntheticLambda0 imeSwitcherMenuDialogDelegate$$ExternalSyntheticLambda0 = new ImeSwitcherMenuDialogDelegate$$ExternalSyntheticLambda0();
        imeSwitcherMenuDialogDelegate$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ComponentSystemUIDialog componentSystemUIDialogCreate$default = SystemUIDialogFactoryExtKt.create$default(systemUIDialogFactory, context, 0, false, null, this, false, ComposableLambdaKt.composableLambdaInstance(2088484624, true, imeSwitcherMenuDialogDelegate$$ExternalSyntheticLambda0), 94);
        componentSystemUIDialogCreate$default.setCanceledOnTouchOutside(true);
        Window window = componentSystemUIDialogCreate$default.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.token = componentSystemUIDialogCreate$default.getContext().getWindowContextToken();
            attributes.gravity = Gravity.getAbsoluteGravity(8388693, componentSystemUIDialogCreate$default.getContext().getResources().getConfiguration().getLayoutDirection());
            attributes.x = 16;
            attributes.privateFlags = 16 | attributes.privateFlags;
            attributes.type = FlexibleUtils.FLEXIBLE_TASK_MENU_DISMISS_EVENT;
            attributes.setTitle(WINDOW_TITLE);
            attributes.setFitInsetsTypes(attributes.getFitInsetsTypes() | WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars() | WindowInsets.Type.displayCutout());
            window.setHideOverlayWindows(true);
        }
        Lifecycle lifecycle = componentSystemUIDialogCreate$default.getLifecycle();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        lifecycle.addObserver(anonymousClass3);
        this.currentDialog = componentSystemUIDialogCreate$default;
        return componentSystemUIDialogCreate$default;
    }

    public final void dismiss() {
        Assert.isMainThread();
        SystemUIDialog systemUIDialog = this.currentDialog;
        if (systemUIDialog != null) {
            systemUIDialog.dismiss();
        }
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ boolean dispatchTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return super.dispatchTouchEvent(dialog, motionEvent);
    }

    @Override // com.android.systemui.inputmethod.ui.ImeSwitcherMenuUi
    public void dump(IndentingPrintWriter indentingPrintWriter, String str) {
        indentingPrintWriter.append("ImeSwitcherMenuDialog " + str).println(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
        indentingPrintWriter.increaseIndent();
        try {
            indentingPrintWriter.println("isShowing: " + isShowing());
        } finally {
            indentingPrintWriter.decreaseIndent();
        }
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ BackAnimationSpec getBackAnimationSpec(Function0 function0) {
        return super.getBackAnimationSpec(function0);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ int getHeight(Dialog dialog) {
        return super.getHeight(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public int getWidth(SystemUIDialog systemUIDialog) {
        int iCalculateDialogWidthWithInsets = SystemUIDialog.calculateDialogWidthWithInsets(systemUIDialog, 320);
        int i = systemUIDialog.getContext().getResources().getDisplayMetrics().widthPixels;
        return iCalculateDialogWidthWithInsets > i ? i : iCalculateDialogWidthWithInsets;
    }

    public final boolean isShowing() {
        SystemUIDialog systemUIDialog = this.currentDialog;
        return systemUIDialog != null && systemUIDialog.isShowing();
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onConfigurationChanged(Dialog dialog, Configuration configuration) {
        super.onConfigurationChanged(dialog, configuration);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onCreate(Dialog dialog, Bundle bundle) {
        super.onCreate(dialog, bundle);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onStart(Dialog dialog) {
        super.onStart(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onStop(Dialog dialog) {
        super.onStop(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ boolean onTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return super.onTouchEvent(dialog, motionEvent);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onWindowFocusChanged(Dialog dialog, boolean z) {
        super.onWindowFocusChanged(dialog, z);
    }
}
