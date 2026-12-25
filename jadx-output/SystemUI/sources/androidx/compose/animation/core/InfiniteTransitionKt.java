package androidx.compose.animation.core;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import com.android.wm.shell.transition.Transitions;
import kotlin.jvm.internal.FloatCompanionObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class InfiniteTransitionKt {
    public static final State animateFloat(InfiniteTransition infiniteTransition, float f, float f2, InfiniteRepeatableSpec infiniteRepeatableSpec, String str, Composer composer, int i, int i2) {
        if ((i2 & 8) != 0) {
            str = "FloatAnimation";
        }
        String str2 = str;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-644770905, i, -1, "androidx.compose.animation.core.animateFloat (InfiniteTransition.kt:296)");
        }
        int i3 = i << 3;
        State stateAnimateValue = animateValue(infiniteTransition, Float.valueOf(f), Float.valueOf(f2), VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE), infiniteRepeatableSpec, str2, composer, (i & Transitions.TRANSIT_END_RECENTS_TRANSITION) | (57344 & i3) | (i3 & 458752), 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return stateAnimateValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T, V extends androidx.compose.animation.core.AnimationVector> androidx.compose.runtime.State animateValue(androidx.compose.animation.core.InfiniteTransition r7, T r8, T r9, androidx.compose.animation.core.TwoWayConverter r10, androidx.compose.animation.core.InfiniteRepeatableSpec r11, java.lang.String r12, androidx.compose.runtime.Composer r13, int r14, int r15) {
        /*
            r15 = r15 & 16
            if (r15 == 0) goto L6
            java.lang.String r12 = "ValueAnimation"
        L6:
            r6 = r12
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L16
            r12 = -1
            java.lang.String r15 = "androidx.compose.animation.core.animateValue (InfiniteTransition.kt:245)"
            r0 = -1062847727(0xffffffffc0a63b11, float:-5.1947103)
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r14, r12, r15)
        L16:
            java.lang.Object r12 = r13.rememberedValue()
            androidx.compose.runtime.Composer$Companion r15 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r15.getEmpty()
            if (r12 != r0) goto L31
            androidx.compose.animation.core.InfiniteTransition$TransitionAnimationState r0 = new androidx.compose.animation.core.InfiniteTransition$TransitionAnimationState
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r0.<init>(r2, r3, r4, r5, r6)
            r13.updateRememberedValue(r0)
            r12 = r0
            goto L35
        L31:
            r1 = r7
            r2 = r8
            r3 = r9
            r5 = r11
        L35:
            androidx.compose.animation.core.InfiniteTransition$TransitionAnimationState r12 = (androidx.compose.animation.core.InfiniteTransition.TransitionAnimationState) r12
            r7 = r14 & 112(0x70, float:1.57E-43)
            r7 = r7 ^ 48
            r8 = 32
            r9 = 1
            r10 = 0
            if (r7 <= r8) goto L47
            boolean r7 = r13.changedInstance(r2)
            if (r7 != 0) goto L4b
        L47:
            r7 = r14 & 48
            if (r7 != r8) goto L4d
        L4b:
            r7 = r9
            goto L4e
        L4d:
            r7 = r10
        L4e:
            r8 = r14 & 896(0x380, float:1.256E-42)
            r8 = r8 ^ 384(0x180, float:5.38E-43)
            r11 = 256(0x100, float:3.59E-43)
            if (r8 <= r11) goto L5c
            boolean r8 = r13.changedInstance(r3)
            if (r8 != 0) goto L60
        L5c:
            r8 = r14 & 384(0x180, float:5.38E-43)
            if (r8 != r11) goto L62
        L60:
            r8 = r9
            goto L63
        L62:
            r8 = r10
        L63:
            r7 = r7 | r8
            r8 = 57344(0xe000, float:8.0356E-41)
            r8 = r8 & r14
            r8 = r8 ^ 24576(0x6000, float:3.4438E-41)
            r11 = 16384(0x4000, float:2.2959E-41)
            if (r8 <= r11) goto L74
            boolean r8 = r13.changedInstance(r5)
            if (r8 != 0) goto L7a
        L74:
            r8 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r8 != r11) goto L79
            goto L7a
        L79:
            r9 = r10
        L7a:
            r7 = r7 | r9
            java.lang.Object r8 = r13.rememberedValue()
            if (r7 != 0) goto L87
            java.lang.Object r7 = r15.getEmpty()
            if (r8 != r7) goto L9a
        L87:
            androidx.compose.animation.core.InfiniteTransitionKt$$ExternalSyntheticLambda0 r8 = new androidx.compose.animation.core.InfiniteTransitionKt$$ExternalSyntheticLambda0
            r8.<init>()
            r8.f$0 = r2
            r8.f$1 = r12
            r8.f$2 = r3
            r8.f$3 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r13.updateRememberedValue(r8)
        L9a:
            kotlin.jvm.functions.Function0 r8 = (kotlin.jvm.functions.Function0) r8
            androidx.compose.runtime.EffectsKt.SideEffect(r8, r13, r10)
            boolean r7 = r13.changedInstance(r1)
            java.lang.Object r8 = r13.rememberedValue()
            if (r7 != 0) goto Laf
            java.lang.Object r7 = r15.getEmpty()
            if (r8 != r7) goto Lbe
        Laf:
            androidx.compose.animation.core.InfiniteTransitionKt$$ExternalSyntheticLambda1 r8 = new androidx.compose.animation.core.InfiniteTransitionKt$$ExternalSyntheticLambda1
            r8.<init>()
            r8.f$0 = r1
            r8.f$1 = r12
            java.lang.invoke.VarHandle.storeStoreFence()
            r13.updateRememberedValue(r8)
        Lbe:
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            r7 = 6
            androidx.compose.runtime.EffectsKt.DisposableEffect(r12, r8, r13, r7)
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto Lcd
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lcd:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.InfiniteTransitionKt.animateValue(androidx.compose.animation.core.InfiniteTransition, java.lang.Object, java.lang.Object, androidx.compose.animation.core.TwoWayConverter, androidx.compose.animation.core.InfiniteRepeatableSpec, java.lang.String, androidx.compose.runtime.Composer, int, int):androidx.compose.runtime.State");
    }

    public static final InfiniteTransition rememberInfiniteTransition(String str, Composer composer, int i, int i2) {
        if ((i2 & 1) != 0) {
            str = "InfiniteTransition";
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1013651573, i, -1, "androidx.compose.animation.core.rememberInfiniteTransition (InfiniteTransition.kt:44)");
        }
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new InfiniteTransition(str);
            composer.updateRememberedValue(objRememberedValue);
        }
        InfiniteTransition infiniteTransition = (InfiniteTransition) objRememberedValue;
        infiniteTransition.run$animation_core(composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return infiniteTransition;
    }
}
