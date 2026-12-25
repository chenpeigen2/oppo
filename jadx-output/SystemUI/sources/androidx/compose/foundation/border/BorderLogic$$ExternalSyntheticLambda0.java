package androidx.compose.foundation.border;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BorderLogic$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BorderLogic f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Brush f$2;

    public /* synthetic */ BorderLogic$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return BorderLogic.$r8$lambda$xWvpZ_YHiKXh0bg0G4ntdxqeTWw(this.f$0, (RoundRect) this.f$1, this.f$2, (DrawScope) obj);
            default:
                return BorderLogic.$r8$lambda$PNc6qhuMrJuy3vCmwLXJ4OzblQ8(this.f$0, (Rect) this.f$1, this.f$2, (DrawScope) obj);
        }
    }
}
