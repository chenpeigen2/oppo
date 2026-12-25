package com.android.systemui.bouncer.ui.composable;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.window.core.layout.WindowSizeClass;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.SceneTransitions;
import com.android.compose.animation.scene.TransitionDslKt;
import com.android.compose.windowsizeclass.WindowSizeClassKt;
import com.android.systemui.R;
import com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel;
import com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel;
import com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel;
import com.android.systemui.bouncer.ui.viewmodel.PatternBouncerViewModel;
import com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel;
import com.android.systemui.compose.modifiers.SysuiTestTagKt;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import platform.test.motion.compose.values.MotionTestValueKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BouncerContentKt {
    public static final float UserSwitcherDropdownExtraWidth = Dp.m4514constructorimpl(Dp.m4514constructorimpl(29.0f) * 2.0f);
    public static final float UserSwitcherDropdownHeight = Dp.m4514constructorimpl(60.0f);
    private static final SceneTransitions SceneTransitions = TransitionDslKt.transitions(new BouncerContentKt$$ExternalSyntheticLambda0(0));

    /* JADX WARN: Removed duplicated region for block: B:54:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ActionArea(com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel r30, androidx.compose.ui.Modifier r31, androidx.compose.runtime.Composer r32, int r33) {
        /*
            Method dump skipped, instructions count: 709
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.composable.BouncerContentKt.ActionArea(com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public static final void BelowUserSwitcherLayout(ContentScope contentScope, BouncerOverlayContentViewModel bouncerOverlayContentViewModel, Modifier modifier, Composer composer, int i) {
        int i2;
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-426203405);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(contentScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(bouncerOverlayContentViewModel) ? 32 : 16;
        }
        int i3 = i2 | 384;
        int i4 = 0;
        if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            Modifier.Companion companion = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-426203405, i3, -1, "com.android.systemui.bouncer.ui.composable.BelowUserSwitcherLayout (BouncerContent.kt:535)");
            }
            Modifier modifierM466paddingVpY3zN4$default = PaddingKt.m466paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), 0.0f, Dp.m4514constructorimpl(64.0f), 1, null);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getCenterHorizontally(), composerStartRestartGroup, 48);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM466paddingVpY3zN4$default);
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, measurePolicyColumnMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance, companion, 1.0f, false, 2, null), composerStartRestartGroup, 0);
            int i5 = (i3 >> 3) & 14;
            UserSwitcher(bouncerOverlayContentViewModel, null, composerStartRestartGroup, i5, 2);
            SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance, companion, 3.0f, false, 2, null), composerStartRestartGroup, 0);
            StatusMessage(bouncerOverlayContentViewModel.getMessage(), PaddingKt.m468paddingqDBjuR0$default(companion, 0.0f, Dp.m4514constructorimpl(48.0f), 0.0f, 0.0f, 13, null), composerStartRestartGroup, 48, 0);
            SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance, companion, 1.0f, false, 2, null), composerStartRestartGroup, 0);
            OutputArea(contentScope, bouncerOverlayContentViewModel, PaddingKt.m468paddingqDBjuR0$default(companion, 0.0f, Dp.m4514constructorimpl(24.0f), 0.0f, 0.0f, 13, null), composerStartRestartGroup, (i3 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | (i3 & 14) | 384);
            SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance, companion, 1.0f, false, 2, null), composerStartRestartGroup, 0);
            m5497InputAreaDzVHIIc(bouncerOverlayContentViewModel, Dp.m4514constructorimpl(12.0f), true, PaddingKt.m468paddingqDBjuR0$default(companion, 0.0f, Dp.m4514constructorimpl(24.0f), 0.0f, 0.0f, 13, null), composerStartRestartGroup, i5 | 3504);
            SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance, companion, 1.0f, false, 2, null), composerStartRestartGroup, 0);
            Modifier modifierM468paddingqDBjuR0$default = PaddingKt.m468paddingqDBjuR0$default(companion, 0.0f, Dp.m4514constructorimpl(48.0f), 0.0f, 0.0f, 13, null);
            modifier2 = companion;
            ActionArea(bouncerOverlayContentViewModel, modifierM468paddingqDBjuR0$default, composerStartRestartGroup, i5 | 48);
            SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance, modifier2, 1.0f, false, 2, null), composerStartRestartGroup, 0);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            BouncerContentKt$$ExternalSyntheticLambda4 bouncerContentKt$$ExternalSyntheticLambda4 = new BouncerContentKt$$ExternalSyntheticLambda4(i4);
            bouncerContentKt$$ExternalSyntheticLambda4.f$0 = contentScope;
            bouncerContentKt$$ExternalSyntheticLambda4.f$1 = bouncerOverlayContentViewModel;
            bouncerContentKt$$ExternalSyntheticLambda4.f$2 = modifier2;
            bouncerContentKt$$ExternalSyntheticLambda4.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(bouncerContentKt$$ExternalSyntheticLambda4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x013d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void BesideUserSwitcherLayout(com.android.compose.animation.scene.ContentScope r26, com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel r27, androidx.compose.ui.Modifier r28, androidx.compose.runtime.Composer r29, int r30) {
        /*
            Method dump skipped, instructions count: 613
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.composable.BouncerContentKt.BesideUserSwitcherLayout(com.android.compose.animation.scene.ContentScope, com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public static final Modifier BesideUserSwitcherLayout$lambda$39$swappable(Modifier modifier, State state, boolean z) {
        BouncerContentKt$$ExternalSyntheticLambda38 bouncerContentKt$$ExternalSyntheticLambda38 = new BouncerContentKt$$ExternalSyntheticLambda38();
        bouncerContentKt$$ExternalSyntheticLambda38.f$0 = z;
        bouncerContentKt$$ExternalSyntheticLambda38.f$1 = state;
        VarHandle.storeStoreFence();
        Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(modifier, bouncerContentKt$$ExternalSyntheticLambda38);
        BouncerContentKt$$ExternalSyntheticLambda28 bouncerContentKt$$ExternalSyntheticLambda28 = new BouncerContentKt$$ExternalSyntheticLambda28(1);
        bouncerContentKt$$ExternalSyntheticLambda28.f$0 = state;
        VarHandle.storeStoreFence();
        return MotionTestValueKt.motionTestValues(modifierGraphicsLayer, bouncerContentKt$$ExternalSyntheticLambda28);
    }

    public static final void BouncerContent(ContentScope contentScope, BouncerOverlayContentViewModel bouncerOverlayContentViewModel, SystemUIDialog.Factory factory, Modifier modifier, Composer composer, int i, int i2) {
        int i3;
        ContentScope contentScope2;
        BouncerOverlayContentViewModel bouncerOverlayContentViewModel2;
        SystemUIDialog.Factory factory2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1229325631);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(contentScope) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(bouncerOverlayContentViewModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(factory) ? 256 : 128;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 2048 : 1024;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1229325631, i3, -1, "com.android.systemui.bouncer.ui.composable.BouncerContent (BouncerContent.kt:144)");
            }
            int i5 = i3 & 14;
            int i6 = i3 << 3;
            contentScope2 = contentScope;
            bouncerOverlayContentViewModel2 = bouncerOverlayContentViewModel;
            factory2 = factory;
            BouncerContentLayout(contentScope2, BouncerOverlayLayoutKt.calculateLayout(((Boolean) FlowExtKt.collectAsStateWithLifecycle(bouncerOverlayContentViewModel.isOneHandedModeSupported(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7).getValue()).booleanValue(), composerStartRestartGroup, 0), bouncerOverlayContentViewModel2, factory2, modifier, composerStartRestartGroup, i5 | (i6 & 896) | (i6 & 7168) | (i6 & 57344));
            composerStartRestartGroup = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            contentScope2 = contentScope;
            bouncerOverlayContentViewModel2 = bouncerOverlayContentViewModel;
            factory2 = factory;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            BouncerContentKt$$ExternalSyntheticLambda1 bouncerContentKt$$ExternalSyntheticLambda1 = new BouncerContentKt$$ExternalSyntheticLambda1();
            bouncerContentKt$$ExternalSyntheticLambda1.f$0 = contentScope2;
            bouncerContentKt$$ExternalSyntheticLambda1.f$1 = bouncerOverlayContentViewModel2;
            bouncerContentKt$$ExternalSyntheticLambda1.f$2 = factory2;
            bouncerContentKt$$ExternalSyntheticLambda1.f$3 = modifier;
            bouncerContentKt$$ExternalSyntheticLambda1.f$4 = i;
            bouncerContentKt$$ExternalSyntheticLambda1.f$5 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(bouncerContentKt$$ExternalSyntheticLambda1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0119  */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void BouncerContentLayout(com.android.compose.animation.scene.ContentScope r18, com.android.systemui.bouncer.ui.composable.BouncerOverlayLayout r19, com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel r20, com.android.systemui.statusbar.phone.SystemUIDialog.Factory r21, androidx.compose.ui.Modifier r22, androidx.compose.runtime.Composer r23, int r24) {
        /*
            Method dump skipped, instructions count: 833
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.composable.BouncerContentKt.BouncerContentLayout(com.android.compose.animation.scene.ContentScope, com.android.systemui.bouncer.ui.composable.BouncerOverlayLayout, com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel, com.android.systemui.statusbar.phone.SystemUIDialog$Factory, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public static final void BouncerFilledButton(int i, Composer composer, Modifier modifier, Function0 function0, Function3 function3, boolean z) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-364119328);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-364119328, i2, -1, "com.android.systemui.bouncer.ui.composable.BouncerFilledButton (BouncerContent.kt:1094)");
            }
            Modifier modifierM464padding3ABfNKs = PaddingKt.m464padding3ABfNKs(modifier, Dp.m4514constructorimpl(24.0f));
            PaddingValues paddingValuesM459PaddingValuesYgX7TsA = PaddingKt.m459PaddingValuesYgX7TsA(Dp.m4514constructorimpl(24.0f), Dp.m4514constructorimpl(16.0f));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(823565639, 0, -1, "com.android.systemui.bouncer.ui.composable.filledButtonColors (BouncerContent.kt:1106)");
            }
            ColorScheme colorScheme = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0);
            composer2 = composerStartRestartGroup;
            ButtonColors buttonColorsM1092buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m1092buttonColorsro_MJ88(colorScheme.m1180getPrimary0d7_KjU(), colorScheme.m1164getOnPrimary0d7_KjU(), 0L, 0L, composer2, 0, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ButtonKt.Button(function0, modifierM464padding3ABfNKs, z, (Shape) null, buttonColorsM1092buttonColorsro_MJ88, (ButtonElevation) null, (BorderStroke) null, paddingValuesM459PaddingValuesYgX7TsA, (MutableInteractionSource) null, function3, composer2, (i2 & 14) | 12582912 | (i2 & 896) | ((i2 << 18) & 1879048192), 360);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            BouncerContentKt$$ExternalSyntheticLambda30 bouncerContentKt$$ExternalSyntheticLambda30 = new BouncerContentKt$$ExternalSyntheticLambda30();
            bouncerContentKt$$ExternalSyntheticLambda30.f$0 = function0;
            bouncerContentKt$$ExternalSyntheticLambda30.f$1 = modifier;
            bouncerContentKt$$ExternalSyntheticLambda30.f$2 = z;
            bouncerContentKt$$ExternalSyntheticLambda30.f$3 = function3;
            bouncerContentKt$$ExternalSyntheticLambda30.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(bouncerContentKt$$ExternalSyntheticLambda30);
        }
    }

    public static final void BouncerOutlinedButton(Function0 function0, Modifier modifier, Function3 function3, Composer composer, int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(93235644);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(93235644, i2, -1, "com.android.systemui.bouncer.ui.composable.BouncerOutlinedButton (BouncerContent.kt:1076)");
            }
            Modifier modifierM464padding3ABfNKs = PaddingKt.m464padding3ABfNKs(modifier, Dp.m4514constructorimpl(24.0f));
            float fM4514constructorimpl = Dp.m4514constructorimpl(1.0f);
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            composer2 = composerStartRestartGroup;
            ButtonKt.OutlinedButton(function0, modifierM464padding3ABfNKs, false, (Shape) null, ButtonDefaults.INSTANCE.m1116outlinedButtonColorsro_MJ88(0L, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1180getPrimary0d7_KjU(), 0L, 0L, composer2, 0, 13), (ButtonElevation) null, BorderStrokeKt.m156BorderStrokecXLIe8U(fM4514constructorimpl, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1179getOutlineVariant0d7_KjU()), PaddingKt.m459PaddingValuesYgX7TsA(Dp.m4514constructorimpl(24.0f), Dp.m4514constructorimpl(16.0f)), (MutableInteractionSource) null, function3, composerStartRestartGroup, (i2 & 14) | 12582912 | ((i2 << 21) & 1879048192), 300);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            BouncerContentKt$$ExternalSyntheticLambda4 bouncerContentKt$$ExternalSyntheticLambda4 = new BouncerContentKt$$ExternalSyntheticLambda4(5);
            bouncerContentKt$$ExternalSyntheticLambda4.f$0 = function0;
            bouncerContentKt$$ExternalSyntheticLambda4.f$2 = modifier;
            bouncerContentKt$$ExternalSyntheticLambda4.f$1 = function3;
            bouncerContentKt$$ExternalSyntheticLambda4.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(bouncerContentKt$$ExternalSyntheticLambda4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void Dialog(com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel r9, com.android.systemui.statusbar.phone.SystemUIDialog.Factory r10, androidx.compose.runtime.Composer r11, int r12) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.composable.BouncerContentKt.Dialog(com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel, com.android.systemui.statusbar.phone.SystemUIDialog$Factory, androidx.compose.runtime.Composer, int):void");
    }

    /* renamed from: DynamicSpacer-ziNgDLE, reason: not valid java name */
    public static final void m5496DynamicSpacerziNgDLE(ColumnScope columnScope, float f, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1446377672);
        if ((i & 48) == 0) {
            i2 = (composerStartRestartGroup.changed(f) ? 32 : 16) | i;
        } else {
            i2 = i;
        }
        int i3 = 0;
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1446377672, i2, -1, "com.android.systemui.bouncer.ui.composable.DynamicSpacer (BouncerContent.kt:1032)");
            }
            SpacerKt.Spacer(SizeKt.m491height3ABfNKs(columnScope.weight(Modifier.Companion, 1.0f, false), f), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            BouncerContentKt$$ExternalSyntheticLambda40 bouncerContentKt$$ExternalSyntheticLambda40 = new BouncerContentKt$$ExternalSyntheticLambda40(i3);
            bouncerContentKt$$ExternalSyntheticLambda40.f$0 = columnScope;
            bouncerContentKt$$ExternalSyntheticLambda40.f$1 = f;
            bouncerContentKt$$ExternalSyntheticLambda40.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(bouncerContentKt$$ExternalSyntheticLambda40);
        }
    }

    public static final void FilledTextButton(Function0 function0, String str, boolean z, Modifier modifier, Composer composer, int i) {
        Function0 function02;
        boolean z2;
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1384159882);
        int i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i | (composerStartRestartGroup.changed(str) ? 32 : 16) | (composerStartRestartGroup.changed(z) ? 256 : 128) | (composerStartRestartGroup.changed(modifier) ? 2048 : 1024);
        int i3 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1384159882, i2, -1, "com.android.systemui.bouncer.ui.composable.FilledTextButton (BouncerContent.kt:1049)");
            }
            BouncerContentKt$$ExternalSyntheticLambda9 bouncerContentKt$$ExternalSyntheticLambda9 = new BouncerContentKt$$ExternalSyntheticLambda9(i3);
            bouncerContentKt$$ExternalSyntheticLambda9.f$0 = str;
            VarHandle.storeStoreFence();
            function02 = function0;
            z2 = z;
            modifier2 = modifier;
            BouncerFilledButton((i2 & 14) | 3072 | ((i2 >> 6) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | (i2 & 896), composerStartRestartGroup, modifier2, function02, ComposableLambdaKt.rememberComposableLambda(-1615563714, true, bouncerContentKt$$ExternalSyntheticLambda9, composerStartRestartGroup, 54), z2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            function02 = function0;
            z2 = z;
            modifier2 = modifier;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            BouncerContentKt$$ExternalSyntheticLambda13 bouncerContentKt$$ExternalSyntheticLambda13 = new BouncerContentKt$$ExternalSyntheticLambda13();
            bouncerContentKt$$ExternalSyntheticLambda13.f$0 = function02;
            bouncerContentKt$$ExternalSyntheticLambda13.f$1 = str;
            bouncerContentKt$$ExternalSyntheticLambda13.f$2 = z2;
            bouncerContentKt$$ExternalSyntheticLambda13.f$3 = modifier2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(bouncerContentKt$$ExternalSyntheticLambda13);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void FoldAware(com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel r28, kotlin.jvm.functions.Function3 r29, kotlin.jvm.functions.Function3 r30, boolean r31, androidx.compose.ui.Modifier r32, androidx.compose.runtime.Composer r33, int r34) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.composable.BouncerContentKt.FoldAware(com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, boolean, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public static final void FoldableScene(ContentScope contentScope, Function3 function3, Function3 function32, boolean z, Modifier modifier, Composer composer, int i) {
        int i2;
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(887376488);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(contentScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function32) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 2048 : 1024;
        }
        int i3 = i2 | 24576;
        if (composerStartRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            modifier2 = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(887376488, i3, -1, "com.android.systemui.bouncer.ui.composable.FoldableScene (BouncerContent.kt:614)");
            }
            float f = ((Resources) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalResources())).getFloat(R.dimen.motion_layout_half_fold_bouncer_height_ratio);
            Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(modifier2, 0.0f, 1, null);
            Arrangement.Vertical top = Arrangement.INSTANCE.getTop();
            Alignment.Companion companion = Alignment.Companion;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion.getStart(), composerStartRestartGroup, 0);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxHeight$default);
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, measurePolicyColumnMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            SceneElements sceneElements = SceneElements.INSTANCE;
            Modifier modifierElement = contentScope.element(modifier2, sceneElements.getAboveFold());
            if (z) {
                modifierElement = modifierElement.then(ColumnScope.weight$default(columnScopeInstance, modifier2, f, false, 2, null));
            }
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion.getTopStart(), false);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierElement);
            Function0 constructor2 = companion2.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM2598constructorimpl2 = Updater.m2598constructorimpl(composerStartRestartGroup);
            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl2, currentCompositionLocalMap2);
            Updater.m2602setimpl(composerM2598constructorimpl2, modifierMaterializeModifier2, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl2, Integer.valueOf(iHashCode2), composerM2598constructorimpl2));
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            function3.invoke(boxScopeInstance, composerStartRestartGroup, Integer.valueOf((i3 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 6));
            composerStartRestartGroup.endNode();
            Modifier modifierWeight$default = ColumnScope.weight$default(columnScopeInstance, contentScope.element(modifier2, sceneElements.getBelowFold()), z ? 1.0f - f : 1.0f, false, 2, null);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(companion.getTopStart(), false);
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default);
            Function0 constructor3 = companion2.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM2598constructorimpl3 = Updater.m2598constructorimpl(composerStartRestartGroup);
            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy2, composerM2598constructorimpl3, currentCompositionLocalMap3);
            Updater.m2602setimpl(composerM2598constructorimpl3, modifierMaterializeModifier3, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl3, Integer.valueOf(iHashCode3), composerM2598constructorimpl3));
            function32.invoke(boxScopeInstance, composerStartRestartGroup, Integer.valueOf(((i3 >> 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 6));
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            BouncerContentKt$$ExternalSyntheticLambda25 bouncerContentKt$$ExternalSyntheticLambda25 = new BouncerContentKt$$ExternalSyntheticLambda25(1);
            bouncerContentKt$$ExternalSyntheticLambda25.f$0 = contentScope;
            bouncerContentKt$$ExternalSyntheticLambda25.f$1 = function3;
            bouncerContentKt$$ExternalSyntheticLambda25.f$2 = function32;
            bouncerContentKt$$ExternalSyntheticLambda25.f$3 = z;
            bouncerContentKt$$ExternalSyntheticLambda25.f$4 = modifier2;
            bouncerContentKt$$ExternalSyntheticLambda25.f$5 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(bouncerContentKt$$ExternalSyntheticLambda25);
        }
    }

    public static final void IconButton(Function0 function0, ImageVector imageVector, String str, Modifier modifier, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1033892066);
        int i2 = i | (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | (composerStartRestartGroup.changed(imageVector) ? 32 : 16) | (composerStartRestartGroup.changed(str) ? 256 : 128) | (composerStartRestartGroup.changed(modifier) ? 2048 : 1024);
        int i3 = 0;
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1033892066, i2, -1, "com.android.systemui.bouncer.ui.composable.IconButton (BouncerContent.kt:1061)");
            }
            BouncerContentKt$$ExternalSyntheticLambda7 bouncerContentKt$$ExternalSyntheticLambda7 = new BouncerContentKt$$ExternalSyntheticLambda7(i3);
            bouncerContentKt$$ExternalSyntheticLambda7.f$0 = imageVector;
            bouncerContentKt$$ExternalSyntheticLambda7.f$1 = str;
            VarHandle.storeStoreFence();
            BouncerOutlinedButton(function0, modifier, ComposableLambdaKt.rememberComposableLambda(622448327, true, bouncerContentKt$$ExternalSyntheticLambda7, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 >> 6) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | (i2 & 14) | 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            BouncerContentKt$$ExternalSyntheticLambda8 bouncerContentKt$$ExternalSyntheticLambda8 = new BouncerContentKt$$ExternalSyntheticLambda8();
            bouncerContentKt$$ExternalSyntheticLambda8.f$0 = function0;
            bouncerContentKt$$ExternalSyntheticLambda8.f$1 = imageVector;
            bouncerContentKt$$ExternalSyntheticLambda8.f$2 = str;
            bouncerContentKt$$ExternalSyntheticLambda8.f$3 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(bouncerContentKt$$ExternalSyntheticLambda8);
        }
    }

    /* renamed from: InputArea-DzVHIIc, reason: not valid java name */
    public static final void m5497InputAreaDzVHIIc(BouncerOverlayContentViewModel bouncerOverlayContentViewModel, float f, boolean z, Modifier modifier, Composer composer, int i) {
        int i2;
        boolean z2;
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1762963520);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(bouncerOverlayContentViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 2048 : 1024;
        }
        int i3 = 0;
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1762963520, i2, -1, "com.android.systemui.bouncer.ui.composable.InputArea (BouncerContent.kt:740)");
            }
            AuthMethodBouncerViewModel authMethodViewModel = bouncerOverlayContentViewModel.getAuthMethodViewModel();
            if (authMethodViewModel instanceof PinBouncerViewModel) {
                composerStartRestartGroup.startReplaceGroup(-1585825309);
                modifier2 = modifier;
                PinBouncerKt.m5507PinPaduFdPcIQ((PinBouncerViewModel) authMethodViewModel, f, modifier2, composerStartRestartGroup, (i2 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | ((i2 >> 3) & 896), 0);
                composerStartRestartGroup.endReplaceGroup();
                z2 = z;
            } else {
                modifier2 = modifier;
                if (authMethodViewModel instanceof PatternBouncerViewModel) {
                    composerStartRestartGroup.startReplaceGroup(-1585596746);
                    z2 = z;
                    PatternBouncerKt.PatternBouncer((PatternBouncerViewModel) authMethodViewModel, z2, modifier2, composerStartRestartGroup, (i2 >> 3) & 1008, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    z2 = z;
                    composerStartRestartGroup.startReplaceGroup(-1990804060);
                    composerStartRestartGroup.endReplaceGroup();
                }
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            z2 = z;
            modifier2 = modifier;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            BouncerContentKt$$ExternalSyntheticLambda27 bouncerContentKt$$ExternalSyntheticLambda27 = new BouncerContentKt$$ExternalSyntheticLambda27(i3);
            bouncerContentKt$$ExternalSyntheticLambda27.f$0 = bouncerOverlayContentViewModel;
            bouncerContentKt$$ExternalSyntheticLambda27.f$1 = f;
            bouncerContentKt$$ExternalSyntheticLambda27.f$2 = z2;
            bouncerContentKt$$ExternalSyntheticLambda27.f$3 = modifier2;
            bouncerContentKt$$ExternalSyntheticLambda27.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(bouncerContentKt$$ExternalSyntheticLambda27);
        }
    }

    public static final void OutputArea(ContentScope contentScope, BouncerOverlayContentViewModel bouncerOverlayContentViewModel, Modifier modifier, Composer composer, int i) {
        int i2;
        ContentScope contentScope2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1946252766);
        int i3 = 4;
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(contentScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(bouncerOverlayContentViewModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1946252766, i2, -1, "com.android.systemui.bouncer.ui.composable.OutputArea (BouncerContent.kt:713)");
            }
            AuthMethodBouncerViewModel authMethodViewModel = bouncerOverlayContentViewModel.getAuthMethodViewModel();
            if (authMethodViewModel instanceof PinBouncerViewModel) {
                composerStartRestartGroup.startReplaceGroup(-2038126315);
                contentScope2 = contentScope;
                PinInputDisplayKt.PinInputDisplay(contentScope2, (PinBouncerViewModel) authMethodViewModel, SysuiTestTagKt.sysuiResTag(modifier, "bouncer_text_entry"), composerStartRestartGroup, i2 & 14, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                contentScope2 = contentScope;
                if (authMethodViewModel instanceof PasswordBouncerViewModel) {
                    composerStartRestartGroup.startReplaceGroup(-2038119947);
                    PasswordBouncerKt.PasswordBouncer(contentScope2, (PasswordBouncerViewModel) authMethodViewModel, SysuiTestTagKt.sysuiResTag(modifier, "bouncer_text_entry"), composerStartRestartGroup, i2 & 14, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-2038114842);
                    composerStartRestartGroup.endReplaceGroup();
                }
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            contentScope2 = contentScope;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            BouncerContentKt$$ExternalSyntheticLambda4 bouncerContentKt$$ExternalSyntheticLambda4 = new BouncerContentKt$$ExternalSyntheticLambda4(i3);
            bouncerContentKt$$ExternalSyntheticLambda4.f$0 = contentScope2;
            bouncerContentKt$$ExternalSyntheticLambda4.f$1 = bouncerOverlayContentViewModel;
            bouncerContentKt$$ExternalSyntheticLambda4.f$2 = modifier;
            bouncerContentKt$$ExternalSyntheticLambda4.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(bouncerContentKt$$ExternalSyntheticLambda4);
        }
    }

    public static final void SplitLayout(ContentScope contentScope, BouncerOverlayContentViewModel bouncerOverlayContentViewModel, Modifier modifier, Composer composer, int i) {
        int i2;
        int i3;
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1628321642);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(contentScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(bouncerOverlayContentViewModel) ? 32 : 16;
        }
        int i4 = i2 | 384;
        if (composerStartRestartGroup.shouldExecute((i4 & 147) != 146, i4 & 1)) {
            modifier2 = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1628321642, i4, -1, "com.android.systemui.bouncer.ui.composable.SplitLayout (BouncerContent.kt:285)");
            }
            Modifier modifierM465paddingVpY3zN4 = PaddingKt.m465paddingVpY3zN4(SizeKt.fillMaxHeight$default(modifier2, 0.0f, 1, null), Dp.m4514constructorimpl(24.0f), bouncerOverlayContentViewModel.getAuthMethodViewModel() instanceof PasswordBouncerViewModel ? Dp.m4514constructorimpl(24.0f) : Dp.m4514constructorimpl(48.0f));
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Horizontal start = arrangement.getStart();
            Alignment.Companion companion = Alignment.Companion;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(start, companion.getTop(), composerStartRestartGroup, 0);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            i3 = 3;
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM465paddingVpY3zN4);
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
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, SizeKt.fillMaxHeight$default(modifier2, 0.0f, 1, null), 1.0f, false, 2, null);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion.getTopStart(), false);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default);
            Function0 constructor2 = companion2.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM2598constructorimpl2 = Updater.m2598constructorimpl(composerStartRestartGroup);
            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl2, currentCompositionLocalMap2);
            Updater.m2602setimpl(composerM2598constructorimpl2, modifierMaterializeModifier2, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl2, Integer.valueOf(iHashCode2), composerM2598constructorimpl2));
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            AuthMethodBouncerViewModel authMethodViewModel = bouncerOverlayContentViewModel.getAuthMethodViewModel();
            if (authMethodViewModel instanceof PinBouncerViewModel) {
                composerStartRestartGroup.startReplaceGroup(1345248457);
                StatusMessage(bouncerOverlayContentViewModel.getMessage(), boxScopeInstance.align(modifier2, companion.getTopCenter()), composerStartRestartGroup, 0, 0);
                OutputArea(contentScope, bouncerOverlayContentViewModel, SysuiTestTagKt.sysuiResTag(boxScopeInstance.align(modifier2, companion.getCenter()), "bouncer_text_entry"), composerStartRestartGroup, i4 & 126);
                ActionArea(bouncerOverlayContentViewModel, PaddingKt.m468paddingqDBjuR0$default(boxScopeInstance.align(modifier2, companion.getBottomCenter()), 0.0f, Dp.m4514constructorimpl(48.0f), 0.0f, 0.0f, 13, null), composerStartRestartGroup, (i4 >> 3) & 14);
                composerStartRestartGroup.endReplaceGroup();
            } else if (authMethodViewModel instanceof PatternBouncerViewModel) {
                composerStartRestartGroup.startReplaceGroup(1345915980);
                StatusMessage(bouncerOverlayContentViewModel.getMessage(), boxScopeInstance.align(modifier2, companion.getTopCenter()), composerStartRestartGroup, 0, 0);
                ActionArea(bouncerOverlayContentViewModel, PaddingKt.m466paddingVpY3zN4$default(boxScopeInstance.align(modifier2, companion.getBottomCenter()), 0.0f, Dp.m4514constructorimpl(48.0f), 1, null), composerStartRestartGroup, (i4 >> 3) & 14);
                composerStartRestartGroup.endReplaceGroup();
            } else if (authMethodViewModel instanceof PasswordBouncerViewModel) {
                composerStartRestartGroup.startReplaceGroup(1346359807);
                ActionArea(bouncerOverlayContentViewModel, boxScopeInstance.align(modifier2, companion.getBottomCenter()), composerStartRestartGroup, (i4 >> 3) & 14);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1706005796);
                composerStartRestartGroup.endReplaceGroup();
            }
            composerStartRestartGroup.endNode();
            Modifier modifierWeight$default2 = RowScope.weight$default(rowScopeInstance, SizeKt.fillMaxHeight$default(modifier2, 0.0f, 1, null), 1.0f, false, 2, null);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(companion.getTopStart(), false);
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default2);
            Function0 constructor3 = companion2.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM2598constructorimpl3 = Updater.m2598constructorimpl(composerStartRestartGroup);
            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy2, composerM2598constructorimpl3, currentCompositionLocalMap3);
            Updater.m2602setimpl(composerM2598constructorimpl3, modifierMaterializeModifier3, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl3, Integer.valueOf(iHashCode3), composerM2598constructorimpl3));
            AuthMethodBouncerViewModel authMethodViewModel2 = bouncerOverlayContentViewModel.getAuthMethodViewModel();
            if ((authMethodViewModel2 instanceof PinBouncerViewModel) || (authMethodViewModel2 instanceof PatternBouncerViewModel)) {
                composerStartRestartGroup.startReplaceGroup(1351815383);
                m5497InputAreaDzVHIIc(bouncerOverlayContentViewModel, Dp.m4514constructorimpl(8.0f), true, boxScopeInstance.align(modifier2, companion.getCenter()), composerStartRestartGroup, ((i4 >> 3) & 14) | 432);
                composerStartRestartGroup.endReplaceGroup();
            } else if (authMethodViewModel2 instanceof PasswordBouncerViewModel) {
                composerStartRestartGroup.startReplaceGroup(1352176688);
                Alignment.Horizontal centerHorizontally = companion.getCenterHorizontally();
                Modifier modifierAlign = boxScopeInstance.align(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), companion.getCenter());
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), centerHorizontally, composerStartRestartGroup, 48);
                int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierAlign);
                Function0 constructor4 = companion2.getConstructor();
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                    throw null;
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor4);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM2598constructorimpl4 = Updater.m2598constructorimpl(composerStartRestartGroup);
                ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl4, measurePolicyColumnMeasurePolicy, composerM2598constructorimpl4, currentCompositionLocalMap4);
                Updater.m2602setimpl(composerM2598constructorimpl4, modifierMaterializeModifier4, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl4, Integer.valueOf(iHashCode4), composerM2598constructorimpl4));
                StatusMessage(bouncerOverlayContentViewModel.getMessage(), null, composerStartRestartGroup, 0, 2);
                OutputArea(contentScope, bouncerOverlayContentViewModel, SysuiTestTagKt.sysuiResTag(PaddingKt.m468paddingqDBjuR0$default(modifier2, 0.0f, Dp.m4514constructorimpl(24.0f), 0.0f, 0.0f, 13, null), "bouncer_text_entry"), composerStartRestartGroup, (i4 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | (i4 & 14) | 384);
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-787646885);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m(composerStartRestartGroup)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            i3 = 3;
            composerStartRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            BouncerContentKt$$ExternalSyntheticLambda4 bouncerContentKt$$ExternalSyntheticLambda4 = new BouncerContentKt$$ExternalSyntheticLambda4(i3);
            bouncerContentKt$$ExternalSyntheticLambda4.f$0 = contentScope;
            bouncerContentKt$$ExternalSyntheticLambda4.f$1 = bouncerOverlayContentViewModel;
            bouncerContentKt$$ExternalSyntheticLambda4.f$2 = modifier2;
            bouncerContentKt$$ExternalSyntheticLambda4.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(bouncerContentKt$$ExternalSyntheticLambda4);
        }
    }

    public static final void StandardLayout(ContentScope contentScope, BouncerOverlayContentViewModel bouncerOverlayContentViewModel, Modifier modifier, Composer composer, int i) {
        int i2;
        BouncerOverlayContentViewModel bouncerOverlayContentViewModel2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1356144407);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(contentScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(bouncerOverlayContentViewModel) ? 32 : 16;
        }
        int i3 = i2 | 384;
        int i4 = 0;
        int i5 = 1;
        if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            Modifier.Companion companion = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1356144407, i3, -1, "com.android.systemui.bouncer.ui.composable.StandardLayout (BouncerContent.kt:214)");
            }
            boolean zIsHeightAtLeastBreakpoint = ((WindowSizeClass) composerStartRestartGroup.consume(WindowSizeClassKt.getLocalWindowSizeClass())).isHeightAtLeastBreakpoint(900);
            boolean z = bouncerOverlayContentViewModel.getAuthMethodViewModel() instanceof PasswordBouncerViewModel;
            BouncerContentKt$$ExternalSyntheticLambda14 bouncerContentKt$$ExternalSyntheticLambda14 = new BouncerContentKt$$ExternalSyntheticLambda14(i4);
            bouncerContentKt$$ExternalSyntheticLambda14.f$0 = bouncerOverlayContentViewModel;
            bouncerContentKt$$ExternalSyntheticLambda14.f$1 = zIsHeightAtLeastBreakpoint;
            bouncerContentKt$$ExternalSyntheticLambda14.f$2 = contentScope;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-352790449, true, bouncerContentKt$$ExternalSyntheticLambda14, composerStartRestartGroup, 54);
            BouncerContentKt$$ExternalSyntheticLambda15 bouncerContentKt$$ExternalSyntheticLambda15 = new BouncerContentKt$$ExternalSyntheticLambda15(i4);
            bouncerContentKt$$ExternalSyntheticLambda15.f$0 = bouncerOverlayContentViewModel;
            VarHandle.storeStoreFence();
            bouncerOverlayContentViewModel2 = bouncerOverlayContentViewModel;
            FoldAware(bouncerOverlayContentViewModel2, composableLambdaRememberComposableLambda, ComposableLambdaKt.rememberComposableLambda(-103512048, true, bouncerContentKt$$ExternalSyntheticLambda15, composerStartRestartGroup, 54), z, companion, composerStartRestartGroup, ((i3 >> 3) & 14) | 432 | ((i3 << 6) & 57344));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier = companion;
        } else {
            bouncerOverlayContentViewModel2 = bouncerOverlayContentViewModel;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            BouncerContentKt$$ExternalSyntheticLambda4 bouncerContentKt$$ExternalSyntheticLambda4 = new BouncerContentKt$$ExternalSyntheticLambda4(i5);
            bouncerContentKt$$ExternalSyntheticLambda4.f$0 = contentScope;
            bouncerContentKt$$ExternalSyntheticLambda4.f$1 = bouncerOverlayContentViewModel2;
            bouncerContentKt$$ExternalSyntheticLambda4.f$2 = modifier;
            bouncerContentKt$$ExternalSyntheticLambda4.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(bouncerContentKt$$ExternalSyntheticLambda4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void StatusMessage(com.android.systemui.bouncer.ui.viewmodel.BouncerMessageViewModel r19, androidx.compose.ui.Modifier r20, androidx.compose.runtime.Composer r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 401
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.composable.BouncerContentKt.StatusMessage(com.android.systemui.bouncer.ui.viewmodel.BouncerMessageViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void TextButton(Function0 function0, String str, Modifier modifier, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1517908572);
        int i2 = i | (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | (composerStartRestartGroup.changed(str) ? 32 : 16) | (composerStartRestartGroup.changed(modifier) ? 256 : 128);
        int i3 = 0;
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1517908572, i2, -1, "com.android.systemui.bouncer.ui.composable.TextButton (BouncerContent.kt:1037)");
            }
            BouncerContentKt$$ExternalSyntheticLambda9 bouncerContentKt$$ExternalSyntheticLambda9 = new BouncerContentKt$$ExternalSyntheticLambda9(i3);
            bouncerContentKt$$ExternalSyntheticLambda9.f$0 = str;
            VarHandle.storeStoreFence();
            BouncerOutlinedButton(function0, modifier, ComposableLambdaKt.rememberComposableLambda(-1721849979, true, bouncerContentKt$$ExternalSyntheticLambda9, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 >> 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | (i2 & 14) | 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            BouncerContentKt$$ExternalSyntheticLambda10 bouncerContentKt$$ExternalSyntheticLambda10 = new BouncerContentKt$$ExternalSyntheticLambda10();
            bouncerContentKt$$ExternalSyntheticLambda10.f$0 = function0;
            bouncerContentKt$$ExternalSyntheticLambda10.f$1 = str;
            bouncerContentKt$$ExternalSyntheticLambda10.f$2 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(bouncerContentKt$$ExternalSyntheticLambda10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void UserSwitcher(com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel r18, androidx.compose.ui.Modifier r19, androidx.compose.runtime.Composer r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.composable.BouncerContentKt.UserSwitcher(com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01a5  */
    /* renamed from: UserSwitcherDropdown-ziNgDLE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m5498UserSwitcherDropdownziNgDLE(com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel r25, float r26, androidx.compose.runtime.Composer r27, int r28) {
        /*
            Method dump skipped, instructions count: 501
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.composable.BouncerContentKt.m5498UserSwitcherDropdownziNgDLE(com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel, float, androidx.compose.runtime.Composer, int):void");
    }

    /* renamed from: UserSwitcherDropdownMenu-6a0pyJM, reason: not valid java name */
    public static final void m5499UserSwitcherDropdownMenu6a0pyJM(boolean z, List list, float f, Function0 function0, Composer composer, int i) {
        int i2;
        Function0 function02;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1559964133);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 2048 : 1024;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1559964133, i2, -1, "com.android.systemui.bouncer.ui.composable.UserSwitcherDropdownMenu (BouncerContent.kt:989)");
            }
            Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            float fM4514constructorimpl = Dp.m4514constructorimpl(0.0f);
            Modifier modifierSysuiResTag = SysuiTestTagKt.sysuiResTag(SizeKt.m509width3ABfNKs(Modifier.Companion, f), "user_list_dropdown");
            RoundedCornerShape roundedCornerShapeM637RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(Dp.m4514constructorimpl(28.0f));
            BouncerContentKt$$ExternalSyntheticLambda48 bouncerContentKt$$ExternalSyntheticLambda48 = new BouncerContentKt$$ExternalSyntheticLambda48();
            bouncerContentKt$$ExternalSyntheticLambda48.f$0 = list;
            bouncerContentKt$$ExternalSyntheticLambda48.f$1 = function0;
            bouncerContentKt$$ExternalSyntheticLambda48.f$2 = context;
            VarHandle.storeStoreFence();
            function02 = function0;
            AndroidMenu_androidKt.m1040DropdownMenuIlH_yew(z, function02, modifierSysuiResTag, (Float.floatToRawIntBits(Dp.m4514constructorimpl(-UserSwitcherDropdownHeight)) & 4294967295L) | (Float.floatToRawIntBits(fM4514constructorimpl) << 32), null, null, roundedCornerShapeM637RoundedCornerShape0680j_4, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(552852544, true, bouncerContentKt$$ExternalSyntheticLambda48, composerStartRestartGroup, 54), composerStartRestartGroup, (i2 & 14) | 3072 | ((i2 >> 6) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT), 48, 1968);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            function02 = function0;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            BouncerContentKt$$ExternalSyntheticLambda27 bouncerContentKt$$ExternalSyntheticLambda27 = new BouncerContentKt$$ExternalSyntheticLambda27(1);
            bouncerContentKt$$ExternalSyntheticLambda27.f$2 = z;
            bouncerContentKt$$ExternalSyntheticLambda27.f$0 = list;
            bouncerContentKt$$ExternalSyntheticLambda27.f$1 = f;
            bouncerContentKt$$ExternalSyntheticLambda27.f$3 = function02;
            bouncerContentKt$$ExternalSyntheticLambda27.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(bouncerContentKt$$ExternalSyntheticLambda27);
        }
    }

    public static final float animatedAlpha(float f) {
        return Math.max(0.0f, (float) (((1.25d / ((float) Math.pow(0.5d, 2.0d))) * ((float) Math.pow(Math.abs(f) - 0.5f, 2.0d))) - 0.25d));
    }
}
