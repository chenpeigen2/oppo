package com.android.systemui.shade.ui.composable;

import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntOffset;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.SceneTransitionLayoutState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class OverlayShadeKt$$ExternalSyntheticLambda7 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((Placeable.PlacementScope) obj).place((Placeable) obj2, 0, 0, 0.0f);
                return Unit.INSTANCE;
            case 1:
                ((Placeable.PlacementScope) obj).m3854place70tqf50((Placeable) obj2, IntOffset.Companion.m4554getZeronOccac(), 0.0f);
                return Unit.INSTANCE;
            default:
                return Boolean.valueOf(SceneTransitionLayoutState.isTransitioning$default(((ContentScope) obj2).getLayoutState(), null, 3));
        }
    }
}
