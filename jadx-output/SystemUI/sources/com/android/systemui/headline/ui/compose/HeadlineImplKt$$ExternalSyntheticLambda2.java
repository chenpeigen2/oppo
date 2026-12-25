package com.android.systemui.headline.ui.compose;

import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntSizeKt;
import com.android.compose.animation.scene.SceneTransitionLayoutState;
import com.android.systemui.headline.ui.viewmodel.HeadlineViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class HeadlineImplKt$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ HeadlineImplKt$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) obj;
                ((HeadlineViewModel) obj2).setUiBounds(RectKt.m2861Recttz77jQw(LayoutCoordinatesKt.positionInRoot(layoutCoordinates), IntSizeKt.m4581toSizeozmzZPI(layoutCoordinates.mo3828getSizeYbymL2g())));
                return Unit.INSTANCE;
            case 1:
                return Boolean.valueOf(SceneTransitionLayoutState.isTransitioning$default((SceneTransitionLayoutState) obj2, null, 3));
            default:
                ((Placeable.PlacementScope) obj).place((Placeable) obj2, 0, 0, 0.0f);
                return Unit.INSTANCE;
        }
    }
}
