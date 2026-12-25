package androidx.compose.material3;

import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarKt$FullScreenSearchBarLayout$2$1$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ boolean f$0;
    public /* synthetic */ SearchBarState f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                boolean z = this.f$0;
                SearchBarState searchBarState = this.f$1;
                GraphicsLayerScope graphicsLayerScope = (GraphicsLayerScope) obj;
                if (z) {
                    ((ReusableGraphicsLayerScope) graphicsLayerScope).setAlpha(searchBarState.getProgress());
                }
                break;
            default:
                boolean z2 = this.f$0;
                SearchBarState searchBarState2 = this.f$1;
                ((ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj)).setAlpha(z2 ? searchBarState2.getContentProgress$material3() : searchBarState2.getProgress());
                break;
        }
        return Unit.INSTANCE;
    }
}
