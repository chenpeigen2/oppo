package com.oplus.systemui.scenario.host.impl.domain.binder;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Path;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.SizeTransform;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.systemui.qs.base.scenario.PrivacyScenarioCapsuleViewModel;
import com.oplus.systemui.qs.base.spotlight.SharedSpotLightEffect;
import com.oplus.systemui.qs.base.spotlight.SpotLightFrameLayout;
import com.oplus.systemui.qs.base.tile.PressFeedbackHelper;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.scenario.domain.viewmodel.PrivacyScenarioCapsuleViewModelImpl;
import com.oplus.systemui.scenario.host.impl.ui.composable.LocalViewsMapKt;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ScenarioCapsuleViewBinder {
    private static final String KEY_CAMERA_ICON = "CameraCapsuleIcon";
    private static final String KEY_CAPSULE_BG = "CapsuleBackground";
    private static final String KEY_LOCATION_ICON = "LocationCapsuleIcon";
    private static final String KEY_MIC_ICON = "MicrophoneCapsuleIcon";
    private static final String KEY_PRIVACY_TEXT = "PrivacyCapsuleText";
    private static final String KEY_SCENARIO_ICON = "ScenarioCapsuleIcon";
    private static final String KEY_SCENARIO_TEXT = "ScenarioCapsuleText";
    private static final String KEY_SECURITY_ICON = "SecurityCapsuleIcon";
    private static final String PREFIX_PRIVACY = "Privacy";
    private static final String PREFIX_SCENARIO = "Scenario";
    private static final String TAG = "ScenarioCapsuleViewBinder";
    private static final ContentTransform capsuleContentTransform;
    private static final EnterTransition capsuleEnterTransition;
    private static final ExitTransition capsuleExitTransition;
    private static final ContentTransform capsuleNoneTransform;
    private static final ContentTransform capsuleVisibilityTransform;
    private static final SpringSpec floatSizeSpring;
    private static final SpringSpec floatVisibilitySpring;
    private static final EnterTransition imageEnterTransition;
    private static final ExitTransition imageExitTransition;
    private static final SpringSpec intSizeSpring;
    public static final ScenarioCapsuleViewBinder INSTANCE = new ScenarioCapsuleViewBinder();
    private static final ProvidableCompositionLocal<PrivacyScenarioCapsuleViewModel> LocalViewModel = CompositionLocalKt.staticCompositionLocalOf(new ScenarioCapsuleViewBinder$$ExternalSyntheticLambda0(0));
    private static final ProvidableCompositionLocal<Boolean> LocalFirstLaunch = CompositionLocalKt.compositionLocalOf(SnapshotStateKt.structuralEqualityPolicy(), new ScenarioCapsuleViewBinder$$ExternalSyntheticLambda0(1));

    public static ContentTransform $r8$lambda$1YZQRi4b4HMLpSRi8M0VXO8yuis(boolean z, AnimatedContentTransitionScope animatedContentTransitionScope) {
        return !z ? capsuleNoneTransform : (animatedContentTransitionScope.getInitialState() == null || animatedContentTransitionScope.getTargetState() == null) ? capsuleVisibilityTransform : capsuleContentTransform;
    }

    static {
        SpringSpec springSpecSpring$default = AnimationSpecKt.spring$default(1.0f, 438.65f, null, 4);
        floatVisibilitySpring = springSpecSpring$default;
        SpringSpec springSpecSpring$default2 = AnimationSpecKt.spring$default(0.8f, 438.65f, null, 4);
        floatSizeSpring = springSpecSpring$default2;
        SpringSpec springSpecSpring$default3 = AnimationSpecKt.spring$default(0.8f, 438.65f, null, 4);
        intSizeSpring = springSpecSpring$default3;
        EnterTransition enterTransitionPlus = EnterExitTransitionKt.m54scaleInL8ZKhE$default(springSpecSpring$default2, 0.0f, 0L, 6).plus(EnterExitTransitionKt.fadeIn$default(springSpecSpring$default2, 2));
        Alignment.Companion companion = Alignment.Companion;
        imageEnterTransition = enterTransitionPlus.plus(EnterExitTransitionKt.expandHorizontally$default(springSpecSpring$default3, companion.getCenterHorizontally(), 12));
        imageExitTransition = EnterExitTransitionKt.m56scaleOutL8ZKhE$default(springSpecSpring$default2, 0.0f, 0L, 6).plus(EnterExitTransitionKt.fadeOut$default(springSpecSpring$default2, 2)).plus(EnterExitTransitionKt.shrinkHorizontally$default(springSpecSpring$default3, companion.getCenterHorizontally(), 12));
        EnterTransition enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default(springSpecSpring$default, 2);
        capsuleEnterTransition = enterTransitionFadeIn$default;
        ExitTransition exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default(springSpecSpring$default, 2);
        capsuleExitTransition = exitTransitionFadeOut$default;
        capsuleVisibilityTransform = new ContentTransform(enterTransitionFadeIn$default, exitTransitionFadeOut$default, (SizeTransform) null, 4);
        capsuleContentTransform = new ContentTransform(EnterExitTransitionKt.fadeIn$default(springSpecSpring$default2, 2).plus(EnterExitTransitionKt.m54scaleInL8ZKhE$default(springSpecSpring$default2, 0.6f, 0L, 4)), EnterExitTransitionKt.fadeOut$default(springSpecSpring$default2, 2).plus(EnterExitTransitionKt.m56scaleOutL8ZKhE$default(springSpecSpring$default2, 0.6f, 0L, 4)), AnimatedContentKt.SizeTransform(false, new ScenarioCapsuleViewBinder$$ExternalSyntheticLambda2()), 4);
        capsuleNoneTransform = new ContentTransform(EnterTransition.Companion.getNone(), ExitTransition.Companion.getNone(), (SizeTransform) null, 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void CapsuleAnimatedContent(androidx.compose.ui.Modifier r13, kotlin.jvm.functions.Function3 r14, androidx.compose.runtime.Composer r15, int r16) {
        /*
            r12 = this;
            r0 = -1787325807(0xffffffff95779291, float:-4.9996873E-26)
            androidx.compose.runtime.Composer r8 = r15.startRestartGroup(r0)
            r1 = r16 | 6
            boolean r2 = r8.changedInstance(r12)
            if (r2 == 0) goto L12
            r2 = 256(0x100, float:3.59E-43)
            goto L14
        L12:
            r2 = 128(0x80, float:1.8E-43)
        L14:
            r1 = r1 | r2
            r2 = r1 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            r4 = 0
            r11 = 1
            if (r2 == r3) goto L1f
            r2 = r11
            goto L20
        L1f:
            r2 = r4
        L20:
            r3 = r1 & 1
            boolean r2 = r8.shouldExecute(r2, r3)
            if (r2 == 0) goto Lba
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r13 == 0) goto L36
            r13 = -1
            java.lang.String r3 = "com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioCapsuleViewBinder.CapsuleAnimatedContent (ScenarioCapsuleViewBinder.kt:557)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r13, r3)
        L36:
            androidx.compose.runtime.ProvidableCompositionLocal<com.oplus.systemui.qs.base.scenario.PrivacyScenarioCapsuleViewModel> r13 = com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioCapsuleViewBinder.LocalViewModel
            java.lang.Object r13 = r8.consume(r13)
            com.oplus.systemui.qs.base.scenario.PrivacyScenarioCapsuleViewModel r13 = (com.oplus.systemui.qs.base.scenario.PrivacyScenarioCapsuleViewModel) r13
            kotlinx.coroutines.flow.StateFlow r0 = r13.getCapsuleState()
            r1 = 0
            androidx.compose.runtime.State r0 = androidx.compose.runtime.SnapshotStateKt.collectAsState(r0, r1, r8, r4, r11)
            com.oplus.systemui.qs.scenario.domain.viewmodel.PrivacyScenarioCapsuleViewModelImpl r13 = (com.oplus.systemui.qs.scenario.domain.viewmodel.PrivacyScenarioCapsuleViewModelImpl) r13
            boolean r13 = r13.isAnimationEnable()
            java.lang.Object r3 = r0.getValue()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r4 = "CapsuleAnimatedContent: capsuleState="
            java.lang.String r5 = ", animationEnable="
            java.lang.String r3 = com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0.m(r4, r3, r5, r13)
            r4 = 8
            java.lang.String r5 = "QuickSettings"
            java.lang.String r6 = "ScenarioCapsuleViewBinder"
            com.oplusos.systemui.common.util.LogUtil.i$default(r5, r6, r3, r1, r4)
            java.lang.Object r0 = r0.getValue()
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r4 = r0.getCenter()
            boolean r0 = r8.changed(r13)
            java.lang.Object r3 = r8.rememberedValue()
            if (r0 != 0) goto L83
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r3 != r0) goto L90
        L83:
            com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioCapsuleViewBinder$$ExternalSyntheticLambda13 r3 = new com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioCapsuleViewBinder$$ExternalSyntheticLambda13
            r3.<init>()
            r3.f$0 = r13
            java.lang.invoke.VarHandle.storeStoreFence()
            r8.updateRememberedValue(r3)
        L90:
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioCapsuleViewBinder$$ExternalSyntheticLambda14 r13 = new com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioCapsuleViewBinder$$ExternalSyntheticLambda14
            r13.<init>()
            r13.f$0 = r14
            java.lang.invoke.VarHandle.storeStoreFence()
            r0 = 54
            r5 = -1022976601(0xffffffffc3069da7, float:-134.61583)
            androidx.compose.runtime.internal.ComposableLambda r7 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r5, r11, r13, r8, r0)
            r9 = 1575984(0x180c30, float:2.208424E-39)
            r10 = 48
            r5 = 0
            r6 = 0
            androidx.compose.animation.AnimatedContentKt.AnimatedContent(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r13 == 0) goto Lb8
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lb8:
            r13 = r2
            goto Lbd
        Lba:
            r8.skipToGroupEnd()
        Lbd:
            androidx.compose.runtime.ScopeUpdateScope r0 = r8.endRestartGroup()
            if (r0 == 0) goto Ld4
            com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioCapsuleViewBinder$$ExternalSyntheticLambda12 r1 = new com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioCapsuleViewBinder$$ExternalSyntheticLambda12
            r1.<init>(r11)
            r1.f$0 = r12
            r1.f$1 = r13
            r1.f$2 = r14
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.updateScope(r1)
        Ld4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioCapsuleViewBinder.CapsuleAnimatedContent(androidx.compose.ui.Modifier, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int):void");
    }

    public final void CapsuleAnimatedVisibility(Modifier modifier, Function2 function2, Composer composer, int i) {
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1624138545);
        int i2 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i | (composerStartRestartGroup.changedInstance(this) ? 256 : 128);
        int i3 = 0;
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1624138545, i2, -1, "com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioCapsuleViewBinder.CapsuleAnimatedVisibility (ScenarioCapsuleViewBinder.kt:521)");
            }
            PrivacyScenarioCapsuleViewModel privacyScenarioCapsuleViewModel = (PrivacyScenarioCapsuleViewModel) composerStartRestartGroup.consume(LocalViewModel);
            State stateCollectAsState = SnapshotStateKt.collectAsState(privacyScenarioCapsuleViewModel.getShowCapsule(), null, composerStartRestartGroup, 0, 1);
            boolean zIsAnimationEnable = ((PrivacyScenarioCapsuleViewModelImpl) privacyScenarioCapsuleViewModel).isAnimationEnable();
            EnterTransition none = zIsAnimationEnable ? capsuleEnterTransition : EnterTransition.Companion.getNone();
            ExitTransition none2 = zIsAnimationEnable ? capsuleExitTransition : ExitTransition.Companion.getNone();
            LogUtil.i$default(LogUtil.TAG_QS, TAG, PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("CapsuleAnimatedVisibility: showCapsule=", ", animationEnable=", ((Boolean) stateCollectAsState.getValue()).booleanValue(), zIsAnimationEnable), null, 8);
            boolean zBooleanValue = ((Boolean) stateCollectAsState.getValue()).booleanValue();
            ScenarioCapsuleViewBinder$$ExternalSyntheticLambda11 scenarioCapsuleViewBinder$$ExternalSyntheticLambda11 = new ScenarioCapsuleViewBinder$$ExternalSyntheticLambda11(i3);
            scenarioCapsuleViewBinder$$ExternalSyntheticLambda11.f$0 = function2;
            VarHandle.storeStoreFence();
            modifier2 = modifier;
            AnimatedVisibilityKt.AnimatedVisibility(zBooleanValue, modifier2, none, none2, (String) null, ComposableLambdaKt.rememberComposableLambda(1457150375, true, scenarioCapsuleViewBinder$$ExternalSyntheticLambda11, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 << 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 196608, 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            modifier2 = modifier;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ScenarioCapsuleViewBinder$$ExternalSyntheticLambda12 scenarioCapsuleViewBinder$$ExternalSyntheticLambda12 = new ScenarioCapsuleViewBinder$$ExternalSyntheticLambda12(i3);
            scenarioCapsuleViewBinder$$ExternalSyntheticLambda12.f$0 = this;
            scenarioCapsuleViewBinder$$ExternalSyntheticLambda12.f$1 = modifier2;
            scenarioCapsuleViewBinder$$ExternalSyntheticLambda12.f$2 = function2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(scenarioCapsuleViewBinder$$ExternalSyntheticLambda12);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void CapsuleBackground(androidx.compose.ui.Modifier r10, androidx.compose.runtime.Composer r11, int r12) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioCapsuleViewBinder.CapsuleBackground(androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void CapsuleContent(androidx.compose.runtime.Composer r10, int r11) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioCapsuleViewBinder.CapsuleContent(androidx.compose.runtime.Composer, int):void");
    }

    public final void CapsuleDecorProvider(PrivacyScenarioCapsuleViewModel privacyScenarioCapsuleViewModel, Function2 function2, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1029981564);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(privacyScenarioCapsuleViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? composerStartRestartGroup.changed(this) : composerStartRestartGroup.changedInstance(this) ? 256 : 128;
        }
        int i3 = 0;
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1029981564, i2, -1, "com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioCapsuleViewBinder.CapsuleDecorProvider (ScenarioCapsuleViewBinder.kt:199)");
            }
            Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            boolean zChanged = composerStartRestartGroup.changed((Configuration) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalConfiguration())) | composerStartRestartGroup.changed(context);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = QsColorUtil.createDarkColorContext(context, QsColorUtil.isNeedDarkThemeColor(context, false));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Context context2 = (Context) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                objRememberedValue2 = new ConcurrentHashMap();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ProvidedValue[] providedValueArr = {AndroidCompositionLocals_androidKt.getLocalContext().provides(context2), LocalViewModel.provides(privacyScenarioCapsuleViewModel), LocalViewsMapKt.getLocalViewsMap().provides((ConcurrentHashMap) objRememberedValue2)};
            ScenarioCapsuleViewBinder$$ExternalSyntheticLambda4 scenarioCapsuleViewBinder$$ExternalSyntheticLambda4 = new ScenarioCapsuleViewBinder$$ExternalSyntheticLambda4(i3);
            scenarioCapsuleViewBinder$$ExternalSyntheticLambda4.f$0 = function2;
            VarHandle.storeStoreFence();
            CompositionLocalKt.CompositionLocalProvider(providedValueArr, ComposableLambdaKt.rememberComposableLambda(-1761375684, true, scenarioCapsuleViewBinder$$ExternalSyntheticLambda4, composerStartRestartGroup, 54), composerStartRestartGroup, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ScenarioCapsuleViewBinder$$ExternalSyntheticLambda5 scenarioCapsuleViewBinder$$ExternalSyntheticLambda5 = new ScenarioCapsuleViewBinder$$ExternalSyntheticLambda5();
            scenarioCapsuleViewBinder$$ExternalSyntheticLambda5.f$0 = this;
            scenarioCapsuleViewBinder$$ExternalSyntheticLambda5.f$1 = privacyScenarioCapsuleViewModel;
            scenarioCapsuleViewBinder$$ExternalSyntheticLambda5.f$2 = function2;
            scenarioCapsuleViewBinder$$ExternalSyntheticLambda5.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(scenarioCapsuleViewBinder$$ExternalSyntheticLambda5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void CapsuleImage(java.lang.String r17, int r18, androidx.compose.ui.Modifier r19, kotlin.jvm.functions.Function0 r20, androidx.compose.runtime.Composer r21, int r22) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioCapsuleViewBinder.CapsuleImage(java.lang.String, int, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0175  */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void CapsuleText(androidx.compose.foundation.layout.RowScope r21, java.lang.String r22, int r23, androidx.compose.ui.Modifier r24, kotlin.jvm.functions.Function0 r25, androidx.compose.runtime.Composer r26, int r27) {
        /*
            Method dump skipped, instructions count: 449
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioCapsuleViewBinder.CapsuleText(androidx.compose.foundation.layout.RowScope, java.lang.String, int, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    public final void FirstLaunchProvider(Function2 function2, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-2091539408);
        int i2 = i | (composerStartRestartGroup.changedInstance(this) ? 32 : 16);
        int i3 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2091539408, i2, -1, "com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioCapsuleViewBinder.FirstLaunchProvider (ScenarioCapsuleViewBinder.kt:541)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt.mutableStateOf(Boolean.TRUE, SnapshotStateKt.structuralEqualityPolicy());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            Unit unit = Unit.INSTANCE;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new ScenarioCapsuleViewBinder$FirstLaunchProvider$1$1(mutableState, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            EffectsKt.LaunchedEffect(unit, (Function2) objRememberedValue2, composerStartRestartGroup, 6);
            ProvidableCompositionLocal<Boolean> providableCompositionLocal = LocalFirstLaunch;
            Boolean bool = (Boolean) mutableState.getValue();
            bool.getClass();
            ProvidedValue providedValueProvides = providableCompositionLocal.provides(bool);
            ScenarioCapsuleViewBinder$$ExternalSyntheticLambda4 scenarioCapsuleViewBinder$$ExternalSyntheticLambda4 = new ScenarioCapsuleViewBinder$$ExternalSyntheticLambda4(i3);
            scenarioCapsuleViewBinder$$ExternalSyntheticLambda4.f$0 = function2;
            VarHandle.storeStoreFence();
            CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(498583408, true, scenarioCapsuleViewBinder$$ExternalSyntheticLambda4, composerStartRestartGroup, 54), composerStartRestartGroup, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ScenarioCapsuleViewBinder$$ExternalSyntheticLambda3 scenarioCapsuleViewBinder$$ExternalSyntheticLambda3 = new ScenarioCapsuleViewBinder$$ExternalSyntheticLambda3(3);
            scenarioCapsuleViewBinder$$ExternalSyntheticLambda3.f$0 = this;
            scenarioCapsuleViewBinder$$ExternalSyntheticLambda3.f$1 = function2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(scenarioCapsuleViewBinder$$ExternalSyntheticLambda3);
        }
    }

    public final void ImageAnimatedVisibility(Function0 function0, Modifier modifier, Function2 function2, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1626208009);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= (i & 4096) == 0 ? composerStartRestartGroup.changed(this) : composerStartRestartGroup.changedInstance(this) ? 2048 : 1024;
        }
        boolean z = false;
        int i4 = 1;
        if (composerStartRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            Modifier.Companion companion = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1626208009, i3, -1, "com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioCapsuleViewBinder.ImageAnimatedVisibility (ScenarioCapsuleViewBinder.kt:588)");
            }
            PrivacyScenarioCapsuleViewModel privacyScenarioCapsuleViewModel = (PrivacyScenarioCapsuleViewModel) composerStartRestartGroup.consume(LocalViewModel);
            boolean zBooleanValue = ((Boolean) composerStartRestartGroup.consume(LocalFirstLaunch)).booleanValue();
            boolean zBooleanValue2 = ((Boolean) function0.invoke()).booleanValue();
            if (!zBooleanValue && ((PrivacyScenarioCapsuleViewModelImpl) privacyScenarioCapsuleViewModel).isAnimationEnable()) {
                z = true;
            }
            EnterTransition none = z ? imageEnterTransition : EnterTransition.Companion.getNone();
            ExitTransition none2 = z ? imageExitTransition : ExitTransition.Companion.getNone();
            ScenarioCapsuleViewBinder$$ExternalSyntheticLambda11 scenarioCapsuleViewBinder$$ExternalSyntheticLambda11 = new ScenarioCapsuleViewBinder$$ExternalSyntheticLambda11(i4);
            scenarioCapsuleViewBinder$$ExternalSyntheticLambda11.f$0 = function2;
            VarHandle.storeStoreFence();
            AnimatedVisibilityKt.AnimatedVisibility(zBooleanValue2, companion, none, none2, (String) null, ComposableLambdaKt.rememberComposableLambda(1272470497, true, scenarioCapsuleViewBinder$$ExternalSyntheticLambda11, composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 196608, 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier = companion;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ScenarioCapsuleViewBinder$$ExternalSyntheticLambda29 scenarioCapsuleViewBinder$$ExternalSyntheticLambda29 = new ScenarioCapsuleViewBinder$$ExternalSyntheticLambda29();
            scenarioCapsuleViewBinder$$ExternalSyntheticLambda29.f$0 = this;
            scenarioCapsuleViewBinder$$ExternalSyntheticLambda29.f$1 = function0;
            scenarioCapsuleViewBinder$$ExternalSyntheticLambda29.f$2 = modifier;
            scenarioCapsuleViewBinder$$ExternalSyntheticLambda29.f$3 = function2;
            scenarioCapsuleViewBinder$$ExternalSyntheticLambda29.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(scenarioCapsuleViewBinder$$ExternalSyntheticLambda29);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0252  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void PrivacyIcons(java.lang.String r20, androidx.compose.runtime.State r21, androidx.compose.runtime.Composer r22, int r23) {
        /*
            Method dump skipped, instructions count: 672
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioCapsuleViewBinder.PrivacyIcons(java.lang.String, androidx.compose.runtime.State, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void PrivacySection(androidx.compose.runtime.Composer r14, int r15) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioCapsuleViewBinder.PrivacySection(androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x014c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ScenarioSection(androidx.compose.runtime.Composer r18, int r19) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioCapsuleViewBinder.ScenarioSection(androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void SyncHostVisibility(android.view.View r7, androidx.compose.runtime.Composer r8, int r9) {
        /*
            r6 = this;
            r0 = -795048593(0xffffffffd09c856f, float:-2.1007923E10)
            androidx.compose.runtime.Composer r8 = r8.startRestartGroup(r0)
            boolean r1 = r8.changedInstance(r7)
            r2 = 2
            if (r1 == 0) goto L10
            r1 = 4
            goto L11
        L10:
            r1 = r2
        L11:
            r9 = r9 | r1
            boolean r1 = r8.changedInstance(r6)
            if (r1 == 0) goto L1b
            r1 = 32
            goto L1d
        L1b:
            r1 = 16
        L1d:
            r9 = r9 | r1
            r1 = r9 & 19
            r3 = 18
            r4 = 0
            r5 = 1
            if (r1 == r3) goto L28
            r1 = r5
            goto L29
        L28:
            r1 = r4
        L29:
            r3 = r9 & 1
            boolean r1 = r8.shouldExecute(r1, r3)
            if (r1 == 0) goto L9b
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L3d
            r1 = -1
            java.lang.String r3 = "com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioCapsuleViewBinder.SyncHostVisibility (ScenarioCapsuleViewBinder.kt:224)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r9, r1, r3)
        L3d:
            androidx.compose.runtime.ProvidableCompositionLocal<com.oplus.systemui.qs.base.scenario.PrivacyScenarioCapsuleViewModel> r9 = com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioCapsuleViewBinder.LocalViewModel
            java.lang.Object r9 = r8.consume(r9)
            com.oplus.systemui.qs.base.scenario.PrivacyScenarioCapsuleViewModel r9 = (com.oplus.systemui.qs.base.scenario.PrivacyScenarioCapsuleViewModel) r9
            kotlinx.coroutines.flow.StateFlow r9 = r9.getShowCapsule()
            r0 = 0
            androidx.compose.runtime.State r9 = androidx.compose.runtime.SnapshotStateKt.collectAsState(r9, r0, r8, r4, r5)
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalConfiguration()
            java.lang.Object r0 = r8.consume(r0)
            android.content.res.Configuration r0 = (android.content.res.Configuration) r0
            int r0 = r0.orientation
            if (r0 != r2) goto L5e
            r0 = r5
            goto L5f
        L5e:
            r0 = r4
        L5f:
            boolean r1 = r8.changed(r9)
            boolean r2 = r8.changed(r0)
            r1 = r1 | r2
            boolean r2 = r8.changedInstance(r7)
            r1 = r1 | r2
            java.lang.Object r2 = r8.rememberedValue()
            if (r1 != 0) goto L7b
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto L8c
        L7b:
            com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioCapsuleViewBinder$$ExternalSyntheticLambda9 r2 = new com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioCapsuleViewBinder$$ExternalSyntheticLambda9
            r2.<init>()
            r2.f$0 = r0
            r2.f$1 = r7
            r2.f$2 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r8.updateRememberedValue(r2)
        L8c:
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            androidx.compose.runtime.EffectsKt.SideEffect(r2, r8, r4)
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L9e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L9e
        L9b:
            r8.skipToGroupEnd()
        L9e:
            androidx.compose.runtime.ScopeUpdateScope r8 = r8.endRestartGroup()
            if (r8 == 0) goto Lb3
            com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioCapsuleViewBinder$$ExternalSyntheticLambda3 r9 = new com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioCapsuleViewBinder$$ExternalSyntheticLambda3
            r9.<init>(r5)
            r9.f$0 = r6
            r9.f$1 = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            r8.updateScope(r9)
        Lb3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioCapsuleViewBinder.SyncHostVisibility(android.view.View, androidx.compose.runtime.Composer, int):void");
    }

    public final View bind(ViewGroup viewGroup, final PrivacyScenarioCapsuleViewModel privacyScenarioCapsuleViewModel) {
        final Context context = viewGroup.getContext();
        SpotLightFrameLayout spotLightFrameLayout = new SpotLightFrameLayout(context) { // from class: com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioCapsuleViewBinder$bind$flContainer$1
            public final PressFeedbackHelper.QsTilePressFeedback pressFeedbackHelper;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0, 0, 14, null);
                context.getClass();
                this.pressFeedbackHelper = new PressFeedbackHelper.QsTilePressFeedback(this);
            }

            @Override // com.oplus.systemui.qs.base.spotlight.SpotLightFrameLayout, android.view.ViewGroup, android.view.View
            public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
                PressFeedbackHelper.onTouchPressEvent(motionEvent, this.pressFeedbackHelper);
                return super.dispatchTouchEvent(motionEvent);
            }

            public final PressFeedbackHelper.QsTilePressFeedback getPressFeedbackHelper() {
                return this.pressFeedbackHelper;
            }

            @Override // com.oplus.systemui.qs.base.spotlight.SpotLightFrameLayout, com.android.systemui.plugins.qs.IQSSpotLightConfig
            public int getSpotLightType() {
                return 1;
            }

            @Override // com.android.systemui.plugins.qs.IQSSpotLightConfig
            public final boolean isViewSupportSpotLight() {
                return !((PrivacyScenarioCapsuleViewModelImpl) this.$viewModel).shouldHideSpotLight();
            }

            @Override // android.view.View
            public final void onSizeChanged(int i, int i2, int i3, int i4) {
                super.onSizeChanged(i, i2, i3, i4);
                SharedSpotLightEffect.updateBounds(this, getWidth(), getHeight());
            }

            @Override // com.oplus.systemui.qs.base.spotlight.SpotLightFrameLayout, com.android.systemui.plugins.qs.IQSSpotLightConfig
            public final void updateSpotLightPath(Path path, Object obj) throws Resources.NotFoundException {
                float dimension = getResources().getDimension(R.dimen.oplus_qs_customizer_btn_corner);
                path.addRoundRect(0.0f, 0.0f, getWidth(), getHeight(), dimension, dimension, Path.Direction.CW);
            }
        };
        spotLightFrameLayout.setClipToPadding(false);
        spotLightFrameLayout.setClipChildren(false);
        spotLightFrameLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
        ComposeView composeView = new ComposeView(viewGroup.getContext(), null, 0, 6, null);
        composeView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
        ScenarioCapsuleViewBinder$$ExternalSyntheticLambda3 scenarioCapsuleViewBinder$$ExternalSyntheticLambda3 = new ScenarioCapsuleViewBinder$$ExternalSyntheticLambda3(0);
        scenarioCapsuleViewBinder$$ExternalSyntheticLambda3.f$0 = privacyScenarioCapsuleViewModel;
        scenarioCapsuleViewBinder$$ExternalSyntheticLambda3.f$1 = viewGroup;
        VarHandle.storeStoreFence();
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(1972221644, true, scenarioCapsuleViewBinder$$ExternalSyntheticLambda3));
        spotLightFrameLayout.addView(composeView);
        viewGroup.addView(spotLightFrameLayout);
        return spotLightFrameLayout;
    }
}
