package com.android.systemui.screencapture.record.smallscreen.ui;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.material3.SnackbarHostKt;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import com.android.systemui.screencapture.record.smallscreen.ui.compose.SnackbarVisualsWithIcon;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PostRecordSnackbarDialogs$$ExternalSyntheticLambda3 implements Function3 {
    public /* synthetic */ SnackbarVisualsWithIcon f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ ActionHandler f$2;
    public /* synthetic */ PostRecordSnackbarDialogs f$3;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        SnackbarVisualsWithIcon snackbarVisualsWithIcon = this.f$0;
        Function0 function0 = this.f$1;
        ActionHandler actionHandler = this.f$2;
        PostRecordSnackbarDialogs postRecordSnackbarDialogs = this.f$3;
        SystemUIDialog systemUIDialog = (SystemUIDialog) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(216057170, iIntValue, -1, "com.android.systemui.screencapture.record.smallscreen.ui.PostRecordSnackbarDialogs.showSnackbar.<anonymous> (PostRecordSnackbarDialogs.kt:143)");
        }
        Object objRememberedValue = composer.rememberedValue();
        Composer.Companion companion = Composer.Companion;
        if (objRememberedValue == companion.getEmpty()) {
            objRememberedValue = new SnackbarHostState();
            composer.updateRememberedValue(objRememberedValue);
        }
        SnackbarHostState snackbarHostState = (SnackbarHostState) objRememberedValue;
        boolean zChanged = composer.changed(snackbarVisualsWithIcon) | composer.changedInstance(actionHandler) | composer.changedInstance(systemUIDialog);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged || objRememberedValue2 == companion.getEmpty()) {
            PostRecordSnackbarDialogs$showSnackbar$dialog$2$1$1 postRecordSnackbarDialogs$showSnackbar$dialog$2$1$1 = new PostRecordSnackbarDialogs$showSnackbar$dialog$2$1$1(snackbarHostState, snackbarVisualsWithIcon, actionHandler, systemUIDialog, null);
            composer.updateRememberedValue(postRecordSnackbarDialogs$showSnackbar$dialog$2$1$1);
            objRememberedValue2 = postRecordSnackbarDialogs$showSnackbar$dialog$2$1$1;
        }
        EffectsKt.LaunchedEffect(snackbarVisualsWithIcon, function0, (Function2) objRememberedValue2, composer, 0);
        Alignment center = Alignment.Companion.getCenter();
        Modifier.Companion companion2 = Modifier.Companion;
        PaddingValues paddingValuesAsPaddingValues = WindowInsetsKt.asPaddingValues(WindowInsets_androidKt.getSafeDrawing(WindowInsets.Companion, composer, 6), composer, 0);
        float fM4514constructorimpl = Dp.m4514constructorimpl(24.0f);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1391356952, 48, -1, "com.android.systemui.screencapture.record.smallscreen.ui.coerceAllAtLeast (PostRecordSnackbarDialogs.kt:170)");
        }
        float fCalculateStartPadding = PaddingKt.calculateStartPadding(paddingValuesAsPaddingValues, (LayoutDirection) composer.consume(CompositionLocalsKt.getLocalLayoutDirection()));
        if (fCalculateStartPadding < fM4514constructorimpl) {
            fCalculateStartPadding = fM4514constructorimpl;
        }
        float fM4514constructorimpl2 = Dp.m4514constructorimpl(fCalculateStartPadding);
        float fMo431calculateTopPaddingD9Ej5fM = paddingValuesAsPaddingValues.mo431calculateTopPaddingD9Ej5fM();
        if (fMo431calculateTopPaddingD9Ej5fM < fM4514constructorimpl) {
            fMo431calculateTopPaddingD9Ej5fM = fM4514constructorimpl;
        }
        float fM4514constructorimpl3 = Dp.m4514constructorimpl(fMo431calculateTopPaddingD9Ej5fM);
        float fCalculateEndPadding = PaddingKt.calculateEndPadding(paddingValuesAsPaddingValues, (LayoutDirection) composer.consume(CompositionLocalsKt.getLocalLayoutDirection()));
        if (fCalculateEndPadding < fM4514constructorimpl) {
            fCalculateEndPadding = fM4514constructorimpl;
        }
        float fM4514constructorimpl4 = Dp.m4514constructorimpl(fCalculateEndPadding);
        float fMo428calculateBottomPaddingD9Ej5fM = paddingValuesAsPaddingValues.mo428calculateBottomPaddingD9Ej5fM();
        if (fMo428calculateBottomPaddingD9Ej5fM >= fM4514constructorimpl) {
            fM4514constructorimpl = fMo428calculateBottomPaddingD9Ej5fM;
        }
        PaddingValues paddingValuesM461PaddingValuesa9UjIt4 = PaddingKt.m461PaddingValuesa9UjIt4(fM4514constructorimpl2, fM4514constructorimpl3, fM4514constructorimpl4, Dp.m4514constructorimpl(fM4514constructorimpl));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        Modifier modifierPadding = PaddingKt.padding(companion2, paddingValuesM461PaddingValuesa9UjIt4);
        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
        int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierPadding);
        ComposeUiNode.Companion companion3 = ComposeUiNode.Companion;
        Function0 constructor = companion3.getConstructor();
        if (composer.getApplier() == null) {
            ComposablesKt.invalidApplier();
            throw null;
        }
        composer.startReusableNode();
        if (composer.getInserting()) {
            composer.createNode(constructor);
        } else {
            composer.useNode();
        }
        Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composer);
        ChangeSize$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
        Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
        PostRecordSnackbarDialogs$$ExternalSyntheticLambda4 postRecordSnackbarDialogs$$ExternalSyntheticLambda4 = new PostRecordSnackbarDialogs$$ExternalSyntheticLambda4();
        postRecordSnackbarDialogs$$ExternalSyntheticLambda4.f$0 = postRecordSnackbarDialogs;
        VarHandle.storeStoreFence();
        SnackbarHostKt.SnackbarHost(snackbarHostState, null, ComposableLambdaKt.rememberComposableLambda(337625381, true, postRecordSnackbarDialogs$$ExternalSyntheticLambda4, composer, 54), composer, 390, 2);
        composer.endNode();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
