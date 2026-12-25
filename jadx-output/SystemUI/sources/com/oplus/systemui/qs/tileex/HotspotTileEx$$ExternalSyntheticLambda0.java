package com.oplus.systemui.qs.tileex;

import android.os.customize.OplusCustomizeConnectivityManager;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class HotspotTileEx$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ HotspotTileEx f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        HotspotTileEx hotspotTileEx = this.f$0;
        int i = HotspotTileEx.$r8$clinit;
        return OplusCustomizeConnectivityManager.getInstance(hotspotTileEx.getContext());
    }
}
