package androidx.compose.foundation.text.selection;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SelectionManager$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SelectionManager f$0;

    public /* synthetic */ SelectionManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        SelectionManager selectionManager = this.f$0;
        switch (i) {
            case 0:
                selectionManager.onRelease();
                return Unit.INSTANCE;
            case 1:
                return SelectionManager.m981$r8$lambda$WWLHP3A8nr6wjFajrgdRrSF4E(selectionManager);
            default:
                return selectionManager.getContentRect();
        }
    }
}
