package androidx.compose.material3.internal;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class AnimatedShapeKt {
    /* JADX WARN: Removed duplicated region for block: B:25:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.ui.graphics.Shape rememberAnimatedShape(androidx.compose.foundation.shape.CornerBasedShape r10, androidx.compose.animation.core.FiniteAnimationSpec r11, androidx.compose.runtime.Composer r12, int r13) {
        /*
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            r1 = -1
            if (r0 == 0) goto Lf
            r0 = 282475599(0x10d63c4f, float:8.4501037E-29)
            java.lang.String r2 = "androidx.compose.material3.internal.rememberAnimatedShape (AnimatedShape.kt:238)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r13, r1, r2)
        Lf:
            boolean r0 = r12.changed(r11)
            java.lang.Object r2 = r12.rememberedValue()
            if (r0 != 0) goto L21
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r2 != r0) goto L29
        L21:
            androidx.compose.material3.internal.AnimatedCornerBasedShapeState r2 = new androidx.compose.material3.internal.AnimatedCornerBasedShapeState
            r2.<init>(r10, r11)
            r12.updateRememberedValue(r2)
        L29:
            androidx.compose.material3.internal.AnimatedCornerBasedShapeState r2 = (androidx.compose.material3.internal.AnimatedCornerBasedShapeState) r2
            java.lang.Object r11 = r12.rememberedValue()
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r0.getEmpty()
            r4 = 6
            r5 = 0
            if (r11 != r3) goto L40
            kotlinx.coroutines.channels.Channel r11 = kotlinx.coroutines.channels.ChannelKt.Channel$default(r1, r4, r5)
            r12.updateRememberedValue(r11)
        L40:
            kotlinx.coroutines.channels.Channel r11 = (kotlinx.coroutines.channels.Channel) r11
            boolean r3 = r12.changedInstance(r11)
            r6 = r13 & 14
            r6 = r6 ^ r4
            r7 = 1
            r8 = 4
            r9 = 0
            if (r6 <= r8) goto L54
            boolean r6 = r12.changed(r10)
            if (r6 != 0) goto L57
        L54:
            r13 = r13 & r4
            if (r13 != r8) goto L59
        L57:
            r13 = r7
            goto L5a
        L59:
            r13 = r9
        L5a:
            r13 = r13 | r3
            java.lang.Object r3 = r12.rememberedValue()
            if (r13 != 0) goto L67
            java.lang.Object r13 = r0.getEmpty()
            if (r3 != r13) goto L76
        L67:
            androidx.compose.material3.internal.AnimatedShapeKt$$ExternalSyntheticLambda0 r3 = new androidx.compose.material3.internal.AnimatedShapeKt$$ExternalSyntheticLambda0
            r3.<init>(r7)
            r3.f$0 = r11
            r3.f$1 = r10
            java.lang.invoke.VarHandle.storeStoreFence()
            r12.updateRememberedValue(r3)
        L76:
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            androidx.compose.runtime.EffectsKt.SideEffect(r3, r12, r9)
            boolean r10 = r12.changedInstance(r11)
            boolean r13 = r12.changed(r2)
            r10 = r10 | r13
            java.lang.Object r13 = r12.rememberedValue()
            if (r10 != 0) goto L90
            java.lang.Object r10 = r0.getEmpty()
            if (r13 != r10) goto L98
        L90:
            androidx.compose.material3.internal.AnimatedShapeKt$rememberAnimatedShape$6$1 r13 = new androidx.compose.material3.internal.AnimatedShapeKt$rememberAnimatedShape$6$1
            r13.<init>(r11, r2, r5)
            r12.updateRememberedValue(r13)
        L98:
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r2, r11, r13, r12, r9)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto Lab
            r10 = -1796061591(0xffffffff94f24669, float:-2.4463527E-26)
            java.lang.String r11 = "androidx.compose.material3.internal.rememberAnimatedShape (AnimatedShape.kt:196)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r10, r9, r1, r11)
        Lab:
            androidx.compose.runtime.ProvidableCompositionLocal r10 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            java.lang.Object r10 = r12.consume(r10)
            androidx.compose.ui.unit.Density r10 = (androidx.compose.ui.unit.Density) r10
            r2.setDensity(r10)
            boolean r10 = r12.changed(r10)
            boolean r11 = r12.changed(r2)
            r10 = r10 | r11
            java.lang.Object r11 = r12.rememberedValue()
            if (r10 != 0) goto Lcd
            java.lang.Object r10 = r0.getEmpty()
            if (r11 != r10) goto Le7
        Lcd:
            androidx.compose.material3.internal.AnimatedShapeKt$rememberAnimatedShape$4$1 r11 = new androidx.compose.material3.internal.AnimatedShapeKt$rememberAnimatedShape$4$1
            r11.<init>()
            r11.$state = r2
            r10 = 0
            r13 = 1065353216(0x3f800000, float:1.0)
            kotlin.ranges.ClosedFloatingPointRange r10 = kotlin.ranges.RangesKt__RangesKt.rangeTo(r10, r13)
            androidx.compose.runtime.MutableState r10 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r10)
            r11.clampedRange$delegate = r10
            java.lang.invoke.VarHandle.storeStoreFence()
            r12.updateRememberedValue(r11)
        Le7:
            androidx.compose.material3.internal.AnimatedShapeKt$rememberAnimatedShape$4$1 r11 = (androidx.compose.material3.internal.AnimatedShapeKt$rememberAnimatedShape$4$1) r11
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto Lf2
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lf2:
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto Lfb
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lfb:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.internal.AnimatedShapeKt.rememberAnimatedShape(androidx.compose.foundation.shape.CornerBasedShape, androidx.compose.animation.core.FiniteAnimationSpec, androidx.compose.runtime.Composer, int):androidx.compose.ui.graphics.Shape");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.ui.graphics.Shape rememberAnimatedShape(androidx.compose.foundation.shape.RoundedCornerShape r9, androidx.compose.animation.core.FiniteAnimationSpec r10, androidx.compose.runtime.Composer r11, int r12) {
        /*
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            r1 = -1
            if (r0 == 0) goto Lf
            r0 = -288714613(0xffffffffeeca908b, float:-3.1345357E28)
            java.lang.String r2 = "androidx.compose.material3.internal.rememberAnimatedShape (AnimatedShape.kt:133)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r12, r1, r2)
        Lf:
            boolean r0 = r11.changed(r10)
            java.lang.Object r2 = r11.rememberedValue()
            if (r0 != 0) goto L21
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r2 != r0) goto L29
        L21:
            androidx.compose.material3.internal.AnimatedShapeState r2 = new androidx.compose.material3.internal.AnimatedShapeState
            r2.<init>(r9, r10)
            r11.updateRememberedValue(r2)
        L29:
            androidx.compose.material3.internal.AnimatedShapeState r2 = (androidx.compose.material3.internal.AnimatedShapeState) r2
            java.lang.Object r10 = r11.rememberedValue()
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r0.getEmpty()
            r4 = 6
            r5 = 0
            if (r10 != r3) goto L40
            kotlinx.coroutines.channels.Channel r10 = kotlinx.coroutines.channels.ChannelKt.Channel$default(r1, r4, r5)
            r11.updateRememberedValue(r10)
        L40:
            kotlinx.coroutines.channels.Channel r10 = (kotlinx.coroutines.channels.Channel) r10
            boolean r3 = r11.changedInstance(r10)
            r6 = r12 & 14
            r6 = r6 ^ r4
            r7 = 4
            r8 = 0
            if (r6 <= r7) goto L53
            boolean r6 = r11.changed(r9)
            if (r6 != 0) goto L56
        L53:
            r12 = r12 & r4
            if (r12 != r7) goto L58
        L56:
            r12 = 1
            goto L59
        L58:
            r12 = r8
        L59:
            r12 = r12 | r3
            java.lang.Object r3 = r11.rememberedValue()
            if (r12 != 0) goto L66
            java.lang.Object r12 = r0.getEmpty()
            if (r3 != r12) goto L75
        L66:
            androidx.compose.material3.internal.AnimatedShapeKt$$ExternalSyntheticLambda0 r3 = new androidx.compose.material3.internal.AnimatedShapeKt$$ExternalSyntheticLambda0
            r3.<init>(r8)
            r3.f$0 = r10
            r3.f$1 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r11.updateRememberedValue(r3)
        L75:
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            androidx.compose.runtime.EffectsKt.SideEffect(r3, r11, r8)
            boolean r9 = r11.changedInstance(r10)
            boolean r12 = r11.changed(r2)
            r9 = r9 | r12
            java.lang.Object r12 = r11.rememberedValue()
            if (r9 != 0) goto L8f
            java.lang.Object r9 = r0.getEmpty()
            if (r12 != r9) goto L97
        L8f:
            androidx.compose.material3.internal.AnimatedShapeKt$rememberAnimatedShape$3$1 r12 = new androidx.compose.material3.internal.AnimatedShapeKt$rememberAnimatedShape$3$1
            r12.<init>(r10, r2, r5)
            r11.updateRememberedValue(r12)
        L97:
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r2, r10, r12, r11, r8)
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto Laa
            r9 = -1383367813(0xffffffffad8b7b7b, float:-1.5857307E-11)
            java.lang.String r10 = "androidx.compose.material3.internal.rememberAnimatedShape (AnimatedShape.kt:90)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r9, r8, r1, r10)
        Laa:
            androidx.compose.runtime.ProvidableCompositionLocal r9 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            java.lang.Object r9 = r11.consume(r9)
            androidx.compose.ui.unit.Density r9 = (androidx.compose.ui.unit.Density) r9
            r2.setDensity(r9)
            boolean r9 = r11.changed(r9)
            boolean r10 = r11.changed(r2)
            r9 = r9 | r10
            java.lang.Object r10 = r11.rememberedValue()
            if (r9 != 0) goto Lcc
            java.lang.Object r9 = r0.getEmpty()
            if (r10 != r9) goto Le6
        Lcc:
            androidx.compose.material3.internal.AnimatedShapeKt$rememberAnimatedShape$1$1 r10 = new androidx.compose.material3.internal.AnimatedShapeKt$rememberAnimatedShape$1$1
            r10.<init>()
            r10.$state = r2
            r9 = 0
            r12 = 1065353216(0x3f800000, float:1.0)
            kotlin.ranges.ClosedFloatingPointRange r9 = kotlin.ranges.RangesKt__RangesKt.rangeTo(r9, r12)
            androidx.compose.runtime.MutableState r9 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r9)
            r10.clampedRange$delegate = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r11.updateRememberedValue(r10)
        Le6:
            androidx.compose.material3.internal.AnimatedShapeKt$rememberAnimatedShape$1$1 r10 = (androidx.compose.material3.internal.AnimatedShapeKt$rememberAnimatedShape$1$1) r10
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto Lf1
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lf1:
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto Lfa
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lfa:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.internal.AnimatedShapeKt.rememberAnimatedShape(androidx.compose.foundation.shape.RoundedCornerShape, androidx.compose.animation.core.FiniteAnimationSpec, androidx.compose.runtime.Composer, int):androidx.compose.ui.graphics.Shape");
    }
}
