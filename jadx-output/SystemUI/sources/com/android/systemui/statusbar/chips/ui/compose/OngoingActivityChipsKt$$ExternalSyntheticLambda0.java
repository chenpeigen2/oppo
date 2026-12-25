package com.android.systemui.statusbar.chips.ui.compose;

import android.graphics.RectF;
import androidx.compose.ui.graphics.RectHelper_androidKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class OngoingActivityChipsKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ OngoingActivityChipModel.Active f$0;
    public /* synthetic */ Function2 f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        OngoingActivityChipModel.Active active = this.f$0;
        Function2 function2 = this.f$1;
        RectF androidRectF = RectHelper_androidKt.toAndroidRectF(LayoutCoordinatesKt.boundsInWindow((LayoutCoordinates) obj, true));
        String notificationKey = active.getNotificationKey();
        if (notificationKey != null) {
            function2.invoke(notificationKey, androidRectF);
        }
        return Unit.INSTANCE;
    }
}
