package androidx.compose.material3;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MenuGroupShapes$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MenuGroupShapes f$0;

    public /* synthetic */ MenuGroupShapes$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        MenuGroupShapes menuGroupShapes = this.f$0;
        switch (i) {
            case 0:
                return menuGroupShapes.shape;
            default:
                return menuGroupShapes.inactiveShape;
        }
    }
}
