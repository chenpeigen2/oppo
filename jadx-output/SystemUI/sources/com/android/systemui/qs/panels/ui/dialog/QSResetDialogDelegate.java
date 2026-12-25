package com.android.systemui.qs.panels.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.view.MotionEvent;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.lifecycle.Lifecycle;
import com.android.compose.dialog.AlertDialogContentKt;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.qs.panels.domain.interactor.EditTilesResetInteractor;
import com.android.systemui.qs.panels.domain.interactor.SizedTilesResetInteractor;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractor;
import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt;
import com.android.systemui.util.Assert;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QSResetDialogDelegate implements SystemUIDialog.Delegate {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ResetDialogDelegate";
    private ComponentSystemUIDialog currentDialog;
    private final Function0 onReset;
    private final EditTilesResetInteractor resetInteractor;
    private final ShadeDialogContextInteractor shadeDialogContextInteractor;
    private final SystemUIDialogFactory sysuiDialogFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        QSResetDialogDelegate create(Function0 function0);
    }

    public static Unit $r8$lambda$Oo3Vu_UtT034jStl7al9OFC2VxI(SystemUIDialog systemUIDialog, QSResetDialogDelegate qSResetDialogDelegate) {
        systemUIDialog.dismiss();
        qSResetDialogDelegate.onReset.invoke();
        ((SizedTilesResetInteractor) qSResetDialogDelegate.resetInteractor).reset();
        return Unit.INSTANCE;
    }

    public QSResetDialogDelegate(SystemUIDialogFactory systemUIDialogFactory, ShadeDialogContextInteractor shadeDialogContextInteractor, EditTilesResetInteractor editTilesResetInteractor, Function0 function0) {
        this.sysuiDialogFactory = systemUIDialogFactory;
        this.shadeDialogContextInteractor = shadeDialogContextInteractor;
        this.resetInteractor = editTilesResetInteractor;
        this.onReset = function0;
    }

    public final void ResetConfirmationDialog(SystemUIDialog systemUIDialog, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1857595153);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(systemUIDialog) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1857595153, i2, -1, "com.android.systemui.qs.panels.ui.dialog.QSResetDialogDelegate.ResetConfirmationDialog (QSResetDialogDelegate.kt:75)");
            }
            ComposableSingletons$QSResetDialogDelegateKt composableSingletons$QSResetDialogDelegateKt = ComposableSingletons$QSResetDialogDelegateKt.INSTANCE;
            Function2 lambda$2017574447$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = composableSingletons$QSResetDialogDelegateKt.getLambda$2017574447$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
            Function2 function2M6502x24f60319 = composableSingletons$QSResetDialogDelegateKt.m6502x24f60319();
            QSResetDialogDelegate$$ExternalSyntheticLambda1 qSResetDialogDelegate$$ExternalSyntheticLambda1 = new QSResetDialogDelegate$$ExternalSyntheticLambda1();
            qSResetDialogDelegate$$ExternalSyntheticLambda1.f$0 = systemUIDialog;
            qSResetDialogDelegate$$ExternalSyntheticLambda1.f$1 = this;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1065843285, true, qSResetDialogDelegate$$ExternalSyntheticLambda1, composerStartRestartGroup, 54);
            QSResetDialogDelegate$$ExternalSyntheticLambda2 qSResetDialogDelegate$$ExternalSyntheticLambda2 = new QSResetDialogDelegate$$ExternalSyntheticLambda2();
            qSResetDialogDelegate$$ExternalSyntheticLambda2.f$0 = systemUIDialog;
            VarHandle.storeStoreFence();
            AlertDialogContentKt.m4933AlertDialogContentHXNGIdc(lambda$2017574447$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core, function2M6502x24f60319, null, null, composableLambdaRememberComposableLambda, ComposableLambdaKt.rememberComposableLambda(-762955894, true, qSResetDialogDelegate$$ExternalSyntheticLambda2, composerStartRestartGroup, 54), null, 0.0f, 0.0f, composerStartRestartGroup, 221238, 460);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            QSResetDialogDelegate$$ExternalSyntheticLambda3 qSResetDialogDelegate$$ExternalSyntheticLambda3 = new QSResetDialogDelegate$$ExternalSyntheticLambda3();
            qSResetDialogDelegate$$ExternalSyntheticLambda3.f$0 = this;
            qSResetDialogDelegate$$ExternalSyntheticLambda3.f$1 = systemUIDialog;
            qSResetDialogDelegate$$ExternalSyntheticLambda3.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(qSResetDialogDelegate$$ExternalSyntheticLambda3);
        }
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
        if (this.currentDialog != null) {
            Log.d(TAG, "Dialog is already open, dismissing it and creating a new one.");
            ComponentSystemUIDialog componentSystemUIDialog = this.currentDialog;
            if (componentSystemUIDialog != null) {
                componentSystemUIDialog.dismiss();
            }
        }
        SystemUIDialogFactory systemUIDialogFactory = this.sysuiDialogFactory;
        Context context = this.shadeDialogContextInteractor.getContext();
        QSResetDialogDelegate$$ExternalSyntheticLambda0 qSResetDialogDelegate$$ExternalSyntheticLambda0 = new QSResetDialogDelegate$$ExternalSyntheticLambda0();
        qSResetDialogDelegate$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ComponentSystemUIDialog componentSystemUIDialogCreate$default = SystemUIDialogFactoryExtKt.create$default(systemUIDialogFactory, context, 0, false, null, null, false, ComposableLambdaKt.composableLambdaInstance(-1301116092, true, qSResetDialogDelegate$$ExternalSyntheticLambda0), 126);
        Lifecycle lifecycle = componentSystemUIDialogCreate$default.getLifecycle();
        QSResetDialogDelegate$createDialog$2$1 qSResetDialogDelegate$createDialog$2$1 = new QSResetDialogDelegate$createDialog$2$1();
        qSResetDialogDelegate$createDialog$2$1.this$0 = this;
        VarHandle.storeStoreFence();
        lifecycle.addObserver(qSResetDialogDelegate$createDialog$2$1);
        this.currentDialog = componentSystemUIDialogCreate$default;
        return componentSystemUIDialogCreate$default;
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ boolean dispatchTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return super.dispatchTouchEvent(dialog, motionEvent);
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
    public /* bridge */ /* synthetic */ int getWidth(Dialog dialog) {
        return super.getWidth(dialog);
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

    public final void showDialog() {
        if (this.currentDialog == null) {
            createDialog();
        }
        ComponentSystemUIDialog componentSystemUIDialog = this.currentDialog;
        if (componentSystemUIDialog != null) {
            componentSystemUIDialog.show();
        }
    }
}
