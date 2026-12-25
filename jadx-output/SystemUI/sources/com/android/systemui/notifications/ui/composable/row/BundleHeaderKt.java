package com.android.systemui.notifications.ui.composable.row;

import android.graphics.drawable.Drawable;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FlowLayoutKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.ui.graphics.painter.DrawablePainterKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BundleHeaderKt {
    public static final void Background(Drawable drawable, Modifier modifier, Composer composer, int i) {
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(2088588540);
        int i2 = (composerStartRestartGroup.changedInstance(drawable) ? 4 : 2) | i | (composerStartRestartGroup.changed(modifier) ? 32 : 16);
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2088588540, i2, -1, "com.android.systemui.notifications.ui.composable.row.Background (BundleHeader.kt:169)");
            }
            if (drawable != null) {
                composerStartRestartGroup.startReplaceGroup(-49896212);
                modifier2 = modifier;
                ImageKt.Image(DrawablePainterKt.rememberDrawablePainter(drawable, composerStartRestartGroup, i2 & 14), (String) null, modifier2, (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, composerStartRestartGroup, 24632 | ((i2 << 3) & 896), 104);
            } else {
                modifier2 = modifier;
                composerStartRestartGroup.startReplaceGroup(-57586010);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            modifier2 = modifier;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            BundleHeaderKt$$ExternalSyntheticLambda6 bundleHeaderKt$$ExternalSyntheticLambda6 = new BundleHeaderKt$$ExternalSyntheticLambda6(0);
            bundleHeaderKt$$ExternalSyntheticLambda6.f$0 = drawable;
            bundleHeaderKt$$ExternalSyntheticLambda6.f$1 = modifier2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(bundleHeaderKt$$ExternalSyntheticLambda6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void BundleHeader(com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderViewModel r24, androidx.compose.ui.Modifier r25, androidx.compose.runtime.Composer r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.ui.composable.row.BundleHeaderKt.BundleHeader(com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0239  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void BundleHeaderContent(com.android.compose.animation.scene.ContentScope r37, com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderViewModel r38, boolean r39, androidx.compose.ui.Modifier r40, androidx.compose.runtime.Composer r41, int r42) {
        /*
            Method dump skipped, instructions count: 654
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.ui.composable.row.BundleHeaderKt.BundleHeaderContent(com.android.compose.animation.scene.ContentScope, com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderViewModel, boolean, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public static final void BundlePreviewIcons(ContentScope contentScope, List list, Modifier modifier, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1862217727);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(contentScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1862217727, i2, -1, "com.android.systemui.notifications.ui.composable.row.BundlePreviewIcons (BundleHeader.kt:243)");
            }
            if (list.isEmpty()) {
                Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
                return;
            }
            float fM4514constructorimpl = Dp.m4514constructorimpl(24.0f);
            float fM4514constructorimpl2 = Dp.m4514constructorimpl(1.25f);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new BundleHeaderKt$$ExternalSyntheticLambda0(8);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(modifier, (Function1) objRememberedValue);
            BundleHeaderKt$$ExternalSyntheticLambda20 bundleHeaderKt$$ExternalSyntheticLambda20 = new BundleHeaderKt$$ExternalSyntheticLambda20();
            bundleHeaderKt$$ExternalSyntheticLambda20.f$0 = list;
            bundleHeaderKt$$ExternalSyntheticLambda20.f$1 = contentScope;
            bundleHeaderKt$$ExternalSyntheticLambda20.f$2 = fM4514constructorimpl;
            bundleHeaderKt$$ExternalSyntheticLambda20.f$3 = fM4514constructorimpl2;
            VarHandle.storeStoreFence();
            HalfOverlappingReversedRow(modifierGraphicsLayer, ComposableLambdaKt.rememberComposableLambda(-1908287841, true, bundleHeaderKt$$ExternalSyntheticLambda20, composerStartRestartGroup, 54), composerStartRestartGroup, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            BundleHeaderKt$$ExternalSyntheticLambda21 bundleHeaderKt$$ExternalSyntheticLambda21 = new BundleHeaderKt$$ExternalSyntheticLambda21();
            bundleHeaderKt$$ExternalSyntheticLambda21.f$0 = contentScope;
            bundleHeaderKt$$ExternalSyntheticLambda21.f$1 = list;
            bundleHeaderKt$$ExternalSyntheticLambda21.f$2 = modifier;
            bundleHeaderKt$$ExternalSyntheticLambda21.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(bundleHeaderKt$$ExternalSyntheticLambda21);
        }
    }

    public static final void HalfOverlappingReversedRow(Modifier modifier, Function2 function2, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(133304471);
        int i2 = i | (composerStartRestartGroup.changed(modifier) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(133304471, i2, -1, "com.android.systemui.notifications.ui.composable.row.HalfOverlappingReversedRow (BundleHeader.kt:316)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = BundleHeaderKt$HalfOverlappingReversedRow$1$1.INSTANCE;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) objRememberedValue;
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            if (FlowLayoutKt$$ExternalSyntheticOutline0.m(function2, composerStartRestartGroup, 6)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            BundleHeaderKt$$ExternalSyntheticLambda6 bundleHeaderKt$$ExternalSyntheticLambda6 = new BundleHeaderKt$$ExternalSyntheticLambda6(1);
            bundleHeaderKt$$ExternalSyntheticLambda6.f$1 = modifier;
            bundleHeaderKt$$ExternalSyntheticLambda6.f$0 = function2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(bundleHeaderKt$$ExternalSyntheticLambda6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005c  */
    /* renamed from: PreviewIcon-6a0pyJM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m6161PreviewIcon6a0pyJM(android.graphics.drawable.Drawable r11, androidx.compose.ui.Modifier r12, float r13, androidx.compose.runtime.Composer r14, int r15) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.ui.composable.row.BundleHeaderKt.m6161PreviewIcon6a0pyJM(android.graphics.drawable.Drawable, androidx.compose.ui.Modifier, float, androidx.compose.runtime.Composer, int):void");
    }
}
