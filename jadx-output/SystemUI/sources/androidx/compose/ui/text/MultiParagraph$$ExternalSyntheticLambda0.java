package androidx.compose.ui.text;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$IntRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MultiParagraph$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ long f$0;
    public /* synthetic */ float[] f$1;
    public /* synthetic */ Ref$IntRef f$2;
    public /* synthetic */ Ref$FloatRef f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j = this.f$0;
        float[] fArr = this.f$1;
        Ref$IntRef ref$IntRef = this.f$2;
        Ref$FloatRef ref$FloatRef = this.f$3;
        ParagraphInfo paragraphInfo = (ParagraphInfo) obj;
        long jTextRange = TextRangeKt.TextRange(paragraphInfo.toLocalIndex(paragraphInfo.getStartIndex() > TextRange.m4218getMinimpl(j) ? paragraphInfo.getStartIndex() : TextRange.m4218getMinimpl(j)), paragraphInfo.toLocalIndex(paragraphInfo.getEndIndex() < TextRange.m4217getMaximpl(j) ? paragraphInfo.getEndIndex() : TextRange.m4217getMaximpl(j)));
        ((AndroidParagraph) paragraphInfo.getParagraph()).mo4111fillBoundingBoxes8ffj60Q(jTextRange, fArr, ref$IntRef.element);
        int iM4216getLengthimpl = (TextRange.m4216getLengthimpl(jTextRange) * 4) + ref$IntRef.element;
        for (int i = ref$IntRef.element; i < iM4216getLengthimpl; i += 4) {
            int i2 = i + 1;
            float f = fArr[i2];
            float f2 = ref$FloatRef.element;
            fArr[i2] = f + f2;
            int i3 = i + 3;
            fArr[i3] = fArr[i3] + f2;
        }
        ref$IntRef.element = iM4216getLengthimpl;
        ref$FloatRef.element = ((AndroidParagraph) paragraphInfo.getParagraph()).getHeight() + ref$FloatRef.element;
        return Unit.INSTANCE;
    }
}
