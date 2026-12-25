package com.android.systemui.communal.ui.viewmodel;

import androidx.compose.foundation.gestures.DraggableAnchorsConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ResizeableItemFrameViewModel$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ResizeableItemFrameViewModel$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DraggableAnchorsConfig draggableAnchorsConfig = (DraggableAnchorsConfig) obj;
        switch (this.$r8$classId) {
            case 0:
                draggableAnchorsConfig.at(0, 0.0f);
                break;
            case 1:
                draggableAnchorsConfig.at(0, 0.0f);
                break;
            default:
                draggableAnchorsConfig.at(0, 0.0f);
                break;
        }
        return Unit.INSTANCE;
    }
}
