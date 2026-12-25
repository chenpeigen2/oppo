package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import android.graphics.drawable.Drawable;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5;
import androidx.compose.material3.EnterAlwaysScrollBehavior$$ExternalSyntheticLambda0;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.TileMode;
import androidx.compose.ui.graphics.TransformOriginKt;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import com.android.compose.ui.graphics.painter.DrawablePainterKt;
import com.android.systemui.compose.modifiers.SysuiTestTagKt;
import com.android.systemui.qs.panels.ui.viewmodel.AccessibilityUiState;
import com.android.systemui.qs.ui.compose.BorderOnFocusKt;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import platform.test.motion.compose.values.MotionTestValueKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class CommonTileKt {
    private static final String TEST_TAG_LARGE = "qs_tile_large";
    private static final String TEST_TAG_SMALL = "qs_tile_small";
    private static final String TEST_TAG_TILE_ICON = "qs_tile_icon";
    private static final String TEST_TAG_TOGGLE = "qs_tile_toggle_target";

    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v50 */
    public static final void LargeTileContent(String str, String str2, Function1 function1, Drawable drawable, TileColors tileColors, Function0 function0, Modifier modifier, Function0 function02, AccessibilityUiState accessibilityUiState, RoundedCornerShape roundedCornerShape, Function0 function03, Function0 function04, Function0 function05, Composer composer, int i, int i2, int i3) {
        int i4;
        Modifier modifier2;
        Function0 function06;
        int i5;
        int i6;
        int i7;
        int i8;
        String str3;
        String str4;
        Function1 function12;
        TileColors tileColors2;
        AccessibilityUiState accessibilityUiState2;
        RoundedCornerShape roundedCornerShape2;
        Function0 function07;
        Composer composer2;
        Function0 function08;
        Function0 function09;
        Function0 function010;
        Modifier modifier3;
        Function0 function011;
        RoundedCornerShape roundedCornerShapeM637RoundedCornerShape0680j_4;
        Function0 function012;
        Function0 function013;
        int i9;
        RoundedCornerShape roundedCornerShape3;
        Function0 function014;
        Function0 function015;
        AccessibilityUiState accessibilityUiState3;
        Function0 function016;
        CommonTileDefaults commonTileDefaults;
        RoundedCornerShape roundedCornerShape4;
        Function0 function017;
        Function0 function018;
        ?? r5;
        Modifier.Companion companion;
        boolean z;
        Composer composerStartRestartGroup = composer.startRestartGroup(-526646445);
        if ((i & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(drawable) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= composerStartRestartGroup.changed(tileColors) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function0) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        }
        int i10 = i3 & 64;
        if (i10 != 0) {
            i4 |= 1572864;
            modifier2 = modifier;
        } else {
            modifier2 = modifier;
            if ((i & 1572864) == 0) {
                i4 |= composerStartRestartGroup.changed(modifier2) ? ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE : OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE;
            }
        }
        int i11 = i3 & 128;
        if (i11 != 0) {
            i4 |= 12582912;
            function06 = function02;
        } else {
            function06 = function02;
            if ((i & 12582912) == 0) {
                i4 |= composerStartRestartGroup.changedInstance(function06) ? 8388608 : 4194304;
            }
        }
        int i12 = i3 & 256;
        if (i12 != 0) {
            i4 |= 100663296;
        } else if ((i & 100663296) == 0) {
            i4 |= composerStartRestartGroup.changed(accessibilityUiState) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i4 |= ((i3 & 512) == 0 && composerStartRestartGroup.changed(roundedCornerShape)) ? 536870912 : 268435456;
        }
        int i13 = i3 & 1024;
        if (i13 != 0) {
            i6 = i2 | 6;
            i5 = i13;
        } else if ((i2 & 6) == 0) {
            i5 = i13;
            i6 = i2 | (composerStartRestartGroup.changedInstance(function03) ? 4 : 2);
        } else {
            i5 = i13;
            i6 = i2;
        }
        int i14 = i3 & 2048;
        if (i14 != 0) {
            i6 |= 48;
            i7 = i14;
        } else if ((i2 & 48) == 0) {
            i7 = i14;
            i6 |= composerStartRestartGroup.changedInstance(function04) ? 32 : 16;
        } else {
            i7 = i14;
        }
        int i15 = i6;
        int i16 = i3 & 4096;
        if (i16 != 0) {
            i8 = i15 | 384;
        } else {
            int i17 = i15;
            if ((i2 & 384) == 0) {
                i17 |= composerStartRestartGroup.changedInstance(function05) ? 256 : 128;
            }
            i8 = i17;
        }
        if (composerStartRestartGroup.shouldExecute(((i4 & 306783379) == 306783378 && (i8 & 147) == 146) ? false : true, i4 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                modifier3 = i10 != 0 ? Modifier.Companion : modifier2;
                if (i11 != 0) {
                    Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        objRememberedValue = new EnterAlwaysScrollBehavior$$ExternalSyntheticLambda0();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    function011 = (Function0) objRememberedValue;
                } else {
                    function011 = function06;
                }
                AccessibilityUiState accessibilityUiState4 = i12 != 0 ? null : accessibilityUiState;
                if ((i3 & 512) != 0) {
                    roundedCornerShapeM637RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(CommonTileDefaults.INSTANCE.getInactiveIconCornerRadius(composerStartRestartGroup, 6));
                    i4 &= -1879048193;
                } else {
                    roundedCornerShapeM637RoundedCornerShape0680j_4 = roundedCornerShape;
                }
                if (i5 != 0) {
                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                        objRememberedValue2 = new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    function012 = (Function0) objRememberedValue2;
                } else {
                    function012 = function03;
                }
                function013 = i7 != 0 ? null : function04;
                RoundedCornerShape roundedCornerShape5 = roundedCornerShapeM637RoundedCornerShape0680j_4;
                i9 = i4;
                roundedCornerShape3 = roundedCornerShape5;
                function014 = function011;
                function015 = function012;
                accessibilityUiState3 = accessibilityUiState4;
                function016 = i16 != 0 ? null : function05;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i3 & 512) != 0) {
                    i4 &= -1879048193;
                }
                accessibilityUiState3 = accessibilityUiState;
                function016 = function05;
                i9 = i4;
                modifier3 = modifier2;
                function014 = function06;
                roundedCornerShape3 = roundedCornerShape;
                function015 = function03;
                function013 = function04;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-526646445, i9, i8, "com.android.systemui.qs.panels.ui.compose.infinitegrid.LargeTileContent (CommonTile.kt:132)");
            }
            boolean z2 = function013 != null;
            Alignment.Companion companion2 = Alignment.Companion;
            boolean z3 = z2;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(TileKt.tileHorizontalArrangement(), companion2.getCenterVertically(), composerStartRestartGroup, 48);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier3);
            Modifier modifier4 = modifier3;
            ComposeUiNode.Companion companion3 = ComposeUiNode.Companion;
            Function0 function019 = function015;
            Function0 constructor = companion3.getConstructor();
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl, measurePolicyRowMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            CommonTileDefaults commonTileDefaults2 = CommonTileDefaults.INSTANCE;
            String strLongPressLabelSettings = commonTileDefaults2.longPressLabelSettings(composerStartRestartGroup, 6);
            if (function016 == null) {
                strLongPressLabelSettings = null;
            }
            State stateM74animateColorAsStateeuL9pac = SingleValueAnimationKt.m74animateColorAsStateeuL9pac(tileColors.m6461getIconBackground0d7_KjU(), null, "QSTileDualTargetBackgroundColor", null, composerStartRestartGroup, 384, 10);
            String str5 = strLongPressLabelSettings;
            long jM1185getSecondary0d7_KjU = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m1185getSecondary0d7_KjU();
            Modifier.Companion companion4 = Modifier.Companion;
            Modifier modifierM504size3ABfNKs = SizeKt.m504size3ABfNKs(companion4, commonTileDefaults2.getToggleTargetSize(composerStartRestartGroup, 6));
            if (z3) {
                Function0 function020 = function013;
                companion = companion4;
                Modifier modifierClip = ClipKt.clip(BorderOnFocusKt.m6558borderOnFocusTIErZ5U$default(companion4, jM1185getSecondary0d7_KjU, roundedCornerShape3.getTopEnd(), 0.0f, 0.0f, 28), roundedCornerShape3);
                commonTileDefaults = commonTileDefaults2;
                roundedCornerShape4 = roundedCornerShape3;
                CommonTileKt$LargeTileContent$3$1$1 commonTileKt$LargeTileContent$3$1$1 = new CommonTileKt$LargeTileContent$3$1$1(0);
                commonTileKt$LargeTileContent$3$1$1.$animatedBackgroundColor$delegate = stateM74animateColorAsStateeuL9pac;
                VarHandle.storeStoreFence();
                Modifier modifierVerticalSquish = SquishTileKt.verticalSquish(DrawModifierKt.drawBehind(modifierClip, commonTileKt$LargeTileContent$3$1$1), function0);
                function020.getClass();
                Function0 function021 = function016;
                Modifier modifierM164combinedClickablehoGz1lA = ClickableKt.m164combinedClickablehoGz1lA(modifierVerticalSquish, true, (239 & 2) != 0 ? null : null, null, (239 & 8) != 0 ? null : str5, function021, null, (239 & 64) != 0, (239 & 128) != 0 ? null : null, function020);
                function017 = function021;
                function018 = function020;
                if (accessibilityUiState3 != null) {
                    CommonTileKt$LargeTileContent$3$1$1 commonTileKt$LargeTileContent$3$1$12 = new CommonTileKt$LargeTileContent$3$1$1(1);
                    commonTileKt$LargeTileContent$3$1$12.$animatedBackgroundColor$delegate = accessibilityUiState3;
                    VarHandle.storeStoreFence();
                    z = false;
                    modifierM164combinedClickablehoGz1lA = modifierM164combinedClickablehoGz1lA.then(SysuiTestTagKt.sysuiResTag(SemanticsModifierKt.semantics(companion, false, commonTileKt$LargeTileContent$3$1$12), TEST_TAG_TOGGLE));
                } else {
                    z = false;
                }
                modifierM504size3ABfNKs = modifierM504size3ABfNKs.then(modifierM164combinedClickablehoGz1lA);
                r5 = z;
            } else {
                commonTileDefaults = commonTileDefaults2;
                roundedCornerShape4 = roundedCornerShape3;
                function017 = function016;
                function018 = function013;
                r5 = 0;
                companion = companion4;
            }
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), r5);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, r5));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM504size3ABfNKs);
            Function0 constructor2 = companion3.getConstructor();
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl2, currentCompositionLocalMap2);
            Updater.m2602setimpl(composerM2598constructorimpl2, modifierMaterializeModifier2, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl2, Integer.valueOf(iHashCode2), composerM2598constructorimpl2));
            int i18 = i9 >> 6;
            int i19 = i9;
            Modifier.Companion companion5 = companion;
            AccessibilityUiState accessibilityUiState5 = accessibilityUiState3;
            RoundedCornerShape roundedCornerShape6 = roundedCornerShape4;
            m6448SmallTileContent8V94_ZQ(function1, tileColors.m6460getIcon0d7_KjU(), BoxScopeInstance.INSTANCE.align(companion, companion2.getCenter()), new CommonTileKt$$ExternalSyntheticLambda2(0), false, composerStartRestartGroup, i18 & 14, 16);
            function12 = function1;
            composerStartRestartGroup.endNode();
            Modifier modifierM6449bounceScalebnNdC4k = m6449bounceScalebnNdC4k(RowScope.weight$default(rowScopeInstance, companion5, 1.0f, false, 2, null), TransformOriginKt.TransformOrigin(0.0f, 0.5f), function019);
            int i20 = i19 >> 9;
            int i21 = (i18 & 896) | (i19 & 126) | (i20 & 57344) | (i20 & 458752);
            str3 = str;
            str4 = str2;
            tileColors2 = tileColors;
            function08 = function014;
            accessibilityUiState2 = accessibilityUiState5;
            LargeTileLabels(str3, str4, tileColors2, modifierM6449bounceScalebnNdC4k, function08, accessibilityUiState2, composerStartRestartGroup, i21, 0);
            if (drawable != null) {
                composerStartRestartGroup.startReplaceGroup(270662698);
                ImageKt.Image(DrawablePainterKt.rememberDrawablePainter(drawable, composerStartRestartGroup, i20 & 14), (String) null, SizeKt.m491height3ABfNKs(SizeKt.m509width3ABfNKs(companion5, commonTileDefaults.m6444getSideIconWidthD9Ej5fM()), commonTileDefaults.m6443getSideIconHeightD9Ej5fM()), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 440, 120);
            } else {
                composerStartRestartGroup.startReplaceGroup(261694739);
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer2 = composerStartRestartGroup;
            function09 = function018;
            function010 = function017;
            roundedCornerShape2 = roundedCornerShape6;
            function07 = function019;
            modifier2 = modifier4;
        } else {
            str3 = str;
            str4 = str2;
            function12 = function1;
            tileColors2 = tileColors;
            composerStartRestartGroup.skipToGroupEnd();
            accessibilityUiState2 = accessibilityUiState;
            roundedCornerShape2 = roundedCornerShape;
            function07 = function03;
            composer2 = composerStartRestartGroup;
            function08 = function06;
            function09 = function04;
            function010 = function05;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommonTileKt$$ExternalSyntheticLambda3 commonTileKt$$ExternalSyntheticLambda3 = new CommonTileKt$$ExternalSyntheticLambda3();
            commonTileKt$$ExternalSyntheticLambda3.f$0 = str3;
            commonTileKt$$ExternalSyntheticLambda3.f$1 = str4;
            commonTileKt$$ExternalSyntheticLambda3.f$2 = function12;
            commonTileKt$$ExternalSyntheticLambda3.f$3 = drawable;
            commonTileKt$$ExternalSyntheticLambda3.f$4 = tileColors2;
            commonTileKt$$ExternalSyntheticLambda3.f$5 = function0;
            commonTileKt$$ExternalSyntheticLambda3.f$6 = modifier2;
            commonTileKt$$ExternalSyntheticLambda3.f$7 = function08;
            commonTileKt$$ExternalSyntheticLambda3.f$8 = accessibilityUiState2;
            commonTileKt$$ExternalSyntheticLambda3.f$9 = roundedCornerShape2;
            commonTileKt$$ExternalSyntheticLambda3.f$10 = function07;
            commonTileKt$$ExternalSyntheticLambda3.f$11 = function09;
            commonTileKt$$ExternalSyntheticLambda3.f$12 = function010;
            commonTileKt$$ExternalSyntheticLambda3.f$13 = i;
            commonTileKt$$ExternalSyntheticLambda3.f$14 = i2;
            commonTileKt$$ExternalSyntheticLambda3.f$15 = i3;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(commonTileKt$$ExternalSyntheticLambda3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LargeTileLabels(java.lang.String r22, java.lang.String r23, com.android.systemui.qs.panels.ui.compose.infinitegrid.TileColors r24, androidx.compose.ui.Modifier r25, kotlin.jvm.functions.Function0 r26, com.android.systemui.qs.panels.ui.viewmodel.AccessibilityUiState r27, androidx.compose.runtime.Composer r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 593
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.infinitegrid.CommonTileKt.LargeTileLabels(java.lang.String, java.lang.String, com.android.systemui.qs.panels.ui.compose.infinitegrid.TileColors, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, com.android.systemui.qs.panels.ui.viewmodel.AccessibilityUiState, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void NonClippedImage(androidx.compose.ui.graphics.painter.Painter r12, java.lang.String r13, androidx.compose.ui.Modifier r14, androidx.compose.ui.Alignment r15, androidx.compose.ui.layout.ContentScale r16, float r17, androidx.compose.ui.graphics.ColorFilter r18, androidx.compose.runtime.Composer r19, int r20) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.infinitegrid.CommonTileKt.NonClippedImage(androidx.compose.ui.graphics.painter.Painter, java.lang.String, androidx.compose.ui.Modifier, androidx.compose.ui.Alignment, androidx.compose.ui.layout.ContentScale, float, androidx.compose.ui.graphics.ColorFilter, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0124  */
    /* renamed from: SmallTileContent-8V94_ZQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m6448SmallTileContent8V94_ZQ(kotlin.jvm.functions.Function1 r21, long r22, androidx.compose.ui.Modifier r24, kotlin.jvm.functions.Function2 r25, boolean r26, androidx.compose.runtime.Composer r27, int r28, int r29) {
        /*
            Method dump skipped, instructions count: 846
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.infinitegrid.CommonTileKt.m6448SmallTileContent8V94_ZQ(kotlin.jvm.functions.Function1, long, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function2, boolean, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void TileLabel(java.lang.String r17, androidx.compose.ui.graphics.ColorProducer r18, androidx.compose.ui.text.TextStyle r19, androidx.compose.ui.Modifier r20, kotlin.jvm.functions.Function0 r21, androidx.compose.runtime.Composer r22, int r23, int r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.infinitegrid.CommonTileKt.TileLabel(java.lang.String, androidx.compose.ui.graphics.ColorProducer, androidx.compose.ui.text.TextStyle, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):void");
    }

    /* renamed from: bounceScale-bnNdC4k, reason: not valid java name */
    public static final Modifier m6449bounceScalebnNdC4k(Modifier modifier, long j, Function0 function0) {
        CommonTileKt$$ExternalSyntheticLambda0 commonTileKt$$ExternalSyntheticLambda0 = new CommonTileKt$$ExternalSyntheticLambda0(0);
        commonTileKt$$ExternalSyntheticLambda0.f$0 = function0;
        VarHandle.storeStoreFence();
        Modifier modifierMotionTestValues = MotionTestValueKt.motionTestValues(modifier, commonTileKt$$ExternalSyntheticLambda0);
        CommonTileKt$$ExternalSyntheticLambda1 commonTileKt$$ExternalSyntheticLambda1 = new CommonTileKt$$ExternalSyntheticLambda1();
        commonTileKt$$ExternalSyntheticLambda1.f$0 = function0;
        commonTileKt$$ExternalSyntheticLambda1.f$1 = j;
        VarHandle.storeStoreFence();
        return GraphicsLayerModifierKt.graphicsLayer(modifierMotionTestValues, commonTileKt$$ExternalSyntheticLambda1);
    }

    public static final void drawFadedEdge(LayoutNodeDrawScope layoutNodeDrawScope, float f, float f2, List list) {
        float fAbs = Math.abs(f2 - f);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (layoutNodeDrawScope.mo3230getSizeNHjbRc() & 4294967295L));
        DrawScope.m3252drawRectAsUm42w$default(layoutNodeDrawScope, Brush.Companion.m2976horizontalGradient8A3gB4((List<Color>) list, f, f2, TileMode.Companion.m3174getClamp3opZhB0()), (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L), (Float.floatToRawIntBits(fAbs) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), 0.0f, null, null, BlendMode.Companion.m2947getDstIn0nO6VwU(), 56);
    }

    public static final Modifier largeTilePadding(Modifier modifier, boolean z, Composer composer, int i, int i2) {
        float fM6446getTileEndPaddingD9Ej5fM;
        if ((i2 & 1) != 0) {
            z = false;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2088896931, i, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.largeTilePadding (CommonTile.kt:376)");
        }
        CommonTileDefaults commonTileDefaults = CommonTileDefaults.INSTANCE;
        float startPadding = commonTileDefaults.getStartPadding(composer, 6);
        if (z) {
            composer.startReplaceGroup(-1680216879);
            fM6446getTileEndPaddingD9Ej5fM = commonTileDefaults.getDualTargetEndPadding(composer, 6);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-1680216053);
            composer.endReplaceGroup();
            fM6446getTileEndPaddingD9Ej5fM = commonTileDefaults.m6446getTileEndPaddingD9Ej5fM();
        }
        Modifier modifierM468paddingqDBjuR0$default = PaddingKt.m468paddingqDBjuR0$default(modifier, startPadding, 0.0f, fM6446getTileEndPaddingD9Ej5fM, 0.0f, 10, null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return modifierM468paddingqDBjuR0$default;
    }

    public static final Modifier tileTestTag(Modifier modifier, boolean z) {
        return SysuiTestTagKt.sysuiResTag(modifier, z ? TEST_TAG_SMALL : TEST_TAG_LARGE);
    }
}
