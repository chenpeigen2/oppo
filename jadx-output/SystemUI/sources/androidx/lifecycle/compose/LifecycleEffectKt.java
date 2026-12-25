package androidx.lifecycle.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import java.lang.invoke.VarHandle;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class LifecycleEffectKt {
    private static final String LifecycleResumeEffectNoParamError = "LifecycleResumeEffect must provide one or more 'key' parameters that define the identity of the LifecycleResumeEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key.";
    private static final String LifecycleStartEffectNoParamError = "LifecycleStartEffect must provide one or more 'key' parameters that define the identity of the LifecycleStartEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key.";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.Event.ON_STOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LifecycleEventEffect(androidx.lifecycle.Lifecycle.Event r8, androidx.lifecycle.LifecycleOwner r9, kotlin.jvm.functions.Function0 r10, androidx.compose.runtime.Composer r11, int r12, int r13) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.compose.LifecycleEffectKt.LifecycleEventEffect(androidx.lifecycle.Lifecycle$Event, androidx.lifecycle.LifecycleOwner, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c7 A[LOOP:1: B:54:0x00c5->B:55:0x00c7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LifecycleResumeEffect(java.lang.Object[] r7, androidx.lifecycle.LifecycleOwner r8, kotlin.jvm.functions.Function1 r9, androidx.compose.runtime.Composer r10, int r11, int r12) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.compose.LifecycleEffectKt.LifecycleResumeEffect(java.lang.Object[], androidx.lifecycle.LifecycleOwner, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LifecycleResumeEffectImpl(androidx.lifecycle.LifecycleOwner r7, androidx.lifecycle.compose.LifecycleResumePauseEffectScope r8, kotlin.jvm.functions.Function1 r9, androidx.compose.runtime.Composer r10, int r11) {
        /*
            r0 = 912823238(0x366893c6, float:3.465671E-6)
            androidx.compose.runtime.Composer r10 = r10.startRestartGroup(r0)
            r1 = r11 & 6
            if (r1 != 0) goto L16
            boolean r1 = r10.changedInstance(r7)
            if (r1 == 0) goto L13
            r1 = 4
            goto L14
        L13:
            r1 = 2
        L14:
            r1 = r1 | r11
            goto L17
        L16:
            r1 = r11
        L17:
            r2 = r11 & 48
            if (r2 != 0) goto L27
            boolean r2 = r10.changedInstance(r8)
            if (r2 == 0) goto L24
            r2 = 32
            goto L26
        L24:
            r2 = 16
        L26:
            r1 = r1 | r2
        L27:
            r2 = r11 & 384(0x180, float:5.38E-43)
            r3 = 256(0x100, float:3.59E-43)
            if (r2 != 0) goto L38
            boolean r2 = r10.changedInstance(r9)
            if (r2 == 0) goto L35
            r2 = r3
            goto L37
        L35:
            r2 = 128(0x80, float:1.8E-43)
        L37:
            r1 = r1 | r2
        L38:
            r2 = r1 & 147(0x93, float:2.06E-43)
            r4 = 146(0x92, float:2.05E-43)
            r5 = 0
            r6 = 1
            if (r2 == r4) goto L42
            r2 = r6
            goto L43
        L42:
            r2 = r5
        L43:
            r4 = r1 & 1
            boolean r2 = r10.shouldExecute(r2, r4)
            if (r2 == 0) goto L98
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L57
            r2 = -1
            java.lang.String r4 = "androidx.lifecycle.compose.LifecycleResumeEffectImpl (LifecycleEffect.kt:663)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r4)
        L57:
            boolean r0 = r10.changedInstance(r8)
            r2 = r1 & 896(0x380, float:1.256E-42)
            if (r2 != r3) goto L61
            r2 = r6
            goto L62
        L61:
            r2 = r5
        L62:
            r0 = r0 | r2
            boolean r2 = r10.changedInstance(r7)
            r0 = r0 | r2
            java.lang.Object r2 = r10.rememberedValue()
            if (r0 != 0) goto L76
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r2 != r0) goto L87
        L76:
            androidx.lifecycle.compose.LifecycleEffectKt$$ExternalSyntheticLambda9 r2 = new androidx.lifecycle.compose.LifecycleEffectKt$$ExternalSyntheticLambda9
            r2.<init>(r6)
            r2.f$0 = r7
            r2.f$1 = r8
            r2.f$2 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.updateRememberedValue(r2)
        L87:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r0 = r1 & 126(0x7e, float:1.77E-43)
            androidx.compose.runtime.EffectsKt.DisposableEffect(r7, r8, r2, r10, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L9b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L9b
        L98:
            r10.skipToGroupEnd()
        L9b:
            androidx.compose.runtime.ScopeUpdateScope r10 = r10.endRestartGroup()
            if (r10 == 0) goto Lb4
            androidx.lifecycle.compose.LifecycleEffectKt$$ExternalSyntheticLambda13 r0 = new androidx.lifecycle.compose.LifecycleEffectKt$$ExternalSyntheticLambda13
            r0.<init>(r5)
            r0.f$0 = r7
            r0.f$1 = r8
            r0.f$2 = r9
            r0.f$3 = r11
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.updateScope(r0)
        Lb4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.compose.LifecycleEffectKt.LifecycleResumeEffectImpl(androidx.lifecycle.LifecycleOwner, androidx.lifecycle.compose.LifecycleResumePauseEffectScope, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c7 A[LOOP:1: B:54:0x00c5->B:55:0x00c7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LifecycleStartEffect(java.lang.Object[] r7, androidx.lifecycle.LifecycleOwner r8, kotlin.jvm.functions.Function1 r9, androidx.compose.runtime.Composer r10, int r11, int r12) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.compose.LifecycleEffectKt.LifecycleStartEffect(java.lang.Object[], androidx.lifecycle.LifecycleOwner, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LifecycleStartEffectImpl(androidx.lifecycle.LifecycleOwner r8, androidx.lifecycle.compose.LifecycleStartStopEffectScope r9, kotlin.jvm.functions.Function1 r10, androidx.compose.runtime.Composer r11, int r12) {
        /*
            r0 = 228371534(0xd9cac4e, float:9.655723E-31)
            androidx.compose.runtime.Composer r11 = r11.startRestartGroup(r0)
            r1 = r12 & 6
            r2 = 2
            if (r1 != 0) goto L17
            boolean r1 = r11.changedInstance(r8)
            if (r1 == 0) goto L14
            r1 = 4
            goto L15
        L14:
            r1 = r2
        L15:
            r1 = r1 | r12
            goto L18
        L17:
            r1 = r12
        L18:
            r3 = r12 & 48
            if (r3 != 0) goto L28
            boolean r3 = r11.changedInstance(r9)
            if (r3 == 0) goto L25
            r3 = 32
            goto L27
        L25:
            r3 = 16
        L27:
            r1 = r1 | r3
        L28:
            r3 = r12 & 384(0x180, float:5.38E-43)
            r4 = 256(0x100, float:3.59E-43)
            if (r3 != 0) goto L39
            boolean r3 = r11.changedInstance(r10)
            if (r3 == 0) goto L36
            r3 = r4
            goto L38
        L36:
            r3 = 128(0x80, float:1.8E-43)
        L38:
            r1 = r1 | r3
        L39:
            r3 = r1 & 147(0x93, float:2.06E-43)
            r5 = 146(0x92, float:2.05E-43)
            r6 = 0
            r7 = 1
            if (r3 == r5) goto L43
            r3 = r7
            goto L44
        L43:
            r3 = r6
        L44:
            r5 = r1 & 1
            boolean r3 = r11.shouldExecute(r3, r5)
            if (r3 == 0) goto L97
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L58
            r3 = -1
            java.lang.String r5 = "androidx.lifecycle.compose.LifecycleStartEffectImpl (LifecycleEffect.kt:340)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r3, r5)
        L58:
            boolean r0 = r11.changedInstance(r9)
            r3 = r1 & 896(0x380, float:1.256E-42)
            if (r3 != r4) goto L61
            r6 = r7
        L61:
            r0 = r0 | r6
            boolean r3 = r11.changedInstance(r8)
            r0 = r0 | r3
            java.lang.Object r3 = r11.rememberedValue()
            if (r0 != 0) goto L75
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r3 != r0) goto L86
        L75:
            androidx.lifecycle.compose.LifecycleEffectKt$$ExternalSyntheticLambda9 r3 = new androidx.lifecycle.compose.LifecycleEffectKt$$ExternalSyntheticLambda9
            r3.<init>(r2)
            r3.f$0 = r8
            r3.f$1 = r9
            r3.f$2 = r10
            java.lang.invoke.VarHandle.storeStoreFence()
            r11.updateRememberedValue(r3)
        L86:
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r0 = r1 & 126(0x7e, float:1.77E-43)
            androidx.compose.runtime.EffectsKt.DisposableEffect(r8, r9, r3, r11, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L9a
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L9a
        L97:
            r11.skipToGroupEnd()
        L9a:
            androidx.compose.runtime.ScopeUpdateScope r11 = r11.endRestartGroup()
            if (r11 == 0) goto Lb3
            androidx.lifecycle.compose.LifecycleEffectKt$$ExternalSyntheticLambda13 r0 = new androidx.lifecycle.compose.LifecycleEffectKt$$ExternalSyntheticLambda13
            r0.<init>(r7)
            r0.f$0 = r8
            r0.f$1 = r9
            r0.f$2 = r10
            r0.f$3 = r12
            java.lang.invoke.VarHandle.storeStoreFence()
            r11.updateScope(r0)
        Lb3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.compose.LifecycleEffectKt.LifecycleStartEffectImpl(androidx.lifecycle.LifecycleOwner, androidx.lifecycle.compose.LifecycleStartStopEffectScope, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LifecycleResumeEffect(java.lang.Object r5, java.lang.Object r6, androidx.lifecycle.LifecycleOwner r7, kotlin.jvm.functions.Function1 r8, androidx.compose.runtime.Composer r9, int r10, int r11) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.compose.LifecycleEffectKt.LifecycleResumeEffect(java.lang.Object, java.lang.Object, androidx.lifecycle.LifecycleOwner, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LifecycleStartEffect(java.lang.Object r5, java.lang.Object r6, androidx.lifecycle.LifecycleOwner r7, kotlin.jvm.functions.Function1 r8, androidx.compose.runtime.Composer r9, int r10, int r11) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.compose.LifecycleEffectKt.LifecycleStartEffect(java.lang.Object, java.lang.Object, androidx.lifecycle.LifecycleOwner, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LifecycleResumeEffect(java.lang.Object r5, java.lang.Object r6, java.lang.Object r7, androidx.lifecycle.LifecycleOwner r8, kotlin.jvm.functions.Function1 r9, androidx.compose.runtime.Composer r10, int r11, int r12) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.compose.LifecycleEffectKt.LifecycleResumeEffect(java.lang.Object, java.lang.Object, java.lang.Object, androidx.lifecycle.LifecycleOwner, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LifecycleStartEffect(java.lang.Object r5, java.lang.Object r6, java.lang.Object r7, androidx.lifecycle.LifecycleOwner r8, kotlin.jvm.functions.Function1 r9, androidx.compose.runtime.Composer r10, int r11, int r12) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.compose.LifecycleEffectKt.LifecycleStartEffect(java.lang.Object, java.lang.Object, java.lang.Object, androidx.lifecycle.LifecycleOwner, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LifecycleResumeEffect(java.lang.Object r5, androidx.lifecycle.LifecycleOwner r6, kotlin.jvm.functions.Function1 r7, androidx.compose.runtime.Composer r8, int r9, int r10) {
        /*
            r0 = 1220373486(0x48bd6bee, float:387935.44)
            androidx.compose.runtime.Composer r8 = r8.startRestartGroup(r0)
            r1 = r9 & 6
            if (r1 != 0) goto L16
            boolean r1 = r8.changedInstance(r5)
            if (r1 == 0) goto L13
            r1 = 4
            goto L14
        L13:
            r1 = 2
        L14:
            r1 = r1 | r9
            goto L17
        L16:
            r1 = r9
        L17:
            r2 = r9 & 48
            if (r2 != 0) goto L2b
            r2 = r10 & 2
            if (r2 != 0) goto L28
            boolean r2 = r8.changedInstance(r6)
            if (r2 == 0) goto L28
            r2 = 32
            goto L2a
        L28:
            r2 = 16
        L2a:
            r1 = r1 | r2
        L2b:
            r2 = r9 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L3b
            boolean r2 = r8.changedInstance(r7)
            if (r2 == 0) goto L38
            r2 = 256(0x100, float:3.59E-43)
            goto L3a
        L38:
            r2 = 128(0x80, float:1.8E-43)
        L3a:
            r1 = r1 | r2
        L3b:
            r2 = r1 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            r4 = 1
            if (r2 == r3) goto L44
            r2 = r4
            goto L45
        L44:
            r2 = 0
        L45:
            r3 = r1 & 1
            boolean r2 = r8.shouldExecute(r2, r3)
            if (r2 == 0) goto Lbc
            r8.startDefaults()
            r2 = r9 & 1
            if (r2 == 0) goto L65
            boolean r2 = r8.getDefaultsInvalid()
            if (r2 == 0) goto L5b
            goto L65
        L5b:
            r8.skipToGroupEnd()
            r2 = r10 & 2
            if (r2 == 0) goto L74
        L62:
            r1 = r1 & (-113(0xffffffffffffff8f, float:NaN))
            goto L74
        L65:
            r2 = r10 & 2
            if (r2 == 0) goto L74
            androidx.compose.runtime.ProvidableCompositionLocal r6 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.getLocalLifecycleOwner()
            java.lang.Object r6 = r8.consume(r6)
            androidx.lifecycle.LifecycleOwner r6 = (androidx.lifecycle.LifecycleOwner) r6
            goto L62
        L74:
            r8.endDefaults()
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L83
            r2 = -1
            java.lang.String r3 = "androidx.lifecycle.compose.LifecycleResumeEffect (LifecycleEffect.kt:447)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L83:
            boolean r0 = r8.changed(r5)
            boolean r2 = r8.changed(r6)
            r0 = r0 | r2
            java.lang.Object r2 = r8.rememberedValue()
            if (r0 != 0) goto L9a
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r2 != r0) goto La6
        L9a:
            androidx.lifecycle.compose.LifecycleResumePauseEffectScope r2 = new androidx.lifecycle.compose.LifecycleResumePauseEffectScope
            androidx.lifecycle.Lifecycle r0 = r6.getLifecycle()
            r2.<init>(r0)
            r8.updateRememberedValue(r2)
        La6:
            androidx.lifecycle.compose.LifecycleResumePauseEffectScope r2 = (androidx.lifecycle.compose.LifecycleResumePauseEffectScope) r2
            int r0 = r1 >> 3
            r0 = r0 & 14
            r1 = r1 & 896(0x380, float:1.256E-42)
            r0 = r0 | r1
            LifecycleResumeEffectImpl(r6, r2, r7, r8, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lbf
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lbf
        Lbc:
            r8.skipToGroupEnd()
        Lbf:
            androidx.compose.runtime.ScopeUpdateScope r8 = r8.endRestartGroup()
            if (r8 == 0) goto Lda
            androidx.lifecycle.compose.LifecycleEffectKt$$ExternalSyntheticLambda0 r0 = new androidx.lifecycle.compose.LifecycleEffectKt$$ExternalSyntheticLambda0
            r0.<init>(r4)
            r0.f$0 = r5
            r0.f$1 = r6
            r0.f$2 = r7
            r0.f$3 = r9
            r0.f$4 = r10
            java.lang.invoke.VarHandle.storeStoreFence()
            r8.updateScope(r0)
        Lda:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.compose.LifecycleEffectKt.LifecycleResumeEffect(java.lang.Object, androidx.lifecycle.LifecycleOwner, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LifecycleStartEffect(java.lang.Object r5, androidx.lifecycle.LifecycleOwner r6, kotlin.jvm.functions.Function1 r7, androidx.compose.runtime.Composer r8, int r9, int r10) {
        /*
            r0 = -1408314671(0xffffffffac0ed2d1, float:-2.029644E-12)
            androidx.compose.runtime.Composer r8 = r8.startRestartGroup(r0)
            r1 = r9 & 6
            if (r1 != 0) goto L16
            boolean r1 = r8.changedInstance(r5)
            if (r1 == 0) goto L13
            r1 = 4
            goto L14
        L13:
            r1 = 2
        L14:
            r1 = r1 | r9
            goto L17
        L16:
            r1 = r9
        L17:
            r2 = r9 & 48
            if (r2 != 0) goto L2b
            r2 = r10 & 2
            if (r2 != 0) goto L28
            boolean r2 = r8.changedInstance(r6)
            if (r2 == 0) goto L28
            r2 = 32
            goto L2a
        L28:
            r2 = 16
        L2a:
            r1 = r1 | r2
        L2b:
            r2 = r9 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L3b
            boolean r2 = r8.changedInstance(r7)
            if (r2 == 0) goto L38
            r2 = 256(0x100, float:3.59E-43)
            goto L3a
        L38:
            r2 = 128(0x80, float:1.8E-43)
        L3a:
            r1 = r1 | r2
        L3b:
            r2 = r1 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            r4 = 0
            if (r2 == r3) goto L44
            r2 = 1
            goto L45
        L44:
            r2 = r4
        L45:
            r3 = r1 & 1
            boolean r2 = r8.shouldExecute(r2, r3)
            if (r2 == 0) goto Lbc
            r8.startDefaults()
            r2 = r9 & 1
            if (r2 == 0) goto L65
            boolean r2 = r8.getDefaultsInvalid()
            if (r2 == 0) goto L5b
            goto L65
        L5b:
            r8.skipToGroupEnd()
            r2 = r10 & 2
            if (r2 == 0) goto L74
        L62:
            r1 = r1 & (-113(0xffffffffffffff8f, float:NaN))
            goto L74
        L65:
            r2 = r10 & 2
            if (r2 == 0) goto L74
            androidx.compose.runtime.ProvidableCompositionLocal r6 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.getLocalLifecycleOwner()
            java.lang.Object r6 = r8.consume(r6)
            androidx.lifecycle.LifecycleOwner r6 = (androidx.lifecycle.LifecycleOwner) r6
            goto L62
        L74:
            r8.endDefaults()
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L83
            r2 = -1
            java.lang.String r3 = "androidx.lifecycle.compose.LifecycleStartEffect (LifecycleEffect.kt:129)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L83:
            boolean r0 = r8.changed(r5)
            boolean r2 = r8.changed(r6)
            r0 = r0 | r2
            java.lang.Object r2 = r8.rememberedValue()
            if (r0 != 0) goto L9a
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r2 != r0) goto La6
        L9a:
            androidx.lifecycle.compose.LifecycleStartStopEffectScope r2 = new androidx.lifecycle.compose.LifecycleStartStopEffectScope
            androidx.lifecycle.Lifecycle r0 = r6.getLifecycle()
            r2.<init>(r0)
            r8.updateRememberedValue(r2)
        La6:
            androidx.lifecycle.compose.LifecycleStartStopEffectScope r2 = (androidx.lifecycle.compose.LifecycleStartStopEffectScope) r2
            int r0 = r1 >> 3
            r0 = r0 & 14
            r1 = r1 & 896(0x380, float:1.256E-42)
            r0 = r0 | r1
            LifecycleStartEffectImpl(r6, r2, r7, r8, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lbf
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lbf
        Lbc:
            r8.skipToGroupEnd()
        Lbf:
            androidx.compose.runtime.ScopeUpdateScope r8 = r8.endRestartGroup()
            if (r8 == 0) goto Lda
            androidx.lifecycle.compose.LifecycleEffectKt$$ExternalSyntheticLambda0 r0 = new androidx.lifecycle.compose.LifecycleEffectKt$$ExternalSyntheticLambda0
            r0.<init>(r4)
            r0.f$0 = r5
            r0.f$1 = r6
            r0.f$2 = r7
            r0.f$3 = r9
            r0.f$4 = r10
            java.lang.invoke.VarHandle.storeStoreFence()
            r8.updateScope(r0)
        Lda:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.compose.LifecycleEffectKt.LifecycleStartEffect(java.lang.Object, androidx.lifecycle.LifecycleOwner, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }

    @Deprecated
    public static final void LifecycleResumeEffect(LifecycleOwner lifecycleOwner, Function1 function1, Composer composer, int i, int i2) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-747476210);
        int i3 = i & 1;
        if (composerStartRestartGroup.shouldExecute(i3 != 0, i3)) {
            composerStartRestartGroup.startDefaults();
            if (i3 != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 1) != 0) {
                    i &= -15;
                }
            } else if ((i2 & 1) != 0) {
                i &= -15;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-747476210, i, -1, "androidx.lifecycle.compose.LifecycleResumeEffect (LifecycleEffect.kt:656)");
            }
            Path$$ExternalSyntheticBUOutline0.m$1(LifecycleResumeEffectNoParamError);
            return;
        }
        composerStartRestartGroup.skipToGroupEnd();
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            LifecycleEffectKt$$ExternalSyntheticLambda4 lifecycleEffectKt$$ExternalSyntheticLambda4 = new LifecycleEffectKt$$ExternalSyntheticLambda4(0);
            lifecycleEffectKt$$ExternalSyntheticLambda4.f$0 = lifecycleOwner;
            lifecycleEffectKt$$ExternalSyntheticLambda4.f$1 = function1;
            lifecycleEffectKt$$ExternalSyntheticLambda4.f$2 = i;
            lifecycleEffectKt$$ExternalSyntheticLambda4.f$3 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(lifecycleEffectKt$$ExternalSyntheticLambda4);
        }
    }

    @Deprecated
    public static final void LifecycleStartEffect(LifecycleOwner lifecycleOwner, Function1 function1, Composer composer, int i, int i2) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-50807951);
        int i3 = i & 1;
        if (composerStartRestartGroup.shouldExecute(i3 != 0, i3)) {
            composerStartRestartGroup.startDefaults();
            if (i3 != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 1) != 0) {
                    i &= -15;
                }
            } else if ((i2 & 1) != 0) {
                i &= -15;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-50807951, i, -1, "androidx.lifecycle.compose.LifecycleStartEffect (LifecycleEffect.kt:333)");
            }
            Path$$ExternalSyntheticBUOutline0.m$1(LifecycleStartEffectNoParamError);
            return;
        }
        composerStartRestartGroup.skipToGroupEnd();
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            LifecycleEffectKt$$ExternalSyntheticLambda4 lifecycleEffectKt$$ExternalSyntheticLambda4 = new LifecycleEffectKt$$ExternalSyntheticLambda4(1);
            lifecycleEffectKt$$ExternalSyntheticLambda4.f$0 = lifecycleOwner;
            lifecycleEffectKt$$ExternalSyntheticLambda4.f$1 = function1;
            lifecycleEffectKt$$ExternalSyntheticLambda4.f$2 = i;
            lifecycleEffectKt$$ExternalSyntheticLambda4.f$3 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(lifecycleEffectKt$$ExternalSyntheticLambda4);
        }
    }
}
