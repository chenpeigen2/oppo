package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.BundleEntry;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class BundleCoordinator$bundleFilter$1$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ BundleCoordinator$bundleFilter$1 f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ BundleEntry f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        BundleCoordinator$bundleFilter$1 bundleCoordinator$bundleFilter$1 = this.f$0;
        boolean z = this.f$1;
        BundleEntry bundleEntry = this.f$2;
        return bundleCoordinator$bundleFilter$1.getName() + " isInflated:" + z + " bundle:" + bundleEntry.getKey();
    }
}
