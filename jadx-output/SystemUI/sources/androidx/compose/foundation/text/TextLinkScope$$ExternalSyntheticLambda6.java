package androidx.compose.foundation.text;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextLinkScope$$ExternalSyntheticLambda6 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TextLinkScope f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ TextLinkScope$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TextLayoutResult textLayoutResult;
        AnnotatedString.Range rangeCalculateVisibleLinkRange;
        AndroidPath androidPath;
        switch (this.$r8$classId) {
            case 0:
                TextLinkScope textLinkScope = this.f$0;
                AnnotatedString.Range range = (AnnotatedString.Range) this.f$1;
                GraphicsLayerScope graphicsLayerScope = (GraphicsLayerScope) obj;
                TextLinkScope$shapeForRange$1$1 textLinkScope$shapeForRange$1$1 = null;
                if (!((Boolean) textLinkScope.getShouldMeasureLinks().invoke()).booleanValue() || (textLayoutResult = textLinkScope.getTextLayoutResult()) == null || (rangeCalculateVisibleLinkRange = TextLinkScope.calculateVisibleLinkRange(range, textLayoutResult)) == null) {
                    androidPath = null;
                } else {
                    Path pathForRange = textLayoutResult.getPathForRange(rangeCalculateVisibleLinkRange.getStart(), rangeCalculateVisibleLinkRange.getEnd());
                    Rect boundingBox = textLayoutResult.getBoundingBox(rangeCalculateVisibleLinkRange.getStart());
                    androidPath = (AndroidPath) pathForRange;
                    androidPath.m2928translatek4lQ0M(((Float.floatToRawIntBits(textLayoutResult.getLineForOffset(rangeCalculateVisibleLinkRange.getStart()) == textLayoutResult.getLineForOffset(rangeCalculateVisibleLinkRange.getEnd() - 1) ? Math.min(textLayoutResult.getBoundingBox(rangeCalculateVisibleLinkRange.getEnd() - 1).getLeft(), boundingBox.getLeft()) : 0.0f) << 32) | (Float.floatToRawIntBits(boundingBox.getTop()) & 4294967295L)) ^ (-9223372034707292160L));
                }
                if (androidPath != null) {
                    textLinkScope$shapeForRange$1$1 = new TextLinkScope$shapeForRange$1$1();
                    textLinkScope$shapeForRange$1$1.$it = androidPath;
                    VarHandle.storeStoreFence();
                }
                if (textLinkScope$shapeForRange$1$1 != null) {
                    ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) graphicsLayerScope;
                    reusableGraphicsLayerScope.setShape(textLinkScope$shapeForRange$1$1);
                    reusableGraphicsLayerScope.setClip(true);
                }
                return Unit.INSTANCE;
            default:
                return TextLinkScope.m787$r8$lambda$HsvqaTf9wcDE7Vw2EsaDSSXLM(this.f$0, (Function1) this.f$1);
        }
    }
}
