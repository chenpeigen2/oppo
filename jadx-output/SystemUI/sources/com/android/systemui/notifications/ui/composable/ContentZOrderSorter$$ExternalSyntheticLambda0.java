package com.android.systemui.notifications.ui.composable;

import java.util.Collection;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ContentZOrderSorter$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ ContentZOrderSorter f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ContentZOrderSorter contentZOrderSorter = this.f$0;
        return CollectionsKt___CollectionsKt.plus((Collection) contentZOrderSorter.config.getSceneKeys(), (Iterable) contentZOrderSorter.config.getOverlayKeys());
    }
}
