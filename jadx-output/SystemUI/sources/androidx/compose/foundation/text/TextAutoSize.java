package androidx.compose.foundation.text;

import androidx.compose.foundation.text.modifiers.TextAutoSizeLayoutScope;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.unit.TextUnitType;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface TextAutoSize {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        /* renamed from: StepBased-vU-0ePk, reason: not valid java name */
        public final TextAutoSize m753StepBasedvU0ePk(long j, long j2, long j3) {
            AutoSizeStepBased autoSizeStepBased = new AutoSizeStepBased();
            autoSizeStepBased.minFontSize = j;
            autoSizeStepBased.maxFontSize = j2;
            autoSizeStepBased.stepSize = j3;
            TextUnit.Companion companion = TextUnit.Companion;
            if (TextUnit.m4583equalsimpl0(j, companion.m4589getUnspecifiedXSAIIZE())) {
                Path$$ExternalSyntheticBUOutline0.m("AutoSize.StepBased: TextUnit.Unspecified is not a valid value for minFontSize. Try using other values e.g. 10.sp");
                return null;
            }
            if (TextUnit.m4583equalsimpl0(j2, companion.m4589getUnspecifiedXSAIIZE())) {
                Path$$ExternalSyntheticBUOutline0.m("AutoSize.StepBased: TextUnit.Unspecified is not a valid value for maxFontSize. Try using other values e.g. 100.sp");
                return null;
            }
            if (TextUnit.m4583equalsimpl0(j3, companion.m4589getUnspecifiedXSAIIZE())) {
                Path$$ExternalSyntheticBUOutline0.m("AutoSize.StepBased: TextUnit.Unspecified is not a valid value for stepSize. Try using other values e.g. 0.25.sp");
                return null;
            }
            if (TextUnitType.m4595equalsimpl0(TextUnit.m4584getTypeUIouoOA(j), TextUnit.m4584getTypeUIouoOA(j2))) {
                TextUnitKt.m4591checkArithmeticNB67dxo(j, j2);
                if (Float.compare(TextUnit.m4585getValueimpl(j), TextUnit.m4585getValueimpl(j2)) > 0) {
                    autoSizeStepBased.minFontSize = j2;
                }
            }
            if (TextUnitType.m4595equalsimpl0(TextUnit.m4584getTypeUIouoOA(j3), TextUnitType.Companion.m4598getSpUIouoOA())) {
                long jPack = TextUnitKt.pack(1.0E-4f, 4294967296L);
                TextUnitKt.m4591checkArithmeticNB67dxo(j3, jPack);
                if (Float.compare(TextUnit.m4585getValueimpl(j3), TextUnit.m4585getValueimpl(jPack)) < 0) {
                    Path$$ExternalSyntheticBUOutline0.m("AutoSize.StepBased: stepSize must be greater than or equal to 0.0001f.sp");
                    return null;
                }
            }
            if (TextUnit.m4585getValueimpl(autoSizeStepBased.minFontSize) < 0.0f) {
                Path$$ExternalSyntheticBUOutline0.m("AutoSize.StepBased: minFontSize must not be negative");
                return null;
            }
            if (TextUnit.m4585getValueimpl(j2) >= 0.0f) {
                VarHandle.storeStoreFence();
                return autoSizeStepBased;
            }
            Path$$ExternalSyntheticBUOutline0.m("AutoSize.StepBased: maxFontSize must not be negative");
            return null;
        }
    }

    boolean equals(Object obj);

    /* renamed from: getFontSize-Ci0_558 */
    long mo674getFontSizeCi0_558(TextAutoSizeLayoutScope textAutoSizeLayoutScope, long j, AnnotatedString annotatedString);
}
