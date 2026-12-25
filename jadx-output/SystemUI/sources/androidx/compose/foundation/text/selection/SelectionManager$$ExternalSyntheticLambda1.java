package androidx.compose.foundation.text.selection;

import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.layout.LayoutCoordinates;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SelectionManager$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SelectionManager f$0;

    public /* synthetic */ SelectionManager$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        SelectionManager selectionManager = this.f$0;
        switch (i) {
            case 0:
                selectionManager.setContainerLayoutCoordinates((LayoutCoordinates) obj);
                return Unit.INSTANCE;
            case 1:
                return SelectionManager.$r8$lambda$FPk4fbwLO4YoFCte0tZdHKz59eM(selectionManager, ((Long) obj).longValue());
            case 2:
                return SelectionManager.$r8$lambda$UAuHUUGChDaxd8XveM5GxC3ntM4(selectionManager, ((Long) obj).longValue());
            case 3:
                FocusState focusState = (FocusState) obj;
                if (!focusState.getHasFocus() && selectionManager.getHasFocus()) {
                    selectionManager.onRelease();
                }
                selectionManager.setHasFocus(focusState.getHasFocus());
                return Unit.INSTANCE;
            case 4:
                selectionManager.setInTouchMode(((Boolean) obj).booleanValue());
                return Unit.INSTANCE;
            case 5:
                return SelectionManager.$r8$lambda$HfsDaoxQYROn8cgaTeCYnXFj2kc(selectionManager, (LayoutCoordinates) obj);
            case 6:
                selectionManager.setSelection((Selection) obj);
                return Unit.INSTANCE;
            default:
                return SelectionManager.$r8$lambda$E_0HSgRgRDdl7OTVFmqFi0XwOAM(selectionManager, ((Long) obj).longValue());
        }
    }
}
