package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.VisibilityThresholdsKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.unit.Dp;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* renamed from: com.android.systemui.screencapture.record.smallscreen.ui.compose.RecordDetailsColorPickerKt$RecordDetailsColorItem-ZpE073E$$inlined$animateDp$1, reason: invalid class name */
/* loaded from: classes6.dex */
public final class RecordDetailsColorPickerKt$RecordDetailsColorItemZpE073E$$inlined$animateDp$1 implements Function3 {
    public static final RecordDetailsColorPickerKt$RecordDetailsColorItemZpE073E$$inlined$animateDp$1 INSTANCE = new RecordDetailsColorPickerKt$RecordDetailsColorItemZpE073E$$inlined$animateDp$1(0);
    public static final RecordDetailsColorPickerKt$RecordDetailsColorItemZpE073E$$inlined$animateDp$1 INSTANCE$1 = new RecordDetailsColorPickerKt$RecordDetailsColorItemZpE073E$$inlined$animateDp$1(1);
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ RecordDetailsColorPickerKt$RecordDetailsColorItemZpE073E$$inlined$animateDp$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                Composer composer = (Composer) obj2;
                int iIntValue = ((Number) obj3).intValue();
                composer.startReplaceGroup(-1953972046);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1953972046, iIntValue, -1, "androidx.compose.animation.core.animateDp.<anonymous> (Transition.kt:1997)");
                }
                SpringSpec springSpecSpring$default = AnimationSpecKt.spring$default(0.0f, 0.0f, Dp.m4512boximpl(VisibilityThresholdsKt.getVisibilityThreshold(Dp.Companion)), 3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return springSpecSpring$default;
            default:
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                composer2.startReplaceGroup(-1953972046);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1953972046, iIntValue2, -1, "androidx.compose.animation.core.animateDp.<anonymous> (Transition.kt:1997)");
                }
                SpringSpec springSpecSpring$default2 = AnimationSpecKt.spring$default(0.0f, 0.0f, Dp.m4512boximpl(VisibilityThresholdsKt.getVisibilityThreshold(Dp.Companion)), 3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer2.endReplaceGroup();
                return springSpecSpring$default2;
        }
    }
}
