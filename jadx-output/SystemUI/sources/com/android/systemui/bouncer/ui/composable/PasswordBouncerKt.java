package com.android.systemui.bouncer.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.focus.FocusRequester;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class PasswordBouncerKt {
    /* JADX WARN: Removed duplicated region for block: B:33:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void DisableSoftKeyboard(boolean r7, kotlin.jvm.functions.Function2 r8, androidx.compose.runtime.Composer r9, int r10) {
        /*
            r0 = -548218341(0xffffffffdf52da1b, float:-1.5193486E19)
            androidx.compose.runtime.Composer r9 = r9.startRestartGroup(r0)
            r1 = r10 & 6
            r2 = 4
            if (r1 != 0) goto L17
            boolean r1 = r9.changed(r7)
            if (r1 == 0) goto L14
            r1 = r2
            goto L15
        L14:
            r1 = 2
        L15:
            r1 = r1 | r10
            goto L18
        L17:
            r1 = r10
        L18:
            r3 = r10 & 48
            if (r3 != 0) goto L28
            boolean r3 = r9.changedInstance(r8)
            if (r3 == 0) goto L25
            r3 = 32
            goto L27
        L25:
            r3 = 16
        L27:
            r1 = r1 | r3
        L28:
            r3 = r1 & 19
            r4 = 18
            r5 = 0
            r6 = 1
            if (r3 == r4) goto L32
            r3 = r6
            goto L33
        L32:
            r3 = r5
        L33:
            r4 = r1 & 1
            boolean r3 = r9.shouldExecute(r3, r4)
            if (r3 == 0) goto L8b
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L47
            r3 = -1
            java.lang.String r4 = "com.android.systemui.bouncer.ui.composable.DisableSoftKeyboard (PasswordBouncer.kt:276)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r3, r4)
        L47:
            r0 = r1 & 14
            if (r0 != r2) goto L4c
            r5 = r6
        L4c:
            java.lang.Object r0 = r9.rememberedValue()
            if (r5 != 0) goto L5a
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r0 != r1) goto L67
        L5a:
            com.android.systemui.bouncer.ui.composable.PasswordBouncerKt$DisableSoftKeyboard$1$1 r0 = new com.android.systemui.bouncer.ui.composable.PasswordBouncerKt$DisableSoftKeyboard$1$1
            r0.<init>()
            r0.$disabled = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateRememberedValue(r0)
        L67:
            androidx.compose.ui.platform.PlatformTextInputInterceptor r0 = (androidx.compose.ui.platform.PlatformTextInputInterceptor) r0
            com.android.systemui.bouncer.ui.composable.PasswordBouncerKt$$ExternalSyntheticLambda6 r1 = new com.android.systemui.bouncer.ui.composable.PasswordBouncerKt$$ExternalSyntheticLambda6
            r1.<init>(r6)
            r1.f$0 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r2 = 54
            r3 = -380117647(0xffffffffe957dd71, float:-1.6310299E25)
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r3, r6, r1, r9, r2)
            r2 = 48
            androidx.compose.ui.platform.PlatformTextInputModifierNodeKt.InterceptPlatformTextInput(r0, r1, r9, r2)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L8e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L8e
        L8b:
            r9.skipToGroupEnd()
        L8e:
            androidx.compose.runtime.ScopeUpdateScope r9 = r9.endRestartGroup()
            if (r9 == 0) goto La5
            com.android.systemui.bouncer.ui.composable.PasswordBouncerKt$$ExternalSyntheticLambda9 r0 = new com.android.systemui.bouncer.ui.composable.PasswordBouncerKt$$ExternalSyntheticLambda9
            r0.<init>()
            r0.f$0 = r7
            r0.f$1 = r8
            r0.f$2 = r10
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateScope(r0)
        La5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.composable.PasswordBouncerKt.DisableSoftKeyboard(boolean, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int):void");
    }

    public static final void DisableSoftKeyboardWhenNotVisible(ContentScope contentScope, Function2 function2, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-75323455);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(contentScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        int i3 = 0;
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-75323455, i2, -1, "com.android.systemui.bouncer.ui.composable.DisableSoftKeyboardWhenNotVisible (PasswordBouncer.kt:267)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                PasswordBouncerKt$$ExternalSyntheticLambda5 passwordBouncerKt$$ExternalSyntheticLambda5 = new PasswordBouncerKt$$ExternalSyntheticLambda5();
                passwordBouncerKt$$ExternalSyntheticLambda5.f$0 = contentScope;
                VarHandle.storeStoreFence();
                objRememberedValue = SnapshotStateKt.derivedStateOf(passwordBouncerKt$$ExternalSyntheticLambda5);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            boolean z = !((Boolean) ((State) objRememberedValue).getValue()).booleanValue();
            PasswordBouncerKt$$ExternalSyntheticLambda6 passwordBouncerKt$$ExternalSyntheticLambda6 = new PasswordBouncerKt$$ExternalSyntheticLambda6(0);
            passwordBouncerKt$$ExternalSyntheticLambda6.f$0 = function2;
            VarHandle.storeStoreFence();
            DisableSoftKeyboard(z, ComposableLambdaKt.rememberComposableLambda(1208020852, true, passwordBouncerKt$$ExternalSyntheticLambda6, composerStartRestartGroup, 54), composerStartRestartGroup, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            PasswordBouncerKt$$ExternalSyntheticLambda7 passwordBouncerKt$$ExternalSyntheticLambda7 = new PasswordBouncerKt$$ExternalSyntheticLambda7(i3);
            passwordBouncerKt$$ExternalSyntheticLambda7.f$0 = contentScope;
            passwordBouncerKt$$ExternalSyntheticLambda7.f$1 = function2;
            passwordBouncerKt$$ExternalSyntheticLambda7.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(passwordBouncerKt$$ExternalSyntheticLambda7);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0080  */
    /* renamed from: ImeSwitcherButton-RPmYEkk, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m5503ImeSwitcherButtonRPmYEkk(com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel r14, long r15, androidx.compose.runtime.Composer r17, int r18) {
        /*
            r3 = r15
            r0 = 1291784479(0x4cff111f, float:1.33728504E8)
            r1 = r17
            androidx.compose.runtime.Composer r8 = r1.startRestartGroup(r0)
            boolean r1 = r8.changedInstance(r14)
            if (r1 == 0) goto L12
            r1 = 4
            goto L13
        L12:
            r1 = 2
        L13:
            r1 = r18 | r1
            boolean r2 = r8.changed(r3)
            if (r2 == 0) goto L1e
            r2 = 32
            goto L20
        L1e:
            r2 = 16
        L20:
            r1 = r1 | r2
            r2 = r1 & 19
            r5 = 18
            r6 = 0
            if (r2 == r5) goto L2a
            r2 = 1
            goto L2b
        L2a:
            r2 = r6
        L2b:
            r5 = r1 & 1
            boolean r2 = r8.shouldExecute(r2, r5)
            if (r2 == 0) goto Lad
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L3f
            r2 = -1
            java.lang.String r5 = "com.android.systemui.bouncer.ui.composable.ImeSwitcherButton (PasswordBouncer.kt:236)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r5)
        L3f:
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalContext()
            java.lang.Object r0 = r8.consume(r0)
            r12 = r0
            android.content.Context r12 = (android.content.Context) r12
            r0 = 2131951821(0x7f1300cd, float:1.9540067E38)
            java.lang.String r13 = androidx.compose.ui.res.StringResources_androidKt.stringResource(r0, r8, r6)
            androidx.compose.material3.IconButtonDefaults r0 = androidx.compose.material3.IconButtonDefaults.INSTANCE
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r5 = r2.m3027getTransparent0d7_KjU()
            r1 = r1 & 112(0x70, float:1.57E-43)
            r10 = r1 | 6
            r11 = 12
            r1 = r5
            r5 = 0
            r9 = r8
            r7 = 0
            androidx.compose.material3.IconButtonColors r0 = r0.m1349filledIconButtonColorsro_MJ88(r1, r3, r5, r7, r9, r10, r11)
            boolean r1 = r9.changedInstance(r14)
            boolean r2 = r9.changedInstance(r12)
            r1 = r1 | r2
            java.lang.Object r2 = r9.rememberedValue()
            if (r1 != 0) goto L80
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto L8f
        L80:
            com.android.systemui.bouncer.ui.composable.PasswordBouncerKt$$ExternalSyntheticLambda0 r2 = new com.android.systemui.bouncer.ui.composable.PasswordBouncerKt$$ExternalSyntheticLambda0
            r2.<init>()
            r2.f$0 = r14
            r2.f$1 = r12
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateRememberedValue(r2)
        L8f:
            r1 = r2
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r8 = r9
            r9 = 0
            r10 = 22
            r2 = 0
            r3 = 0
            r5 = 0
            r6 = 2131234113(0x7f080d41, float:1.8084383E38)
            r11 = r15
            r4 = r0
            r7 = r13
            com.android.compose.PlatformButtonsKt.PlatformIconButton(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r9 = r8
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lb2
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lb2
        Lad:
            r11 = r3
            r9 = r8
            r9.skipToGroupEnd()
        Lb2:
            androidx.compose.runtime.ScopeUpdateScope r0 = r9.endRestartGroup()
            if (r0 == 0) goto Lc7
            com.android.systemui.bouncer.ui.composable.PasswordBouncerKt$$ExternalSyntheticLambda1 r1 = new com.android.systemui.bouncer.ui.composable.PasswordBouncerKt$$ExternalSyntheticLambda1
            r1.<init>()
            r1.f$0 = r14
            r1.f$1 = r11
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.updateScope(r1)
        Lc7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.composable.PasswordBouncerKt.m5503ImeSwitcherButtonRPmYEkk(com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel, long, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void PasswordBouncer(com.android.compose.animation.scene.ContentScope r21, com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel r22, androidx.compose.ui.Modifier r23, androidx.compose.runtime.Composer r24, int r25, int r26) {
        /*
            Method dump skipped, instructions count: 421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.composable.PasswordBouncerKt.PasswordBouncer(com.android.compose.animation.scene.ContentScope, com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void RequestFocus(FocusRequester focusRequester, PasswordBouncerViewModel passwordBouncerViewModel, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(232128157);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(focusRequester) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(passwordBouncerViewModel) ? 32 : 16;
        }
        int i3 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(232128157, i2, -1, "com.android.systemui.bouncer.ui.composable.RequestFocus (PasswordBouncer.kt:255)");
            }
            State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(passwordBouncerViewModel.isTextFieldFocusRequested(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            Boolean bool = (Boolean) stateCollectAsStateWithLifecycle.getValue();
            bool.booleanValue();
            boolean zChanged = ((i2 & 14) == 4) | composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new PasswordBouncerKt$RequestFocus$1$1(focusRequester, stateCollectAsStateWithLifecycle, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            EffectsKt.LaunchedEffect(bool, (Function2) objRememberedValue, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            PasswordBouncerKt$$ExternalSyntheticLambda7 passwordBouncerKt$$ExternalSyntheticLambda7 = new PasswordBouncerKt$$ExternalSyntheticLambda7(i3);
            passwordBouncerKt$$ExternalSyntheticLambda7.f$0 = focusRequester;
            passwordBouncerKt$$ExternalSyntheticLambda7.f$1 = passwordBouncerViewModel;
            passwordBouncerKt$$ExternalSyntheticLambda7.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(passwordBouncerKt$$ExternalSyntheticLambda7);
        }
    }

    /* renamed from: trailingIcons-3IgeMak, reason: not valid java name */
    public static final void m5504trailingIcons3IgeMak(PasswordBouncerViewModel passwordBouncerViewModel, long j, boolean z, boolean z2, Composer composer, int i) {
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        PasswordBouncerKt$$ExternalSyntheticLambda15 passwordBouncerKt$$ExternalSyntheticLambda15;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1855693395);
        int i2 = i | (composerStartRestartGroup.changedInstance(passwordBouncerViewModel) ? 4 : 2) | (composerStartRestartGroup.changed(j) ? 32 : 16) | (composerStartRestartGroup.changed(z) ? 256 : 128) | (composerStartRestartGroup.changed(z2) ? 2048 : 1024);
        int i3 = 0;
        int i4 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1855693395, i2, -1, "com.android.systemui.bouncer.ui.composable.trailingIcons (PasswordBouncer.kt:197)");
            }
            composerStartRestartGroup.startReplaceGroup(1857335611);
            if (z) {
                composerStartRestartGroup.startReplaceGroup(1857375322);
                m5503ImeSwitcherButtonRPmYEkk(passwordBouncerViewModel, j, composerStartRestartGroup, i2 & 126);
            } else {
                composerStartRestartGroup.startReplaceGroup(1848762933);
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                return;
            } else {
                passwordBouncerKt$$ExternalSyntheticLambda15 = new PasswordBouncerKt$$ExternalSyntheticLambda15(i3);
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                return;
            } else {
                passwordBouncerKt$$ExternalSyntheticLambda15 = new PasswordBouncerKt$$ExternalSyntheticLambda15(i4);
            }
        }
        passwordBouncerKt$$ExternalSyntheticLambda15.f$0 = passwordBouncerViewModel;
        passwordBouncerKt$$ExternalSyntheticLambda15.f$1 = j;
        passwordBouncerKt$$ExternalSyntheticLambda15.f$2 = z;
        passwordBouncerKt$$ExternalSyntheticLambda15.f$3 = z2;
        VarHandle.storeStoreFence();
        scopeUpdateScopeEndRestartGroup.updateScope(passwordBouncerKt$$ExternalSyntheticLambda15);
    }
}
