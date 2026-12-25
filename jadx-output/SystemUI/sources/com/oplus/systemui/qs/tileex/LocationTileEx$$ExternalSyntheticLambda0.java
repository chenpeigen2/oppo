package com.oplus.systemui.qs.tileex;

import android.os.customize.OplusCustomizeRestrictionManager;
import com.oplus.systemui.qs.tileex.LocationTileEx;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class LocationTileEx$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ LocationTileEx f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        LocationTileEx locationTileEx = this.f$0;
        LocationTileEx.Companion companion = LocationTileEx.Companion;
        return OplusCustomizeRestrictionManager.getInstance(locationTileEx.getContext());
    }
}
