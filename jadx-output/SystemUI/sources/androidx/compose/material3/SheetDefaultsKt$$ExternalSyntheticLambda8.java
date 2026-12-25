package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.FiniteAnimationSpec;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SheetDefaultsKt$$ExternalSyntheticLambda8 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SheetState f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ Object f$3;

    public /* synthetic */ SheetDefaultsKt$$ExternalSyntheticLambda8(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                SheetState sheetState = this.f$0;
                CoroutineScope coroutineScope = (CoroutineScope) this.f$1;
                Animatable animatable = (Animatable) this.f$2;
                Function0 function0 = (Function0) this.f$3;
                if (sheetState.getCurrentValue() == SheetValue.Expanded && sheetState.getHasPartiallyExpandedState()) {
                    BuildersKt.launch$default(coroutineScope, null, null, new SheetDefaultsKt$BottomSheet$settleToDismiss$1$1$1(sheetState, null), 3);
                    BuildersKt.launch$default(coroutineScope, null, null, new SheetDefaultsKt$BottomSheet$settleToDismiss$1$1$2(animatable, null), 3);
                } else {
                    Job jobLaunch$default = BuildersKt.launch$default(coroutineScope, null, null, new SheetDefaultsKt$BottomSheet$settleToDismiss$1$1$3(sheetState, null), 3);
                    SheetDefaultsKt$$ExternalSyntheticLambda25 sheetDefaultsKt$$ExternalSyntheticLambda25 = new SheetDefaultsKt$$ExternalSyntheticLambda25(0);
                    sheetDefaultsKt$$ExternalSyntheticLambda25.f$0 = sheetState;
                    sheetDefaultsKt$$ExternalSyntheticLambda25.f$1 = function0;
                    VarHandle.storeStoreFence();
                    jobLaunch$default.invokeOnCompletion(sheetDefaultsKt$$ExternalSyntheticLambda25);
                }
                break;
            default:
                SheetState sheetState2 = this.f$0;
                FiniteAnimationSpec finiteAnimationSpec = (FiniteAnimationSpec) this.f$1;
                FiniteAnimationSpec finiteAnimationSpec2 = (FiniteAnimationSpec) this.f$2;
                FiniteAnimationSpec finiteAnimationSpec3 = (FiniteAnimationSpec) this.f$3;
                sheetState2.setShowMotionSpec$material3(finiteAnimationSpec);
                sheetState2.setHideMotionSpec$material3(finiteAnimationSpec2);
                sheetState2.setAnchoredDraggableMotionSpec$material3(finiteAnimationSpec3);
                break;
        }
        return Unit.INSTANCE;
    }
}
