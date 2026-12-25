package androidx.compose.foundation.text.selection;

import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.platform.InspectableValueKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SelectionMagnifierKt {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final SpringSpec MagnifierSpringSpec;
    public static final long OffsetDisplacementThreshold;
    private static final AnimationVector2D UnspecifiedAnimationVector2D = new AnimationVector2D(Float.NaN, Float.NaN);
    private static final TwoWayConverter UnspecifiedSafeOffsetVectorConverter;

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static androidx.compose.ui.Modifier $r8$lambda$50yFdIIWzgLc7YYTkHiwh2POrh4(kotlin.jvm.functions.Function1 r9, kotlin.jvm.functions.Function0 r10, androidx.compose.runtime.Composer r11, int r12) {
        /*
            r0 = 759876635(0x2d4acc1b, float:1.1527691E-11)
            r11.startReplaceGroup(r0)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            r2 = -1
            if (r1 == 0) goto L12
            java.lang.String r1 = "androidx.compose.foundation.text.selection.animatedSelectionMagnifier.<anonymous> (SelectionMagnifier.kt:64)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r12, r2, r1)
        L12:
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            r0 = 0
            if (r12 == 0) goto L21
            r12 = -1589795249(0xffffffffa13da64f, float:-6.42558E-19)
            java.lang.String r1 = "androidx.compose.foundation.text.selection.rememberAnimatedMagnifierPosition (SelectionMagnifier.kt:73)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r12, r0, r2, r1)
        L21:
            java.lang.Object r12 = r11.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r1.getEmpty()
            if (r12 != r2) goto L34
            androidx.compose.runtime.State r12 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r10)
            r11.updateRememberedValue(r12)
        L34:
            androidx.compose.runtime.State r12 = (androidx.compose.runtime.State) r12
            java.lang.Object r10 = r11.rememberedValue()
            java.lang.Object r2 = r1.getEmpty()
            if (r10 != r2) goto L60
            androidx.compose.animation.core.Animatable r3 = new androidx.compose.animation.core.Animatable
            java.lang.Object r10 = r12.getValue()
            androidx.compose.ui.geometry.Offset r10 = (androidx.compose.ui.geometry.Offset) r10
            long r4 = r10.packedValue
            androidx.compose.ui.geometry.Offset r4 = androidx.compose.ui.geometry.Offset.m2828boximpl(r4)
            androidx.compose.animation.core.TwoWayConverter r5 = androidx.compose.foundation.text.selection.SelectionMagnifierKt.UnspecifiedSafeOffsetVectorConverter
            long r6 = androidx.compose.foundation.text.selection.SelectionMagnifierKt.OffsetDisplacementThreshold
            androidx.compose.ui.geometry.Offset r6 = androidx.compose.ui.geometry.Offset.m2828boximpl(r6)
            r7 = 0
            r8 = 8
            r3.<init>(r4, r5, r6, r7, r8)
            r11.updateRememberedValue(r3)
            r10 = r3
        L60:
            androidx.compose.animation.core.Animatable r10 = (androidx.compose.animation.core.Animatable) r10
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            boolean r3 = r11.changedInstance(r10)
            java.lang.Object r4 = r11.rememberedValue()
            if (r3 != 0) goto L74
            java.lang.Object r3 = r1.getEmpty()
            if (r4 != r3) goto L7d
        L74:
            androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1 r4 = new androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1
            r3 = 0
            r4.<init>(r12, r10, r3)
            r11.updateRememberedValue(r4)
        L7d:
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r12 = 6
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r2, r4, r11, r12)
            androidx.compose.runtime.State r10 = r10.asState()
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L90
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L90:
            boolean r12 = r11.changed(r10)
            java.lang.Object r2 = r11.rememberedValue()
            if (r12 != 0) goto La0
            java.lang.Object r12 = r1.getEmpty()
            if (r2 != r12) goto Lad
        La0:
            androidx.compose.foundation.text.selection.SelectionMagnifierKt$$ExternalSyntheticLambda3 r2 = new androidx.compose.foundation.text.selection.SelectionMagnifierKt$$ExternalSyntheticLambda3
            r2.<init>(r0)
            r2.f$0 = r10
            java.lang.invoke.VarHandle.storeStoreFence()
            r11.updateRememberedValue(r2)
        Lad:
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            java.lang.Object r9 = r9.invoke(r2)
            androidx.compose.ui.Modifier r9 = (androidx.compose.ui.Modifier) r9
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto Lbe
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lbe:
            r11.endReplaceGroup()
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.SelectionMagnifierKt.$r8$lambda$50yFdIIWzgLc7YYTkHiwh2POrh4(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):androidx.compose.ui.Modifier");
    }

    public static AnimationVector2D $r8$lambda$7sJ4HmTH94fXKsWU7vhkHclgHH0(Offset offset) {
        long j = offset.packedValue;
        return (9223372034707292159L & j) != 9205357640488583168L ? new AnimationVector2D(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (offset.packedValue & 4294967295L))) : UnspecifiedAnimationVector2D;
    }

    static {
        final int i = 0;
        final int i2 = 1;
        UnspecifiedSafeOffsetVectorConverter = VectorConvertersKt.TwoWayConverter(new Function1() { // from class: androidx.compose.foundation.text.selection.SelectionMagnifierKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i) {
                    case 0:
                        return SelectionMagnifierKt.$r8$lambda$7sJ4HmTH94fXKsWU7vhkHclgHH0((Offset) obj);
                    default:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float v1 = animationVector2D.getV1();
                        float v2 = animationVector2D.getV2();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(v2) & 4294967295L) | (Float.floatToRawIntBits(v1) << 32));
                }
            }
        }, new Function1() { // from class: androidx.compose.foundation.text.selection.SelectionMagnifierKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i2) {
                    case 0:
                        return SelectionMagnifierKt.$r8$lambda$7sJ4HmTH94fXKsWU7vhkHclgHH0((Offset) obj);
                    default:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float v1 = animationVector2D.getV1();
                        float v2 = animationVector2D.getV2();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(v2) & 4294967295L) | (Float.floatToRawIntBits(v1) << 32));
                }
            }
        });
        long jFloatToRawIntBits = (Float.floatToRawIntBits(0.01f) << 32) | (Float.floatToRawIntBits(0.01f) & 4294967295L);
        OffsetDisplacementThreshold = jFloatToRawIntBits;
        MagnifierSpringSpec = new SpringSpec(Offset.m2828boximpl(jFloatToRawIntBits), 3);
    }

    public static final Modifier animatedSelectionMagnifier(Modifier modifier, Function0 function0, Function1 function1) {
        SelectionMagnifierKt$$ExternalSyntheticLambda2 selectionMagnifierKt$$ExternalSyntheticLambda2 = new SelectionMagnifierKt$$ExternalSyntheticLambda2();
        selectionMagnifierKt$$ExternalSyntheticLambda2.f$0 = function0;
        selectionMagnifierKt$$ExternalSyntheticLambda2.f$1 = function1;
        VarHandle.storeStoreFence();
        return ComposedModifierKt.composed(modifier, InspectableValueKt.getNoInspectorInfo(), selectionMagnifierKt$$ExternalSyntheticLambda2);
    }

    public static final SpringSpec getMagnifierSpringSpec() {
        return MagnifierSpringSpec;
    }

    public static final long getOffsetDisplacementThreshold() {
        return OffsetDisplacementThreshold;
    }

    public static final TwoWayConverter getUnspecifiedSafeOffsetVectorConverter() {
        return UnspecifiedSafeOffsetVectorConverter;
    }
}
