package com.android.compose.animation;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ExpandableControllerImpl$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ ExpandableControllerImpl f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ExpandableControllerImpl expandableControllerImpl = this.f$0;
        return Boolean.valueOf((expandableControllerImpl.getAnimatorState() == null || expandableControllerImpl.getOverlay() == null) ? false : true);
    }
}
