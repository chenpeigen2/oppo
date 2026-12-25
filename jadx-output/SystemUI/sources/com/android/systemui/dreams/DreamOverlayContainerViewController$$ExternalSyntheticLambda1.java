package com.android.systemui.dreams;

import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DreamOverlayContainerViewController$$ExternalSyntheticLambda1 implements Function4 {
    public /* synthetic */ DreamOverlayContainerViewController f$0;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        DreamOverlayContainerViewController dreamOverlayContainerViewController = this.f$0;
        Boolean bool = (Boolean) obj3;
        Boolean bool2 = (Boolean) obj4;
        boolean z = true;
        boolean z2 = ((Boolean) obj).booleanValue() || ((Boolean) obj2).booleanValue();
        dreamOverlayContainerViewController.mAnyBouncerShowing = z2;
        if (!z2 && !bool.booleanValue() && !bool2.booleanValue()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
