package androidx.compose.material3;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.material3.tokens.MotionTokens;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.PlatformTextInputInterceptor;
import androidx.compose.ui.platform.PlatformTextInputModifierNodeKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntRectKt;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import java.lang.invoke.VarHandle;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SearchBarKt {
    private static final CubicBezierEasing AnimationEnterEasing;
    private static final FiniteAnimationSpec AnimationEnterFloatSpec;
    private static final FiniteAnimationSpec AnimationEnterSizeSpec;
    private static final CubicBezierEasing AnimationExitEasing;
    private static final FiniteAnimationSpec AnimationExitFloatSpec;
    private static final FiniteAnimationSpec AnimationExitSizeSpec;
    private static final FiniteAnimationSpec AnimationForContentFadeInSpec;
    private static final FiniteAnimationSpec AnimationForContentFadeOutSpec;
    private static final FiniteAnimationSpec AnimationPredictiveBackExitFloatSpec;
    public static final float AppBarWithSearchHorizontalPadding;
    public static final float AppBarWithSearchVerticalPadding;
    private static final EnterTransition DockedEnterTransition;
    private static final ExitTransition DockedExitTransition;
    public static final float DockedExpandedTableMinHeight;
    public static final float FullScreenExpandedHorizontalPadding;
    private static final String LayoutIdInputField = "InputField";
    private static final String LayoutIdSearchContent = "Content";
    private static final String LayoutIdSurface = "Surface";
    public static final float SearchBarAsTopBarPadding;
    public static final float SearchBarCornerRadius;
    public static final float SearchBarIconOffsetX;
    public static final float SearchBarMaxWidth;
    public static final float SearchBarMinWidth;
    public static final float SearchBarPredictiveBackMaxOffsetY;
    public static final float SearchBarPredictiveBackMinMargin;
    public static final float SearchBarVerticalPadding;
    private static final TextFieldColors UnspecifiedTextFieldColors;

    public static Unit $r8$lambda$RRWTkxIQV637w66aoScpWhzDSsY(Function2 function2, boolean z, SearchBarColors searchBarColors, Function3 function3, Composer composer, int i) throws Throwable {
        int i2 = 1;
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(401953073, i, -1, "androidx.compose.material3.DockedSearchBar.<anonymous> (SearchBar.kt:1060)");
            }
            Modifier.Companion companion = Modifier.Companion;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer, 0);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
            ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
            Function0 constructor = companion2.getConstructor();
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, measurePolicyColumnMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            function2.invoke(composer, 0);
            EnterTransition enterTransition = DockedEnterTransition;
            ExitTransition exitTransition = DockedExitTransition;
            SearchBarKt$$ExternalSyntheticLambda39 searchBarKt$$ExternalSyntheticLambda39 = new SearchBarKt$$ExternalSyntheticLambda39(i2);
            searchBarKt$$ExternalSyntheticLambda39.f$0 = searchBarColors;
            searchBarKt$$ExternalSyntheticLambda39.f$1 = function3;
            VarHandle.storeStoreFence();
            AnimatedVisibilityKt.AnimatedVisibility(columnScopeInstance, z, (Modifier) null, enterTransition, exitTransition, (String) null, ComposableLambdaKt.rememberComposableLambda(-1224554113, true, searchBarKt$$ExternalSyntheticLambda39, composer, 54), composer, 1600518, 18);
            composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static {
        Color.Companion companion = Color.Companion;
        UnspecifiedTextFieldColors = new TextFieldColors(companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), new TextSelectionColors(companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU()), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU());
        SearchBarAsTopBarPadding = Dp.m4514constructorimpl(8.0f);
        AppBarWithSearchHorizontalPadding = Dp.m4514constructorimpl(4.0f);
        AppBarWithSearchVerticalPadding = Dp.m4514constructorimpl(4.0f);
        SearchBarCornerRadius = Dp.m4514constructorimpl(SearchBarDefaults.INSTANCE.m1570getInputFieldHeightD9Ej5fM() / 2.0f);
        FullScreenExpandedHorizontalPadding = Dp.m4514constructorimpl(8.0f);
        DockedExpandedTableMinHeight = Dp.m4514constructorimpl(240.0f);
        SearchBarMinWidth = Dp.m4514constructorimpl(360.0f);
        SearchBarMaxWidth = Dp.m4514constructorimpl(720.0f);
        SearchBarVerticalPadding = Dp.m4514constructorimpl(8.0f);
        SearchBarIconOffsetX = Dp.m4514constructorimpl(4.0f);
        SearchBarPredictiveBackMinMargin = Dp.m4514constructorimpl(8.0f);
        SearchBarPredictiveBackMaxOffsetY = Dp.m4514constructorimpl(24.0f);
        MotionTokens motionTokens = MotionTokens.INSTANCE;
        CubicBezierEasing easingEmphasizedDecelerateCubicBezier = motionTokens.getEasingEmphasizedDecelerateCubicBezier();
        AnimationEnterEasing = easingEmphasizedDecelerateCubicBezier;
        CubicBezierEasing cubicBezierEasing = new CubicBezierEasing(0.0f, 1.0f, 0.0f, 1.0f);
        AnimationExitEasing = cubicBezierEasing;
        TweenSpec tweenSpecTween = AnimationSpecKt.tween(600, 100, easingEmphasizedDecelerateCubicBezier);
        AnimationEnterFloatSpec = tweenSpecTween;
        TweenSpec tweenSpecTween2 = AnimationSpecKt.tween(350, 100, cubicBezierEasing);
        AnimationExitFloatSpec = tweenSpecTween2;
        AnimationPredictiveBackExitFloatSpec = AnimationSpecKt.tween$default(350, 0, cubicBezierEasing, 2);
        TweenSpec tweenSpecTween3 = AnimationSpecKt.tween(600, 100, easingEmphasizedDecelerateCubicBezier);
        AnimationEnterSizeSpec = tweenSpecTween3;
        TweenSpec tweenSpecTween4 = AnimationSpecKt.tween(350, 100, cubicBezierEasing);
        AnimationExitSizeSpec = tweenSpecTween4;
        DockedEnterTransition = EnterExitTransitionKt.fadeIn$default(tweenSpecTween, 2).plus(EnterExitTransitionKt.expandVertically$default(tweenSpecTween3, null, null, 14));
        DockedExitTransition = EnterExitTransitionKt.fadeOut$default(tweenSpecTween2, 2).plus(EnterExitTransitionKt.shrinkVertically$default(tweenSpecTween4, null, null, 14));
        AnimationForContentFadeInSpec = AnimationSpecKt.tween(100, 50, motionTokens.getEasingStandardAccelerateCubicBezier());
        AnimationForContentFadeOutSpec = AnimationSpecKt.tween$default(100, 0, motionTokens.getEasingStandardDecelerateCubicBezier(), 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:257:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010d  */
    /* renamed from: AppBarWithSearch-ii5sN6A, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1574AppBarWithSearchii5sN6A(androidx.compose.material3.SearchBarState r36, kotlin.jvm.functions.Function2 r37, androidx.compose.ui.Modifier r38, kotlin.jvm.functions.Function2 r39, kotlin.jvm.functions.Function3 r40, androidx.compose.ui.graphics.Shape r41, androidx.compose.material3.AppBarWithSearchColors r42, float r43, float r44, androidx.compose.foundation.layout.PaddingValues r45, androidx.compose.foundation.layout.WindowInsets r46, androidx.compose.material3.SearchBarScrollBehavior r47, androidx.compose.runtime.Composer r48, int r49, int r50, int r51) {
        /*
            Method dump skipped, instructions count: 1158
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SearchBarKt.m1574AppBarWithSearchii5sN6A(androidx.compose.material3.SearchBarState, kotlin.jvm.functions.Function2, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3, androidx.compose.ui.graphics.Shape, androidx.compose.material3.AppBarWithSearchColors, float, float, androidx.compose.foundation.layout.PaddingValues, androidx.compose.foundation.layout.WindowInsets, androidx.compose.material3.SearchBarScrollBehavior, androidx.compose.runtime.Composer, int, int, int):void");
    }

    public static final void DetectClickFromInteractionSource(InteractionSource interactionSource, Function0 function0, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-652650823);
        int i2 = i | (composerStartRestartGroup.changed(interactionSource) ? 4 : 2) | (composerStartRestartGroup.changedInstance(function0) ? 32 : 16);
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-652650823, i2, -1, "androidx.compose.material3.DetectClickFromInteractionSource (SearchBar.kt:3669)");
            }
            int i3 = i2 & 14;
            boolean z = (i3 == 4) | ((i2 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) == 32);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new SearchBarKt$DetectClickFromInteractionSource$1$1(interactionSource, function0, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            EffectsKt.LaunchedEffect(interactionSource, (Function2) objRememberedValue, composerStartRestartGroup, i3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SearchBarKt$$ExternalSyntheticLambda43 searchBarKt$$ExternalSyntheticLambda43 = new SearchBarKt$$ExternalSyntheticLambda43(0);
            searchBarKt$$ExternalSyntheticLambda43.f$0 = interactionSource;
            searchBarKt$$ExternalSyntheticLambda43.f$1 = function0;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(searchBarKt$$ExternalSyntheticLambda43);
        }
    }

    public static final void DisableSoftKeyboard(Function2 function2, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(627989674);
        int i2 = 0;
        if (composerStartRestartGroup.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(627989674, i, -1, "androidx.compose.material3.DisableSoftKeyboard (SearchBar.kt:3653)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = SearchBarKt$DisableSoftKeyboard$1$1.INSTANCE;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            PlatformTextInputModifierNodeKt.InterceptPlatformTextInput((PlatformTextInputInterceptor) objRememberedValue, function2, composerStartRestartGroup, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SearchBarKt$$ExternalSyntheticLambda49 searchBarKt$$ExternalSyntheticLambda49 = new SearchBarKt$$ExternalSyntheticLambda49(i2);
            searchBarKt$$ExternalSyntheticLambda49.f$0 = function2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(searchBarKt$$ExternalSyntheticLambda49);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00fb  */
    /* renamed from: DockedSearchBar-EQC0FA8, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1575DockedSearchBarEQC0FA8(kotlin.jvm.functions.Function2 r24, boolean r25, kotlin.jvm.functions.Function1 r26, androidx.compose.ui.Modifier r27, androidx.compose.ui.graphics.Shape r28, androidx.compose.material3.SearchBarColors r29, float r30, float r31, kotlin.jvm.functions.Function3 r32, androidx.compose.runtime.Composer r33, int r34, int r35) {
        /*
            Method dump skipped, instructions count: 637
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SearchBarKt.m1575DockedSearchBarEQC0FA8(kotlin.jvm.functions.Function2, boolean, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.ui.graphics.Shape, androidx.compose.material3.SearchBarColors, float, float, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:217:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x011f  */
    @kotlin.Deprecated
    /* renamed from: DockedSearchBar-eWTbjVg, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1576DockedSearchBareWTbjVg(java.lang.String r35, kotlin.jvm.functions.Function1 r36, kotlin.jvm.functions.Function1 r37, boolean r38, kotlin.jvm.functions.Function1 r39, androidx.compose.ui.Modifier r40, boolean r41, kotlin.jvm.functions.Function2 r42, kotlin.jvm.functions.Function2 r43, kotlin.jvm.functions.Function2 r44, androidx.compose.ui.graphics.Shape r45, androidx.compose.material3.SearchBarColors r46, float r47, float r48, androidx.compose.foundation.interaction.MutableInteractionSource r49, kotlin.jvm.functions.Function3 r50, androidx.compose.runtime.Composer r51, int r52, int r53, int r54) {
        /*
            Method dump skipped, instructions count: 923
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SearchBarKt.m1576DockedSearchBareWTbjVg(java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, boolean, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.ui.graphics.Shape, androidx.compose.material3.SearchBarColors, float, float, androidx.compose.foundation.interaction.MutableInteractionSource, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* renamed from: DockedSearchBarLayout-gLs90yA, reason: not valid java name */
    public static final void m1577DockedSearchBarLayoutgLs90yA(SearchBarState searchBarState, Function2 function2, Modifier modifier, Shape shape, Shape shape2, Dp dp, SearchBarColors searchBarColors, float f, float f2, Function3 function3, Composer composer, int i) {
        SearchBarState searchBarState2 = searchBarState;
        Modifier modifier2 = modifier;
        Composer composerStartRestartGroup = composer.startRestartGroup(1524613774);
        int i2 = (composerStartRestartGroup.changed(searchBarState2) ? 4 : 2) | i | (composerStartRestartGroup.changed(modifier2) ? 256 : 128) | (composerStartRestartGroup.changed(shape) ? 2048 : 1024);
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(shape2) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(dp) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        }
        int i3 = i2 | (composerStartRestartGroup.changed(searchBarColors) ? ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE : OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE) | (composerStartRestartGroup.changed(f) ? 8388608 : 4194304) | (composerStartRestartGroup.changed(f2) ? 67108864 : 33554432) | (composerStartRestartGroup.changedInstance(function3) ? 536870912 : 268435456);
        if (composerStartRestartGroup.shouldExecute((306783379 & i3) != 306783378, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1524613774, i3, -1, "androidx.compose.material3.DockedSearchBarLayout (SearchBar.kt:3267)");
            }
            Shape rectangleShape = shape2 != null ? RectangleShapeKt.getRectangleShape() : shape;
            SearchBarKt$$ExternalSyntheticLambda56 searchBarKt$$ExternalSyntheticLambda56 = new SearchBarKt$$ExternalSyntheticLambda56();
            searchBarKt$$ExternalSyntheticLambda56.f$0 = shape2;
            searchBarKt$$ExternalSyntheticLambda56.f$1 = searchBarColors;
            searchBarKt$$ExternalSyntheticLambda56.f$2 = shape;
            searchBarKt$$ExternalSyntheticLambda56.f$3 = function2;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1590967320, true, searchBarKt$$ExternalSyntheticLambda56, composerStartRestartGroup, 54);
            SearchBarColors searchBarColorsM1562copyjxsXWHM = shape2 != null ? searchBarColors.m1562copyjxsXWHM(Color.Companion.m3027getTransparent0d7_KjU(), searchBarColors.dividerColor, searchBarColors.inputFieldColors) : searchBarColors;
            boolean z = dp != null;
            SearchBarKt$$ExternalSyntheticLambda57 searchBarKt$$ExternalSyntheticLambda57 = new SearchBarKt$$ExternalSyntheticLambda57();
            searchBarKt$$ExternalSyntheticLambda57.f$0 = shape2;
            searchBarKt$$ExternalSyntheticLambda57.f$1 = searchBarState2;
            searchBarKt$$ExternalSyntheticLambda57.f$2 = dp;
            searchBarKt$$ExternalSyntheticLambda57.f$3 = searchBarColors;
            searchBarKt$$ExternalSyntheticLambda57.f$4 = function3;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-1966576354, true, searchBarKt$$ExternalSyntheticLambda57, composerStartRestartGroup, 54);
            int i4 = i3 << 3;
            int i5 = i3 >> 6;
            int i6 = (i4 & 7168) | (i4 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 100663680 | (458752 & i5) | (i5 & 3670016);
            searchBarState2 = searchBarState;
            modifier2 = modifier;
            m1578DockedSearchBarLayoutImpl1tP8Re8(rectangleShape, searchBarState2, composableLambdaRememberComposableLambda, modifier2, searchBarColorsM1562copyjxsXWHM, f, f2, z, composableLambdaRememberComposableLambda2, composerStartRestartGroup, i6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SearchBarKt$$ExternalSyntheticLambda58 searchBarKt$$ExternalSyntheticLambda58 = new SearchBarKt$$ExternalSyntheticLambda58();
            searchBarKt$$ExternalSyntheticLambda58.f$0 = searchBarState2;
            searchBarKt$$ExternalSyntheticLambda58.f$1 = function2;
            searchBarKt$$ExternalSyntheticLambda58.f$2 = modifier2;
            searchBarKt$$ExternalSyntheticLambda58.f$3 = shape;
            searchBarKt$$ExternalSyntheticLambda58.f$4 = shape2;
            searchBarKt$$ExternalSyntheticLambda58.f$5 = dp;
            searchBarKt$$ExternalSyntheticLambda58.f$6 = searchBarColors;
            searchBarKt$$ExternalSyntheticLambda58.f$7 = f;
            searchBarKt$$ExternalSyntheticLambda58.f$8 = f2;
            searchBarKt$$ExternalSyntheticLambda58.f$9 = function3;
            searchBarKt$$ExternalSyntheticLambda58.f$10 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(searchBarKt$$ExternalSyntheticLambda58);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x010e  */
    /* renamed from: DockedSearchBarLayoutImpl-1tP8Re8, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1578DockedSearchBarLayoutImpl1tP8Re8(androidx.compose.ui.graphics.Shape r18, androidx.compose.material3.SearchBarState r19, kotlin.jvm.functions.Function2 r20, androidx.compose.ui.Modifier r21, androidx.compose.material3.SearchBarColors r22, float r23, float r24, boolean r25, kotlin.jvm.functions.Function2 r26, androidx.compose.runtime.Composer r27, int r28) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SearchBarKt.m1578DockedSearchBarLayoutImpl1tP8Re8(androidx.compose.ui.graphics.Shape, androidx.compose.material3.SearchBarState, kotlin.jvm.functions.Function2, androidx.compose.ui.Modifier, androidx.compose.material3.SearchBarColors, float, float, boolean, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0101  */
    /* renamed from: ExpandedDockedSearchBar-qKj4JfE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1579ExpandedDockedSearchBarqKj4JfE(androidx.compose.material3.SearchBarState r24, kotlin.jvm.functions.Function2 r25, androidx.compose.ui.Modifier r26, androidx.compose.ui.graphics.Shape r27, androidx.compose.material3.SearchBarColors r28, float r29, float r30, androidx.compose.ui.window.PopupProperties r31, kotlin.jvm.functions.Function3 r32, androidx.compose.runtime.Composer r33, int r34, int r35) {
        /*
            Method dump skipped, instructions count: 560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SearchBarKt.m1579ExpandedDockedSearchBarqKj4JfE(androidx.compose.material3.SearchBarState, kotlin.jvm.functions.Function2, androidx.compose.ui.Modifier, androidx.compose.ui.graphics.Shape, androidx.compose.material3.SearchBarColors, float, float, androidx.compose.ui.window.PopupProperties, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00f3  */
    /* renamed from: ExpandedDockedSearchBarImpl-FNF3uiM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1580ExpandedDockedSearchBarImplFNF3uiM(androidx.compose.material3.SearchBarState r16, androidx.compose.ui.window.PopupProperties r17, long r18, kotlin.jvm.functions.Function3 r20, androidx.compose.runtime.Composer r21, int r22) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SearchBarKt.m1580ExpandedDockedSearchBarImplFNF3uiM(androidx.compose.material3.SearchBarState, androidx.compose.ui.window.PopupProperties, long, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:193:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010d  */
    /* renamed from: ExpandedDockedSearchBarWithGap-AX2PdCw, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1581ExpandedDockedSearchBarWithGapAX2PdCw(androidx.compose.material3.SearchBarState r28, kotlin.jvm.functions.Function2 r29, androidx.compose.ui.Modifier r30, androidx.compose.ui.graphics.Shape r31, androidx.compose.ui.graphics.Shape r32, float r33, long r34, androidx.compose.material3.SearchBarColors r36, float r37, float r38, androidx.compose.ui.window.PopupProperties r39, kotlin.jvm.functions.Function3 r40, androidx.compose.runtime.Composer r41, int r42, int r43, int r44) {
        /*
            Method dump skipped, instructions count: 787
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SearchBarKt.m1581ExpandedDockedSearchBarWithGapAX2PdCw(androidx.compose.material3.SearchBarState, kotlin.jvm.functions.Function2, androidx.compose.ui.Modifier, androidx.compose.ui.graphics.Shape, androidx.compose.ui.graphics.Shape, float, long, androidx.compose.material3.SearchBarColors, float, float, androidx.compose.ui.window.PopupProperties, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0101  */
    /* renamed from: ExpandedFullScreenContainedSearchBar-_UtchM0, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1582ExpandedFullScreenContainedSearchBar_UtchM0(androidx.compose.material3.SearchBarState r21, kotlin.jvm.functions.Function2 r22, androidx.compose.ui.Modifier r23, androidx.compose.ui.graphics.Shape r24, androidx.compose.material3.SearchBarColors r25, float r26, float r27, kotlin.jvm.functions.Function2 r28, androidx.compose.ui.window.DialogProperties r29, kotlin.jvm.functions.Function3 r30, androidx.compose.runtime.Composer r31, int r32, int r33) {
        /*
            Method dump skipped, instructions count: 576
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SearchBarKt.m1582ExpandedFullScreenContainedSearchBar_UtchM0(androidx.compose.material3.SearchBarState, kotlin.jvm.functions.Function2, androidx.compose.ui.Modifier, androidx.compose.ui.graphics.Shape, androidx.compose.material3.SearchBarColors, float, float, kotlin.jvm.functions.Function2, androidx.compose.ui.window.DialogProperties, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:159:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00ff  */
    /* JADX WARN: Type inference failed for: r5v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* renamed from: ExpandedFullScreenSearchBar-_UtchM0, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1583ExpandedFullScreenSearchBar_UtchM0(androidx.compose.material3.SearchBarState r24, kotlin.jvm.functions.Function2 r25, androidx.compose.ui.Modifier r26, androidx.compose.ui.graphics.Shape r27, androidx.compose.material3.SearchBarColors r28, float r29, float r30, kotlin.jvm.functions.Function2 r31, androidx.compose.ui.window.DialogProperties r32, kotlin.jvm.functions.Function3 r33, androidx.compose.runtime.Composer r34, int r35, int r36) {
        /*
            Method dump skipped, instructions count: 607
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SearchBarKt.m1583ExpandedFullScreenSearchBar_UtchM0(androidx.compose.material3.SearchBarState, kotlin.jvm.functions.Function2, androidx.compose.ui.Modifier, androidx.compose.ui.graphics.Shape, androidx.compose.material3.SearchBarColors, float, float, kotlin.jvm.functions.Function2, androidx.compose.ui.window.DialogProperties, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ExpandedFullScreenSearchBarImpl(androidx.compose.material3.SearchBarState r11, androidx.compose.ui.window.DialogProperties r12, kotlin.jvm.functions.Function4 r13, androidx.compose.runtime.Composer r14, int r15) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SearchBarKt.ExpandedFullScreenSearchBarImpl(androidx.compose.material3.SearchBarState, androidx.compose.ui.window.DialogProperties, kotlin.jvm.functions.Function4, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0285  */
    /* renamed from: FullScreenSearchBarLayout-BXK5RNM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1584FullScreenSearchBarLayoutBXK5RNM(androidx.compose.material3.SearchBarState r29, androidx.compose.material3.internal.PredictiveBackState r30, kotlin.jvm.functions.Function2 r31, androidx.compose.foundation.layout.PaddingValues r32, androidx.compose.ui.Modifier r33, androidx.compose.ui.graphics.Shape r34, androidx.compose.material3.SearchBarColors r35, float r36, float r37, androidx.compose.foundation.layout.WindowInsets r38, boolean r39, kotlin.jvm.functions.Function3 r40, androidx.compose.runtime.Composer r41, int r42, int r43) {
        /*
            Method dump skipped, instructions count: 1140
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SearchBarKt.m1584FullScreenSearchBarLayoutBXK5RNM(androidx.compose.material3.SearchBarState, androidx.compose.material3.internal.PredictiveBackState, kotlin.jvm.functions.Function2, androidx.compose.foundation.layout.PaddingValues, androidx.compose.ui.Modifier, androidx.compose.ui.graphics.Shape, androidx.compose.material3.SearchBarColors, float, float, androidx.compose.foundation.layout.WindowInsets, boolean, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:233:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0123  */
    @kotlin.Deprecated
    /* renamed from: SearchBar-WuY5d9Q, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1585SearchBarWuY5d9Q(java.lang.String r36, kotlin.jvm.functions.Function1 r37, kotlin.jvm.functions.Function1 r38, boolean r39, kotlin.jvm.functions.Function1 r40, androidx.compose.ui.Modifier r41, boolean r42, kotlin.jvm.functions.Function2 r43, kotlin.jvm.functions.Function2 r44, kotlin.jvm.functions.Function2 r45, androidx.compose.ui.graphics.Shape r46, androidx.compose.material3.SearchBarColors r47, float r48, float r49, androidx.compose.foundation.layout.WindowInsets r50, androidx.compose.foundation.interaction.MutableInteractionSource r51, kotlin.jvm.functions.Function3 r52, androidx.compose.runtime.Composer r53, int r54, int r55, int r56) {
        /*
            Method dump skipped, instructions count: 1000
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SearchBarKt.m1585SearchBarWuY5d9Q(java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, boolean, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.ui.graphics.Shape, androidx.compose.material3.SearchBarColors, float, float, androidx.compose.foundation.layout.WindowInsets, androidx.compose.foundation.interaction.MutableInteractionSource, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:193:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0112  */
    /* renamed from: SearchBar-Y92LkZI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1586SearchBarY92LkZI(kotlin.jvm.functions.Function2 r26, boolean r27, kotlin.jvm.functions.Function1 r28, androidx.compose.ui.Modifier r29, androidx.compose.ui.graphics.Shape r30, androidx.compose.material3.SearchBarColors r31, float r32, float r33, androidx.compose.foundation.layout.WindowInsets r34, kotlin.jvm.functions.Function3 r35, androidx.compose.runtime.Composer r36, int r37, int r38) {
        /*
            Method dump skipped, instructions count: 877
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SearchBarKt.m1586SearchBarY92LkZI(kotlin.jvm.functions.Function2, boolean, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.ui.graphics.Shape, androidx.compose.material3.SearchBarColors, float, float, androidx.compose.foundation.layout.WindowInsets, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cd  */
    /* renamed from: SearchBar-nbWgWpA, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1587SearchBarnbWgWpA(androidx.compose.material3.SearchBarState r22, kotlin.jvm.functions.Function2 r23, androidx.compose.ui.Modifier r24, androidx.compose.ui.graphics.Shape r25, androidx.compose.material3.SearchBarColors r26, float r27, float r28, androidx.compose.runtime.Composer r29, int r30, int r31) {
        /*
            Method dump skipped, instructions count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SearchBarKt.m1587SearchBarnbWgWpA(androidx.compose.material3.SearchBarState, kotlin.jvm.functions.Function2, androidx.compose.ui.Modifier, androidx.compose.ui.graphics.Shape, androidx.compose.material3.SearchBarColors, float, float, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:199:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0111  */
    /* renamed from: SearchBarImpl-j1jLAyQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1588SearchBarImplj1jLAyQ(androidx.compose.animation.core.Animatable r28, androidx.compose.runtime.MutableFloatState r29, androidx.compose.runtime.MutableState r30, androidx.compose.runtime.MutableState r31, androidx.compose.ui.Modifier r32, kotlin.jvm.functions.Function2 r33, androidx.compose.ui.graphics.Shape r34, androidx.compose.material3.SearchBarColors r35, float r36, float r37, androidx.compose.foundation.layout.WindowInsets r38, kotlin.jvm.functions.Function3 r39, androidx.compose.runtime.Composer r40, int r41, int r42, int r43) {
        /*
            Method dump skipped, instructions count: 934
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SearchBarKt.m1588SearchBarImplj1jLAyQ(androidx.compose.animation.core.Animatable, androidx.compose.runtime.MutableFloatState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function2, androidx.compose.ui.graphics.Shape, androidx.compose.material3.SearchBarColors, float, float, androidx.compose.foundation.layout.WindowInsets, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SearchBarLayout(androidx.compose.animation.core.Animatable r24, androidx.compose.runtime.MutableFloatState r25, androidx.compose.runtime.MutableState r26, androidx.compose.runtime.MutableState r27, androidx.compose.ui.Modifier r28, androidx.compose.foundation.layout.WindowInsets r29, kotlin.jvm.functions.Function2 r30, kotlin.jvm.functions.Function2 r31, kotlin.jvm.functions.Function2 r32, androidx.compose.runtime.Composer r33, int r34) {
        /*
            Method dump skipped, instructions count: 827
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SearchBarKt.SearchBarLayout(androidx.compose.animation.core.Animatable, androidx.compose.runtime.MutableFloatState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.ui.Modifier, androidx.compose.foundation.layout.WindowInsets, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0107  */
    @kotlin.Deprecated
    /* renamed from: TopSearchBar-qKj4JfE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1589TopSearchBarqKj4JfE(androidx.compose.material3.SearchBarState r25, kotlin.jvm.functions.Function2 r26, androidx.compose.ui.Modifier r27, androidx.compose.ui.graphics.Shape r28, androidx.compose.material3.SearchBarColors r29, float r30, float r31, androidx.compose.foundation.layout.WindowInsets r32, androidx.compose.material3.SearchBarScrollBehavior r33, androidx.compose.runtime.Composer r34, int r35, int r36) {
        /*
            Method dump skipped, instructions count: 642
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SearchBarKt.m1589TopSearchBarqKj4JfE(androidx.compose.material3.SearchBarState, kotlin.jvm.functions.Function2, androidx.compose.ui.Modifier, androidx.compose.ui.graphics.Shape, androidx.compose.material3.SearchBarColors, float, float, androidx.compose.foundation.layout.WindowInsets, androidx.compose.material3.SearchBarScrollBehavior, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final long appBarContainerColor(AppBarWithSearchColors appBarWithSearchColors, float f) {
        return ULong.m10838equalsimpl0(appBarWithSearchColors.m1062getScrolledAppBarContainerColor0d7_KjU(), Color.Companion.m3028getUnspecified0d7_KjU()) ? appBarWithSearchColors.m1060getAppBarContainerColor0d7_KjU() : ColorKt.m3038lerpjxsXWHM(appBarWithSearchColors.m1060getAppBarContainerColor0d7_KjU(), appBarWithSearchColors.m1062getScrolledAppBarContainerColor0d7_KjU(), EasingKt.getFastOutLinearInEasing().transform(f));
    }

    public static final float getAppBarWithSearchVerticalPadding() {
        return AppBarWithSearchVerticalPadding;
    }

    public static final IntRect getCollapsedBounds(SearchBarState searchBarState) {
        IntRect intRectM4571IntRectVbeCjmY;
        LayoutCoordinates collapsedCoords = searchBarState.getCollapsedCoords();
        if (collapsedCoords != null) {
            if (!collapsedCoords.isAttached$1()) {
                collapsedCoords = null;
            }
            if (collapsedCoords != null && (intRectM4571IntRectVbeCjmY = IntRectKt.m4571IntRectVbeCjmY(IntOffsetKt.m4556roundk4lQ0M(LayoutCoordinatesKt.positionInWindow(collapsedCoords)), collapsedCoords.mo3828getSizeYbymL2g())) != null) {
                return intRectM4571IntRectVbeCjmY;
            }
        }
        return IntRect.Companion.getZero();
    }

    public static final float getDockedExpandedTableMinHeight() {
        return DockedExpandedTableMinHeight;
    }

    public static final float getSearchBarAsTopBarPadding() {
        return SearchBarAsTopBarPadding;
    }

    private static /* synthetic */ void getSearchBarCornerRadius$annotations() {
    }

    public static final float getSearchBarMaxWidth() {
        return SearchBarMaxWidth;
    }

    public static final float getSearchBarMinWidth() {
        return SearchBarMinWidth;
    }

    public static final float getSearchBarVerticalPadding() {
        return SearchBarVerticalPadding;
    }

    public static final boolean isExpanded(SearchBarState searchBarState) {
        return searchBarState.getCurrentValue() == SearchBarValue.Expanded;
    }

    public static final float overlappedFraction(SearchBarScrollBehavior searchBarScrollBehavior) {
        if (searchBarScrollBehavior.getScrollOffsetLimit() == 0.0f) {
            return 0.0f;
        }
        return 1.0f - (RangesKt___RangesKt.coerceIn(searchBarScrollBehavior.getScrollOffsetLimit() - searchBarScrollBehavior.getContentOffset(), searchBarScrollBehavior.getScrollOffsetLimit(), 0.0f) / searchBarScrollBehavior.getScrollOffsetLimit());
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.material3.SearchBarState rememberContainedSearchBarState(androidx.compose.material3.SearchBarValue r6, androidx.compose.animation.core.AnimationSpec r7, androidx.compose.animation.core.AnimationSpec r8, androidx.compose.animation.core.AnimationSpec r9, androidx.compose.animation.core.AnimationSpec r10, androidx.compose.runtime.Composer r11, int r12, int r13) {
        /*
            r0 = r13 & 1
            if (r0 == 0) goto L6
            androidx.compose.material3.SearchBarValue r6 = androidx.compose.material3.SearchBarValue.Collapsed
        L6:
            r0 = r13 & 2
            r1 = 6
            if (r0 == 0) goto L11
            androidx.compose.material3.tokens.MotionSchemeKeyTokens r7 = androidx.compose.material3.tokens.MotionSchemeKeyTokens.FastSpatial
            androidx.compose.animation.core.FiniteAnimationSpec r7 = androidx.compose.material3.MotionSchemeKt.value(r7, r11, r1)
        L11:
            r0 = r13 & 4
            if (r0 == 0) goto L1b
            androidx.compose.material3.tokens.MotionSchemeKeyTokens r8 = androidx.compose.material3.tokens.MotionSchemeKeyTokens.FastSpatial
            androidx.compose.animation.core.FiniteAnimationSpec r8 = androidx.compose.material3.MotionSchemeKt.value(r8, r11, r1)
        L1b:
            r0 = r13 & 8
            if (r0 == 0) goto L21
            androidx.compose.animation.core.FiniteAnimationSpec r9 = androidx.compose.material3.SearchBarKt.AnimationForContentFadeInSpec
        L21:
            r13 = r13 & 16
            if (r13 == 0) goto L27
            androidx.compose.animation.core.FiniteAnimationSpec r10 = androidx.compose.material3.SearchBarKt.AnimationForContentFadeOutSpec
        L27:
            boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r13 == 0) goto L36
            r13 = -1
            java.lang.String r0 = "androidx.compose.material3.rememberContainedSearchBarState (SearchBar.kt:1341)"
            r2 = -2036707626(0xffffffff869a4ed6, float:-5.80442E-35)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r12, r13, r0)
        L36:
            java.lang.Object[] r13 = new java.lang.Object[]{r6, r7, r8, r9, r10}
            androidx.compose.material3.SearchBarState$Companion r0 = androidx.compose.material3.SearchBarState.Companion
            androidx.compose.runtime.saveable.Saver r0 = r0.Saver(r7, r8, r9, r10)
            r2 = r12 & 14
            r2 = r2 ^ r1
            r3 = 0
            r4 = 4
            r5 = 1
            if (r2 <= r4) goto L52
            int r2 = r6.ordinal()
            boolean r2 = r11.changed(r2)
            if (r2 != 0) goto L55
        L52:
            r12 = r12 & r1
            if (r12 != r4) goto L57
        L55:
            r12 = r5
            goto L58
        L57:
            r12 = r3
        L58:
            boolean r1 = r11.changedInstance(r7)
            r12 = r12 | r1
            boolean r1 = r11.changedInstance(r8)
            r12 = r12 | r1
            boolean r1 = r11.changedInstance(r9)
            r12 = r12 | r1
            boolean r1 = r11.changedInstance(r10)
            r12 = r12 | r1
            java.lang.Object r1 = r11.rememberedValue()
            if (r12 != 0) goto L7a
            androidx.compose.runtime.Composer$Companion r12 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r12 = r12.getEmpty()
            if (r1 != r12) goto L8f
        L7a:
            androidx.compose.material3.SearchBarKt$$ExternalSyntheticLambda17 r1 = new androidx.compose.material3.SearchBarKt$$ExternalSyntheticLambda17
            r1.<init>(r5)
            r1.f$0 = r6
            r1.f$1 = r7
            r1.f$2 = r8
            r1.f$3 = r9
            r1.f$4 = r10
            java.lang.invoke.VarHandle.storeStoreFence()
            r11.updateRememberedValue(r1)
        L8f:
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            java.lang.Object r6 = androidx.compose.runtime.saveable.RememberSaveableKt.m2701rememberSaveable(r13, r0, r1, r11, r3)
            androidx.compose.material3.SearchBarState r6 = (androidx.compose.material3.SearchBarState) r6
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto La0
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        La0:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SearchBarKt.rememberContainedSearchBarState(androidx.compose.material3.SearchBarValue, androidx.compose.animation.core.AnimationSpec, androidx.compose.animation.core.AnimationSpec, androidx.compose.animation.core.AnimationSpec, androidx.compose.animation.core.AnimationSpec, androidx.compose.runtime.Composer, int, int):androidx.compose.material3.SearchBarState");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.material3.SearchBarState rememberSearchBarState(androidx.compose.material3.SearchBarValue r5, androidx.compose.animation.core.AnimationSpec r6, androidx.compose.animation.core.AnimationSpec r7, androidx.compose.runtime.Composer r8, int r9, int r10) {
        /*
            r0 = r10 & 1
            if (r0 == 0) goto L6
            androidx.compose.material3.SearchBarValue r5 = androidx.compose.material3.SearchBarValue.Collapsed
        L6:
            r0 = r10 & 2
            r1 = 6
            if (r0 == 0) goto L11
            androidx.compose.material3.tokens.MotionSchemeKeyTokens r6 = androidx.compose.material3.tokens.MotionSchemeKeyTokens.SlowSpatial
            androidx.compose.animation.core.FiniteAnimationSpec r6 = androidx.compose.material3.MotionSchemeKt.value(r6, r8, r1)
        L11:
            r0 = 4
            r10 = r10 & r0
            if (r10 == 0) goto L1b
            androidx.compose.material3.tokens.MotionSchemeKeyTokens r7 = androidx.compose.material3.tokens.MotionSchemeKeyTokens.DefaultSpatial
            androidx.compose.animation.core.FiniteAnimationSpec r7 = androidx.compose.material3.MotionSchemeKt.value(r7, r8, r1)
        L1b:
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L2a
            r10 = -1
            java.lang.String r2 = "androidx.compose.material3.rememberSearchBarState (SearchBar.kt:1302)"
            r3 = -546016819(0xffffffffdf7471cd, float:-1.7614085E19)
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r9, r10, r2)
        L2a:
            java.lang.Object[] r10 = new java.lang.Object[]{r5, r6, r7}
            androidx.compose.material3.SearchBarState$Companion r2 = androidx.compose.material3.SearchBarState.Companion
            androidx.compose.runtime.saveable.Saver r2 = r2.Saver(r6, r7)
            r3 = r9 & 14
            r3 = r3 ^ r1
            r4 = 0
            if (r3 <= r0) goto L44
            int r3 = r5.ordinal()
            boolean r3 = r8.changed(r3)
            if (r3 != 0) goto L47
        L44:
            r9 = r9 & r1
            if (r9 != r0) goto L49
        L47:
            r9 = 1
            goto L4a
        L49:
            r9 = r4
        L4a:
            boolean r0 = r8.changedInstance(r6)
            r9 = r9 | r0
            boolean r0 = r8.changedInstance(r7)
            r9 = r9 | r0
            java.lang.Object r0 = r8.rememberedValue()
            if (r9 != 0) goto L62
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r0 != r9) goto L73
        L62:
            androidx.compose.material3.SearchBarKt$$ExternalSyntheticLambda6 r0 = new androidx.compose.material3.SearchBarKt$$ExternalSyntheticLambda6
            r0.<init>()
            r0.f$0 = r5
            r0.f$1 = r6
            r0.f$2 = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            r8.updateRememberedValue(r0)
        L73:
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            java.lang.Object r5 = androidx.compose.runtime.saveable.RememberSaveableKt.m2701rememberSaveable(r10, r2, r0, r8, r4)
            androidx.compose.material3.SearchBarState r5 = (androidx.compose.material3.SearchBarState) r5
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L84
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L84:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SearchBarKt.rememberSearchBarState(androidx.compose.material3.SearchBarValue, androidx.compose.animation.core.AnimationSpec, androidx.compose.animation.core.AnimationSpec, androidx.compose.runtime.Composer, int, int):androidx.compose.material3.SearchBarState");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.material3.SearchBarState rememberWithGapSearchBarState(androidx.compose.material3.SearchBarValue r5, androidx.compose.animation.core.AnimationSpec r6, androidx.compose.animation.core.AnimationSpec r7, androidx.compose.animation.core.AnimationSpec r8, androidx.compose.animation.core.AnimationSpec r9, androidx.compose.runtime.Composer r10, int r11, int r12) {
        /*
            r0 = r12 & 1
            if (r0 == 0) goto L6
            androidx.compose.material3.SearchBarValue r5 = androidx.compose.material3.SearchBarValue.Collapsed
        L6:
            r0 = r12 & 2
            r1 = 6
            if (r0 == 0) goto L11
            androidx.compose.material3.tokens.MotionSchemeKeyTokens r6 = androidx.compose.material3.tokens.MotionSchemeKeyTokens.DefaultSpatial
            androidx.compose.animation.core.FiniteAnimationSpec r6 = androidx.compose.material3.MotionSchemeKt.value(r6, r10, r1)
        L11:
            r0 = r12 & 4
            if (r0 == 0) goto L1b
            androidx.compose.material3.tokens.MotionSchemeKeyTokens r7 = androidx.compose.material3.tokens.MotionSchemeKeyTokens.FastSpatial
            androidx.compose.animation.core.FiniteAnimationSpec r7 = androidx.compose.material3.MotionSchemeKt.value(r7, r10, r1)
        L1b:
            r0 = r12 & 8
            if (r0 == 0) goto L21
            androidx.compose.animation.core.FiniteAnimationSpec r8 = androidx.compose.material3.SearchBarKt.AnimationForContentFadeInSpec
        L21:
            r12 = r12 & 16
            if (r12 == 0) goto L27
            androidx.compose.animation.core.FiniteAnimationSpec r9 = androidx.compose.material3.SearchBarKt.AnimationForContentFadeOutSpec
        L27:
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L36
            r12 = -1
            java.lang.String r0 = "androidx.compose.material3.rememberWithGapSearchBarState (SearchBar.kt:1386)"
            r2 = 521793017(0x1f19edf9, float:3.2595857E-20)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r11, r12, r0)
        L36:
            java.lang.Object[] r12 = new java.lang.Object[]{r5, r6, r7, r8, r9}
            androidx.compose.material3.SearchBarState$Companion r0 = androidx.compose.material3.SearchBarState.Companion
            androidx.compose.runtime.saveable.Saver r0 = r0.Saver(r6, r7, r8, r9)
            r2 = r11 & 14
            r2 = r2 ^ r1
            r3 = 0
            r4 = 4
            if (r2 <= r4) goto L51
            int r2 = r5.ordinal()
            boolean r2 = r10.changed(r2)
            if (r2 != 0) goto L54
        L51:
            r11 = r11 & r1
            if (r11 != r4) goto L56
        L54:
            r11 = 1
            goto L57
        L56:
            r11 = r3
        L57:
            boolean r1 = r10.changedInstance(r6)
            r11 = r11 | r1
            boolean r1 = r10.changedInstance(r7)
            r11 = r11 | r1
            boolean r1 = r10.changedInstance(r8)
            r11 = r11 | r1
            boolean r1 = r10.changedInstance(r9)
            r11 = r11 | r1
            java.lang.Object r1 = r10.rememberedValue()
            if (r11 != 0) goto L79
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r1 != r11) goto L8e
        L79:
            androidx.compose.material3.SearchBarKt$$ExternalSyntheticLambda17 r1 = new androidx.compose.material3.SearchBarKt$$ExternalSyntheticLambda17
            r1.<init>(r3)
            r1.f$0 = r5
            r1.f$1 = r6
            r1.f$2 = r7
            r1.f$3 = r8
            r1.f$4 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.updateRememberedValue(r1)
        L8e:
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            java.lang.Object r5 = androidx.compose.runtime.saveable.RememberSaveableKt.m2701rememberSaveable(r12, r0, r1, r10, r3)
            androidx.compose.material3.SearchBarState r5 = (androidx.compose.material3.SearchBarState) r5
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L9f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L9f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SearchBarKt.rememberWithGapSearchBarState(androidx.compose.material3.SearchBarValue, androidx.compose.animation.core.AnimationSpec, androidx.compose.animation.core.AnimationSpec, androidx.compose.animation.core.AnimationSpec, androidx.compose.animation.core.AnimationSpec, androidx.compose.runtime.Composer, int, int):androidx.compose.material3.SearchBarState");
    }

    public static final long searchBarContainerColor(AppBarWithSearchColors appBarWithSearchColors, float f) {
        return ULong.m10838equalsimpl0(appBarWithSearchColors.m1063getScrolledSearchBarContainerColor0d7_KjU(), Color.Companion.m3028getUnspecified0d7_KjU()) ? appBarWithSearchColors.getSearchBarColors().m1563getContainerColor0d7_KjU() : ColorKt.m3038lerpjxsXWHM(appBarWithSearchColors.getSearchBarColors().m1563getContainerColor0d7_KjU(), appBarWithSearchColors.m1063getScrolledSearchBarContainerColor0d7_KjU(), EasingKt.getFastOutLinearInEasing().transform(f));
    }
}
