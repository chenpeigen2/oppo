package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SliderColors;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.carousel.CarouselKt;
import androidx.compose.material3.carousel.CarouselState;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.Ref;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpKt;
import androidx.compose.ui.unit.TextUnitKt;
import com.android.compose.animation.ExpandableController;
import com.android.compose.animation.ExpandableControllerKt;
import com.android.compose.animation.ExpandableKt;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.MutableSceneTransitionLayoutState;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SceneTransitionLayoutStateKt;
import com.android.compose.animation.scene.SceneTransitions;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.compose.modifiers.SysuiTestTagKt;
import com.android.systemui.media.remedia.shared.model.MediaColorScheme;
import com.android.systemui.media.remedia.shared.model.MediaSessionState;
import com.android.systemui.media.remedia.ui.compose.Media;
import com.android.systemui.media.remedia.ui.viewmodel.MediaCardViewModel;
import com.android.systemui.media.remedia.ui.viewmodel.MediaPlayPauseActionViewModel;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$cards$2$1$1;
import com.android.systemui.qs.panels.ui.compose.infinitegrid.SquishTileKt;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class MediaKt {
    public static final void Card(MediaViewModel mediaViewModel, int i, MediaPresentationStyle mediaPresentationStyle, MediaPresentationStyle mediaPresentationStyle2, Modifier modifier, Function0 function0, Function0 function02, Composer composer, int i2) {
        int i3;
        MediaPresentationStyle mediaPresentationStyle3;
        Composer composer2;
        MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState;
        long jM1182getPrimaryFixed0d7_KjU;
        long jM1166getOnPrimaryFixed0d7_KjU;
        long j;
        MediaPresentationStyle mediaPresentationStyle4;
        boolean z;
        Object mediaKt$Card$2$2$1;
        Function0 function03 = function02;
        Composer composerStartRestartGroup = composer.startRestartGroup(-520003006);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(mediaViewModel) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(mediaPresentationStyle.ordinal()) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(mediaPresentationStyle2.ordinal()) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        }
        if ((1572864 & i2) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function03) ? 1048576 : OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE;
        }
        if (composerStartRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-520003006, i3, -1, "com.android.systemui.media.remedia.ui.compose.Card (Media.kt:421)");
            }
            MediaCardViewModel mediaCardViewModel = mediaViewModel.getCards().get(i);
            SceneKey scene = toScene(mediaPresentationStyle);
            SceneTransitions transitions = Media.INSTANCE.getTransitions();
            SceneTransitions.Companion companion = SceneTransitions.Companion;
            MutableSceneTransitionLayoutState mutableSceneTransitionLayoutStateRememberMutableSceneTransitionLayoutState = SceneTransitionLayoutStateKt.rememberMutableSceneTransitionLayoutState(scene, transitions, null, null, null, null, null, null, null, null, false, composerStartRestartGroup, 64, 0, 2044);
            MediaViewModel$cards$2$1$1 mediaViewModel$cards$2$1$1 = (MediaViewModel$cards$2$1$1) mediaCardViewModel;
            MediaColorScheme colorScheme = mediaViewModel$cards$2$1$1.getColorScheme();
            if (ComposerKt.isTraceInProgress()) {
                mutableSceneTransitionLayoutState = mutableSceneTransitionLayoutStateRememberMutableSceneTransitionLayoutState;
                ComposerKt.traceEventStart(1551714529, 0, -1, "com.android.systemui.media.remedia.ui.compose.rememberAnimatedColorScheme (Media.kt:545)");
            } else {
                mutableSceneTransitionLayoutState = mutableSceneTransitionLayoutStateRememberMutableSceneTransitionLayoutState;
            }
            Color colorM2994boximpl = colorScheme != null ? Color.m2994boximpl(colorScheme.m6100getPrimary0d7_KjU()) : null;
            if (colorM2994boximpl == null) {
                composerStartRestartGroup.startReplaceGroup(844016429);
                jM1182getPrimaryFixed0d7_KjU = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m1182getPrimaryFixed0d7_KjU();
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(844014879);
                composerStartRestartGroup.endReplaceGroup();
                jM1182getPrimaryFixed0d7_KjU = colorM2994boximpl.value;
            }
            Color colorM2994boximpl2 = colorScheme != null ? Color.m2994boximpl(colorScheme.m6099getOnPrimary0d7_KjU()) : null;
            if (colorM2994boximpl2 == null) {
                composerStartRestartGroup.startReplaceGroup(844019311);
                jM1166getOnPrimaryFixed0d7_KjU = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m1166getOnPrimaryFixed0d7_KjU();
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(844017699);
                composerStartRestartGroup.endReplaceGroup();
                jM1166getOnPrimaryFixed0d7_KjU = colorM2994boximpl2.value;
            }
            Color colorM2994boximpl3 = colorScheme != null ? Color.m2994boximpl(colorScheme.m6098getBackground0d7_KjU()) : null;
            if (colorM2994boximpl3 == null) {
                composerStartRestartGroup.startReplaceGroup(844022314);
                long jM1172getOnSurface0d7_KjU = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m1172getOnSurface0d7_KjU();
                composerStartRestartGroup.endReplaceGroup();
                j = jM1172getOnSurface0d7_KjU;
            } else {
                composerStartRestartGroup.startReplaceGroup(844020671);
                composerStartRestartGroup.endReplaceGroup();
                j = colorM2994boximpl3.value;
            }
            long j2 = j;
            MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState2 = mutableSceneTransitionLayoutState;
            State stateM74animateColorAsStateeuL9pac = SingleValueAnimationKt.m74animateColorAsStateeuL9pac(jM1182getPrimaryFixed0d7_KjU, null, null, null, composerStartRestartGroup, 0, 14);
            State stateM74animateColorAsStateeuL9pac2 = SingleValueAnimationKt.m74animateColorAsStateeuL9pac(jM1166getOnPrimaryFixed0d7_KjU, null, null, null, composerStartRestartGroup, 0, 14);
            State stateM74animateColorAsStateeuL9pac3 = SingleValueAnimationKt.m74animateColorAsStateeuL9pac(j2, null, null, null, composerStartRestartGroup, 0, 14);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion2 = Composer.Companion;
            Object obj = objRememberedValue;
            if (objRememberedValue == companion2.getEmpty()) {
                MediaKt$rememberAnimatedColorScheme$1$1 mediaKt$rememberAnimatedColorScheme$1$1 = new MediaKt$rememberAnimatedColorScheme$1$1();
                mediaKt$rememberAnimatedColorScheme$1$1.$animatedPrimary$delegate = stateM74animateColorAsStateeuL9pac;
                mediaKt$rememberAnimatedColorScheme$1$1.$animatedOnPrimary$delegate = stateM74animateColorAsStateeuL9pac2;
                mediaKt$rememberAnimatedColorScheme$1$1.$animatedBackground$delegate = stateM74animateColorAsStateeuL9pac3;
                VarHandle.storeStoreFence();
                composerStartRestartGroup.updateRememberedValue(mediaKt$rememberAnimatedColorScheme$1$1);
                obj = mediaKt$rememberAnimatedColorScheme$1$1;
            }
            MediaKt$rememberAnimatedColorScheme$1$1 mediaKt$rememberAnimatedColorScheme$1$12 = (MediaKt$rememberAnimatedColorScheme$1$1) obj;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            int i4 = i3 & 896;
            boolean zChanged = composerStartRestartGroup.changed(mutableSceneTransitionLayoutState2) | (i4 == 256);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == companion2.getEmpty()) {
                mediaPresentationStyle4 = mediaPresentationStyle;
                objRememberedValue2 = new MediaKt$Card$1$1(mutableSceneTransitionLayoutState2, mediaPresentationStyle4, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                mediaPresentationStyle4 = mediaPresentationStyle;
            }
            int i5 = (i3 >> 6) & 14;
            EffectsKt.LaunchedEffect(mediaPresentationStyle4, (Function2) objRememberedValue2, composerStartRestartGroup, i5);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
            ComposeUiNode.Companion companion3 = ComposeUiNode.Companion;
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            if (mediaPresentationStyle2 != MediaPresentationStyle.Compact) {
                composerStartRestartGroup.startReplaceGroup(1673244046);
                z = false;
                CardBackground(mediaViewModel$cards$2$1$1.getBackground(), mediaKt$rememberAnimatedColorScheme$1$12, ClipKt.clip(SysuiTestTagKt.sysuiResTag(boxScopeInstance.matchParentSize(Modifier.Companion), "album_art"), RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(Dp.m4514constructorimpl(32.0f))), composerStartRestartGroup, 0);
            } else {
                z = false;
                composerStartRestartGroup.startReplaceGroup(1654590106);
            }
            composerStartRestartGroup.endReplaceGroup();
            boolean z2 = z;
            ExpandableController expandableControllerM4848rememberExpandableControllerARWlkTg = ExpandableControllerKt.m4848rememberExpandableControllerARWlkTg(Color.Companion.m3027getTransparent0d7_KjU(), RectangleShapeKt.getRectangleShape(), 0L, null, null, composerStartRestartGroup, 54, 28);
            Modifier modifierVerticalSquish = SquishTileKt.verticalSquish(Modifier.Companion, function0);
            MediaKt$$ExternalSyntheticLambda72 mediaKt$$ExternalSyntheticLambda72 = new MediaKt$$ExternalSyntheticLambda72();
            mediaKt$$ExternalSyntheticLambda72.f$0 = mutableSceneTransitionLayoutState2;
            mediaKt$$ExternalSyntheticLambda72.f$1 = mediaViewModel;
            mediaKt$$ExternalSyntheticLambda72.f$2 = i;
            mediaKt$$ExternalSyntheticLambda72.f$3 = mediaKt$rememberAnimatedColorScheme$1$12;
            mediaKt$$ExternalSyntheticLambda72.f$4 = mediaViewModel$cards$2$1$1;
            mediaKt$$ExternalSyntheticLambda72.f$5 = mediaPresentationStyle2;
            mediaKt$$ExternalSyntheticLambda72.f$6 = function02;
            mediaKt$$ExternalSyntheticLambda72.f$7 = modifier;
            VarHandle.storeStoreFence();
            ExpandableKt.Expandable(null, expandableControllerM4848rememberExpandableControllerARWlkTg, modifierVerticalSquish, null, null, null, true, false, ComposableLambdaKt.rememberComposableLambda(1195049789, true, mediaKt$$ExternalSyntheticLambda72, composerStartRestartGroup, 54), composerStartRestartGroup, 102236160, 185);
            composer2 = composerStartRestartGroup;
            boolean zChanged2 = ((i3 & 7168) == 2048 ? true : z2) | (i4 == 256 ? true : z2) | composer2.changed(mutableSceneTransitionLayoutState2) | ((3670016 & i3) == 1048576 ? true : z2);
            Object objRememberedValue3 = composer2.rememberedValue();
            if (zChanged2 || objRememberedValue3 == companion2.getEmpty()) {
                function03 = function02;
                mediaPresentationStyle3 = mediaPresentationStyle;
                mediaKt$Card$2$2$1 = new MediaKt$Card$2$2$1(mediaPresentationStyle3, mediaPresentationStyle2, mutableSceneTransitionLayoutState2, function03, null);
                composer2.updateRememberedValue(mediaKt$Card$2$2$1);
            } else {
                mediaKt$Card$2$2$1 = objRememberedValue3;
                function03 = function02;
                mediaPresentationStyle3 = mediaPresentationStyle;
            }
            EffectsKt.LaunchedEffect(mediaPresentationStyle3, (Function2) mediaKt$Card$2$2$1, composer2, i5);
            composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            mediaPresentationStyle3 = mediaPresentationStyle;
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            MediaKt$$ExternalSyntheticLambda73 mediaKt$$ExternalSyntheticLambda73 = new MediaKt$$ExternalSyntheticLambda73();
            mediaKt$$ExternalSyntheticLambda73.f$0 = mediaViewModel;
            mediaKt$$ExternalSyntheticLambda73.f$1 = i;
            mediaKt$$ExternalSyntheticLambda73.f$2 = mediaPresentationStyle3;
            mediaKt$$ExternalSyntheticLambda73.f$3 = mediaPresentationStyle2;
            mediaKt$$ExternalSyntheticLambda73.f$4 = modifier;
            mediaKt$$ExternalSyntheticLambda73.f$5 = function0;
            mediaKt$$ExternalSyntheticLambda73.f$6 = function03;
            mediaKt$$ExternalSyntheticLambda73.f$7 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(mediaKt$$ExternalSyntheticLambda73);
        }
    }

    public static final void CardBackground(Icon icon, AnimatedColorScheme animatedColorScheme, Modifier modifier, Composer composer, int i) {
        Icon icon2;
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1558670853);
        int i2 = 4;
        int i3 = (composerStartRestartGroup.changed(icon) ? 4 : 2) | i | (composerStartRestartGroup.changed(animatedColorScheme) ? 32 : 16) | (composerStartRestartGroup.changed(modifier) ? 256 : 128);
        if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1558670853, i3, -1, "com.android.systemui.media.remedia.ui.compose.CardBackground (Media.kt:957)");
            }
            MediaKt$$ExternalSyntheticLambda5 mediaKt$$ExternalSyntheticLambda5 = new MediaKt$$ExternalSyntheticLambda5(i2);
            mediaKt$$ExternalSyntheticLambda5.f$0 = animatedColorScheme;
            mediaKt$$ExternalSyntheticLambda5.f$1 = icon;
            VarHandle.storeStoreFence();
            icon2 = icon;
            modifier2 = modifier;
            CrossfadeKt.Crossfade(icon2, modifier2, (FiniteAnimationSpec) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-1275175327, true, mediaKt$$ExternalSyntheticLambda5, composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 14) | 24576 | ((i3 >> 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT), 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            icon2 = icon;
            modifier2 = modifier;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            MediaKt$$ExternalSyntheticLambda47 mediaKt$$ExternalSyntheticLambda47 = new MediaKt$$ExternalSyntheticLambda47(2);
            mediaKt$$ExternalSyntheticLambda47.f$0 = icon2;
            mediaKt$$ExternalSyntheticLambda47.f$1 = animatedColorScheme;
            mediaKt$$ExternalSyntheticLambda47.f$2 = modifier2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(mediaKt$$ExternalSyntheticLambda47);
        }
    }

    public static final void CardCarousel(MediaViewModel mediaViewModel, MediaPresentationStyle mediaPresentationStyle, MediaUiBehavior mediaUiBehavior, Function0 function0, Modifier modifier, Function0 function02, Function0 function03, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1507647604);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(mediaViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(mediaPresentationStyle.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(mediaUiBehavior) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function02) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function03) ? ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE : OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE;
        }
        if (composerStartRestartGroup.shouldExecute((599187 & i2) != 599186, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1507647604, i2, -1, "com.android.systemui.media.remedia.ui.compose.CardCarousel (Media.kt:249)");
            }
            boolean zIsCarouselVisible = mediaViewModel.isCarouselVisible();
            Alignment.Companion companion = Alignment.Companion;
            EnterTransition enterTransitionExpandVertically$default = EnterExitTransitionKt.expandVertically$default(null, companion.getTop(), null, 13);
            ExitTransition exitTransitionShrinkVertically$default = EnterExitTransitionKt.shrinkVertically$default(null, companion.getTop(), null, 13);
            MediaKt$$ExternalSyntheticLambda61 mediaKt$$ExternalSyntheticLambda61 = new MediaKt$$ExternalSyntheticLambda61();
            mediaKt$$ExternalSyntheticLambda61.f$0 = mediaViewModel;
            mediaKt$$ExternalSyntheticLambda61.f$1 = mediaPresentationStyle;
            mediaKt$$ExternalSyntheticLambda61.f$2 = mediaUiBehavior;
            mediaKt$$ExternalSyntheticLambda61.f$3 = function0;
            mediaKt$$ExternalSyntheticLambda61.f$4 = function02;
            mediaKt$$ExternalSyntheticLambda61.f$5 = function03;
            VarHandle.storeStoreFence();
            AnimatedVisibilityKt.AnimatedVisibility(zIsCarouselVisible, modifier, enterTransitionExpandVertically$default, exitTransitionShrinkVertically$default, (String) null, ComposableLambdaKt.rememberComposableLambda(-310352228, true, mediaKt$$ExternalSyntheticLambda61, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 >> 9) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 200064, 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            MediaKt$$ExternalSyntheticLambda62 mediaKt$$ExternalSyntheticLambda62 = new MediaKt$$ExternalSyntheticLambda62();
            mediaKt$$ExternalSyntheticLambda62.f$0 = mediaViewModel;
            mediaKt$$ExternalSyntheticLambda62.f$1 = mediaPresentationStyle;
            mediaKt$$ExternalSyntheticLambda62.f$2 = mediaUiBehavior;
            mediaKt$$ExternalSyntheticLambda62.f$3 = function0;
            mediaKt$$ExternalSyntheticLambda62.f$4 = modifier;
            mediaKt$$ExternalSyntheticLambda62.f$5 = function02;
            mediaKt$$ExternalSyntheticLambda62.f$6 = function03;
            mediaKt$$ExternalSyntheticLambda62.f$7 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(mediaKt$$ExternalSyntheticLambda62);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void CardCarouselContent(com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel r21, com.android.systemui.media.remedia.ui.compose.MediaPresentationStyle r22, com.android.systemui.media.remedia.ui.compose.MediaUiBehavior r23, kotlin.jvm.functions.Function0 r24, androidx.compose.ui.Modifier r25, kotlin.jvm.functions.Function0 r26, kotlin.jvm.functions.Function0 r27, androidx.compose.runtime.Composer r28, int r29) {
        /*
            Method dump skipped, instructions count: 863
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.ui.compose.MediaKt.CardCarouselContent(com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel, com.android.systemui.media.remedia.ui.compose.MediaPresentationStyle, com.android.systemui.media.remedia.ui.compose.MediaUiBehavior, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    public static final void CardCarouselContent$lambda$31$PagerContent(CarouselState carouselState, boolean z, MediaUiBehavior mediaUiBehavior, MediaViewModel mediaViewModel, MediaPresentationStyle mediaPresentationStyle, RoundedCornerShape roundedCornerShape, Function0 function0, Function0 function02, Composer composer) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2017321903, 0, -1, "com.android.systemui.media.remedia.ui.compose.CardCarouselContent.<anonymous>.PagerContent (Media.kt:332)");
        }
        Modifier.Companion companion = Modifier.Companion;
        Modifier modifierSysuiResTag = SysuiTestTagKt.sysuiResTag(companion, "media_carousel_scroller");
        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
        int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierSysuiResTag);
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
        ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
        Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
        Modifier modifierSysuiResTag2 = SysuiTestTagKt.sysuiResTag(companion, "media_carousel");
        float fM4514constructorimpl = Dp.m4514constructorimpl(8.0f);
        float fM4514constructorimpl2 = Dp.m4514constructorimpl(48.0f);
        float fM4514constructorimpl3 = Dp.m4514constructorimpl(48.0f);
        PaddingValues zero = PaddingValues.Companion.getZero();
        MediaKt$$ExternalSyntheticLambda71 mediaKt$$ExternalSyntheticLambda71 = new MediaKt$$ExternalSyntheticLambda71();
        mediaKt$$ExternalSyntheticLambda71.f$0 = mediaUiBehavior;
        mediaKt$$ExternalSyntheticLambda71.f$1 = mediaViewModel;
        mediaKt$$ExternalSyntheticLambda71.f$2 = mediaPresentationStyle;
        mediaKt$$ExternalSyntheticLambda71.f$3 = roundedCornerShape;
        mediaKt$$ExternalSyntheticLambda71.f$4 = function0;
        mediaKt$$ExternalSyntheticLambda71.f$5 = function02;
        VarHandle.storeStoreFence();
        ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-239129073, true, mediaKt$$ExternalSyntheticLambda71, composer, 54);
        CarouselState.Companion companion3 = CarouselState.Companion;
        CarouselKt.m1902HorizontalCenteredHeroCarouselp2lB3Bg(carouselState, modifierSysuiResTag2, 0.0f, fM4514constructorimpl, null, z, fM4514constructorimpl2, fM4514constructorimpl3, zero, composableLambdaRememberComposableLambda, composer, 920128568, 20);
        composer.endNode();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void CardForeground(int r19, int r20, androidx.compose.runtime.Composer r21, androidx.compose.ui.Modifier r22, com.android.compose.animation.scene.ContentScope r23, com.android.systemui.animation.Expandable r24, com.android.systemui.media.remedia.ui.compose.AnimatedColorScheme r25, com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel r26, boolean r27, boolean r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 549
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.ui.compose.MediaKt.CardForeground(int, int, androidx.compose.runtime.Composer, androidx.compose.ui.Modifier, com.android.compose.animation.scene.ContentScope, com.android.systemui.animation.Expandable, com.android.systemui.media.remedia.ui.compose.AnimatedColorScheme, com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel, boolean, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void CardForegroundContent(int r41, int r42, androidx.compose.runtime.Composer r43, androidx.compose.ui.Modifier r44, com.android.compose.animation.scene.ContentScope r45, com.android.systemui.animation.Expandable r46, com.android.systemui.media.remedia.ui.compose.AnimatedColorScheme r47, com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel r48, boolean r49, boolean r50) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.ui.compose.MediaKt.CardForegroundContent(int, int, androidx.compose.runtime.Composer, androidx.compose.ui.Modifier, com.android.compose.animation.scene.ContentScope, com.android.systemui.animation.Expandable, com.android.systemui.media.remedia.ui.compose.AnimatedColorScheme, com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel, boolean, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void CardGuts(com.android.systemui.media.remedia.ui.viewmodel.MediaCardGutsViewModel r40, com.android.systemui.media.remedia.ui.compose.AnimatedColorScheme r41, androidx.compose.ui.Modifier r42, androidx.compose.runtime.Composer r43, int r44) {
        /*
            Method dump skipped, instructions count: 868
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.ui.compose.MediaKt.CardGuts(com.android.systemui.media.remedia.ui.viewmodel.MediaCardGutsViewModel, com.android.systemui.media.remedia.ui.compose.AnimatedColorScheme, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void CompactCardForeground(com.android.compose.animation.scene.ContentScope r24, com.android.systemui.animation.Expandable r25, com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$cards$2$1$1 r26, androidx.compose.ui.Modifier r27, androidx.compose.runtime.Composer r28, int r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 569
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.ui.compose.MediaKt.CompactCardForeground(com.android.compose.animation.scene.ContentScope, com.android.systemui.animation.Expandable, com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$cards$2$1$1, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void DeviceChip(com.android.systemui.media.remedia.ui.viewmodel.MediaDeviceChipViewModel r24, com.android.systemui.media.remedia.ui.compose.DeviceChipStyle r25, androidx.compose.ui.Modifier r26, androidx.compose.runtime.Composer r27, int r28) {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.ui.compose.MediaKt.DeviceChip(com.android.systemui.media.remedia.ui.viewmodel.MediaDeviceChipViewModel, com.android.systemui.media.remedia.ui.compose.DeviceChipStyle, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void Media(com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel.Factory r21, com.android.systemui.media.remedia.ui.compose.MediaPresentationStyle r22, com.android.systemui.media.remedia.ui.compose.MediaUiBehavior r23, kotlin.jvm.functions.Function0 r24, androidx.compose.ui.Modifier r25, kotlin.jvm.functions.Function0 r26, kotlin.jvm.functions.Function0 r27, com.android.systemui.media.remedia.ui.compose.Media.Location r28, kotlin.jvm.functions.Function0 r29, androidx.compose.runtime.Composer r30, int r31, int r32) {
        /*
            Method dump skipped, instructions count: 607
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.ui.compose.MediaKt.Media(com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$Factory, com.android.systemui.media.remedia.ui.compose.MediaPresentationStyle, com.android.systemui.media.remedia.ui.compose.MediaUiBehavior, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, com.android.systemui.media.remedia.ui.compose.Media$Location, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):void");
    }

    /* renamed from: Metadata-FHprtrg, reason: not valid java name */
    public static final void m6112MetadataFHprtrg(ContentScope contentScope, String str, String str2, boolean z, long j, Modifier modifier, Composer composer, int i) {
        int i2;
        ContentScope contentScope2;
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(2004157176);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(contentScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(j) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        }
        if (composerStartRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2004157176, i2, -1, "com.android.systemui.media.remedia.ui.compose.Metadata (Media.kt:1454)");
            }
            ElementKey metadata = Media.Elements.INSTANCE.getMetadata();
            MediaKt$$ExternalSyntheticLambda20 mediaKt$$ExternalSyntheticLambda20 = new MediaKt$$ExternalSyntheticLambda20();
            mediaKt$$ExternalSyntheticLambda20.f$0 = str;
            mediaKt$$ExternalSyntheticLambda20.f$1 = str2;
            mediaKt$$ExternalSyntheticLambda20.f$2 = j;
            mediaKt$$ExternalSyntheticLambda20.f$3 = z;
            VarHandle.storeStoreFence();
            contentScope2 = contentScope;
            modifier2 = modifier;
            contentScope2.Element(metadata, modifier2, ComposableLambdaKt.rememberComposableLambda(-1749450224, true, mediaKt$$ExternalSyntheticLambda20, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 >> 12) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 390 | ((i2 << 9) & 7168));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            contentScope2 = contentScope;
            modifier2 = modifier;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            MediaKt$$ExternalSyntheticLambda21 mediaKt$$ExternalSyntheticLambda21 = new MediaKt$$ExternalSyntheticLambda21();
            mediaKt$$ExternalSyntheticLambda21.f$0 = contentScope2;
            mediaKt$$ExternalSyntheticLambda21.f$1 = str;
            mediaKt$$ExternalSyntheticLambda21.f$2 = str2;
            mediaKt$$ExternalSyntheticLambda21.f$3 = z;
            mediaKt$$ExternalSyntheticLambda21.f$4 = j;
            mediaKt$$ExternalSyntheticLambda21.f$5 = modifier2;
            mediaKt$$ExternalSyntheticLambda21.f$6 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(mediaKt$$ExternalSyntheticLambda21);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void Navigation(com.android.compose.animation.scene.ContentScope r47, com.android.systemui.media.remedia.ui.viewmodel.MediaNavigationViewModel r48, boolean r49, boolean r50, boolean r51, androidx.compose.ui.Modifier r52, androidx.compose.runtime.Composer r53, int r54) {
        /*
            Method dump skipped, instructions count: 870
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.ui.compose.MediaKt.Navigation(com.android.compose.animation.scene.ContentScope, com.android.systemui.media.remedia.ui.viewmodel.MediaNavigationViewModel, boolean, boolean, boolean, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* renamed from: PlayPauseAction-Y0xEhic, reason: not valid java name */
    public static final void m6113PlayPauseActionY0xEhic(ContentScope contentScope, MediaPlayPauseActionViewModel mediaPlayPauseActionViewModel, long j, long j2, Function1 function1, Modifier modifier, Composer composer, int i) {
        int i2;
        Composer composer2;
        Modifier modifier2;
        ContentScope contentScope2 = contentScope;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1964907293);
        int i3 = i | (composerStartRestartGroup.changed(contentScope2) ? 4 : 2) | (composerStartRestartGroup.changed(mediaPlayPauseActionViewModel) ? 32 : 16) | (composerStartRestartGroup.changed(j) ? 256 : 128) | (composerStartRestartGroup.changed(j2) ? 2048 : 1024) | 196608;
        if (composerStartRestartGroup.shouldExecute((74899 & i3) != 74898, i3 & 1)) {
            Modifier.Companion companion = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1964907293, i3, -1, "com.android.systemui.media.remedia.ui.compose.PlayPauseAction (Media.kt:1594)");
            }
            if (mediaPlayPauseActionViewModel == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    MediaKt$$ExternalSyntheticLambda27 mediaKt$$ExternalSyntheticLambda27 = new MediaKt$$ExternalSyntheticLambda27(0);
                    mediaKt$$ExternalSyntheticLambda27.f$0 = contentScope2;
                    mediaKt$$ExternalSyntheticLambda27.f$1 = mediaPlayPauseActionViewModel;
                    mediaKt$$ExternalSyntheticLambda27.f$2 = j;
                    mediaKt$$ExternalSyntheticLambda27.f$3 = j2;
                    mediaKt$$ExternalSyntheticLambda27.f$4 = function1;
                    mediaKt$$ExternalSyntheticLambda27.f$5 = companion;
                    VarHandle.storeStoreFence();
                    scopeUpdateScopeEndRestartGroup.updateScope(mediaKt$$ExternalSyntheticLambda27);
                    return;
                }
                return;
            }
            long jM4523DpSizeYgX7TsA = DpKt.m4523DpSizeYgX7TsA(Dp.m4514constructorimpl(72.0f), Dp.m4514constructorimpl(48.0f));
            State stateM91animateDpAsStateAjpBEmI = AnimateAsStateKt.m91animateDpAsStateAjpBEmI(((Dp) function1.invoke(Boolean.valueOf(!Intrinsics.areEqual(mediaPlayPauseActionViewModel.getState(), MediaSessionState.Paused.INSTANCE)))).value, null, "PlayPauseAction.cornerRadius", null, composerStartRestartGroup, 384, 10);
            composer2 = composerStartRestartGroup;
            Object objRememberedValue = composer2.rememberedValue();
            Composer.Companion companion2 = Composer.Companion;
            if (objRememberedValue == companion2.getEmpty()) {
                objRememberedValue = AnimatableKt.Animatable(1.0f, 0.01f);
                composer2.updateRememberedValue(objRememberedValue);
            }
            Animatable animatable = (Animatable) objRememberedValue;
            Object objRememberedValue2 = composer2.rememberedValue();
            if (objRememberedValue2 == companion2.getEmpty()) {
                objRememberedValue2 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer2);
                composer2.updateRememberedValue(objRememberedValue2);
            }
            ElementKey playPauseButton = Media.Elements.INSTANCE.getPlayPauseButton();
            MediaKt$$ExternalSyntheticLambda28 mediaKt$$ExternalSyntheticLambda28 = new MediaKt$$ExternalSyntheticLambda28();
            mediaKt$$ExternalSyntheticLambda28.f$0 = mediaPlayPauseActionViewModel;
            mediaKt$$ExternalSyntheticLambda28.f$1 = j;
            mediaKt$$ExternalSyntheticLambda28.f$2 = jM4523DpSizeYgX7TsA;
            mediaKt$$ExternalSyntheticLambda28.f$3 = animatable;
            mediaKt$$ExternalSyntheticLambda28.f$4 = (CoroutineScope) objRememberedValue2;
            mediaKt$$ExternalSyntheticLambda28.f$5 = stateM91animateDpAsStateAjpBEmI;
            mediaKt$$ExternalSyntheticLambda28.f$6 = j2;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(374571723, true, mediaKt$$ExternalSyntheticLambda28, composer2, 54);
            int i4 = ((i3 << 9) & 7168) | 438;
            modifier2 = companion;
            i2 = 1;
            contentScope2 = contentScope;
            contentScope2.Element(playPauseButton, modifier2, composableLambdaRememberComposableLambda, composer2, i4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            i2 = 1;
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            modifier2 = modifier;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            MediaKt$$ExternalSyntheticLambda27 mediaKt$$ExternalSyntheticLambda272 = new MediaKt$$ExternalSyntheticLambda27(i2);
            mediaKt$$ExternalSyntheticLambda272.f$0 = contentScope2;
            mediaKt$$ExternalSyntheticLambda272.f$1 = mediaPlayPauseActionViewModel;
            mediaKt$$ExternalSyntheticLambda272.f$2 = j;
            mediaKt$$ExternalSyntheticLambda272.f$3 = j2;
            mediaKt$$ExternalSyntheticLambda272.f$4 = function1;
            mediaKt$$ExternalSyntheticLambda272.f$5 = modifier2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup2.updateScope(mediaKt$$ExternalSyntheticLambda272);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0158  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void RevealedContent(com.android.systemui.media.remedia.ui.viewmodel.MediaSettingsButtonViewModel r20, kotlin.jvm.functions.Function0 r21, androidx.compose.ui.Modifier r22, androidx.compose.runtime.Composer r23, int r24) {
        /*
            Method dump skipped, instructions count: 436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.ui.compose.MediaKt.RevealedContent(com.android.systemui.media.remedia.ui.viewmodel.MediaSettingsButtonViewModel, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /* renamed from: SecondaryAction-V-9fs2A, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m6114SecondaryActionV9fs2A(com.android.compose.animation.scene.ContentScope r16, com.android.systemui.media.remedia.ui.viewmodel.MediaSecondaryActionViewModel r17, androidx.compose.ui.Modifier r18, java.lang.String r19, com.android.compose.animation.scene.ElementKey r20, long r21, androidx.compose.runtime.Composer r23, int r24, int r25) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.ui.compose.MediaKt.m6114SecondaryActionV9fs2A(com.android.compose.animation.scene.ContentScope, com.android.systemui.media.remedia.ui.viewmodel.MediaSecondaryActionViewModel, androidx.compose.ui.Modifier, java.lang.String, com.android.compose.animation.scene.ElementKey, long, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0078  */
    /* renamed from: SecondaryActionContent-sW7UJKQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m6115SecondaryActionContentsW7UJKQ(com.android.systemui.media.remedia.ui.viewmodel.MediaSecondaryActionViewModel r23, long r24, java.lang.String r26, androidx.compose.ui.Modifier r27, androidx.compose.runtime.Composer r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.ui.compose.MediaKt.m6115SecondaryActionContentsW7UJKQ(com.android.systemui.media.remedia.ui.viewmodel.MediaSecondaryActionViewModel, long, java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void SeekBarThumb(MutableInteractionSource mutableInteractionSource, SliderColors sliderColors, Modifier modifier, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(646198372);
        int i2 = i | (composerStartRestartGroup.changed(sliderColors) ? 32 : 16) | 384;
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            modifier = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(646198372, i2, -1, "com.android.systemui.media.remedia.ui.compose.SeekBarThumb (Media.kt:1205)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt.mutableStateListOf();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            SnapshotStateList snapshotStateList = (SnapshotStateList) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new MediaKt$SeekBarThumb$1$1(mutableInteractionSource, snapshotStateList, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            EffectsKt.LaunchedEffect(mutableInteractionSource, (Function2) objRememberedValue2, composerStartRestartGroup, 6);
            SpacerKt.Spacer(BackgroundKt.m138backgroundbw27NRU(HoverableKt.hoverable(SizeKt.m506sizeVpY3zN4(modifier, Dp.m4514constructorimpl(4.0f), Dp.m4514constructorimpl(16.0f)), mutableInteractionSource, true), sliderColors.m1608getThumbColor0d7_KjU(), RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(Dp.m4514constructorimpl(16.0f))), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            MediaKt$$ExternalSyntheticLambda47 mediaKt$$ExternalSyntheticLambda47 = new MediaKt$$ExternalSyntheticLambda47(1);
            mediaKt$$ExternalSyntheticLambda47.f$0 = mutableInteractionSource;
            mediaKt$$ExternalSyntheticLambda47.f$1 = sliderColors;
            mediaKt$$ExternalSyntheticLambda47.f$2 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(mediaKt$$ExternalSyntheticLambda47);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01bc  */
    /* renamed from: SeekBarTrack-XTfNENU, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m6116SeekBarTrackXTfNENU(androidx.compose.material3.SliderState r24, boolean r25, androidx.compose.material3.SliderColors r26, boolean r27, androidx.compose.ui.Modifier r28, float r29, float r30, float r31, androidx.compose.runtime.Composer r32, int r33) {
        /*
            Method dump skipped, instructions count: 540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.ui.compose.MediaKt.m6116SeekBarTrackXTfNENU(androidx.compose.material3.SliderState, boolean, androidx.compose.material3.SliderColors, boolean, androidx.compose.ui.Modifier, float, float, float, androidx.compose.runtime.Composer, int):void");
    }

    public static final void TimestampText(Composer composer, int i, String str) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(848584268);
        int i2 = i | (composerStartRestartGroup.changed(str) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(848584268, i2, -1, "com.android.systemui.media.remedia.ui.compose.TimestampText (Media.kt:1731)");
            }
            composer2 = composerStartRestartGroup;
            TextKt.m1734TextNvy7gAk(str, PaddingKt.m464padding3ABfNKs(SizeKt.m511widthInVpY3zN4$default(Modifier.Companion, Dp.m4514constructorimpl(48.0f), 0.0f, 2), Dp.m4514constructorimpl(4.0f)), Color.Companion.m3029getWhite0d7_KjU(), null, TextUnitKt.getSp(12), null, null, null, 0L, null, TextAlign.m4450boximpl(TextAlign.Companion.m4452getCentere0LSkKk()), 0L, 0, false, 1, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 0).getLabelMedium(), composer2, (i2 & 14) | 25008, 24576, 113640);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            MediaKt$$ExternalSyntheticLambda53 mediaKt$$ExternalSyntheticLambda53 = new MediaKt$$ExternalSyntheticLambda53();
            mediaKt$$ExternalSyntheticLambda53.f$0 = str;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(mediaKt$$ExternalSyntheticLambda53);
        }
    }

    public static final <T> T rememberLastNonNull(T t, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1013863907, i, -1, "com.android.systemui.media.remedia.ui.compose.rememberLastNonNull (Media.kt:1992)");
        }
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new Ref();
            composer.updateRememberedValue(objRememberedValue);
        }
        Ref ref = (Ref) objRememberedValue;
        if (t == null) {
            t = (T) ref.getValue();
        }
        ref.setValue(t);
        T t2 = (T) ref.getValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return t2;
    }

    public static final SceneKey toScene(MediaPresentationStyle mediaPresentationStyle) {
        int iOrdinal = mediaPresentationStyle.ordinal();
        if (iOrdinal == 0) {
            return Media.Scenes.INSTANCE.getDefault();
        }
        if (iOrdinal == 1) {
            return Media.Scenes.INSTANCE.getLarge();
        }
        if (iOrdinal == 2) {
            return Media.Scenes.INSTANCE.getCompressed();
        }
        if (iOrdinal == 3) {
            return Media.Scenes.INSTANCE.getCompact();
        }
        if (iOrdinal == 4) {
            return Media.Scenes.INSTANCE.getThumbnail();
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
