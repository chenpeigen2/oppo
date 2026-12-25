package com.android.compose.lifecycle;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import java.lang.invoke.VarHandle;
import kotlin.Deprecated;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class LaunchedEffectWithLifecycleKt {
    private static final String LaunchedEffectNoParamError = "LaunchedEffectWithLifecycle must provide one or more 'key' parameters that define the identity of the LaunchedEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key.";

    /* JADX WARN: Removed duplicated region for block: B:18:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LaunchedEffectWithLifecycle(java.lang.Object r9, java.lang.Object r10, java.lang.Object r11, androidx.lifecycle.Lifecycle r12, androidx.lifecycle.Lifecycle.State r13, kotlin.coroutines.CoroutineContext r14, kotlin.jvm.functions.Function2 r15, androidx.compose.runtime.Composer r16, int r17, int r18) {
        /*
            r6 = r16
            r0 = r17
            r1 = r18 & 8
            if (r1 == 0) goto L16
            androidx.compose.runtime.ProvidableCompositionLocal r12 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.getLocalLifecycleOwner()
            java.lang.Object r12 = r6.consume(r12)
            androidx.lifecycle.LifecycleOwner r12 = (androidx.lifecycle.LifecycleOwner) r12
            androidx.lifecycle.Lifecycle r12 = r12.getLifecycle()
        L16:
            r3 = r12
            r12 = r18 & 16
            if (r12 == 0) goto L1d
            androidx.lifecycle.Lifecycle$State r13 = androidx.lifecycle.Lifecycle.State.STARTED
        L1d:
            r4 = r13
            r12 = r18 & 32
            if (r12 == 0) goto L24
            kotlin.coroutines.EmptyCoroutineContext r14 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
        L24:
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L33
            r12 = -1
            java.lang.String r13 = "com.android.compose.lifecycle.LaunchedEffectWithLifecycle (LaunchedEffectWithLifecycle.kt:131)"
            r1 = -1160385385(0xffffffffbad5ec97, float:-0.001632112)
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r0, r12, r13)
        L33:
            kotlin.coroutines.CoroutineContext r12 = r6.getApplyCoroutineContext()
            boolean r13 = r6.changedInstance(r12)
            boolean r1 = r6.changedInstance(r14)
            r13 = r13 | r1
            boolean r1 = r6.changedInstance(r15)
            r13 = r13 | r1
            java.lang.Object r1 = r6.rememberedValue()
            if (r13 != 0) goto L53
            androidx.compose.runtime.Composer$Companion r13 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r13 = r13.getEmpty()
            if (r1 != r13) goto L65
        L53:
            com.android.compose.lifecycle.LaunchedEffectWithLifecycleKt$$ExternalSyntheticLambda0 r1 = new com.android.compose.lifecycle.LaunchedEffectWithLifecycleKt$$ExternalSyntheticLambda0
            r13 = 1
            r1.<init>(r13)
            r1.f$0 = r12
            r1.f$1 = r14
            r1.f$2 = r15
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.updateRememberedValue(r1)
        L65:
            r5 = r1
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r12 = 65534(0xfffe, float:9.1833E-41)
            r7 = r0 & r12
            r8 = 0
            r0 = r9
            r1 = r10
            r2 = r11
            com.android.compose.lifecycle.DisposableEffectWithLifecycleKt.DisposableEffectWithLifecycle(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L7d
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L7d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.lifecycle.LaunchedEffectWithLifecycleKt.LaunchedEffectWithLifecycle(java.lang.Object, java.lang.Object, java.lang.Object, androidx.lifecycle.Lifecycle, androidx.lifecycle.Lifecycle$State, kotlin.coroutines.CoroutineContext, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final LaunchedEffectWithLifecycleKt$launchEffect$$inlined$onDispose$1 launchEffect(CoroutineContext coroutineContext, CoroutineContext coroutineContext2, Function2 function2) {
        Job jobLaunch$default = BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(coroutineContext), coroutineContext2, null, function2, 2);
        LaunchedEffectWithLifecycleKt$launchEffect$$inlined$onDispose$1 launchedEffectWithLifecycleKt$launchEffect$$inlined$onDispose$1 = new LaunchedEffectWithLifecycleKt$launchEffect$$inlined$onDispose$1();
        launchedEffectWithLifecycleKt$launchEffect$$inlined$onDispose$1.$job$inlined = jobLaunch$default;
        VarHandle.storeStoreFence();
        return launchedEffectWithLifecycleKt$launchEffect$$inlined$onDispose$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LaunchedEffectWithLifecycle(java.lang.Object r7, androidx.lifecycle.Lifecycle r8, androidx.lifecycle.Lifecycle.State r9, kotlin.coroutines.CoroutineContext r10, kotlin.jvm.functions.Function2 r11, androidx.compose.runtime.Composer r12, int r13, int r14) {
        /*
            r0 = r14 & 2
            if (r0 == 0) goto L12
            androidx.compose.runtime.ProvidableCompositionLocal r8 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.getLocalLifecycleOwner()
            java.lang.Object r8 = r12.consume(r8)
            androidx.lifecycle.LifecycleOwner r8 = (androidx.lifecycle.LifecycleOwner) r8
            androidx.lifecycle.Lifecycle r8 = r8.getLifecycle()
        L12:
            r1 = r8
            r8 = r14 & 4
            if (r8 == 0) goto L19
            androidx.lifecycle.Lifecycle$State r9 = androidx.lifecycle.Lifecycle.State.STARTED
        L19:
            r2 = r9
            r8 = r14 & 8
            if (r8 == 0) goto L20
            kotlin.coroutines.EmptyCoroutineContext r10 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
        L20:
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L2f
            r8 = -1
            java.lang.String r9 = "com.android.compose.lifecycle.LaunchedEffectWithLifecycle (LaunchedEffectWithLifecycle.kt:63)"
            r14 = 1509093847(0x59f2f1d7, float:8.547856E15)
            androidx.compose.runtime.ComposerKt.traceEventStart(r14, r13, r8, r9)
        L2f:
            kotlin.coroutines.CoroutineContext r8 = r12.getApplyCoroutineContext()
            boolean r9 = r12.changedInstance(r8)
            boolean r14 = r12.changedInstance(r10)
            r9 = r9 | r14
            boolean r14 = r12.changedInstance(r11)
            r9 = r9 | r14
            java.lang.Object r14 = r12.rememberedValue()
            if (r9 != 0) goto L4f
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r14 != r9) goto L61
        L4f:
            com.android.compose.lifecycle.LaunchedEffectWithLifecycleKt$$ExternalSyntheticLambda0 r14 = new com.android.compose.lifecycle.LaunchedEffectWithLifecycleKt$$ExternalSyntheticLambda0
            r9 = 2
            r14.<init>(r9)
            r14.f$0 = r8
            r14.f$1 = r10
            r14.f$2 = r11
            java.lang.invoke.VarHandle.storeStoreFence()
            r12.updateRememberedValue(r14)
        L61:
            r3 = r14
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r5 = r13 & 1022(0x3fe, float:1.432E-42)
            r6 = 0
            r0 = r7
            r4 = r12
            com.android.compose.lifecycle.DisposableEffectWithLifecycleKt.DisposableEffectWithLifecycle(r0, r1, r2, r3, r4, r5, r6)
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L75
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L75:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.lifecycle.LaunchedEffectWithLifecycleKt.LaunchedEffectWithLifecycle(java.lang.Object, androidx.lifecycle.Lifecycle, androidx.lifecycle.Lifecycle$State, kotlin.coroutines.CoroutineContext, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LaunchedEffectWithLifecycle(java.lang.Object r8, java.lang.Object r9, androidx.lifecycle.Lifecycle r10, androidx.lifecycle.Lifecycle.State r11, kotlin.coroutines.CoroutineContext r12, kotlin.jvm.functions.Function2 r13, androidx.compose.runtime.Composer r14, int r15, int r16) {
        /*
            r1 = r16 & 4
            if (r1 == 0) goto L12
            androidx.compose.runtime.ProvidableCompositionLocal r10 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.getLocalLifecycleOwner()
            java.lang.Object r10 = r14.consume(r10)
            androidx.lifecycle.LifecycleOwner r10 = (androidx.lifecycle.LifecycleOwner) r10
            androidx.lifecycle.Lifecycle r10 = r10.getLifecycle()
        L12:
            r2 = r10
            r10 = r16 & 8
            if (r10 == 0) goto L19
            androidx.lifecycle.Lifecycle$State r11 = androidx.lifecycle.Lifecycle.State.STARTED
        L19:
            r3 = r11
            r10 = r16 & 16
            if (r10 == 0) goto L20
            kotlin.coroutines.EmptyCoroutineContext r12 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
        L20:
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L2f
            r10 = -1
            java.lang.String r11 = "com.android.compose.lifecycle.LaunchedEffectWithLifecycle (LaunchedEffectWithLifecycle.kt:99)"
            r1 = 39405367(0x2594737, float:1.596308E-37)
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r15, r10, r11)
        L2f:
            kotlin.coroutines.CoroutineContext r10 = r14.getApplyCoroutineContext()
            boolean r11 = r14.changedInstance(r10)
            boolean r1 = r14.changedInstance(r12)
            r11 = r11 | r1
            boolean r1 = r14.changedInstance(r13)
            r11 = r11 | r1
            java.lang.Object r1 = r14.rememberedValue()
            if (r11 != 0) goto L4f
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r1 != r11) goto L61
        L4f:
            com.android.compose.lifecycle.LaunchedEffectWithLifecycleKt$$ExternalSyntheticLambda0 r1 = new com.android.compose.lifecycle.LaunchedEffectWithLifecycleKt$$ExternalSyntheticLambda0
            r11 = 0
            r1.<init>(r11)
            r1.f$0 = r10
            r1.f$1 = r12
            r1.f$2 = r13
            java.lang.invoke.VarHandle.storeStoreFence()
            r14.updateRememberedValue(r1)
        L61:
            r4 = r1
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r6 = r15 & 8190(0x1ffe, float:1.1477E-41)
            r7 = 0
            r0 = r8
            r1 = r9
            r5 = r14
            com.android.compose.lifecycle.DisposableEffectWithLifecycleKt.DisposableEffectWithLifecycle(r0, r1, r2, r3, r4, r5, r6, r7)
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L76
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L76:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.lifecycle.LaunchedEffectWithLifecycleKt.LaunchedEffectWithLifecycle(java.lang.Object, java.lang.Object, androidx.lifecycle.Lifecycle, androidx.lifecycle.Lifecycle$State, kotlin.coroutines.CoroutineContext, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    @Deprecated
    public static final void LaunchedEffectWithLifecycle(Function2 function2, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1438467781);
        int i2 = i & 1;
        if (composerStartRestartGroup.shouldExecute(i2 != 0, i2)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1438467781, i, -1, "com.android.compose.lifecycle.LaunchedEffectWithLifecycle (LaunchedEffectWithLifecycle.kt:36)");
            }
            Path$$ExternalSyntheticBUOutline0.m$1(LaunchedEffectNoParamError);
            return;
        }
        composerStartRestartGroup.skipToGroupEnd();
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            LaunchedEffectWithLifecycleKt$$ExternalSyntheticLambda3 launchedEffectWithLifecycleKt$$ExternalSyntheticLambda3 = new LaunchedEffectWithLifecycleKt$$ExternalSyntheticLambda3();
            launchedEffectWithLifecycleKt$$ExternalSyntheticLambda3.f$0 = function2;
            launchedEffectWithLifecycleKt$$ExternalSyntheticLambda3.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(launchedEffectWithLifecycleKt$$ExternalSyntheticLambda3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LaunchedEffectWithLifecycle(java.lang.Object[] r7, androidx.lifecycle.Lifecycle r8, androidx.lifecycle.Lifecycle.State r9, kotlin.coroutines.CoroutineContext r10, kotlin.jvm.functions.Function2 r11, androidx.compose.runtime.Composer r12, int r13, int r14) {
        /*
            r0 = r14 & 2
            if (r0 == 0) goto L12
            androidx.compose.runtime.ProvidableCompositionLocal r8 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.getLocalLifecycleOwner()
            java.lang.Object r8 = r12.consume(r8)
            androidx.lifecycle.LifecycleOwner r8 = (androidx.lifecycle.LifecycleOwner) r8
            androidx.lifecycle.Lifecycle r8 = r8.getLifecycle()
        L12:
            r1 = r8
            r8 = r14 & 4
            if (r8 == 0) goto L19
            androidx.lifecycle.Lifecycle$State r9 = androidx.lifecycle.Lifecycle.State.STARTED
        L19:
            r2 = r9
            r8 = r14 & 8
            if (r8 == 0) goto L20
            kotlin.coroutines.EmptyCoroutineContext r10 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
        L20:
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L2f
            r8 = -1
            java.lang.String r9 = "com.android.compose.lifecycle.LaunchedEffectWithLifecycle (LaunchedEffectWithLifecycle.kt:162)"
            r14 = 495109962(0x1d82c74a, float:3.4616774E-21)
            androidx.compose.runtime.ComposerKt.traceEventStart(r14, r13, r8, r9)
        L2f:
            kotlin.coroutines.CoroutineContext r8 = r12.getApplyCoroutineContext()
            boolean r9 = r12.changedInstance(r8)
            boolean r14 = r12.changedInstance(r10)
            r9 = r9 | r14
            boolean r14 = r12.changedInstance(r11)
            r9 = r9 | r14
            java.lang.Object r14 = r12.rememberedValue()
            if (r9 != 0) goto L4f
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r14 != r9) goto L61
        L4f:
            com.android.compose.lifecycle.LaunchedEffectWithLifecycleKt$$ExternalSyntheticLambda0 r14 = new com.android.compose.lifecycle.LaunchedEffectWithLifecycleKt$$ExternalSyntheticLambda0
            r9 = 3
            r14.<init>(r9)
            r14.f$0 = r8
            r14.f$1 = r10
            r14.f$2 = r11
            java.lang.invoke.VarHandle.storeStoreFence()
            r12.updateRememberedValue(r14)
        L61:
            r3 = r14
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r5 = r13 & 1022(0x3fe, float:1.432E-42)
            r6 = 0
            r0 = r7
            r4 = r12
            com.android.compose.lifecycle.DisposableEffectWithLifecycleKt.DisposableEffectWithLifecycle(r0, r1, r2, r3, r4, r5, r6)
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L75
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L75:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.lifecycle.LaunchedEffectWithLifecycleKt.LaunchedEffectWithLifecycle(java.lang.Object[], androidx.lifecycle.Lifecycle, androidx.lifecycle.Lifecycle$State, kotlin.coroutines.CoroutineContext, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }
}
