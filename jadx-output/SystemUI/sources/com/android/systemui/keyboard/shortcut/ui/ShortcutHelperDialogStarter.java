package com.android.systemui.keyboard.shortcut.ui;

import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.UserHandle;
import android.view.Window;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent;
import com.android.systemui.keyboard.shortcut.ui.ShortcutCustomizationDialogStarter;
import com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperBottomSheet;
import com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ShortcutHelperDialogStarter implements SystemUIDisplaySubcomponent.LifecycleListener {
    public static final /* synthetic */ int $r8$clinit = 0;
    private final ActivityStarter activityStarter;
    private Dialog dialog;
    private final SystemUIDialogFactory dialogFactory;
    private final Context displayContext;
    private final CoroutineScope displayScope;
    private final CoroutineDispatcher mainDispatcher;
    private final ShortcutCustomizationDialogStarter.Factory shortcutCustomizationDialogStarterFactory;
    private final ShortcutHelperViewModel shortcutHelperViewModel;
    private final UserTracker userTracker;

    public static Unit $r8$lambda$4lX71cjDFPN9uAjQ2KMBn0nfvy4(ShortcutHelperDialogStarter shortcutHelperDialogStarter, SystemUIDialog systemUIDialog) {
        shortcutHelperDialogStarter.getClass();
        try {
            shortcutHelperDialogStarter.activityStarter.startActivity(new Intent("android.settings.HARD_KEYBOARD_SETTINGS").addFlags(268435456), true, null, false, UserHandle.CURRENT);
            systemUIDialog.dismiss();
        } catch (ActivityNotFoundException e) {
            e.printStackTrace();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
    /* renamed from: $r8$lambda$4scMa7pP7AjFmA-t0DwDXgp6nqw, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Unit m5898$r8$lambda$4scMa7pP7AjFmAt0DwDXgp6nqw(com.android.systemui.keyboard.shortcut.ui.ShortcutHelperDialogStarter r7, com.android.systemui.statusbar.phone.SystemUIDialog r8, androidx.compose.runtime.Composer r9, int r10) {
        /*
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lf
            r0 = -1
            java.lang.String r1 = "com.android.systemui.keyboard.shortcut.ui.ShortcutHelperDialogStarter.createShortcutHelperDialog.<anonymous> (ShortcutHelperDialogStarter.kt:103)"
            r2 = 2110824530(0x7dd0a052, float:3.4663982E37)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r10, r0, r1)
        Lf:
            com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel r10 = r7.shortcutHelperViewModel
            kotlinx.coroutines.flow.StateFlow r0 = r10.getShortcutsUiState()
            r5 = 0
            r6 = 7
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = r9
            androidx.compose.runtime.State r9 = androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(r0, r1, r2, r3, r4, r5, r6)
            r3 = r4
            boolean r10 = r3.changedInstance(r7)
            java.lang.Object r0 = r3.rememberedValue()
            if (r10 != 0) goto L32
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r0 != r10) goto L3f
        L32:
            com.android.systemui.keyboard.shortcut.ui.ShortcutHelperDialogStarter$$ExternalSyntheticLambda1 r0 = new com.android.systemui.keyboard.shortcut.ui.ShortcutHelperDialogStarter$$ExternalSyntheticLambda1
            r0.<init>()
            r0.f$0 = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            r3.updateRememberedValue(r0)
        L3f:
            r2 = r0
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            r4 = 6
            r5 = 2
            java.lang.String r0 = "shortcutCustomizationDialogStarter"
            r1 = 0
            com.android.systemui.lifecycle.Activatable r10 = com.android.systemui.lifecycle.ActivatableKt.rememberActivated(r0, r1, r2, r3, r4, r5)
            com.android.systemui.keyboard.shortcut.ui.ShortcutCustomizationDialogStarter r10 = (com.android.systemui.keyboard.shortcut.ui.ShortcutCustomizationDialogStarter) r10
            com.android.systemui.settings.UserTracker r0 = r7.userTracker
            int r0 = r0.getUserId()
            com.android.systemui.keyboard.shortcut.ui.ShortcutHelperDialogStarter$$ExternalSyntheticLambda2 r1 = new com.android.systemui.keyboard.shortcut.ui.ShortcutHelperDialogStarter$$ExternalSyntheticLambda2
            r1.<init>()
            r1.f$0 = r7
            r1.f$1 = r8
            r1.f$2 = r10
            r1.f$3 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r9 = 54
            r10 = -1788340016(0xffffffff956818d0, float:-4.68716E-26)
            r2 = 1
            androidx.compose.runtime.internal.ComposableLambda r9 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r10, r2, r1, r3, r9)
            r10 = 48
            com.android.systemui.common.ui.compose.SelectedUserAwareInputConnectionKt.SelectedUserAwareInputConnection(r0, r9, r3, r10)
            boolean r9 = r3.changedInstance(r7)
            java.lang.Object r10 = r3.rememberedValue()
            if (r9 != 0) goto L85
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r10 != r9) goto L92
        L85:
            com.android.systemui.keyboard.shortcut.ui.ShortcutHelperDialogStarter$createShortcutHelperDialog$1$2$1 r10 = new com.android.systemui.keyboard.shortcut.ui.ShortcutHelperDialogStarter$createShortcutHelperDialog$1$2$1
            r10.<init>()
            r10.this$0 = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            r3.updateRememberedValue(r10)
        L92:
            android.content.DialogInterface$OnDismissListener r10 = (android.content.DialogInterface.OnDismissListener) r10
            r8.setOnDismissListener(r10)
            r7 = 2131956377(0x7f131299, float:1.9549308E38)
            r9 = 0
            java.lang.String r7 = androidx.compose.ui.res.StringResources_androidKt.stringResource(r7, r3, r9)
            r8.setTitle(r7)
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto Lab
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lab:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.ShortcutHelperDialogStarter.m5898$r8$lambda$4scMa7pP7AjFmAt0DwDXgp6nqw(com.android.systemui.keyboard.shortcut.ui.ShortcutHelperDialogStarter, com.android.systemui.statusbar.phone.SystemUIDialog, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    public static Unit $r8$lambda$6041eP6dZKaIRsXleoGAEovebTw(ShortcutHelperDialogStarter shortcutHelperDialogStarter, boolean z) {
        shortcutHelperDialogStarter.shortcutHelperViewModel.toggleCustomizationMode(z);
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$nOvjNlmWzBBLEdoQwVa8UpF-GEo, reason: not valid java name */
    public static Unit m5900$r8$lambda$nOvjNlmWzBBLEdoQwVa8UpFGEo(ShortcutHelperDialogStarter shortcutHelperDialogStarter, String str) {
        shortcutHelperDialogStarter.shortcutHelperViewModel.onSearchQueryChanged(str);
        return Unit.INSTANCE;
    }

    public ShortcutHelperDialogStarter(CoroutineScope coroutineScope, Context context, ShortcutHelperViewModel shortcutHelperViewModel, ShortcutCustomizationDialogStarter.Factory factory, SystemUIDialogFactory systemUIDialogFactory, UserTracker userTracker, ActivityStarter activityStarter, CoroutineDispatcher coroutineDispatcher) {
        this.displayScope = coroutineScope;
        this.displayContext = context;
        this.shortcutHelperViewModel = shortcutHelperViewModel;
        this.shortcutCustomizationDialogStarterFactory = factory;
        this.dialogFactory = systemUIDialogFactory;
        this.userTracker = userTracker;
        this.activityStarter = activityStarter;
        this.mainDispatcher = coroutineDispatcher;
    }

    public static final ComponentSystemUIDialog access$createShortcutHelperDialog(ShortcutHelperDialogStarter shortcutHelperDialogStarter) {
        SystemUIDialogFactory systemUIDialogFactory = shortcutHelperDialogStarter.dialogFactory;
        float fM5918getLargeScreenWidthLandscapeD9Ej5fM = ShortcutHelperBottomSheet.INSTANCE.m5918getLargeScreenWidthLandscapeD9Ej5fM();
        Context context = shortcutHelperDialogStarter.displayContext;
        ShortcutHelperDialogStarter$$ExternalSyntheticLambda0 shortcutHelperDialogStarter$$ExternalSyntheticLambda0 = new ShortcutHelperDialogStarter$$ExternalSyntheticLambda0();
        shortcutHelperDialogStarter$$ExternalSyntheticLambda0.f$0 = shortcutHelperDialogStarter;
        VarHandle.storeStoreFence();
        ComponentSystemUIDialog componentSystemUIDialogM6781createBottomSheetHpu9SfQ$default = SystemUIDialogFactoryExtKt.m6781createBottomSheetHpu9SfQ$default(systemUIDialogFactory, context, ComposableLambdaKt.composableLambdaInstance(2110824530, true, shortcutHelperDialogStarter$$ExternalSyntheticLambda0), false, fM5918getLargeScreenWidthLandscapeD9Ej5fM, 86);
        Window window = componentSystemUIDialogM6781createBottomSheetHpu9SfQ$default.getWindow();
        if (window == null) {
            return componentSystemUIDialogM6781createBottomSheetHpu9SfQ$default;
        }
        window.clearFlags(131072);
        return componentSystemUIDialogM6781createBottomSheetHpu9SfQ$default;
    }

    public static /* synthetic */ void getDialog$annotations() {
    }

    public final Dialog getDialog() {
        return this.dialog;
    }

    public final void setDialog(Dialog dialog) {
        this.dialog = dialog;
    }

    @Override // com.android.systemui.display.dagger.SystemUIDisplaySubcomponent.LifecycleListener
    public final void start() {
        Flow shouldShow = this.shortcutHelperViewModel.getShouldShow();
        ShortcutHelperDialogStarter$start$$inlined$map$1 shortcutHelperDialogStarter$start$$inlined$map$1 = new ShortcutHelperDialogStarter$start$$inlined$map$1();
        shortcutHelperDialogStarter$start$$inlined$map$1.$this_unsafeTransform$inlined = shouldShow;
        shortcutHelperDialogStarter$start$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(shortcutHelperDialogStarter$start$$inlined$map$1, this.displayScope);
    }
}
