package com.android.systemui.qs.pipeline.shared;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class InternetTileMigration$flagCheckedMap$1 extends FunctionReferenceImpl implements Function1 {
    public InternetTileMigration$flagCheckedMap$1(InternetTileMigration internetTileMigration) {
        super(1, internetTileMigration, InternetTileMigration.class, "fromInternetToWifi", "fromInternetToWifi(Lcom/android/systemui/qs/pipeline/shared/TileSpec;)Lcom/android/systemui/qs/pipeline/shared/TileSpec;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return InternetTileMigration.access$fromInternetToWifi((InternetTileMigration) this.receiver, (TileSpec) obj);
    }
}
