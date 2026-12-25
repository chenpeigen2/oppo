package com.android.systemui.shade;

import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class NPVCDownEventState$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ NPVCDownEventState f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        NPVCDownEventState nPVCDownEventState = this.f$0;
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{NPVCDownEventStateKt.DATE_FORMAT.format(Long.valueOf(nPVCDownEventState.timeStamp)), String.valueOf(nPVCDownEventState.x), String.valueOf(nPVCDownEventState.y), String.valueOf(nPVCDownEventState.qsTouchAboveFalsingThreshold), String.valueOf(nPVCDownEventState.dozing), String.valueOf(nPVCDownEventState.collapsed), String.valueOf(nPVCDownEventState.canCollapseOnQQS), String.valueOf(nPVCDownEventState.listenForHeadsUp), String.valueOf(false), String.valueOf(false), String.valueOf(false)});
    }
}
