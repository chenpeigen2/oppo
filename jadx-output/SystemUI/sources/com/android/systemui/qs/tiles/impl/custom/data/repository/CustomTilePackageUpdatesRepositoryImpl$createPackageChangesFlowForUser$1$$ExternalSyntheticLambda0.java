package com.android.systemui.qs.tiles.impl.custom.data.repository;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CustomTilePackageUpdatesRepositoryImpl$createPackageChangesFlowForUser$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ CustomTilePackageUpdatesRepositoryImpl f$0;
    public /* synthetic */ CustomTilePackageUpdatesRepositoryImpl$createPackageChangesFlowForUser$1$receiver$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CustomTilePackageUpdatesRepositoryImpl customTilePackageUpdatesRepositoryImpl = this.f$0;
        customTilePackageUpdatesRepositoryImpl.context.unregisterReceiver(this.f$1);
        return Unit.INSTANCE;
    }
}
