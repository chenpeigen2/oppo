package androidx.compose.ui.text;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Path;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MultiParagraph$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ Path f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Path path = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        ParagraphInfo paragraphInfo = (ParagraphInfo) obj;
        path.mo2923addPathUv8p0NA(paragraphInfo.toGlobal(((AndroidParagraph) paragraphInfo.getParagraph()).getPathForRange(paragraphInfo.toLocalIndex(i), paragraphInfo.toLocalIndex(i2))), Offset.Companion.m2843getZeroF1C5BW0());
        return Unit.INSTANCE;
    }
}
