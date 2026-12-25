package com.android.systemui.qs.tiles.impl.custom.data.repository;

import android.service.quicksettings.Tile;
import com.android.systemui.qs.tiles.impl.custom.shared.model.TileExtKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CustomTileRepositoryImpl$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ Tile f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TileExtKt.setFrom((Tile) obj, this.f$0);
        return Unit.INSTANCE;
    }
}
