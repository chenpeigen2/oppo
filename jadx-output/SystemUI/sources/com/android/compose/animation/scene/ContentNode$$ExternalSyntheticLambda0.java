package com.android.compose.animation.scene;

import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ContentNode$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ContentNode f$0;
    public /* synthetic */ Placeable f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ContentNode contentNode = this.f$0;
        Placeable placeable = this.f$1;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        if (!contentNode.isInvisible) {
            placementScope.place(placeable, 0, 0, contentNode.zIndex);
        }
        return Unit.INSTANCE;
    }
}
