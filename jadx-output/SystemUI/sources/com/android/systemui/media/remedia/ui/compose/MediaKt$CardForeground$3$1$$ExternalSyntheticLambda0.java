package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.animation.core.Animatable;
import androidx.compose.ui.layout.Placeable;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$cards$2$1$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaKt$CardForeground$3$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ MediaViewModel$cards$2$1$1 f$1;
    public /* synthetic */ Animatable f$2;
    public /* synthetic */ Placeable f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable placeable = this.f$0;
        MediaViewModel$cards$2$1$1 mediaViewModel$cards$2$1$1 = this.f$1;
        Animatable animatable = this.f$2;
        Placeable placeable2 = this.f$3;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        placementScope.place(placeable, 0, 0, 0.0f);
        if (mediaViewModel$cards$2$1$1.getGuts().isVisible || animatable.isRunning()) {
            placementScope.place(placeable2, 0, 0, 0.0f);
        }
        return Unit.INSTANCE;
    }
}
