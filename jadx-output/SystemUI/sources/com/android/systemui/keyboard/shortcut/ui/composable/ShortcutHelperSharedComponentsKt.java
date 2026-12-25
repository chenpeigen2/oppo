package com.android.systemui.keyboard.shortcut.ui.composable;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AddKt;
import androidx.compose.material.icons.filled.DeleteOutlineKt;
import androidx.compose.material.icons.filled.RefreshKt;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TopAppBarColors;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.Hyphens;
import androidx.compose.ui.unit.Dp;
import com.android.compose.animation.scene.SceneTransitionLayoutImpl$$ExternalSyntheticOutline0;
import com.android.compose.ui.graphics.painter.DrawablePainterKt;
import com.android.systemui.R;
import com.android.systemui.keyboard.shortcut.shared.model.Shortcut;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCommand;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutIcon;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutKey;
import com.android.systemui.keyboard.shortcut.ui.model.IconSource;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import java.lang.invoke.VarHandle;
import java.util.Locale;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ShortcutHelperSharedComponentsKt {
    public static final void AddShortcutButton(Function0 function0, Composer composer, int i) {
        int i2;
        Function0 function02 = function0;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1306118591);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(function02) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1306118591, i2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.AddShortcutButton (ShortcutHelperSharedComponents.kt:147)");
            }
            Modifier modifierM504size3ABfNKs = SizeKt.m504size3ABfNKs(Modifier.Companion, Dp.m4514constructorimpl(32.0f));
            long jM3027getTransparent0d7_KjU = Color.Companion.m3027getTransparent0d7_KjU();
            IconSource iconSource = new IconSource(AddKt.getAdd(Icons.INSTANCE.getDefault()), null, 2);
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            function02 = function0;
            SurfacesKt.m5926ShortcutHelperButton01TuoB8(function02, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1180getPrimary0d7_KjU(), jM3027getTransparent0d7_KjU, modifierM504size3ABfNKs, RoundedCornerShapeKt.getCircleShape(), iconSource, null, Dp.m4514constructorimpl(0.0f), Dp.m4514constructorimpl(0.0f), false, BorderStrokeKt.m156BorderStrokecXLIe8U(Dp.m4514constructorimpl(1.0f), materialTheme.getColorScheme(composerStartRestartGroup, 0).m1178getOutline0d7_KjU()), StringResources_androidKt.stringResource(R.string.shortcut_helper_add_shortcut_button_label, composerStartRestartGroup, 0), composerStartRestartGroup, (i2 & 14) | 113511808, 0, 576);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda5 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda5 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda5(3);
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda5.f$0 = function02;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda5.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda5);
        }
    }

    public static final void DeleteShortcutButton(Function0 function0, Composer composer, int i) {
        int i2;
        Function0 function02 = function0;
        Composer composerStartRestartGroup = composer.startRestartGroup(654950747);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(function02) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(654950747, i2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.DeleteShortcutButton (ShortcutHelperSharedComponents.kt:163)");
            }
            Modifier modifierM504size3ABfNKs = SizeKt.m504size3ABfNKs(Modifier.Companion, Dp.m4514constructorimpl(32.0f));
            long jM3027getTransparent0d7_KjU = Color.Companion.m3027getTransparent0d7_KjU();
            IconSource iconSource = new IconSource(DeleteOutlineKt.getDeleteOutline(Icons.INSTANCE.getDefault()), null, 2);
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            function02 = function0;
            SurfacesKt.m5926ShortcutHelperButton01TuoB8(function02, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1180getPrimary0d7_KjU(), jM3027getTransparent0d7_KjU, modifierM504size3ABfNKs, RoundedCornerShapeKt.getCircleShape(), iconSource, null, Dp.m4514constructorimpl(0.0f), Dp.m4514constructorimpl(0.0f), false, BorderStrokeKt.m156BorderStrokecXLIe8U(Dp.m4514constructorimpl(1.0f), materialTheme.getColorScheme(composerStartRestartGroup, 0).m1178getOutline0d7_KjU()), StringResources_androidKt.stringResource(R.string.shortcut_helper_delete_shortcut_button_label, composerStartRestartGroup, 0), composerStartRestartGroup, (i2 & 14) | 113511808, 0, 576);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda5 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda5 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda5(4);
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda5.f$0 = function02;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda5.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda5);
        }
    }

    public static final void DoneButton(Function0 function0, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1041769482);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(function0) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1041769482, i2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.DoneButton (ShortcutHelperSharedComponents.kt:120)");
            }
            Modifier modifierM493heightInVpY3zN4$default = SizeKt.m493heightInVpY3zN4$default(Modifier.Companion, Dp.m4514constructorimpl(40.0f), 0.0f, 2, null);
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            SurfacesKt.m5926ShortcutHelperButton01TuoB8(function0, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1164getOnPrimary0d7_KjU(), materialTheme.getColorScheme(composerStartRestartGroup, 0).m1180getPrimary0d7_KjU(), modifierM493heightInVpY3zN4$default, null, null, StringResources_androidKt.stringResource(R.string.shortcut_helper_done_button_text, composerStartRestartGroup, 0), 0.0f, 0.0f, false, null, null, composerStartRestartGroup, (i2 & 14) | 3072, 0, 4016);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda5 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda5 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda5(0);
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda5.f$0 = function0;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda5.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda5);
        }
    }

    public static final void KeyboardSettings(Function0 function0, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-837287948);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(function0) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-837287948, i2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.KeyboardSettings (ShortcutHelperSharedComponents.kt:344)");
            }
            RoundedCornerShape roundedCornerShapeM637RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(Dp.m4514constructorimpl(24.0f));
            long jM3027getTransparent0d7_KjU = Color.Companion.m3027getTransparent0d7_KjU();
            Modifier.Companion companion = Modifier.Companion;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda2(2);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierM466paddingVpY3zN4$default = PaddingKt.m466paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(SemanticsModifierKt.semantics(companion, false, (Function1) objRememberedValue), 0.0f, 1, null), Dp.m4514constructorimpl(12.0f), 0.0f, 2, null);
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            SurfacesKt.m5924ClickableShortcutSurface9FW6N_Y(function0, modifierM466paddingVpY3zN4$default, false, roundedCornerShapeM637RoundedCornerShape0680j_4, jM3027getTransparent0d7_KjU, 0L, 0.0f, 0.0f, null, null, new InteractionsConfig(materialTheme.getColorScheme(composerStartRestartGroup, 0).m1172getOnSurface0d7_KjU(), materialTheme.getColorScheme(composerStartRestartGroup, 0).m1172getOnSurface0d7_KjU(), materialTheme.getColorScheme(composerStartRestartGroup, 0).m1185getSecondary0d7_KjU(), Dp.m4514constructorimpl(3.0f), Dp.m4514constructorimpl(8.0f), Dp.m4514constructorimpl(24.0f), Dp.m4514constructorimpl(28.0f), Dp.m4514constructorimpl(8.0f), 1024), ComposableSingletons$ShortcutHelperSharedComponentsKt.INSTANCE.m5905x3e1f3159(), composerStartRestartGroup, (i2 & 14) | 24576, 48, 996);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda5 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda5 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda5(1);
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda5.f$0 = function0;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda5.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda5);
        }
    }

    /* renamed from: NoSearchResultsText-kHDZbjc, reason: not valid java name */
    public static final void m5920NoSearchResultsTextkHDZbjc(float f, boolean z, Composer composer, int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(2029665272);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(f) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2029665272, i2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.NoSearchResultsText (ShortcutHelperSharedComponents.kt:426)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null);
            if (z) {
                modifierFillMaxWidth$default = SizeKt.fillMaxHeight$default(modifierFillMaxWidth$default, 0.0f, 1, null);
            }
            String strStringResource = StringResources_androidKt.stringResource(R.string.shortcut_helper_no_search_results, composerStartRestartGroup, 0);
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            composer2 = composerStartRestartGroup;
            TextKt.m1734TextNvy7gAk(strStringResource, PaddingKt.m465paddingVpY3zN4(BackgroundKt.m138backgroundbw27NRU(PaddingKt.m466paddingVpY3zN4$default(modifierFillMaxWidth$default, 0.0f, Dp.m4514constructorimpl(8.0f), 1, null), materialTheme.getColorScheme(composerStartRestartGroup, 0).m1190getSurfaceBright0d7_KjU(), RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(Dp.m4514constructorimpl(28.0f))), f, Dp.m4514constructorimpl(24.0f)), materialTheme.getColorScheme(composerStartRestartGroup, 0).m1172getOnSurface0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, materialTheme.getTypography(composerStartRestartGroup, 0).getBodyMedium(), composer2, 0, 0, 131064);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda30 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda30 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda30();
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda30.f$0 = f;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda30.f$1 = z;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda30.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda30);
        }
    }

    public static final void ResetButton(Function0 function0, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1175894137);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(function0) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1175894137, i2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.ResetButton (ShortcutHelperSharedComponents.kt:107)");
            }
            Modifier modifierM493heightInVpY3zN4$default = SizeKt.m493heightInVpY3zN4$default(Modifier.Companion, Dp.m4514constructorimpl(40.0f), 0.0f, 2, null);
            long jM3027getTransparent0d7_KjU = Color.Companion.m3027getTransparent0d7_KjU();
            IconSource iconSource = new IconSource(RefreshKt.getRefresh(Icons.INSTANCE.getDefault()), null, 2);
            String strStringResource = StringResources_androidKt.stringResource(R.string.shortcut_helper_reset_button_text, composerStartRestartGroup, 0);
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            SurfacesKt.m5926ShortcutHelperButton01TuoB8(function0, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1180getPrimary0d7_KjU(), jM3027getTransparent0d7_KjU, modifierM493heightInVpY3zN4$default, null, iconSource, strStringResource, 0.0f, 0.0f, false, BorderStrokeKt.m156BorderStrokecXLIe8U(Dp.m4514constructorimpl(1.0f), materialTheme.getColorScheme(composerStartRestartGroup, 0).m1179getOutlineVariant0d7_KjU()), null, composerStartRestartGroup, (i2 & 14) | 265600, 0, 2960);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda5 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda5 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda5(2);
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda5.f$0 = function0;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda5.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:153:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x014c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void Shortcut(androidx.compose.ui.Modifier r26, java.lang.String r27, com.android.systemui.keyboard.shortcut.shared.model.Shortcut r28, boolean r29, boolean r30, kotlin.jvm.functions.Function1 r31, androidx.compose.runtime.Composer r32, int r33, int r34) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 930
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperSharedComponentsKt.Shortcut(androidx.compose.ui.Modifier, java.lang.String, com.android.systemui.keyboard.shortcut.shared.model.Shortcut, boolean, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /* renamed from: ShortcutCategoryIcon-ww6aTOc, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m5921ShortcutCategoryIconww6aTOc(com.android.systemui.keyboard.shortcut.ui.model.IconSource r18, androidx.compose.ui.Modifier r19, java.lang.String r20, long r21, androidx.compose.runtime.Composer r23, int r24, int r25) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperSharedComponentsKt.m5921ShortcutCategoryIconww6aTOc(com.android.systemui.keyboard.shortcut.ui.model.IconSource, androidx.compose.ui.Modifier, java.lang.String, long, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void ShortcutCommand(ShortcutCommand shortcutCommand, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1528738616);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(shortcutCommand) ? 4 : 2) | i : i;
        int i3 = 0;
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1528738616, i2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.ShortcutCommand (ShortcutHelperSharedComponents.kt:198)");
            }
            Modifier.Companion companion = Modifier.Companion;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.Companion.getTop(), composerStartRestartGroup, 0);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, measurePolicyRowMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            composerStartRestartGroup.startReplaceGroup(1830624068);
            for (Object obj : shortcutCommand.getKeys()) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                ShortcutKey shortcutKey = (ShortcutKey) obj;
                if (i3 > 0) {
                    composerStartRestartGroup.startReplaceGroup(-1382493456);
                    SpacerKt.Spacer(SizeKt.m509width3ABfNKs(Modifier.Companion, Dp.m4514constructorimpl(4.0f)), composerStartRestartGroup, 6);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1390849940);
                }
                composerStartRestartGroup.endReplaceGroup();
                ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda14 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda14 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda14();
                shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda14.f$0 = shortcutKey;
                VarHandle.storeStoreFence();
                ShortcutKeyContainer(ComposableLambdaKt.rememberComposableLambda(945748450, true, shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda14, composerStartRestartGroup, 54), composerStartRestartGroup, 6);
                i3 = i4;
            }
            if (ChangeSize$$ExternalSyntheticOutline0.m(composerStartRestartGroup)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda11 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda11 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda11(1);
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda11.f$0 = shortcutCommand;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda11.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda11);
        }
    }

    public static final void ShortcutCommandContainer(boolean z, Function2 function2, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1276006637);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1276006637, i2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.ShortcutCommandContainer (ShortcutHelperSharedComponents.kt:179)");
            }
            if (z) {
                composerStartRestartGroup.startReplaceGroup(1241948974);
                Modifier modifierM464padding3ABfNKs = PaddingKt.m464padding3ABfNKs(BackgroundKt.m138backgroundbw27NRU(SizeKt.wrapContentSize$default(Modifier.Companion, null, false, 3, null), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m1179getOutlineVariant0d7_KjU(), RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(Dp.m4514constructorimpl(16.0f))), Dp.m4514constructorimpl(4.0f));
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM464padding3ABfNKs);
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
                ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
                Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
                function2.invoke(composerStartRestartGroup, Integer.valueOf((i2 >> 3) & 14));
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1242294934);
                function2.invoke(composerStartRestartGroup, Integer.valueOf((i2 >> 3) & 14));
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda16 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda16 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda16();
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda16.f$0 = z;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda16.f$1 = function2;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda16.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda16);
        }
    }

    public static final void ShortcutDescriptionText(String str, Shortcut shortcut, Modifier modifier, Composer composer, int i) throws Throwable {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(740054823);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(shortcut) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(740054823, i2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.ShortcutDescriptionText (ShortcutHelperSharedComponents.kt:505)");
            }
            String label = shortcut.getLabel();
            int i3 = (i2 << 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1045250177, i3, -1, "com.android.systemui.keyboard.shortcut.ui.composable.textWithHighlightedSearchQuery (ShortcutHelperSharedComponents.kt:552)");
            }
            composerStartRestartGroup.startReplaceGroup(-536923297);
            AnnotatedString.Builder builder = new AnnotatedString.Builder();
            Locale locale = Locale.ROOT;
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) label.toLowerCase(locale), StringsKt__StringsKt.trim(str).toString().toLowerCase(locale), 0, false, 6);
            int length = StringsKt__StringsKt.trim(str).toString().length() + iIndexOf$default;
            if (iIndexOf$default > 0) {
                builder.append(label.substring(0, iIndexOf$default));
            }
            if (iIndexOf$default >= 0) {
                composerStartRestartGroup.startReplaceGroup(-2143418335);
                String strSubstring = label.substring(iIndexOf$default, length);
                int iPushStyle = builder.pushStyle(new SpanStyle(0L, 0L, null, null, null, null, null, 0L, null, null, null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m1181getPrimaryContainer0d7_KjU(), null, null, 63487));
                try {
                    builder.append(strSubstring);
                    builder.pop(iPushStyle);
                    if (length < label.length()) {
                        builder.append(label.substring(length));
                    }
                    composerStartRestartGroup.endReplaceGroup();
                } catch (Throwable th) {
                    builder.pop(iPushStyle);
                    throw th;
                }
            } else {
                composerStartRestartGroup.startReplaceGroup(-2143022062);
                composerStartRestartGroup.endReplaceGroup();
                builder.append(label);
            }
            AnnotatedString annotatedString = builder.toAnnotatedString();
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            TextStyle labelLarge = materialTheme.getTypography(composerStartRestartGroup, 0).getLabelLarge();
            composer2 = composerStartRestartGroup;
            TextKt.m1735TextZ58ophY(annotatedString, modifier, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1172getOnSurface0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, labelLarge.m4232copyp1EtxEg((16645977 & 1) != 0 ? labelLarge.spanStyle.m4189getColor0d7_KjU() : 0L, (16645977 & 2) != 0 ? labelLarge.spanStyle.m4190getFontSizeXSAIIZE() : 0L, (16645977 & 4) != 0 ? labelLarge.spanStyle.getFontWeight() : null, labelLarge.spanStyle.m4191getFontStyle4Lr2A7w(), labelLarge.spanStyle.m4192getFontSynthesisZQGJjVo(), (16645977 & 32) != 0 ? labelLarge.spanStyle.getFontFamily() : null, labelLarge.spanStyle.getFontFeatureSettings(), (16645977 & 128) != 0 ? labelLarge.spanStyle.m4193getLetterSpacingXSAIIZE() : 0L, labelLarge.spanStyle.m4188getBaselineShift5SSeXJ0(), labelLarge.spanStyle.getTextGeometricTransform(), labelLarge.spanStyle.getLocaleList(), labelLarge.spanStyle.m4187getBackground0d7_KjU(), labelLarge.spanStyle.getTextDecoration(), labelLarge.spanStyle.getShadow(), labelLarge.spanStyle.getDrawStyle(), (16645977 & 32768) != 0 ? labelLarge.paragraphStyle.m4161getTextAligne0LSkKk() : 0, (16645977 & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0 ? labelLarge.paragraphStyle.m4163getTextDirections_7Xco() : 0, (16645977 & 131072) != 0 ? labelLarge.paragraphStyle.m4159getLineHeightXSAIIZE() : 0L, labelLarge.paragraphStyle.getTextIndent(), (16645977 & OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE) != 0 ? labelLarge.platformStyle : null, (16645977 & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) != 0 ? labelLarge.paragraphStyle.getLineHeightStyle() : null, (16645977 & 2097152) != 0 ? labelLarge.paragraphStyle.m4158getLineBreakrAG3T2k() : 0, (16645977 & 4194304) != 0 ? labelLarge.paragraphStyle.m4156getHyphensvmbZdU8() : Hyphens.Companion.m4403getAutovmbZdU8(), labelLarge.paragraphStyle.getTextMotion()), composer2, (i2 >> 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT, 0, 262136);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda36 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda36 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda36();
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda36.f$0 = str;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda36.f$1 = shortcut;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda36.f$2 = modifier;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda36.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda36);
        }
    }

    public static final void ShortcutIcon(ShortcutIcon shortcutIcon, Modifier modifier, Composer composer, int i) {
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1719204152);
        int i2 = (composerStartRestartGroup.changed(shortcutIcon) ? 4 : 2) | i | (composerStartRestartGroup.changed(modifier) ? 32 : 16) | 384;
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1719204152, i2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.ShortcutIcon (ShortcutHelperSharedComponents.kt:487)");
            }
            Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            boolean zChanged = composerStartRestartGroup.changed(shortcutIcon.getPackageName()) | composerStartRestartGroup.changed(shortcutIcon.getResourceId());
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = Icon.createWithResource(shortcutIcon.getPackageName(), shortcutIcon.getResourceId()).loadDrawable(context);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Drawable drawable = (Drawable) objRememberedValue;
            if (drawable == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda34 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda34 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda34(0);
                    shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda34.f$0 = shortcutIcon;
                    shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda34.f$1 = modifier;
                    VarHandle.storeStoreFence();
                    scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda34);
                    return;
                }
                return;
            }
            modifier2 = modifier;
            ImageKt.Image(DrawablePainterKt.rememberDrawablePainter(drawable, composerStartRestartGroup, 0), (String) null, modifier2, (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 56 | ((i2 << 3) & 896), 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            modifier2 = modifier;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda34 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda342 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda34(1);
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda342.f$0 = shortcutIcon;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda342.f$1 = modifier2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup2.updateScope(shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda342);
        }
    }

    public static final void ShortcutIconKey(BoxScope boxScope, ShortcutKey.Icon icon, Composer composer, int i) {
        int i2;
        Painter painterRememberDrawablePainter;
        Composer composerStartRestartGroup = composer.startRestartGroup(66086244);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(boxScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(icon) : composerStartRestartGroup.changedInstance(icon) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(66086244, i2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.ShortcutIconKey (ShortcutHelperSharedComponents.kt:470)");
            }
            if (icon instanceof ShortcutKey.Icon.ResIdIcon) {
                composerStartRestartGroup.startReplaceGroup(-915623290);
                painterRememberDrawablePainter = PainterResources_androidKt.painterResource(((ShortcutKey.Icon.ResIdIcon) icon).getDrawableResId(), composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                if (!(icon instanceof ShortcutKey.Icon.DrawableIcon)) {
                    throw TextFieldImplKt$$ExternalSyntheticOutline0.m(composerStartRestartGroup, -915625097);
                }
                composerStartRestartGroup.startReplaceGroup(-915620492);
                painterRememberDrawablePainter = DrawablePainterKt.rememberDrawablePainter(((ShortcutKey.Icon.DrawableIcon) icon).getDrawable(), composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            IconKt.m1371Iconww6aTOc(painterRememberDrawablePainter, (String) null, PaddingKt.m464padding3ABfNKs(boxScope.align(Modifier.Companion, Alignment.Companion.getCenter()), Dp.m4514constructorimpl(6.0f)), 0L, composerStartRestartGroup, 56, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda33 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda33 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda33(1);
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda33.f$0 = boxScope;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda33.f$1 = icon;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda33.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda33);
        }
    }

    public static final void ShortcutKeyCombinations(Modifier modifier, Shortcut shortcut, boolean z, boolean z2, Function0 function0, Function0 function02, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1979674678);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(shortcut) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function02) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        }
        if (composerStartRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1979674678, i2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.ShortcutKeyCombinations (ShortcutHelperSharedComponents.kt:522)");
            }
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.HorizontalOrVertical horizontalOrVerticalM384spacedBy0680j_4 = arrangement.m384spacedBy0680j_4(Dp.m4514constructorimpl(8.0f));
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal end = arrangement.getEnd();
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda38 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda38 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda38();
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda38.f$0 = shortcut;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda38.f$1 = z;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda38.f$2 = function02;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda38.f$3 = z2;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda38.f$4 = function0;
            VarHandle.storeStoreFence();
            FlowLayoutKt.FlowRow(modifier, end, horizontalOrVerticalM384spacedBy0680j_4, centerVertically, 0, 0, ComposableLambdaKt.rememberComposableLambda(-468509691, true, shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda38, composerStartRestartGroup, 54), composerStartRestartGroup, (i2 & 14) | 1576368, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda39 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda39 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda39();
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda39.f$0 = modifier;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda39.f$1 = shortcut;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda39.f$2 = z;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda39.f$3 = z2;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda39.f$4 = function0;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda39.f$5 = function02;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda39.f$6 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda39);
        }
    }

    public static final void ShortcutKeyContainer(Function3 function3, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1457614686);
        int i2 = 2;
        if (composerStartRestartGroup.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1457614686, i, -1, "com.android.systemui.keyboard.shortcut.ui.composable.ShortcutKeyContainer (ShortcutHelperSharedComponents.kt:444)");
            }
            Modifier modifierM138backgroundbw27NRU = BackgroundKt.m138backgroundbw27NRU(SizeKt.m491height3ABfNKs(Modifier.Companion, Dp.m4514constructorimpl(36.0f)), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m1191getSurfaceContainer0d7_KjU(), RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(Dp.m4514constructorimpl(12.0f)));
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM138backgroundbw27NRU);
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            function3.invoke(BoxScopeInstance.INSTANCE, composerStartRestartGroup, 54);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda0 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda0 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda0(i2);
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda0.f$0 = function3;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda0);
        }
    }

    /* renamed from: ShortcutOrSeparator-ziNgDLE, reason: not valid java name */
    public static final void m5922ShortcutOrSeparatorziNgDLE(FlowRowScope flowRowScope, float f, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-105651668);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changed(flowRowScope) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(f) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-105651668, i2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.ShortcutOrSeparator (ShortcutHelperSharedComponents.kt:576)");
            }
            Modifier.Companion companion = Modifier.Companion;
            SpacerKt.Spacer(SizeKt.m509width3ABfNKs(companion, f), composerStartRestartGroup, 0);
            String strStringResource = StringResources_androidKt.stringResource(R.string.shortcut_helper_key_combinations_or_separator, composerStartRestartGroup, 0);
            Modifier modifierAlign = flowRowScope.align(companion, Alignment.Companion.getCenterVertically());
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda2(0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            TextKt.m1734TextNvy7gAk(strStringResource, SemanticsModifierKt.semantics(modifierAlign, false, (Function1) objRememberedValue), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 0).getTitleSmall(), composerStartRestartGroup, 0, 0, 131068);
            composerStartRestartGroup = composerStartRestartGroup;
            SpacerKt.Spacer(SizeKt.m509width3ABfNKs(companion, f), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda3 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda3 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda3();
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda3.f$0 = flowRowScope;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda3.f$1 = f;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda3.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda3);
        }
    }

    public static final void ShortcutTextKey(BoxScope boxScope, ShortcutKey.Text text, Composer composer, int i) {
        int i2;
        Composer composer2;
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(699746556);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(boxScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(text) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(699746556, i2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.ShortcutTextKey (ShortcutHelperSharedComponents.kt:458)");
            }
            String value = text.getValue();
            Modifier modifierM466paddingVpY3zN4$default = PaddingKt.m466paddingVpY3zN4$default(boxScope.align(Modifier.Companion, Alignment.Companion.getCenter()), Dp.m4514constructorimpl(12.0f), 0.0f, 2, null);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda2(9);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            i3 = 0;
            composer2 = composerStartRestartGroup;
            TextKt.m1734TextNvy7gAk(value, SemanticsModifierKt.semantics(modifierM466paddingVpY3zN4$default, false, (Function1) objRememberedValue), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 0).getTitleSmall(), composer2, 0, 0, 131068);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            i3 = 0;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda33 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda33 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda33(i3);
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda33.f$0 = boxScope;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda33.f$1 = text;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda33.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda33);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ShortcutsSearchBar(kotlin.jvm.functions.Function1 r25, androidx.compose.runtime.Composer r26, int r27) {
        /*
            Method dump skipped, instructions count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperSharedComponentsKt.ShortcutsSearchBar(kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SubCategoryTitle(java.lang.String r26, androidx.compose.ui.Modifier r27, androidx.compose.runtime.Composer r28, int r29, int r30) {
        /*
            r0 = r26
            r1 = -86037782(0xfffffffffadf2aea, float:-5.793763E35)
            r2 = r28
            androidx.compose.runtime.Composer r2 = r2.startRestartGroup(r1)
            r3 = r29 & 6
            if (r3 != 0) goto L1b
            boolean r3 = r2.changed(r0)
            if (r3 == 0) goto L17
            r3 = 4
            goto L18
        L17:
            r3 = 2
        L18:
            r3 = r29 | r3
            goto L1d
        L1b:
            r3 = r29
        L1d:
            r4 = r30 & 2
            if (r4 == 0) goto L26
            r3 = r3 | 48
        L23:
            r5 = r27
            goto L38
        L26:
            r5 = r29 & 48
            if (r5 != 0) goto L23
            r5 = r27
            boolean r6 = r2.changed(r5)
            if (r6 == 0) goto L35
            r6 = 32
            goto L37
        L35:
            r6 = 16
        L37:
            r3 = r3 | r6
        L38:
            r6 = r3 & 19
            r7 = 18
            r8 = 0
            if (r6 == r7) goto L41
            r6 = 1
            goto L42
        L41:
            r6 = r8
        L42:
            r7 = r3 & 1
            boolean r6 = r2.shouldExecute(r6, r7)
            if (r6 == 0) goto L9c
            if (r4 == 0) goto L4f
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            goto L50
        L4f:
            r4 = r5
        L50:
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L5c
            r5 = -1
            java.lang.String r6 = "com.android.systemui.keyboard.shortcut.ui.composable.SubCategoryTitle (ShortcutHelperSharedComponents.kt:216)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r3, r5, r6)
        L5c:
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            androidx.compose.material3.Typography r5 = r1.getTypography(r2, r8)
            androidx.compose.ui.text.TextStyle r21 = r5.getTitleSmall()
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r2, r8)
            long r5 = r1.m1180getPrimary0d7_KjU()
            r23 = r3 & 126(0x7e, float:1.77E-43)
            r24 = 0
            r25 = 131064(0x1fff8, float:1.8366E-40)
            r1 = r4
            r4 = 0
            r22 = r2
            r2 = r5
            r5 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            androidx.compose.material3.TextKt.m1734TextNvy7gAk(r0, r1, r2, r4, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto La2
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto La2
        L9c:
            r22 = r2
            r22.skipToGroupEnd()
            r1 = r5
        La2:
            androidx.compose.runtime.ScopeUpdateScope r2 = r22.endRestartGroup()
            if (r2 == 0) goto Lbf
            com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda6 r3 = new com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda6
            r3.<init>()
            r3.f$0 = r0
            r3.f$1 = r1
            r0 = r29
            r3.f$2 = r0
            r0 = r30
            r3.f$3 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r2.updateScope(r3)
        Lbf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperSharedComponentsKt.SubCategoryTitle(java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void TitleBar(boolean z, Composer composer, int i, int i2) {
        boolean z2;
        int i3;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1492389549);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            z2 = z;
        } else if ((i & 6) == 0) {
            z2 = z;
            i3 = (composerStartRestartGroup.changed(z2) ? 4 : 2) | i;
        } else {
            z2 = z;
            i3 = i;
        }
        int i5 = 1;
        if (composerStartRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            boolean z3 = i4 != 0 ? false : z2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1492389549, i3, -1, "com.android.systemui.keyboard.shortcut.ui.composable.TitleBar (ShortcutHelperSharedComponents.kt:401)");
            }
            String strM = z3 ? SceneTransitionLayoutImpl$$ExternalSyntheticOutline0.m(composerStartRestartGroup, 1724536442, R.string.shortcut_helper_customize_mode_title, composerStartRestartGroup, 0) : SceneTransitionLayoutImpl$$ExternalSyntheticOutline0.m(composerStartRestartGroup, 1724626249, R.string.shortcut_helper_title, composerStartRestartGroup, 0);
            TopAppBarColors topAppBarColorsM1873centerAlignedTopAppBarColorszjMxDiM = TopAppBarDefaults.INSTANCE.m1873centerAlignedTopAppBarColorszjMxDiM(Color.Companion.m3027getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, composerStartRestartGroup, 6, 30);
            WindowInsets windowInsetsM527WindowInsetsa9UjIt4 = WindowInsetsKt.m527WindowInsetsa9UjIt4(Dp.m4514constructorimpl(0.0f), Dp.m4514constructorimpl(0.0f), Dp.m4514constructorimpl(0.0f), Dp.m4514constructorimpl(0.0f));
            float fM4514constructorimpl = Dp.m4514constructorimpl(64.0f);
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda0 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda0 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda0(i5);
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda0.f$0 = strM;
            VarHandle.storeStoreFence();
            AppBarKt.m1047CenterAlignedTopAppBargNPyAyM(ComposableLambdaKt.rememberComposableLambda(-750276616, true, shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), null, null, null, fM4514constructorimpl, windowInsetsM527WindowInsetsa9UjIt4, topAppBarColorsM1873centerAlignedTopAppBarColorszjMxDiM, null, null, composerStartRestartGroup, 24582, 398);
            composer2 = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z2 = z3;
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda29 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda29 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda29();
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda29.f$0 = z2;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda29.f$1 = i;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda29.f$2 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda29);
        }
    }
}
