package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.TileMode;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.android.compose.animation.scene.SceneTransitions;
import com.android.compose.animation.scene.TransitionDslKt;
import com.android.systemui.communal.util.CommunalColors;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.CoroutineContext;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class CommunalContainerKt {
    private static final SceneTransitions sceneTransitionsV2 = TransitionDslKt.transitions(new CommunalContainerKt$$ExternalSyntheticLambda0(1));
    private static final SceneTransitions sceneTransitions = TransitionDslKt.transitions(new CommunalContainerKt$$ExternalSyntheticLambda0(2));
    public static final float ANIMATION_OFFSCREEN_OFFSET = Dp.m4514constructorimpl(128.0f);

    public static final void AnimatedLinearGradient(BoxScope boxScope, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1850432005);
        if (composerStartRestartGroup.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1850432005, i, -1, "com.android.systemui.communal.ui.compose.AnimatedLinearGradient (CommunalContainer.kt:412)");
            }
            ColorScheme colorScheme = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0);
            Modifier modifierM138backgroundbw27NRU = BackgroundKt.m138backgroundbw27NRU(boxScope.matchParentSize(Modifier.Companion), colorScheme.m1180getPrimary0d7_KjU(), RectangleShapeKt.getRectangleShape());
            long jM1180getPrimary0d7_KjU = colorScheme.m1180getPrimary0d7_KjU();
            long jM1181getPrimaryContainer0d7_KjU = colorScheme.m1181getPrimaryContainer0d7_KjU();
            BoxKt.Box(m5601animatedRadialGradientBackground1wkBAMs(modifierM138backgroundbw27NRU, jM1180getPrimary0d7_KjU, ColorKt.Color(Color.m3002getRedimpl(jM1181getPrimaryContainer0d7_KjU), Color.m3001getGreenimpl(jM1181getPrimaryContainer0d7_KjU), Color.m2999getBlueimpl(jM1181getPrimaryContainer0d7_KjU), 0.6f, Color.m3000getColorSpaceimpl(jM1181getPrimaryContainer0d7_KjU)), composerStartRestartGroup, 0), composerStartRestartGroup, 0);
            BackgroundTopScrim(boxScope, composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalContainerKt$$ExternalSyntheticLambda13 communalContainerKt$$ExternalSyntheticLambda13 = new CommunalContainerKt$$ExternalSyntheticLambda13(2);
            communalContainerKt$$ExternalSyntheticLambda13.f$0 = boxScope;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalContainerKt$$ExternalSyntheticLambda13);
        }
    }

    public static final void Background(BoxScope boxScope, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-2031071227);
        int i2 = i & 1;
        if (composerStartRestartGroup.shouldExecute(i2 != 0, i2)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2031071227, i, -1, "com.android.systemui.communal.ui.compose.Background (CommunalContainer.kt:434)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalContainerKt$$ExternalSyntheticLambda13 communalContainerKt$$ExternalSyntheticLambda13 = new CommunalContainerKt$$ExternalSyntheticLambda13(4);
            communalContainerKt$$ExternalSyntheticLambda13.f$0 = boxScope;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalContainerKt$$ExternalSyntheticLambda13);
        }
    }

    public static final void BackgroundTopScrim(BoxScope boxScope, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1955833836);
        if (composerStartRestartGroup.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1955833836, i, -1, "com.android.systemui.communal.ui.compose.BackgroundTopScrim (CommunalContainer.kt:427)");
            }
            BoxKt.Box(BackgroundKt.m138backgroundbw27NRU(AlphaKt.alpha(boxScope.matchParentSize(Modifier.Companion), 0.34f), DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? Color.Companion.m3018getBlack0d7_KjU() : Color.Companion.m3029getWhite0d7_KjU(), RectangleShapeKt.getRectangleShape()), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalContainerKt$$ExternalSyntheticLambda13 communalContainerKt$$ExternalSyntheticLambda13 = new CommunalContainerKt$$ExternalSyntheticLambda13(1);
            communalContainerKt$$ExternalSyntheticLambda13.f$0 = boxScope;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalContainerKt$$ExternalSyntheticLambda13);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void CommunalContainer(androidx.compose.ui.Modifier r31, com.android.systemui.communal.ui.viewmodel.CommunalViewModel r32, com.android.systemui.communal.shared.model.CommunalSceneDataSourceDelegator r33, com.android.systemui.communal.util.CommunalColors r34, com.android.systemui.communal.ui.compose.CommunalContent r35, com.android.systemui.communal.ui.compose.section.AmbientStatusBarSection r36, androidx.compose.runtime.Composer r37, int r38, int r39) {
        /*
            Method dump skipped, instructions count: 725
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.CommunalContainerKt.CommunalContainer(androidx.compose.ui.Modifier, com.android.systemui.communal.ui.viewmodel.CommunalViewModel, com.android.systemui.communal.shared.model.CommunalSceneDataSourceDelegator, com.android.systemui.communal.util.CommunalColors, com.android.systemui.communal.ui.compose.CommunalContent, com.android.systemui.communal.ui.compose.section.AmbientStatusBarSection, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void CommunalScene(com.android.compose.animation.scene.ContentScope r20, com.android.systemui.communal.shared.model.CommunalBackgroundType r21, com.android.systemui.communal.util.CommunalColors r22, com.android.systemui.communal.ui.compose.CommunalContent r23, com.android.systemui.communal.ui.compose.section.AmbientStatusBarSection r24, com.android.systemui.communal.ui.viewmodel.CommunalViewModel r25, androidx.compose.ui.Modifier r26, androidx.compose.runtime.Composer r27, int r28, int r29) {
        /*
            Method dump skipped, instructions count: 732
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.CommunalContainerKt.CommunalScene(com.android.compose.animation.scene.ContentScope, com.android.systemui.communal.shared.model.CommunalBackgroundType, com.android.systemui.communal.util.CommunalColors, com.android.systemui.communal.ui.compose.CommunalContent, com.android.systemui.communal.ui.compose.section.AmbientStatusBarSection, com.android.systemui.communal.ui.viewmodel.CommunalViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void DefaultBackground(BoxScope boxScope, CommunalColors communalColors, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(2110767570);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(boxScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(communalColors) : composerStartRestartGroup.changedInstance(communalColors) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2110767570, i2, -1, "com.android.systemui.communal.ui.compose.DefaultBackground (CommunalContainer.kt:387)");
            }
            BoxKt.Box(BackgroundKt.m138backgroundbw27NRU(boxScope.matchParentSize(Modifier.Companion), ColorKt.Color(((android.graphics.Color) FlowExtKt.collectAsStateWithLifecycle(communalColors.getBackgroundColor(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7).getValue()).toArgb()), RectangleShapeKt.getRectangleShape()), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalContainerKt$$ExternalSyntheticLambda16 communalContainerKt$$ExternalSyntheticLambda16 = new CommunalContainerKt$$ExternalSyntheticLambda16();
            communalContainerKt$$ExternalSyntheticLambda16.f$0 = boxScope;
            communalContainerKt$$ExternalSyntheticLambda16.f$1 = communalColors;
            communalContainerKt$$ExternalSyntheticLambda16.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalContainerKt$$ExternalSyntheticLambda16);
        }
    }

    public static final void Scrimmed(BoxScope boxScope, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1578118355);
        if (composerStartRestartGroup.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1578118355, i, -1, "com.android.systemui.communal.ui.compose.Scrimmed (CommunalContainer.kt:393)");
            }
            BoxKt.Box(BackgroundKt.m138backgroundbw27NRU(AlphaKt.alpha(boxScope.matchParentSize(Modifier.Companion), 0.34f), Color.Companion.m3018getBlack0d7_KjU(), RectangleShapeKt.getRectangleShape()), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalContainerKt$$ExternalSyntheticLambda13 communalContainerKt$$ExternalSyntheticLambda13 = new CommunalContainerKt$$ExternalSyntheticLambda13(0);
            communalContainerKt$$ExternalSyntheticLambda13.f$0 = boxScope;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalContainerKt$$ExternalSyntheticLambda13);
        }
    }

    public static final void StaticLinearGradient(BoxScope boxScope, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1743878288);
        if (composerStartRestartGroup.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1743878288, i, -1, "com.android.systemui.communal.ui.compose.StaticLinearGradient (CommunalContainer.kt:399)");
            }
            ColorScheme colorScheme = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0);
            Modifier modifierMatchParentSize = boxScope.matchParentSize(Modifier.Companion);
            Brush.Companion companion = Brush.Companion;
            List<Color> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Color[]{Color.m2994boximpl(colorScheme.m1180getPrimary0d7_KjU()), Color.m2994boximpl(colorScheme.m1181getPrimaryContainer0d7_KjU())});
            Offset.Companion companion2 = Offset.Companion;
            BoxKt.Box(BackgroundKt.background(modifierMatchParentSize, companion.m2978linearGradientmHitzGk(listListOf, companion2.m2843getZeroF1C5BW0(), companion2.m2841getInfiniteF1C5BW0(), TileMode.Companion.m3174getClamp3opZhB0()), RectangleShapeKt.getRectangleShape(), 1.0f), composerStartRestartGroup, 0);
            BackgroundTopScrim(boxScope, composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalContainerKt$$ExternalSyntheticLambda13 communalContainerKt$$ExternalSyntheticLambda13 = new CommunalContainerKt$$ExternalSyntheticLambda13(3);
            communalContainerKt$$ExternalSyntheticLambda13.f$0 = boxScope;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalContainerKt$$ExternalSyntheticLambda13);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00bd  */
    /* renamed from: animatedRadialGradientBackground-1wkBAMs, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.ui.Modifier m5601animatedRadialGradientBackground1wkBAMs(androidx.compose.ui.Modifier r15, long r16, long r18, androidx.compose.runtime.Composer r20, int r21) {
        /*
            r0 = r16
            r2 = r18
            r9 = r20
            r12 = r21
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L17
            r4 = -1
            java.lang.String r5 = "com.android.systemui.communal.ui.compose.animatedRadialGradientBackground (CommunalContainer.kt:444)"
            r6 = -780450518(0xffffffffd17b452a, float:-6.7449823E10)
            androidx.compose.runtime.ComposerKt.traceEventStart(r6, r12, r4, r5)
        L17:
            androidx.compose.runtime.ProvidableCompositionLocal r4 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            java.lang.Object r4 = r9.consume(r4)
            r13 = r4
            androidx.compose.ui.unit.Density r13 = (androidx.compose.ui.unit.Density) r13
            java.lang.String r4 = "radial gradient transition"
            r5 = 6
            r14 = 0
            androidx.compose.animation.core.InfiniteTransition r4 = androidx.compose.animation.core.InfiniteTransitionKt.rememberInfiniteTransition(r4, r9, r5, r14)
            androidx.compose.animation.core.CubicBezierEasing r5 = new androidx.compose.animation.core.CubicBezierEasing
            r6 = 1059816735(0x3f2b851f, float:0.67)
            r7 = 1065353216(0x3f800000, float:1.0)
            r8 = 1051260355(0x3ea8f5c3, float:0.33)
            r10 = 0
            r5.<init>(r8, r10, r6, r7)
            r6 = 2
            r7 = 10000(0x2710, float:1.4013E-41)
            androidx.compose.animation.core.TweenSpec r5 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r7, r14, r5, r6)
            androidx.compose.animation.core.RepeatMode r6 = androidx.compose.animation.core.RepeatMode.Reverse
            r7 = 0
            r10 = 4
            androidx.compose.animation.core.InfiniteRepeatableSpec r7 = androidx.compose.animation.core.AnimationSpecKt.m97infiniteRepeatable9IiC70o$default(r10, r5, r6, r7)
            r10 = 29112(0x71b8, float:4.0795E-41)
            r11 = 0
            r5 = 0
            r6 = 1065353216(0x3f800000, float:1.0)
            java.lang.String r8 = "radial gradient center fraction"
            androidx.compose.runtime.State r4 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(r4, r5, r6, r7, r8, r9, r10, r11)
            boolean r5 = r9.changed(r13)
            java.lang.Object r6 = r9.rememberedValue()
            if (r5 != 0) goto L68
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r6 != r5) goto L75
        L68:
            float r5 = com.android.systemui.communal.ui.compose.CommunalContainerKt.ANIMATION_OFFSCREEN_OFFSET
            float r5 = r13.mo239toPx0680j_4(r5)
            java.lang.Float r6 = java.lang.Float.valueOf(r5)
            r9.updateRememberedValue(r6)
        L75:
            java.lang.Number r6 = (java.lang.Number) r6
            float r5 = r6.floatValue()
            boolean r6 = r9.changed(r5)
            boolean r7 = r9.changed(r4)
            r6 = r6 | r7
            r7 = r12 & 896(0x380, float:1.256E-42)
            r7 = r7 ^ 384(0x180, float:5.38E-43)
            r8 = 1
            r10 = 256(0x100, float:3.59E-43)
            if (r7 <= r10) goto L93
            boolean r7 = r9.changed(r2)
            if (r7 != 0) goto L97
        L93:
            r7 = r12 & 384(0x180, float:5.38E-43)
            if (r7 != r10) goto L99
        L97:
            r7 = r8
            goto L9a
        L99:
            r7 = r14
        L9a:
            r6 = r6 | r7
            r7 = r12 & 112(0x70, float:1.57E-43)
            r7 = r7 ^ 48
            r10 = 32
            if (r7 <= r10) goto La9
            boolean r7 = r9.changed(r0)
            if (r7 != 0) goto Lad
        La9:
            r7 = r12 & 48
            if (r7 != r10) goto Lae
        Lad:
            r14 = r8
        Lae:
            r6 = r6 | r14
            java.lang.Object r7 = r9.rememberedValue()
            if (r6 != 0) goto Lbd
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r7 != r6) goto Ld0
        Lbd:
            com.android.systemui.communal.ui.compose.CommunalContainerKt$$ExternalSyntheticLambda4 r7 = new com.android.systemui.communal.ui.compose.CommunalContainerKt$$ExternalSyntheticLambda4
            r7.<init>()
            r7.f$0 = r5
            r7.f$1 = r2
            r7.f$2 = r0
            r7.f$3 = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateRememberedValue(r7)
        Ld0:
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            androidx.compose.ui.Modifier r15 = androidx.compose.ui.draw.DrawModifierKt.drawBehind(r15, r7)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Ldf
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Ldf:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.CommunalContainerKt.m5601animatedRadialGradientBackground1wkBAMs(androidx.compose.ui.Modifier, long, long, androidx.compose.runtime.Composer, int):androidx.compose.ui.Modifier");
    }

    public static final SceneTransitions getSceneTransitions() {
        return sceneTransitions;
    }

    public static final SceneTransitions getSceneTransitionsV2() {
        return sceneTransitionsV2;
    }
}
