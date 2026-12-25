package com.android.compose.animation;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;
import android.view.ViewParent;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.OutlineKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathOperation;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.unit.Density;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.animation.TransitionSource;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ExpandableKt {
    /* renamed from: AnimatedContentInOverlay-vzil-yM, reason: not valid java name */
    public static final void m4850AnimatedContentInOverlayvzilyM(Expandable expandable, Function0 function0, long j, ViewGroupOverlay viewGroupOverlay, ExpandableControllerImpl expandableControllerImpl, Function3 function3, View view, Function1 function1, Density density, Composer composer, int i) {
        int i2;
        Composer composer2;
        boolean z;
        Object obj;
        Composer composer3;
        Object obj2;
        Function1 function12 = function1;
        Composer composerStartRestartGroup = composer.startRestartGroup(-166835168);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(expandable) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(viewGroupOverlay) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(expandableControllerImpl) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(view) ? ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE : OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function12) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(density) ? 67108864 : 33554432;
        }
        if (composerStartRestartGroup.shouldExecute((38347923 & i2) != 38347922, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-166835168, i2, -1, "com.android.compose.animation.AnimatedContentInOverlay (Expandable.kt:624)");
            }
            CompositionContext compositionContextRememberCompositionContext = ComposablesKt.rememberCompositionContext(composerStartRestartGroup, 0);
            Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            int i3 = i2;
            boolean zChanged = composerStartRestartGroup.changed(context) | ((i2 & 234881024) == 67108864);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
                Modifier modifierM498requiredSize6HolHcs = SizeKt.m498requiredSize6HolHcs(Modifier.Companion, density.mo237toDpSizekrfVVM(j));
                ExpandableKt$$ExternalSyntheticLambda9 expandableKt$$ExternalSyntheticLambda9 = new ExpandableKt$$ExternalSyntheticLambda9();
                expandableKt$$ExternalSyntheticLambda9.f$0 = expandableControllerImpl;
                expandableKt$$ExternalSyntheticLambda9.f$1 = fIntBitsToFloat;
                expandableKt$$ExternalSyntheticLambda9.f$2 = fIntBitsToFloat2;
                VarHandle.storeStoreFence();
                Modifier modifierDrawWithContent = DrawModifierKt.drawWithContent(modifierM498requiredSize6HolHcs, expandableKt$$ExternalSyntheticLambda9);
                ComposeView composeView = new ComposeView(context, null, 0, 6, null);
                ExpandableKt$$ExternalSyntheticLambda10 expandableKt$$ExternalSyntheticLambda10 = new ExpandableKt$$ExternalSyntheticLambda10();
                expandableKt$$ExternalSyntheticLambda10.f$0 = expandableControllerImpl;
                expandableKt$$ExternalSyntheticLambda10.f$1 = function0;
                expandableKt$$ExternalSyntheticLambda10.f$2 = modifierDrawWithContent;
                expandableKt$$ExternalSyntheticLambda10.f$3 = function3;
                expandableKt$$ExternalSyntheticLambda10.f$4 = expandable;
                VarHandle.storeStoreFence();
                z = true;
                composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-939456656, true, expandableKt$$ExternalSyntheticLambda10));
                View view2 = new View(context);
                viewGroupOverlay.add(view2);
                ViewParent parent = view2.getParent();
                while (parent.getParent() != null) {
                    parent = parent.getParent();
                }
                viewGroupOverlay.remove(view2);
                ViewGroup viewGroup = (ViewGroup) parent;
                ViewTreeLifecycleOwner.set(viewGroup, ViewTreeLifecycleOwner.get(view));
                ViewTreeViewModelStoreOwner.set(viewGroup, ViewTreeViewModelStoreOwner.get(view));
                ViewTreeSavedStateRegistryOwner.set(viewGroup, ViewTreeSavedStateRegistryOwner.get(view));
                composeView.setParentCompositionContext(compositionContextRememberCompositionContext);
                Composer composer4 = composerStartRestartGroup;
                composer4.updateRememberedValue(composeView);
                composer3 = composer4;
                obj = composeView;
            } else {
                composer3 = composerStartRestartGroup;
                z = true;
                obj = objRememberedValue;
            }
            ComposeView composeView2 = (ComposeView) obj;
            boolean zChangedInstance = composer3.changedInstance(viewGroupOverlay) | composer3.changedInstance(composeView2) | ((i3 & 57344) == 16384 ? z : false) | ((i3 & 29360128) == 8388608 ? z : false);
            Object objRememberedValue2 = composer3.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.Companion.getEmpty()) {
                ExpandableKt$$ExternalSyntheticLambda11 expandableKt$$ExternalSyntheticLambda11 = new ExpandableKt$$ExternalSyntheticLambda11();
                expandableKt$$ExternalSyntheticLambda11.f$0 = viewGroupOverlay;
                expandableKt$$ExternalSyntheticLambda11.f$1 = composeView2;
                expandableKt$$ExternalSyntheticLambda11.f$2 = expandableControllerImpl;
                function12 = function1;
                expandableKt$$ExternalSyntheticLambda11.f$3 = function12;
                VarHandle.storeStoreFence();
                composer3.updateRememberedValue(expandableKt$$ExternalSyntheticLambda11);
                obj2 = expandableKt$$ExternalSyntheticLambda11;
            } else {
                function12 = function1;
                obj2 = objRememberedValue2;
            }
            ComposeView.Companion companion = ComposeView.Companion;
            EffectsKt.DisposableEffect(viewGroupOverlay, composeView2, (Function1) obj2, composer3, ((i3 >> 9) & 14) | 64);
            composer2 = composer3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                composer2 = composer3;
            }
        } else {
            Composer composer5 = composerStartRestartGroup;
            composer5.skipToGroupEnd();
            composer2 = composer5;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ExpandableKt$$ExternalSyntheticLambda12 expandableKt$$ExternalSyntheticLambda12 = new ExpandableKt$$ExternalSyntheticLambda12();
            expandableKt$$ExternalSyntheticLambda12.f$0 = expandable;
            expandableKt$$ExternalSyntheticLambda12.f$1 = function0;
            expandableKt$$ExternalSyntheticLambda12.f$2 = j;
            expandableKt$$ExternalSyntheticLambda12.f$3 = viewGroupOverlay;
            expandableKt$$ExternalSyntheticLambda12.f$4 = expandableControllerImpl;
            expandableKt$$ExternalSyntheticLambda12.f$5 = function3;
            expandableKt$$ExternalSyntheticLambda12.f$6 = view;
            expandableKt$$ExternalSyntheticLambda12.f$7 = function12;
            expandableKt$$ExternalSyntheticLambda12.f$8 = density;
            expandableKt$$ExternalSyntheticLambda12.f$9 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(expandableKt$$ExternalSyntheticLambda12);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x05d3  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x05fe  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x06c6  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x06d4  */
    /* JADX WARN: Removed duplicated region for block: B:300:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011c  */
    /* JADX WARN: Type inference failed for: r10v28, types: [androidx.compose.ui.Modifier] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void Expandable(com.android.systemui.animation.Expandable r25, com.android.compose.animation.ExpandableController r26, androidx.compose.ui.Modifier r27, kotlin.jvm.functions.Function1 r28, java.lang.String r29, androidx.compose.foundation.interaction.MutableInteractionSource r30, boolean r31, boolean r32, kotlin.jvm.functions.Function3 r33, androidx.compose.runtime.Composer r34, int r35, int r36) {
        /*
            Method dump skipped, instructions count: 1785
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.ExpandableKt.Expandable(com.android.systemui.animation.Expandable, com.android.compose.animation.ExpandableController, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, java.lang.String, androidx.compose.foundation.interaction.MutableInteractionSource, boolean, boolean, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:179:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010e  */
    /* renamed from: Expandable-d-u11N4, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m4851Expandabledu11N4(long r27, androidx.compose.ui.graphics.Shape r29, androidx.compose.ui.Modifier r30, long r31, androidx.compose.foundation.BorderStroke r33, kotlin.jvm.functions.Function1 r34, java.lang.String r35, androidx.compose.foundation.interaction.MutableInteractionSource r36, boolean r37, boolean r38, com.android.systemui.animation.ComposableControllerFactory r39, kotlin.jvm.functions.Function3 r40, androidx.compose.runtime.Composer r41, int r42, int r43, int r44) {
        /*
            Method dump skipped, instructions count: 697
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.ExpandableKt.m4851Expandabledu11N4(long, androidx.compose.ui.graphics.Shape, androidx.compose.ui.Modifier, long, androidx.compose.foundation.BorderStroke, kotlin.jvm.functions.Function1, java.lang.String, androidx.compose.foundation.interaction.MutableInteractionSource, boolean, boolean, com.android.systemui.animation.ComposableControllerFactory, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* renamed from: WrappedContent-3IgeMak, reason: not valid java name */
    public static final void m4852WrappedContent3IgeMak(Expandable expandable, long j, boolean z, Function3 function3, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-91621291);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(expandable) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-91621291, i2, -1, "com.android.compose.animation.WrappedContent (Expandable.kt:359)");
            }
            ExpandableKt$$ExternalSyntheticLambda19 expandableKt$$ExternalSyntheticLambda19 = new ExpandableKt$$ExternalSyntheticLambda19();
            expandableKt$$ExternalSyntheticLambda19.f$0 = z;
            expandableKt$$ExternalSyntheticLambda19.f$1 = function3;
            expandableKt$$ExternalSyntheticLambda19.f$2 = expandable;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-242023019, true, expandableKt$$ExternalSyntheticLambda19, composerStartRestartGroup, 54);
            if (j != 16) {
                composerStartRestartGroup.startReplaceGroup(2110296546);
                CompositionLocalKt.CompositionLocalProvider(ContentColorKt.getLocalContentColor().provides(Color.m2994boximpl(j)), composableLambdaRememberComposableLambda, composerStartRestartGroup, 56);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(2110406317);
                composableLambdaRememberComposableLambda.invoke(composerStartRestartGroup, 6);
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
            ExpandableKt$$ExternalSyntheticLambda20 expandableKt$$ExternalSyntheticLambda20 = new ExpandableKt$$ExternalSyntheticLambda20();
            expandableKt$$ExternalSyntheticLambda20.f$0 = expandable;
            expandableKt$$ExternalSyntheticLambda20.f$1 = j;
            expandableKt$$ExternalSyntheticLambda20.f$2 = z;
            expandableKt$$ExternalSyntheticLambda20.f$3 = function3;
            expandableKt$$ExternalSyntheticLambda20.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(expandableKt$$ExternalSyntheticLambda20);
        }
    }

    public static final Modifier clickModifier(Expandable expandable, ExpandableControllerImpl expandableControllerImpl, Function1 function1, String str, MutableInteractionSource mutableInteractionSource) {
        if (function1 == null) {
            return Modifier.Companion;
        }
        if (mutableInteractionSource != null) {
            Modifier.Companion companion = Modifier.Companion;
            ExpandableKt$$ExternalSyntheticLambda14 expandableKt$$ExternalSyntheticLambda14 = new ExpandableKt$$ExternalSyntheticLambda14(0);
            expandableKt$$ExternalSyntheticLambda14.f$0 = function1;
            expandableKt$$ExternalSyntheticLambda14.f$1 = expandable;
            VarHandle.storeStoreFence();
            return ClickableKt.m159clickableO2vRcR0$default(companion, mutableInteractionSource, null, false, str, null, expandableKt$$ExternalSyntheticLambda14, 20);
        }
        Modifier modifierClip = ClipKt.clip(Modifier.Companion, expandableControllerImpl.getShape());
        ExpandableKt$$ExternalSyntheticLambda14 expandableKt$$ExternalSyntheticLambda142 = new ExpandableKt$$ExternalSyntheticLambda14(1);
        expandableKt$$ExternalSyntheticLambda142.f$0 = function1;
        expandableKt$$ExternalSyntheticLambda142.f$1 = expandable;
        VarHandle.storeStoreFence();
        return ClickableKt.m161clickableoSLSa3U$default(modifierClip, false, str, null, expandableKt$$ExternalSyntheticLambda142, 13);
    }

    /* renamed from: drawBackground-HilfTbk, reason: not valid java name */
    public static final void m4853drawBackgroundHilfTbk(ContentDrawScope contentDrawScope, TransitionAnimator.State state, long j, BorderStroke borderStroke, long j2) {
        float topCornerRadius = state.getTopCornerRadius();
        float bottomCornerRadius = state.getBottomCornerRadius();
        if (topCornerRadius == bottomCornerRadius) {
            long jFloatToRawIntBits = (Float.floatToRawIntBits(topCornerRadius) << 32) | (Float.floatToRawIntBits(topCornerRadius) & 4294967295L);
            DrawScope.m3255drawRoundRectuAw5IA$default(contentDrawScope, j, 0L, j2, jFloatToRawIntBits, null, 0.0f, 0, 242);
            if (borderStroke != null) {
                LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) contentDrawScope;
                float fMo239toPx0680j_4 = layoutNodeDrawScope.mo239toPx0680j_4(borderStroke.m155getWidthD9Ej5fM());
                Stroke stroke = new Stroke(fMo239toPx0680j_4, 0.0f, 0, 0, null, 30);
                Brush brush = borderStroke.getBrush();
                long jFloatToRawIntBits2 = (Float.floatToRawIntBits(r0) << 32) | (Float.floatToRawIntBits(r0) & 4294967295L);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) - fMo239toPx0680j_4;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L)) - fMo239toPx0680j_4;
                DrawScope.m3254drawRoundRectZuiqVtQ$default(layoutNodeDrawScope, brush, jFloatToRawIntBits2, (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L), m4854shrinkKibmq7A(fMo239toPx0680j_4 / 2.0f, jFloatToRawIntBits), 0.0f, stroke, null, 0, 208);
                return;
            }
            return;
        }
        Outline outlineMo170createOutlinePq9zytI = RoundedCornerShapeKt.RoundedCornerShape(topCornerRadius, topCornerRadius, bottomCornerRadius, bottomCornerRadius).mo170createOutlinePq9zytI(j2, contentDrawScope.getLayoutDirection(), contentDrawScope);
        OutlineKt.m3110drawOutlinewDX37Ww$default(contentDrawScope, outlineMo170createOutlinePq9zytI, j, 0.0f, 60);
        if (borderStroke != null) {
            float fMo239toPx0680j_42 = ((LayoutNodeDrawScope) contentDrawScope).mo239toPx0680j_4(borderStroke.m155getWidthD9Ej5fM());
            RoundRect roundRect = ((Outline.Rounded) outlineMo170createOutlinePq9zytI).getRoundRect();
            Path Path = AndroidPath_androidKt.Path();
            Path.addRoundRect(roundRect, Path.Direction.CounterClockwise);
            Path Path2 = AndroidPath_androidKt.Path();
            Path2.addRoundRect(new RoundRect(fMo239toPx0680j_42, fMo239toPx0680j_42, roundRect.getWidth() - fMo239toPx0680j_42, roundRect.getHeight() - fMo239toPx0680j_42, m4854shrinkKibmq7A(fMo239toPx0680j_42, roundRect.m2865getTopLeftCornerRadiuskKHJgLs()), m4854shrinkKibmq7A(fMo239toPx0680j_42, roundRect.m2866getTopRightCornerRadiuskKHJgLs()), m4854shrinkKibmq7A(fMo239toPx0680j_42, roundRect.m2864getBottomRightCornerRadiuskKHJgLs()), m4854shrinkKibmq7A(fMo239toPx0680j_42, roundRect.m2863getBottomLeftCornerRadiuskKHJgLs())), Path.Direction.CounterClockwise);
            Path.mo2925opN5in7k0(Path, Path2, PathOperation.Companion.m3121getDifferenceb3I0S0c());
            DrawScope.m3250drawPathGBMwjPU$default(contentDrawScope, Path, borderStroke.getBrush(), 0.0f, null, null, 0, 60);
        }
    }

    public static final void measureAndLayoutComposeViewInOverlay(View view, TransitionAnimator.State state) {
        view.measure(View.MeasureSpec.makeSafeMeasureSpec(state.getWidth(), 1073741824), View.MeasureSpec.makeSafeMeasureSpec(state.getHeight(), 1073741824));
        int[] locationOnScreen = ((ViewGroup) view.getParent()).getLocationOnScreen();
        int i = locationOnScreen[0];
        int i2 = locationOnScreen[1];
        view.layout(state.getLeft() - i, state.getTop() - i2, state.getRight() - i, state.getBottom() - i2);
    }

    public static final Modifier registerSource(Modifier modifier, TransitionSource transitionSource, Expandable expandable, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-587979356, i, -1, "com.android.compose.animation.registerSource (Expandable.kt:445)");
        }
        TransitionAnimator.Companion.getClass();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return modifier;
    }

    /* renamed from: shrink-Kibmq7A, reason: not valid java name */
    public static final long m4854shrinkKibmq7A(float f, long j) {
        float fMax = Math.max(0.0f, Float.intBitsToFloat((int) (j >> 32)) - f);
        float fMax2 = Math.max(0.0f, Float.intBitsToFloat((int) (j & 4294967295L)) - f);
        return (Float.floatToRawIntBits(fMax) << 32) | (Float.floatToRawIntBits(fMax2) & 4294967295L);
    }
}
