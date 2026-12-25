package com.android.systemui.qs.external.ui.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.Window;
import android.view.WindowManager;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.android.compose.theme.PlatformThemeKt;
import com.android.systemui.R;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.qs.external.TileData;
import com.android.systemui.qs.external.ui.viewmodel.TileRequestDialogViewModel;
import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TileRequestDialogDelegate implements SystemUIDialog.Delegate {
    private final DialogInterface.OnMultiChoiceClickListener dialogListener;
    private final SystemUIDialogFactory sysuiDialogFactory;
    private final TileData tileData;
    private final TileRequestDialogViewModel.Factory tileRequestDialogViewModelFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        TileRequestDialogDelegate create(TileData tileData, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener);
    }

    /* renamed from: $r8$lambda$-cnu9fwJ_Wmjp4QuaTzCKHsq_G0, reason: not valid java name */
    public static Unit m6420$r8$lambda$cnu9fwJ_Wmjp4QuaTzCKHsq_G0(TileRequestDialogDelegate tileRequestDialogDelegate, SystemUIDialog systemUIDialog, MutableState mutableState) {
        tileRequestDialogDelegate.dialogListener.onClick(systemUIDialog, -2, ((Boolean) mutableState.getValue()).booleanValue());
        systemUIDialog.dismiss();
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$HwBFGnE8sML2QTcmNb3wPkDHs3M(TileRequestDialogDelegate tileRequestDialogDelegate, SystemUIDialog systemUIDialog, MutableState mutableState) {
        tileRequestDialogDelegate.dialogListener.onClick(systemUIDialog, -1, ((Boolean) mutableState.getValue()).booleanValue());
        systemUIDialog.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0099  */
    /* renamed from: $r8$lambda$bxUb-Q7pg6-RmyBXnffcwLj876w, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Unit m6421$r8$lambda$bxUbQ7pg6RmyBXnffcwLj876w(com.android.systemui.qs.external.ui.dialog.TileRequestDialogDelegate r29, com.android.systemui.statusbar.phone.SystemUIDialog r30, androidx.compose.runtime.MutableState r31, androidx.compose.runtime.Composer r32, int r33) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.external.ui.dialog.TileRequestDialogDelegate.m6421$r8$lambda$bxUbQ7pg6RmyBXnffcwLj876w(com.android.systemui.qs.external.ui.dialog.TileRequestDialogDelegate, com.android.systemui.statusbar.phone.SystemUIDialog, androidx.compose.runtime.MutableState, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    public TileRequestDialogDelegate(SystemUIDialogFactory systemUIDialogFactory, TileRequestDialogViewModel.Factory factory, TileData tileData, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        this.sysuiDialogFactory = systemUIDialogFactory;
        this.tileRequestDialogViewModelFactory = factory;
        this.tileData = tileData;
        this.dialogListener = onMultiChoiceClickListener;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void TileFormatRadioButton(boolean r18, com.android.systemui.qs.external.ui.viewmodel.TileRequestDialogViewModel r19, java.lang.String r20, androidx.compose.ui.Modifier r21, kotlin.jvm.functions.Function0 r22, kotlin.jvm.functions.Function2 r23, androidx.compose.runtime.Composer r24, int r25) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.external.ui.dialog.TileRequestDialogDelegate.TileFormatRadioButton(boolean, com.android.systemui.qs.external.ui.viewmodel.TileRequestDialogViewModel, java.lang.String, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int):void");
    }

    public final void TileFormatsRow(TileRequestDialogViewModel tileRequestDialogViewModel, MutableState mutableState, Modifier modifier, Composer composer, int i) {
        Modifier modifier2;
        TileRequestDialogDelegate tileRequestDialogDelegate;
        TileRequestDialogDelegate tileRequestDialogDelegate2 = this;
        Composer composerStartRestartGroup = composer.startRestartGroup(1764592357);
        int i2 = 2;
        int i3 = i | (composerStartRestartGroup.changedInstance(tileRequestDialogViewModel) ? 4 : 2) | 384 | (composerStartRestartGroup.changedInstance(tileRequestDialogDelegate2) ? 2048 : 1024);
        int i4 = 1;
        if (composerStartRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            modifier2 = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1764592357, i3, -1, "com.android.systemui.qs.external.ui.dialog.TileRequestDialogDelegate.TileFormatsRow (TileRequestDialogDelegate.kt:166)");
            }
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.m384spacedBy0680j_4(Dp.m4514constructorimpl(24.0f)), Alignment.Companion.getTop(), composerStartRestartGroup, 6);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier2);
            ComposeUiNode.Companion companion = ComposeUiNode.Companion;
            Function0 constructor = companion.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composerStartRestartGroup);
            ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyRowMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            boolean z = !((Boolean) mutableState.getValue()).booleanValue();
            String strStringResource = StringResources_androidKt.stringResource(R.string.qs_tile_request_dialog_small_format_content_description, composerStartRestartGroup, 0);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion2 = Composer.Companion;
            Object obj = objRememberedValue;
            if (objRememberedValue == companion2.getEmpty()) {
                TileRequestDialogDelegate$$ExternalSyntheticLambda9 tileRequestDialogDelegate$$ExternalSyntheticLambda9 = new TileRequestDialogDelegate$$ExternalSyntheticLambda9(0);
                tileRequestDialogDelegate$$ExternalSyntheticLambda9.f$0 = mutableState;
                VarHandle.storeStoreFence();
                composerStartRestartGroup.updateRememberedValue(tileRequestDialogDelegate$$ExternalSyntheticLambda9);
                obj = tileRequestDialogDelegate$$ExternalSyntheticLambda9;
            }
            TileRequestDialogDelegate$$ExternalSyntheticLambda1 tileRequestDialogDelegate$$ExternalSyntheticLambda1 = new TileRequestDialogDelegate$$ExternalSyntheticLambda1(i4);
            tileRequestDialogDelegate$$ExternalSyntheticLambda1.f$0 = tileRequestDialogViewModel;
            tileRequestDialogDelegate$$ExternalSyntheticLambda1.f$1 = mutableState;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1621267583, true, tileRequestDialogDelegate$$ExternalSyntheticLambda1, composerStartRestartGroup, 54);
            int i5 = ((i3 << 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 196608 | ((i3 << 9) & 3670016);
            tileRequestDialogDelegate2.TileFormatRadioButton(z, tileRequestDialogViewModel, strStringResource, null, (Function0) obj, composableLambdaRememberComposableLambda, composerStartRestartGroup, i5);
            boolean zBooleanValue = ((Boolean) mutableState.getValue()).booleanValue();
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.qs_tile_request_dialog_large_format_content_description, composerStartRestartGroup, 0);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            Object obj2 = objRememberedValue2;
            if (objRememberedValue2 == companion2.getEmpty()) {
                TileRequestDialogDelegate$$ExternalSyntheticLambda9 tileRequestDialogDelegate$$ExternalSyntheticLambda92 = new TileRequestDialogDelegate$$ExternalSyntheticLambda9(1);
                tileRequestDialogDelegate$$ExternalSyntheticLambda92.f$0 = mutableState;
                VarHandle.storeStoreFence();
                composerStartRestartGroup.updateRememberedValue(tileRequestDialogDelegate$$ExternalSyntheticLambda92);
                obj2 = tileRequestDialogDelegate$$ExternalSyntheticLambda92;
            }
            Function0 function0 = (Function0) obj2;
            TileRequestDialogDelegate$$ExternalSyntheticLambda1 tileRequestDialogDelegate$$ExternalSyntheticLambda12 = new TileRequestDialogDelegate$$ExternalSyntheticLambda1(i2);
            tileRequestDialogDelegate$$ExternalSyntheticLambda12.f$0 = tileRequestDialogViewModel;
            tileRequestDialogDelegate$$ExternalSyntheticLambda12.f$1 = mutableState;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(138367480, true, tileRequestDialogDelegate$$ExternalSyntheticLambda12, composerStartRestartGroup, 54);
            TileRequestDialogDelegate tileRequestDialogDelegate3 = this;
            tileRequestDialogDelegate3.TileFormatRadioButton(zBooleanValue, tileRequestDialogViewModel, strStringResource2, null, function0, composableLambdaRememberComposableLambda2, composerStartRestartGroup, i5);
            composerStartRestartGroup.endNode();
            tileRequestDialogDelegate = tileRequestDialogDelegate3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                tileRequestDialogDelegate = tileRequestDialogDelegate3;
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
            tileRequestDialogDelegate = tileRequestDialogDelegate2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            TileRequestDialogDelegate$$ExternalSyntheticLambda13 tileRequestDialogDelegate$$ExternalSyntheticLambda13 = new TileRequestDialogDelegate$$ExternalSyntheticLambda13();
            tileRequestDialogDelegate$$ExternalSyntheticLambda13.f$0 = tileRequestDialogDelegate;
            tileRequestDialogDelegate$$ExternalSyntheticLambda13.f$1 = tileRequestDialogViewModel;
            tileRequestDialogDelegate$$ExternalSyntheticLambda13.f$2 = mutableState;
            tileRequestDialogDelegate$$ExternalSyntheticLambda13.f$3 = modifier2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(tileRequestDialogDelegate$$ExternalSyntheticLambda13);
        }
    }

    public final void TileRequestDialogContent(SystemUIDialog systemUIDialog, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-522045979);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(systemUIDialog) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 32 : 16;
        }
        int i3 = 0;
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-522045979, i2, -1, "com.android.systemui.qs.external.ui.dialog.TileRequestDialogDelegate.TileRequestDialogContent (TileRequestDialogDelegate.kt:80)");
            }
            TileRequestDialogDelegate$$ExternalSyntheticLambda1 tileRequestDialogDelegate$$ExternalSyntheticLambda1 = new TileRequestDialogDelegate$$ExternalSyntheticLambda1(i3);
            tileRequestDialogDelegate$$ExternalSyntheticLambda1.f$0 = this;
            tileRequestDialogDelegate$$ExternalSyntheticLambda1.f$1 = systemUIDialog;
            VarHandle.storeStoreFence();
            PlatformThemeKt.PlatformTheme(false, ComposableLambdaKt.rememberComposableLambda(1659676847, true, tileRequestDialogDelegate$$ExternalSyntheticLambda1, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            TileRequestDialogDelegate$$ExternalSyntheticLambda2 tileRequestDialogDelegate$$ExternalSyntheticLambda2 = new TileRequestDialogDelegate$$ExternalSyntheticLambda2();
            tileRequestDialogDelegate$$ExternalSyntheticLambda2.f$0 = this;
            tileRequestDialogDelegate$$ExternalSyntheticLambda2.f$1 = systemUIDialog;
            tileRequestDialogDelegate$$ExternalSyntheticLambda2.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(tileRequestDialogDelegate$$ExternalSyntheticLambda2);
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
        WindowManager.LayoutParams attributes;
        SystemUIDialogFactory systemUIDialogFactory = this.sysuiDialogFactory;
        TileRequestDialogDelegate$$ExternalSyntheticLambda0 tileRequestDialogDelegate$$ExternalSyntheticLambda0 = new TileRequestDialogDelegate$$ExternalSyntheticLambda0();
        tileRequestDialogDelegate$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ComponentSystemUIDialog componentSystemUIDialogCreate$default = SystemUIDialogFactoryExtKt.create$default(systemUIDialogFactory, null, 0, false, null, null, false, ComposableLambdaKt.composableLambdaInstance(171607973, true, tileRequestDialogDelegate$$ExternalSyntheticLambda0), 127);
        Window window = componentSystemUIDialogCreate$default.getWindow();
        if (window != null && (attributes = window.getAttributes()) != null) {
            attributes.accessibilityTitle = componentSystemUIDialogCreate$default.getContext().getString(R.string.qs_tile_request_dialog_title);
        }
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
}
