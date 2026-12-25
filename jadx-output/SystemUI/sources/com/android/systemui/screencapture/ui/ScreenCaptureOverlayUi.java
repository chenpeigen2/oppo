package com.android.systemui.screencapture.ui;

import android.content.Context;
import android.graphics.Region;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import com.android.systemui.R;
import com.android.systemui.screencapture.record.camera.ui.viewmodel.ScreenCaptureCameraTransformationViewModel;
import com.android.systemui.screencapture.record.camera.ui.viewmodel.ScreenCaptureCameraViewModel;
import com.android.systemui.screencapture.ui.viewmodel.ScreenCaptureOverlayUiDialogViewModel;
import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import com.android.systemui.statusbar.phone.EdgeToEdgeDialogDelegate;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureOverlayUi {
    private final ScreenCaptureCameraTransformationViewModel.Factory cameraTransformationViewModel;
    private final ScreenCaptureCameraViewModel.Factory cameraViewModelFactory;
    private final ComponentSystemUIDialog dialog;

    public ScreenCaptureOverlayUi(Context context, SystemUIDialogFactory systemUIDialogFactory, ScreenCaptureOverlayUiDialogViewModel screenCaptureOverlayUiDialogViewModel, ScreenCaptureCameraViewModel.Factory factory, ScreenCaptureCameraTransformationViewModel.Factory factory2) {
        this.cameraViewModelFactory = factory;
        this.cameraTransformationViewModel = factory2;
        ScreenCaptureOverlayUi$$ExternalSyntheticLambda0 screenCaptureOverlayUi$$ExternalSyntheticLambda0 = new ScreenCaptureOverlayUi$$ExternalSyntheticLambda0();
        screenCaptureOverlayUi$$ExternalSyntheticLambda0.f$0 = screenCaptureOverlayUiDialogViewModel;
        VarHandle.storeStoreFence();
        EdgeToEdgeDialogDelegate edgeToEdgeDialogDelegate = new EdgeToEdgeDialogDelegate(screenCaptureOverlayUi$$ExternalSyntheticLambda0);
        ScreenCaptureOverlayUi$$ExternalSyntheticLambda1 screenCaptureOverlayUi$$ExternalSyntheticLambda1 = new ScreenCaptureOverlayUi$$ExternalSyntheticLambda1(0);
        screenCaptureOverlayUi$$ExternalSyntheticLambda1.f$0 = screenCaptureOverlayUiDialogViewModel;
        screenCaptureOverlayUi$$ExternalSyntheticLambda1.f$1 = this;
        VarHandle.storeStoreFence();
        ComponentSystemUIDialog componentSystemUIDialogCreate$default = SystemUIDialogFactoryExtKt.create$default(systemUIDialogFactory, context, R.style.Theme_SystemUI_Dialog_ScreenCapture, false, null, edgeToEdgeDialogDelegate, true, ComposableLambdaKt.composableLambdaInstance(-345745580, true, screenCaptureOverlayUi$$ExternalSyntheticLambda1), 20);
        Window window = componentSystemUIDialogCreate$default.getWindow();
        window.getClass();
        setupWindow(window);
        componentSystemUIDialogCreate$default.setCancelable(false);
        componentSystemUIDialogCreate$default.setCanceledOnTouchOutside(false);
        this.dialog = componentSystemUIDialogCreate$default;
    }

    private final void setupWindow(Window window) {
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.type = 2038;
        attributes.setTitle("ScreenCaptureOverlayUi");
        attributes.format = -3;
        window.setAttributes(attributes);
        window.addFlags(android.R.string.config_systemAutomotiveCluster);
        window.addPrivateFlags(536870912);
        window.setWindowAnimations(-1);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0136  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Camera(android.graphics.Region r29, androidx.compose.ui.Modifier r30, androidx.compose.runtime.Composer r31, int r32) {
        /*
            Method dump skipped, instructions count: 974
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.ui.ScreenCaptureOverlayUi.Camera(android.graphics.Region, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public final void DialogContent(Window window, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(39349982);
        int i2 = i | (composerStartRestartGroup.changedInstance(window) ? 4 : 2) | (composerStartRestartGroup.changedInstance(this) ? 32 : 16);
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(39349982, i2, -1, "com.android.systemui.screencapture.ui.ScreenCaptureOverlayUi.DialogContent (ScreenCaptureOverlayUi.kt:142)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = new Region();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Region region = (Region) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new Region();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Region region2 = (Region) objRememberedValue2;
            ViewTreeObserver viewTreeObserver = window.getDecorView().getViewTreeObserver();
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(window) | composerStartRestartGroup.changedInstance(region) | composerStartRestartGroup.changedInstance(region2);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = new ScreenCaptureOverlayUi$DialogContent$1$1(window, region, region2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            EffectsKt.LaunchedEffect(viewTreeObserver, (Function2) objRememberedValue3, composerStartRestartGroup, 0);
            Modifier modifier = Modifier.Companion;
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, null);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default);
            ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
            Function0 constructor = companion2.getConstructor();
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            Camera(region2, modifier, composerStartRestartGroup, ((i2 << 3) & 896) | 48);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ScreenCaptureOverlayUi$$ExternalSyntheticLambda2 screenCaptureOverlayUi$$ExternalSyntheticLambda2 = new ScreenCaptureOverlayUi$$ExternalSyntheticLambda2();
            screenCaptureOverlayUi$$ExternalSyntheticLambda2.f$0 = this;
            screenCaptureOverlayUi$$ExternalSyntheticLambda2.f$1 = window;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(screenCaptureOverlayUi$$ExternalSyntheticLambda2);
        }
    }

    public final Object show(Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        ComponentSystemUIDialog componentSystemUIDialog = this.dialog;
        ScreenCaptureOverlayUi$show$2$1 screenCaptureOverlayUi$show$2$1 = new ScreenCaptureOverlayUi$show$2$1();
        screenCaptureOverlayUi$show$2$1.$invocation = cancellableContinuationImpl;
        VarHandle.storeStoreFence();
        componentSystemUIDialog.setOnDismissListener(screenCaptureOverlayUi$show$2$1);
        this.dialog.show();
        ScreenCaptureOverlayUi$show$2$2 screenCaptureOverlayUi$show$2$2 = new ScreenCaptureOverlayUi$show$2$2();
        screenCaptureOverlayUi$show$2$2.this$0 = this;
        VarHandle.storeStoreFence();
        cancellableContinuationImpl.invokeOnCancellation(screenCaptureOverlayUi$show$2$2);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }
}
