package androidx.compose.material3;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material3.internal.AnimatedShapeKt;
import androidx.compose.material3.tokens.MotionSchemeKeyTokens;
import androidx.compose.material3.tokens.SegmentedMenuTokens;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Dp;
import com.android.wm.shell.shared.ShellSharedConstants;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class MenuKt {
    public static final float DropdownMenuGroupDefaultMinHeight;
    public static final float DropdownMenuIconTextPadding;
    public static final float DropdownMenuItemDefaultMaxWidth;
    public static final float DropdownMenuItemDefaultMinWidth;
    public static final float DropdownMenuVerticalPadding;
    private static final String GhostLeadingIconLayoutId = "ghostLeadingIcon";
    private static final String LeadingIconLayoutId = "leadingIcon";
    private static final String TextLayoutId = "text";
    private static final String TrailingIconLayoutId = "trailingIcon";
    public static final float MenuVerticalMargin = Dp.m4514constructorimpl(48.0f);
    public static final float MenuHorizontalMargin = Dp.m4514constructorimpl(8.0f);
    public static final float MenuListItemContainerHeight = Dp.m4514constructorimpl(48.0f);
    public static final float DropdownMenuItemHorizontalPadding = Dp.m4514constructorimpl(12.0f);
    public static final float DropdownMenuGroupVerticalPadding = Dp.m4514constructorimpl(2.0f);
    private static final PaddingValues DropdownMenuSelectableItemPadding = PaddingKt.m460PaddingValuesYgX7TsA$default(Dp.m4514constructorimpl(4.0f), 0.0f, 2);
    private static final PaddingValues DropdownMenuSelectableItemWithSupportTexPadding = PaddingKt.m459PaddingValuesYgX7TsA(Dp.m4514constructorimpl(4.0f), Dp.m4514constructorimpl(2.0f));

    static {
        DropdownMenuIconTextPadding = ((Boolean) PrecisionPointer.getShouldUsePrecisionPointerComponentSizing().getValue()).booleanValue() ? Dp.m4514constructorimpl(12.0f) : Dp.m4514constructorimpl(8.0f);
        DropdownMenuVerticalPadding = Dp.m4514constructorimpl(8.0f);
        DropdownMenuItemDefaultMinWidth = Dp.m4514constructorimpl(112.0f);
        DropdownMenuItemDefaultMaxWidth = Dp.m4514constructorimpl(280.0f);
        DropdownMenuGroupDefaultMinHeight = Dp.m4514constructorimpl(32.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:193:0x03b4  */
    /* renamed from: DropdownMenuContent-Qj0Zi0g, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1504DropdownMenuContentQj0Zi0g(androidx.compose.ui.Modifier r28, androidx.compose.animation.core.MutableTransitionState r29, androidx.compose.runtime.MutableState r30, androidx.compose.foundation.ScrollState r31, androidx.compose.ui.graphics.Shape r32, long r33, float r35, float r36, androidx.compose.foundation.BorderStroke r37, kotlin.jvm.functions.Function3 r38, androidx.compose.runtime.Composer r39, int r40) {
        /*
            Method dump skipped, instructions count: 1104
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.MenuKt.m1504DropdownMenuContentQj0Zi0g(androidx.compose.ui.Modifier, androidx.compose.animation.core.MutableTransitionState, androidx.compose.runtime.MutableState, androidx.compose.foundation.ScrollState, androidx.compose.ui.graphics.Shape, long, float, float, androidx.compose.foundation.BorderStroke, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0115  */
    /* renamed from: DropdownMenuGroup-BfByrIA, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1505DropdownMenuGroupBfByrIA(androidx.compose.material3.MenuGroupShapes r22, androidx.compose.ui.Modifier r23, long r24, float r26, float r27, androidx.compose.foundation.BorderStroke r28, androidx.compose.foundation.layout.PaddingValues r29, androidx.compose.foundation.interaction.MutableInteractionSource r30, kotlin.jvm.functions.Function3 r31, androidx.compose.runtime.Composer r32, int r33, int r34) {
        /*
            Method dump skipped, instructions count: 821
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.MenuKt.m1505DropdownMenuGroupBfByrIA(androidx.compose.material3.MenuGroupShapes, androidx.compose.ui.Modifier, long, float, float, androidx.compose.foundation.BorderStroke, androidx.compose.foundation.layout.PaddingValues, androidx.compose.foundation.interaction.MutableInteractionSource, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:202:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void DropdownMenuItem(boolean r48, kotlin.jvm.functions.Function1 r49, kotlin.jvm.functions.Function2 r50, androidx.compose.material3.MenuItemShapes r51, androidx.compose.ui.Modifier r52, kotlin.jvm.functions.Function2 r53, kotlin.jvm.functions.Function2 r54, kotlin.jvm.functions.Function2 r55, boolean r56, androidx.compose.material3.MenuItemColors r57, androidx.compose.foundation.layout.PaddingValues r58, androidx.compose.foundation.interaction.MutableInteractionSource r59, kotlin.jvm.functions.Function2 r60, androidx.compose.runtime.Composer r61, int r62, int r63, int r64) {
        /*
            Method dump skipped, instructions count: 907
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.MenuKt.DropdownMenuItem(boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, androidx.compose.material3.MenuItemShapes, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, boolean, androidx.compose.material3.MenuItemColors, androidx.compose.foundation.layout.PaddingValues, androidx.compose.foundation.interaction.MutableInteractionSource, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int, int):void");
    }

    public static final void DropdownMenuItemContent(boolean z, Function0 function0, Function2 function2, Modifier modifier, Function2 function22, Function2 function23, Function2 function24, Function2 function25, boolean z2, MenuItemColors menuItemColors, MenuItemShapes menuItemShapes, PaddingValues paddingValues, MutableInteractionSource mutableInteractionSource, Composer composer, int i, int i2) {
        int i3;
        int i4;
        Function0 function02;
        boolean z3;
        Composer composer2;
        MutableInteractionSource mutableInteractionSource2;
        FiniteAnimationSpec finiteAnimationSpec;
        long j;
        State state;
        Composer composerStartRestartGroup = composer.startRestartGroup(931419046);
        if ((i & 6) == 0) {
            i3 = i | (composerStartRestartGroup.changed(z) ? 4 : 2);
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function22) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function23) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        }
        if ((1572864 & i) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function24) ? ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE : OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE;
        }
        if ((12582912 & i) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function25) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i3 |= composerStartRestartGroup.changed(z2) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i3 |= composerStartRestartGroup.changed(menuItemColors) ? 536870912 : 268435456;
        }
        int i5 = i3;
        if ((i2 & 6) == 0) {
            i4 = i2 | (composerStartRestartGroup.changed(menuItemShapes) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(paddingValues) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= composerStartRestartGroup.changed(mutableInteractionSource) ? 256 : 128;
        }
        int i6 = i4;
        if (composerStartRestartGroup.shouldExecute(((i5 & 306783379) == 306783378 && (i6 & 147) == 146) ? false : true, i5 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(931419046, i5, i6, "androidx.compose.material3.DropdownMenuItemContent (Menu.kt:1114)");
            }
            if (mutableInteractionSource == null) {
                composerStartRestartGroup.startReplaceGroup(-1878332427);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableInteractionSource2 = (MutableInteractionSource) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1740523298);
                composerStartRestartGroup.endReplaceGroup();
                mutableInteractionSource2 = mutableInteractionSource;
            }
            MotionSchemeKeyTokens motionSchemeKeyTokens = MotionSchemeKeyTokens.FastSpatial;
            FiniteAnimationSpec finiteAnimationSpecValue = MotionSchemeKt.value(motionSchemeKeyTokens, composerStartRestartGroup, 6);
            MutableInteractionSource mutableInteractionSource3 = mutableInteractionSource2;
            MotionSchemeKeyTokens motionSchemeKeyTokens2 = MotionSchemeKeyTokens.FastEffects;
            FiniteAnimationSpec finiteAnimationSpecValue2 = MotionSchemeKt.value(motionSchemeKeyTokens2, composerStartRestartGroup, 6);
            FiniteAnimationSpec finiteAnimationSpecValue3 = MotionSchemeKt.value(motionSchemeKeyTokens, composerStartRestartGroup, 6);
            FiniteAnimationSpec finiteAnimationSpecValue4 = MotionSchemeKt.value(motionSchemeKeyTokens2, composerStartRestartGroup, 6);
            if (!z2) {
                finiteAnimationSpec = finiteAnimationSpecValue2;
                j = menuItemColors.disabledContainerColor;
            } else if (z) {
                finiteAnimationSpec = finiteAnimationSpecValue2;
                j = menuItemColors.selectedContainerColor;
            } else {
                finiteAnimationSpec = finiteAnimationSpecValue2;
                j = menuItemColors.containerColor;
            }
            State stateM74animateColorAsStateeuL9pac = SingleValueAnimationKt.m74animateColorAsStateeuL9pac(j, finiteAnimationSpecValue4, null, null, composerStartRestartGroup, 0, 12);
            composer2 = composerStartRestartGroup;
            int i7 = (i6 & 14) | ((i5 << 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
            FiniteAnimationSpec finiteAnimationSpec2 = finiteAnimationSpec;
            composer2.startReplaceGroup(1804150103);
            if (ComposerKt.isTraceInProgress()) {
                state = stateM74animateColorAsStateeuL9pac;
                ComposerKt.traceEventStart(1804150103, i7, -1, "androidx.compose.material3.shapeByInteraction (Menu.kt:1414)");
            } else {
                state = stateM74animateColorAsStateeuL9pac;
            }
            Shape selectedShape = z ? menuItemShapes.getSelectedShape() : menuItemShapes.getShape();
            if (getHasRoundedCornerShapes(menuItemShapes)) {
                composer2.startReplaceGroup(215284099);
                composer2.startMovableGroup(-1378528456, composer2.joinKey(menuItemShapes.getShape(), menuItemShapes.getSelectedShape()));
                selectedShape = AnimatedShapeKt.rememberAnimatedShape((RoundedCornerShape) selectedShape, finiteAnimationSpecValue3, composer2, 0);
                composer2.endMovableGroup();
                composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else if (getHasCornerBasedShapes(menuItemShapes)) {
                composer2.startReplaceGroup(215469541);
                composer2.startMovableGroup(-1378522474, composer2.joinKey(menuItemShapes.getShape(), menuItemShapes.getSelectedShape()));
                selectedShape = AnimatedShapeKt.rememberAnimatedShape((CornerBasedShape) selectedShape, finiteAnimationSpecValue3, composer2, 0);
                composer2.endMovableGroup();
                composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer2.startReplaceGroup(215598315);
                composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            composer2.endReplaceGroup();
            boolean z4 = (function23 == null && function24 == null) ? false : true;
            boolean z5 = function25 != null;
            Shape shape = selectedShape;
            Modifier modifierPadding = PaddingKt.padding(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), function22 != null ? DropdownMenuSelectableItemWithSupportTexPadding : DropdownMenuSelectableItemPadding);
            long j2 = ((Color) state.getValue()).value;
            MenuKt$$ExternalSyntheticLambda2 menuKt$$ExternalSyntheticLambda2 = new MenuKt$$ExternalSyntheticLambda2(0);
            menuKt$$ExternalSyntheticLambda2.f$0 = paddingValues;
            menuKt$$ExternalSyntheticLambda2.f$1 = function23;
            menuKt$$ExternalSyntheticLambda2.f$2 = function24;
            menuKt$$ExternalSyntheticLambda2.f$3 = function25;
            menuKt$$ExternalSyntheticLambda2.f$4 = z4;
            menuKt$$ExternalSyntheticLambda2.f$5 = menuItemColors;
            menuKt$$ExternalSyntheticLambda2.f$6 = z2;
            menuKt$$ExternalSyntheticLambda2.f$7 = z;
            menuKt$$ExternalSyntheticLambda2.f$8 = z5;
            menuKt$$ExternalSyntheticLambda2.f$9 = finiteAnimationSpecValue;
            menuKt$$ExternalSyntheticLambda2.f$10 = finiteAnimationSpec2;
            menuKt$$ExternalSyntheticLambda2.f$11 = function22;
            menuKt$$ExternalSyntheticLambda2.f$12 = function2;
            VarHandle.storeStoreFence();
            z3 = z2;
            function02 = function0;
            SurfaceKt.m1639Surfaced85dljk(z, function02, modifierPadding, z3, shape, j2, 0L, 0.0f, 0.0f, (BorderStroke) null, mutableInteractionSource3, ComposableLambdaKt.rememberComposableLambda(532192956, true, menuKt$$ExternalSyntheticLambda2, composer2, 54), composer2, (i5 & 126) | ((i5 >> 15) & 7168), 48, ShellSharedConstants.SMALL_TABLET_MAX_EDGE_DP);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            function02 = function0;
            z3 = z2;
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            MenuKt$$ExternalSyntheticLambda3 menuKt$$ExternalSyntheticLambda3 = new MenuKt$$ExternalSyntheticLambda3();
            menuKt$$ExternalSyntheticLambda3.f$0 = z;
            menuKt$$ExternalSyntheticLambda3.f$1 = function02;
            menuKt$$ExternalSyntheticLambda3.f$2 = function2;
            menuKt$$ExternalSyntheticLambda3.f$3 = modifier;
            menuKt$$ExternalSyntheticLambda3.f$4 = function22;
            menuKt$$ExternalSyntheticLambda3.f$5 = function23;
            menuKt$$ExternalSyntheticLambda3.f$6 = function24;
            menuKt$$ExternalSyntheticLambda3.f$7 = function25;
            menuKt$$ExternalSyntheticLambda3.f$8 = z3;
            menuKt$$ExternalSyntheticLambda3.f$9 = menuItemColors;
            menuKt$$ExternalSyntheticLambda3.f$10 = menuItemShapes;
            menuKt$$ExternalSyntheticLambda3.f$11 = paddingValues;
            menuKt$$ExternalSyntheticLambda3.f$12 = mutableInteractionSource;
            menuKt$$ExternalSyntheticLambda3.f$13 = i;
            menuKt$$ExternalSyntheticLambda3.f$14 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(menuKt$$ExternalSyntheticLambda3);
        }
    }

    public static final void LabelWithSupportingText(int i, Composer composer, Modifier modifier, Function2 function2, Function2 function22) {
        Composer composerStartRestartGroup = composer.startRestartGroup(888023637);
        int i2 = 2;
        int i3 = i | (composerStartRestartGroup.changedInstance(function2) ? 4 : 2) | (composerStartRestartGroup.changedInstance(function22) ? 256 : 128);
        if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(888023637, i3, -1, "androidx.compose.material3.LabelWithSupportingText (Menu.kt:1400)");
            }
            int i4 = i3 >> 3;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyColumnMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            TextKt.ProvideTextStyle(materialTheme.getTypography(composerStartRestartGroup, 6).getLabelLarge(), function22, composerStartRestartGroup, i4 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
            TextKt.ProvideTextStyle(materialTheme.getTypography(composerStartRestartGroup, 6).getBodyMedium(), function2, composerStartRestartGroup, (i3 << 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            MenuKt$$ExternalSyntheticLambda0 menuKt$$ExternalSyntheticLambda0 = new MenuKt$$ExternalSyntheticLambda0(i2);
            menuKt$$ExternalSyntheticLambda0.f$1 = function2;
            menuKt$$ExternalSyntheticLambda0.f$0 = modifier;
            menuKt$$ExternalSyntheticLambda0.f$2 = function22;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(menuKt$$ExternalSyntheticLambda0);
        }
    }

    public static final void WrappedLeadingIcon(Function3 function3, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1482876964);
        if (composerStartRestartGroup.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1482876964, i, -1, "androidx.compose.material3.WrappedLeadingIcon (Menu.kt:1462)");
            }
            Modifier modifierM468paddingqDBjuR0$default = PaddingKt.m468paddingqDBjuR0$default(SizeKt.m490defaultMinSizeVpY3zN4$default(Modifier.Companion, SegmentedMenuTokens.INSTANCE.m2416getItemLeadingIconSizeD9Ej5fM(), 0.0f, 2), 0.0f, 0.0f, DropdownMenuIconTextPadding, 0.0f, 11, null);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM468paddingqDBjuR0$default);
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
            MenuKt$$ExternalSyntheticLambda19 menuKt$$ExternalSyntheticLambda19 = new MenuKt$$ExternalSyntheticLambda19(3);
            menuKt$$ExternalSyntheticLambda19.f$0 = function3;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(menuKt$$ExternalSyntheticLambda19);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long calculateTransformOrigin(androidx.compose.ui.unit.IntRect r5, androidx.compose.ui.unit.IntRect r6) {
        /*
            int r0 = r6.getLeft()
            int r1 = r5.getRight()
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 0
            if (r0 < r1) goto Lf
        Ld:
            r0 = r3
            goto L49
        Lf:
            int r0 = r6.getRight()
            int r1 = r5.getLeft()
            if (r0 > r1) goto L1b
            r0 = r2
            goto L49
        L1b:
            int r0 = r6.getWidth()
            if (r0 != 0) goto L22
            goto Ld
        L22:
            int r0 = r5.getLeft()
            int r1 = r6.getLeft()
            int r0 = java.lang.Math.max(r0, r1)
            int r1 = r5.getRight()
            int r4 = r6.getRight()
            int r1 = java.lang.Math.min(r1, r4)
            int r1 = r1 + r0
            int r1 = r1 / 2
            int r0 = r6.getLeft()
            int r1 = r1 - r0
            float r0 = (float) r1
            int r1 = r6.getWidth()
            float r1 = (float) r1
            float r0 = r0 / r1
        L49:
            int r1 = r6.getTop()
            int r4 = r5.getBottom()
            if (r1 < r4) goto L55
        L53:
            r2 = r3
            goto L8f
        L55:
            int r1 = r6.getBottom()
            int r4 = r5.getTop()
            if (r1 > r4) goto L60
            goto L8f
        L60:
            int r1 = r6.getHeight()
            if (r1 != 0) goto L67
            goto L53
        L67:
            int r1 = r5.getTop()
            int r2 = r6.getTop()
            int r1 = java.lang.Math.max(r1, r2)
            int r5 = r5.getBottom()
            int r2 = r6.getBottom()
            int r5 = java.lang.Math.min(r5, r2)
            int r5 = r5 + r1
            int r5 = r5 / 2
            int r1 = r6.getTop()
            int r5 = r5 - r1
            float r5 = (float) r5
            int r6 = r6.getHeight()
            float r6 = (float) r6
            float r2 = r5 / r6
        L8f:
            long r5 = androidx.compose.ui.graphics.TransformOriginKt.TransformOrigin(r0, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.MenuKt.calculateTransformOrigin(androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect):long");
    }

    public static final float getDropdownMenuGroupDefaultMinHeight() {
        return DropdownMenuGroupDefaultMinHeight;
    }

    public static final float getDropdownMenuGroupVerticalPadding() {
        return DropdownMenuGroupVerticalPadding;
    }

    public static final float getDropdownMenuItemDefaultMaxWidth() {
        return DropdownMenuItemDefaultMaxWidth;
    }

    public static final float getDropdownMenuItemDefaultMinWidth() {
        return DropdownMenuItemDefaultMinWidth;
    }

    public static final float getDropdownMenuItemHorizontalPadding() {
        return DropdownMenuItemHorizontalPadding;
    }

    public static final float getDropdownMenuVerticalPadding() {
        return DropdownMenuVerticalPadding;
    }

    public static final boolean getHasCornerBasedShapes(MenuItemShapes menuItemShapes) {
        return (menuItemShapes.getShape() instanceof CornerBasedShape) && (menuItemShapes.getSelectedShape() instanceof CornerBasedShape);
    }

    public static final boolean getHasRoundedCornerShapes(MenuItemShapes menuItemShapes) {
        return (menuItemShapes.getShape() instanceof RoundedCornerShape) && (menuItemShapes.getSelectedShape() instanceof RoundedCornerShape);
    }

    public static final float getMenuHorizontalMargin() {
        return MenuHorizontalMargin;
    }

    public static final float getMenuVerticalMargin() {
        return MenuVerticalMargin;
    }

    public static final boolean getHasCornerBasedShapes(MenuGroupShapes menuGroupShapes) {
        return (menuGroupShapes.getShape() instanceof CornerBasedShape) && (menuGroupShapes.getInactiveShape() instanceof CornerBasedShape);
    }

    public static final boolean getHasRoundedCornerShapes(MenuGroupShapes menuGroupShapes) {
        return (menuGroupShapes.getShape() instanceof RoundedCornerShape) && (menuGroupShapes.getInactiveShape() instanceof RoundedCornerShape);
    }

    public static final void DropdownMenuItemContent(Function2 function2, Function0 function0, Modifier modifier, Function2 function22, Function2 function23, boolean z, MenuItemColors menuItemColors, PaddingValues paddingValues, MutableInteractionSource mutableInteractionSource, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1325192924);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function22) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function23) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(menuItemColors) ? ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE : OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(paddingValues) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(mutableInteractionSource) ? 67108864 : 33554432;
        }
        if (composerStartRestartGroup.shouldExecute((38347923 & i2) != 38347922, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1325192924, i2, -1, "androidx.compose.material3.DropdownMenuItemContent (Menu.kt:1295)");
            }
            Modifier modifierPadding = PaddingKt.padding(SizeKt.m508sizeInqDBjuR0$default(SizeKt.fillMaxWidth$default(ClickableKt.m159clickableO2vRcR0$default(modifier, mutableInteractionSource, RippleKt.m1556rippleH2RKhps$default(0.0f, 6, 0L, true), z, null, null, function0, 24), 0.0f, 1, null), DropdownMenuItemDefaultMinWidth, MenuListItemContainerHeight, DropdownMenuItemDefaultMaxWidth, 0.0f, 8), paddingValues);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.Companion.getCenterVertically(), composerStartRestartGroup, 48);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierPadding);
            ComposeUiNode.Companion companion = ComposeUiNode.Companion;
            Function0 constructor = companion.getConstructor();
            if (composerStartRestartGroup.getApplier() != null) {
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composerStartRestartGroup);
                ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyRowMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
                Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getLabelLarge();
                MenuKt$$ExternalSyntheticLambda7 menuKt$$ExternalSyntheticLambda7 = new MenuKt$$ExternalSyntheticLambda7();
                menuKt$$ExternalSyntheticLambda7.f$0 = function22;
                menuKt$$ExternalSyntheticLambda7.f$1 = menuItemColors;
                menuKt$$ExternalSyntheticLambda7.f$2 = z;
                menuKt$$ExternalSyntheticLambda7.f$3 = function23;
                menuKt$$ExternalSyntheticLambda7.f$4 = rowScopeInstance;
                menuKt$$ExternalSyntheticLambda7.f$5 = function2;
                VarHandle.storeStoreFence();
                TextKt.ProvideTextStyle(labelLarge, ComposableLambdaKt.rememberComposableLambda(865999929, true, menuKt$$ExternalSyntheticLambda7, composerStartRestartGroup, 54), composerStartRestartGroup, 48);
                composerStartRestartGroup.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                ComposablesKt.invalidApplier();
                throw null;
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            MenuKt$$ExternalSyntheticLambda8 menuKt$$ExternalSyntheticLambda8 = new MenuKt$$ExternalSyntheticLambda8();
            menuKt$$ExternalSyntheticLambda8.f$0 = function2;
            menuKt$$ExternalSyntheticLambda8.f$1 = function0;
            menuKt$$ExternalSyntheticLambda8.f$2 = modifier;
            menuKt$$ExternalSyntheticLambda8.f$3 = function22;
            menuKt$$ExternalSyntheticLambda8.f$4 = function23;
            menuKt$$ExternalSyntheticLambda8.f$5 = z;
            menuKt$$ExternalSyntheticLambda8.f$6 = menuItemColors;
            menuKt$$ExternalSyntheticLambda8.f$7 = paddingValues;
            menuKt$$ExternalSyntheticLambda8.f$8 = mutableInteractionSource;
            menuKt$$ExternalSyntheticLambda8.f$9 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(menuKt$$ExternalSyntheticLambda8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void DropdownMenuItem(kotlin.jvm.functions.Function0 r23, kotlin.jvm.functions.Function2 r24, androidx.compose.ui.graphics.Shape r25, androidx.compose.ui.Modifier r26, kotlin.jvm.functions.Function2 r27, kotlin.jvm.functions.Function2 r28, boolean r29, androidx.compose.material3.MenuItemColors r30, androidx.compose.foundation.layout.PaddingValues r31, androidx.compose.foundation.interaction.MutableInteractionSource r32, kotlin.jvm.functions.Function2 r33, androidx.compose.runtime.Composer r34, int r35, int r36, int r37) {
        /*
            Method dump skipped, instructions count: 655
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.MenuKt.DropdownMenuItem(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, androidx.compose.ui.graphics.Shape, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, boolean, androidx.compose.material3.MenuItemColors, androidx.compose.foundation.layout.PaddingValues, androidx.compose.foundation.interaction.MutableInteractionSource, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:189:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void DropdownMenuItem(boolean r46, kotlin.jvm.functions.Function0 r47, kotlin.jvm.functions.Function2 r48, androidx.compose.material3.MenuItemShapes r49, androidx.compose.ui.Modifier r50, kotlin.jvm.functions.Function2 r51, kotlin.jvm.functions.Function2 r52, kotlin.jvm.functions.Function2 r53, boolean r54, androidx.compose.material3.MenuItemColors r55, androidx.compose.foundation.layout.PaddingValues r56, androidx.compose.foundation.interaction.MutableInteractionSource r57, kotlin.jvm.functions.Function2 r58, androidx.compose.runtime.Composer r59, int r60, int r61, int r62) {
        /*
            Method dump skipped, instructions count: 850
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.MenuKt.DropdownMenuItem(boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, androidx.compose.material3.MenuItemShapes, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, boolean, androidx.compose.material3.MenuItemColors, androidx.compose.foundation.layout.PaddingValues, androidx.compose.foundation.interaction.MutableInteractionSource, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int, int):void");
    }
}
