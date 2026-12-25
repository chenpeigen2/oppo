package com.android.systemui.statusbar.notification.collection;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ShadeListBuilder$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ ShadeListBuilder$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return "create BundleEntry with id: " + ((BundleSpec) obj).getKey();
            case 1:
                return ((ShadeListBuilder) obj).mPipelineState.getStateName() + "---------------------";
            case 2:
                return "bundleNotifs: no bundle id for:" + ((ListEntry) obj).getKey();
            default:
                return FileProvider$$ExternalSyntheticOutline0.m("BundleEntry not found for bundleId: ", (String) obj);
        }
    }
}
