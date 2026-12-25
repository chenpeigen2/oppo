package com.android.compose.lifecycle;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.lifecycle.Lifecycle;
import java.lang.invoke.VarHandle;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class DisposableEffectWithLifecycleKt {
    private static final String DisposableEffectNoParamError = "DisposableEffectWithLifecycle must provide one or more 'key' parameters that define the identity of the DisposableEffect and determine when its previous effect coroutine should be cancelled and a new effect Disposable for the new key.";

    /* JADX WARN: Removed duplicated region for block: B:31:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void DisposableEffectWithLifecycle(java.lang.Object r3, java.lang.Object r4, java.lang.Object r5, androidx.lifecycle.Lifecycle r6, androidx.lifecycle.Lifecycle.State r7, kotlin.jvm.functions.Function1 r8, androidx.compose.runtime.Composer r9, int r10, int r11) {
        /*
            r0 = r11 & 8
            if (r0 == 0) goto L12
            androidx.compose.runtime.ProvidableCompositionLocal r6 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.getLocalLifecycleOwner()
            java.lang.Object r6 = r9.consume(r6)
            androidx.lifecycle.LifecycleOwner r6 = (androidx.lifecycle.LifecycleOwner) r6
            androidx.lifecycle.Lifecycle r6 = r6.getLifecycle()
        L12:
            r11 = r11 & 16
            if (r11 == 0) goto L18
            androidx.lifecycle.Lifecycle$State r7 = androidx.lifecycle.Lifecycle.State.STARTED
        L18:
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L27
            r11 = -1
            java.lang.String r0 = "com.android.compose.lifecycle.DisposableEffectWithLifecycle (DisposableEffectWithLifecycle.kt:104)"
            r1 = 1557395820(0x5cd3f96c, float:4.773237E17)
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r10, r11, r0)
        L27:
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4, r5, r6, r7}
            boolean r4 = r9.changedInstance(r6)
            r5 = 57344(0xe000, float:8.0356E-41)
            r5 = r5 & r10
            r5 = r5 ^ 24576(0x6000, float:3.4438E-41)
            r11 = 1
            r0 = 16384(0x4000, float:2.2959E-41)
            r1 = 0
            if (r5 <= r0) goto L45
            int r5 = r7.ordinal()
            boolean r5 = r9.changed(r5)
            if (r5 != 0) goto L49
        L45:
            r5 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r5 != r0) goto L4b
        L49:
            r5 = r11
            goto L4c
        L4b:
            r5 = r1
        L4c:
            r4 = r4 | r5
            r5 = 458752(0x70000, float:6.42848E-40)
            r5 = r5 & r10
            r0 = 196608(0x30000, float:2.75506E-40)
            r5 = r5 ^ r0
            r2 = 131072(0x20000, float:1.83671E-40)
            if (r5 <= r2) goto L5d
            boolean r5 = r9.changed(r8)
            if (r5 != 0) goto L61
        L5d:
            r5 = r10 & r0
            if (r5 != r2) goto L63
        L61:
            r5 = r11
            goto L64
        L63:
            r5 = r1
        L64:
            r4 = r4 | r5
            java.lang.Object r5 = r9.rememberedValue()
            if (r4 != 0) goto L73
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r5 != r4) goto L84
        L73:
            com.android.compose.lifecycle.DisposableEffectWithLifecycleKt$$ExternalSyntheticLambda0 r5 = new com.android.compose.lifecycle.DisposableEffectWithLifecycleKt$$ExternalSyntheticLambda0
            r5.<init>(r11)
            r5.f$0 = r6
            r5.f$1 = r7
            r5.f$2 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateRememberedValue(r5)
        L84:
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            androidx.compose.runtime.EffectsKt.DisposableEffect(r3, r5, r9, r1)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L92
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L92:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.lifecycle.DisposableEffectWithLifecycleKt.DisposableEffectWithLifecycle(java.lang.Object, java.lang.Object, java.lang.Object, androidx.lifecycle.Lifecycle, androidx.lifecycle.Lifecycle$State, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [T, java.lang.Object] */
    public static final DisposableEffectWithLifecycleKt$disposableEffectWithLifecycle$$inlined$onDispose$1 disposableEffectWithLifecycle(DisposableEffectScope disposableEffectScope, Lifecycle lifecycle, Lifecycle.State state, Function1 function1) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        DisposableEffectWithLifecycleKt$disposableEffectWithLifecycle$observer$1 disposableEffectWithLifecycleKt$disposableEffectWithLifecycle$observer$1 = new DisposableEffectWithLifecycleKt$disposableEffectWithLifecycle$observer$1();
        disposableEffectWithLifecycleKt$disposableEffectWithLifecycle$observer$1.$lifecycle = lifecycle;
        disposableEffectWithLifecycleKt$disposableEffectWithLifecycle$observer$1.$minActiveState = state;
        disposableEffectWithLifecycleKt$disposableEffectWithLifecycle$observer$1.$effectResult = ref$ObjectRef;
        disposableEffectWithLifecycleKt$disposableEffectWithLifecycle$observer$1.$effect = function1;
        disposableEffectWithLifecycleKt$disposableEffectWithLifecycle$observer$1.$this_disposableEffectWithLifecycle = disposableEffectScope;
        VarHandle.storeStoreFence();
        lifecycle.addObserver(disposableEffectWithLifecycleKt$disposableEffectWithLifecycle$observer$1);
        boolean zIsAtLeast = lifecycle.getCurrentState().isAtLeast(state);
        T t = ref$ObjectRef.element;
        if (!zIsAtLeast) {
            DisposableEffectResult disposableEffectResult = (DisposableEffectResult) t;
            if (disposableEffectResult != null) {
                disposableEffectResult.dispose();
            }
            ref$ObjectRef.element = null;
        } else if (t == 0) {
            ref$ObjectRef.element = function1.invoke(disposableEffectScope);
        }
        DisposableEffectWithLifecycleKt$disposableEffectWithLifecycle$$inlined$onDispose$1 disposableEffectWithLifecycleKt$disposableEffectWithLifecycle$$inlined$onDispose$1 = new DisposableEffectWithLifecycleKt$disposableEffectWithLifecycle$$inlined$onDispose$1();
        disposableEffectWithLifecycleKt$disposableEffectWithLifecycle$$inlined$onDispose$1.$lifecycle$inlined = lifecycle;
        disposableEffectWithLifecycleKt$disposableEffectWithLifecycle$$inlined$onDispose$1.$observer$inlined = disposableEffectWithLifecycleKt$disposableEffectWithLifecycle$observer$1;
        disposableEffectWithLifecycleKt$disposableEffectWithLifecycle$$inlined$onDispose$1.$effectResult$inlined = ref$ObjectRef;
        VarHandle.storeStoreFence();
        return disposableEffectWithLifecycleKt$disposableEffectWithLifecycle$$inlined$onDispose$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void DisposableEffectWithLifecycle(java.lang.Object r6, androidx.lifecycle.Lifecycle r7, androidx.lifecycle.Lifecycle.State r8, kotlin.jvm.functions.Function1 r9, androidx.compose.runtime.Composer r10, int r11, int r12) {
        /*
            r0 = r12 & 2
            if (r0 == 0) goto L12
            androidx.compose.runtime.ProvidableCompositionLocal r7 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.getLocalLifecycleOwner()
            java.lang.Object r7 = r10.consume(r7)
            androidx.lifecycle.LifecycleOwner r7 = (androidx.lifecycle.LifecycleOwner) r7
            androidx.lifecycle.Lifecycle r7 = r7.getLifecycle()
        L12:
            r1 = r7
            r7 = r12 & 4
            if (r7 == 0) goto L19
            androidx.lifecycle.Lifecycle$State r8 = androidx.lifecycle.Lifecycle.State.STARTED
        L19:
            r2 = r8
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L29
            r7 = -1
            java.lang.String r8 = "com.android.compose.lifecycle.DisposableEffectWithLifecycle (DisposableEffectWithLifecycle.kt:57)"
            r12 = 2062818476(0x7af41cac, float:6.33751E35)
            androidx.compose.runtime.ComposerKt.traceEventStart(r12, r11, r7, r8)
        L29:
            boolean r7 = r10.changedInstance(r1)
            r8 = r11 & 896(0x380, float:1.256E-42)
            r8 = r8 ^ 384(0x180, float:5.38E-43)
            r12 = 0
            r0 = 1
            r3 = 256(0x100, float:3.59E-43)
            if (r8 <= r3) goto L41
            int r8 = r2.ordinal()
            boolean r8 = r10.changed(r8)
            if (r8 != 0) goto L45
        L41:
            r8 = r11 & 384(0x180, float:5.38E-43)
            if (r8 != r3) goto L47
        L45:
            r8 = r0
            goto L48
        L47:
            r8 = r12
        L48:
            r7 = r7 | r8
            r8 = r11 & 7168(0x1c00, float:1.0045E-41)
            r8 = r8 ^ 3072(0xc00, float:4.305E-42)
            r3 = 2048(0x800, float:2.87E-42)
            if (r8 <= r3) goto L57
            boolean r8 = r10.changed(r9)
            if (r8 != 0) goto L5b
        L57:
            r8 = r11 & 3072(0xc00, float:4.305E-42)
            if (r8 != r3) goto L5c
        L5b:
            r12 = r0
        L5c:
            r7 = r7 | r12
            java.lang.Object r8 = r10.rememberedValue()
            if (r7 != 0) goto L6b
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            if (r8 != r7) goto L7d
        L6b:
            com.android.compose.lifecycle.DisposableEffectWithLifecycleKt$$ExternalSyntheticLambda0 r8 = new com.android.compose.lifecycle.DisposableEffectWithLifecycleKt$$ExternalSyntheticLambda0
            r7 = 3
            r8.<init>(r7)
            r8.f$0 = r1
            r8.f$1 = r2
            r8.f$2 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.updateRememberedValue(r8)
        L7d:
            r3 = r8
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r5 = r11 & 1022(0x3fe, float:1.432E-42)
            r0 = r6
            r4 = r10
            androidx.compose.runtime.EffectsKt.DisposableEffect(r0, r1, r2, r3, r4, r5)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L90
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L90:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.lifecycle.DisposableEffectWithLifecycleKt.DisposableEffectWithLifecycle(java.lang.Object, androidx.lifecycle.Lifecycle, androidx.lifecycle.Lifecycle$State, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void DisposableEffectWithLifecycle(java.lang.Object r3, java.lang.Object r4, androidx.lifecycle.Lifecycle r5, androidx.lifecycle.Lifecycle.State r6, kotlin.jvm.functions.Function1 r7, androidx.compose.runtime.Composer r8, int r9, int r10) {
        /*
            r0 = r10 & 4
            if (r0 == 0) goto L12
            androidx.compose.runtime.ProvidableCompositionLocal r5 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.getLocalLifecycleOwner()
            java.lang.Object r5 = r8.consume(r5)
            androidx.lifecycle.LifecycleOwner r5 = (androidx.lifecycle.LifecycleOwner) r5
            androidx.lifecycle.Lifecycle r5 = r5.getLifecycle()
        L12:
            r10 = r10 & 8
            if (r10 == 0) goto L18
            androidx.lifecycle.Lifecycle$State r6 = androidx.lifecycle.Lifecycle.State.STARTED
        L18:
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L27
            r10 = -1
            java.lang.String r0 = "com.android.compose.lifecycle.DisposableEffectWithLifecycle (DisposableEffectWithLifecycle.kt:80)"
            r1 = 1413030668(0x5439230c, float:3.1806278E12)
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r9, r10, r0)
        L27:
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4, r5, r6}
            boolean r4 = r8.changedInstance(r5)
            r10 = r9 & 7168(0x1c00, float:1.0045E-41)
            r10 = r10 ^ 3072(0xc00, float:4.305E-42)
            r0 = 1
            r1 = 2048(0x800, float:2.87E-42)
            r2 = 0
            if (r10 <= r1) goto L43
            int r10 = r6.ordinal()
            boolean r10 = r8.changed(r10)
            if (r10 != 0) goto L47
        L43:
            r10 = r9 & 3072(0xc00, float:4.305E-42)
            if (r10 != r1) goto L49
        L47:
            r10 = r0
            goto L4a
        L49:
            r10 = r2
        L4a:
            r4 = r4 | r10
            r10 = 57344(0xe000, float:8.0356E-41)
            r10 = r10 & r9
            r10 = r10 ^ 24576(0x6000, float:3.4438E-41)
            r1 = 16384(0x4000, float:2.2959E-41)
            if (r10 <= r1) goto L5b
            boolean r10 = r8.changed(r7)
            if (r10 != 0) goto L61
        L5b:
            r9 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r9 != r1) goto L60
            goto L61
        L60:
            r0 = r2
        L61:
            r4 = r4 | r0
            java.lang.Object r9 = r8.rememberedValue()
            if (r4 != 0) goto L70
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r9 != r4) goto L82
        L70:
            com.android.compose.lifecycle.DisposableEffectWithLifecycleKt$$ExternalSyntheticLambda0 r9 = new com.android.compose.lifecycle.DisposableEffectWithLifecycleKt$$ExternalSyntheticLambda0
            r4 = 2
            r9.<init>(r4)
            r9.f$0 = r5
            r9.f$1 = r6
            r9.f$2 = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            r8.updateRememberedValue(r9)
        L82:
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            androidx.compose.runtime.EffectsKt.DisposableEffect(r3, r9, r8, r2)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L90
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L90:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.lifecycle.DisposableEffectWithLifecycleKt.DisposableEffectWithLifecycle(java.lang.Object, java.lang.Object, androidx.lifecycle.Lifecycle, androidx.lifecycle.Lifecycle$State, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }

    @Deprecated
    public static final void DisposableEffectWithLifecycle(Function2 function2, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(45167045);
        int i2 = i & 1;
        if (composerStartRestartGroup.shouldExecute(i2 != 0, i2)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(45167045, i, -1, "com.android.compose.lifecycle.DisposableEffectWithLifecycle (DisposableEffectWithLifecycle.kt:32)");
            }
            Path$$ExternalSyntheticBUOutline0.m$1(DisposableEffectNoParamError);
            return;
        }
        composerStartRestartGroup.skipToGroupEnd();
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            DisposableEffectWithLifecycleKt$$ExternalSyntheticLambda4 disposableEffectWithLifecycleKt$$ExternalSyntheticLambda4 = new DisposableEffectWithLifecycleKt$$ExternalSyntheticLambda4();
            disposableEffectWithLifecycleKt$$ExternalSyntheticLambda4.f$0 = function2;
            disposableEffectWithLifecycleKt$$ExternalSyntheticLambda4.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(disposableEffectWithLifecycleKt$$ExternalSyntheticLambda4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void DisposableEffectWithLifecycle(java.lang.Object[] r6, androidx.lifecycle.Lifecycle r7, androidx.lifecycle.Lifecycle.State r8, kotlin.jvm.functions.Function1 r9, androidx.compose.runtime.Composer r10, int r11, int r12) {
        /*
            r0 = r12 & 2
            if (r0 == 0) goto L12
            androidx.compose.runtime.ProvidableCompositionLocal r7 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.getLocalLifecycleOwner()
            java.lang.Object r7 = r10.consume(r7)
            androidx.lifecycle.LifecycleOwner r7 = (androidx.lifecycle.LifecycleOwner) r7
            androidx.lifecycle.Lifecycle r7 = r7.getLifecycle()
        L12:
            r1 = r7
            r7 = r12 & 4
            if (r7 == 0) goto L19
            androidx.lifecycle.Lifecycle$State r8 = androidx.lifecycle.Lifecycle.State.STARTED
        L19:
            r2 = r8
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L29
            r7 = -1
            java.lang.String r8 = "com.android.compose.lifecycle.DisposableEffectWithLifecycle (DisposableEffectWithLifecycle.kt:126)"
            r12 = -1321251105(0xffffffffb13f4edf, float:-2.7838991E-9)
            androidx.compose.runtime.ComposerKt.traceEventStart(r12, r11, r7, r8)
        L29:
            boolean r7 = r10.changedInstance(r1)
            r8 = r11 & 896(0x380, float:1.256E-42)
            r8 = r8 ^ 384(0x180, float:5.38E-43)
            r12 = 0
            r0 = 1
            r3 = 256(0x100, float:3.59E-43)
            if (r8 <= r3) goto L41
            int r8 = r2.ordinal()
            boolean r8 = r10.changed(r8)
            if (r8 != 0) goto L45
        L41:
            r8 = r11 & 384(0x180, float:5.38E-43)
            if (r8 != r3) goto L47
        L45:
            r8 = r0
            goto L48
        L47:
            r8 = r12
        L48:
            r7 = r7 | r8
            r8 = r11 & 7168(0x1c00, float:1.0045E-41)
            r8 = r8 ^ 3072(0xc00, float:4.305E-42)
            r3 = 2048(0x800, float:2.87E-42)
            if (r8 <= r3) goto L57
            boolean r8 = r10.changed(r9)
            if (r8 != 0) goto L5d
        L57:
            r8 = r11 & 3072(0xc00, float:4.305E-42)
            if (r8 != r3) goto L5c
            goto L5d
        L5c:
            r0 = r12
        L5d:
            r7 = r7 | r0
            java.lang.Object r8 = r10.rememberedValue()
            if (r7 != 0) goto L6c
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            if (r8 != r7) goto L7d
        L6c:
            com.android.compose.lifecycle.DisposableEffectWithLifecycleKt$$ExternalSyntheticLambda0 r8 = new com.android.compose.lifecycle.DisposableEffectWithLifecycleKt$$ExternalSyntheticLambda0
            r8.<init>(r12)
            r8.f$0 = r1
            r8.f$1 = r2
            r8.f$2 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.updateRememberedValue(r8)
        L7d:
            r3 = r8
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r5 = r11 & 1022(0x3fe, float:1.432E-42)
            r0 = r6
            r4 = r10
            androidx.compose.runtime.EffectsKt.DisposableEffect(r0, r1, r2, r3, r4, r5)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L90
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L90:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.lifecycle.DisposableEffectWithLifecycleKt.DisposableEffectWithLifecycle(java.lang.Object[], androidx.lifecycle.Lifecycle, androidx.lifecycle.Lifecycle$State, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }
}
