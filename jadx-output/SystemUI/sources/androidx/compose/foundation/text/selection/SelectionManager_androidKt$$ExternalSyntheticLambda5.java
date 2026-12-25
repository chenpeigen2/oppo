package androidx.compose.foundation.text.selection;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SelectionManager_androidKt$$ExternalSyntheticLambda5 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SelectionManager f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        SelectionManager selectionManager = this.f$0;
        switch (i) {
            case 0:
                selectionManager.copy$foundation();
                if (selectionManager.isInTouchMode()) {
                    selectionManager.onRelease();
                }
                return Unit.INSTANCE;
            case 1:
                return Boolean.valueOf((selectionManager.getShowToolbar$foundation() && selectionManager.isInTouchMode()) ? false : true);
            default:
                selectionManager.selectAll$foundation();
                return Unit.INSTANCE;
        }
    }
}
