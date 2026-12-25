package com.android.systemui.statusbar.notification.collection.coordinator;

import java.util.List;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ColorizedFgsCoordinator$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ ColorizedFgsCoordinator f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ColorizedFgsCoordinator colorizedFgsCoordinator = this.f$0;
        colorizedFgsCoordinator.mOrderedPromotedNotifKeys = (List) obj;
        colorizedFgsCoordinator.mNotifSectioner.invalidateList("updated mOrderedPromotedNotifKeys");
    }
}
