package com.android.systemui.shade.ui.composable;

import androidx.compose.foundation.layout.WindowInsets;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.common.ui.compose.windowinsets.CutoutLocation;
import com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeSceneKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ ShadeSceneKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                ShadeSceneContentViewModel shadeSceneContentViewModel = (ShadeSceneContentViewModel) this.f$0;
                ContentScope contentScope = (ContentScope) this.f$1;
                if (!shadeSceneContentViewModel.isEmptySpaceClickable(contentScope.getLayoutState().getTransitionState())) {
                    return null;
                }
                ShadeSceneKt$$ExternalSyntheticLambda0 shadeSceneKt$$ExternalSyntheticLambda0 = new ShadeSceneKt$$ExternalSyntheticLambda0(1);
                shadeSceneKt$$ExternalSyntheticLambda0.f$0 = shadeSceneContentViewModel;
                shadeSceneKt$$ExternalSyntheticLambda0.f$1 = contentScope;
                VarHandle.storeStoreFence();
                return shadeSceneKt$$ExternalSyntheticLambda0;
            case 1:
                ((ShadeSceneContentViewModel) this.f$0).onEmptySpaceClicked(((ContentScope) this.f$1).getLayoutState().getTransitionState());
                return Unit.INSTANCE;
            default:
                CutoutLocation cutoutLocation = (CutoutLocation) this.f$0;
                WindowInsets windowInsets = (WindowInsets) this.f$1;
                if (cutoutLocation == CutoutLocation.CENTER) {
                    return null;
                }
                return windowInsets;
        }
    }
}
