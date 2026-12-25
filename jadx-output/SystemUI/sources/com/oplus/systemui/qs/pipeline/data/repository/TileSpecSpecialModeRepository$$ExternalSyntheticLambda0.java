package com.oplus.systemui.qs.pipeline.data.repository;

import android.content.res.Resources;
import com.android.systemui.qs.pipeline.data.repository.TilesSettingConverter;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class TileSpecSpecialModeRepository$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ Resources f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Resources resources = this.f$0;
        int i = this.f$1;
        int i2 = TileSpecSpecialModeRepository.$r8$clinit;
        return TilesSettingConverter.INSTANCE.toTilesList(resources.getString(i));
    }
}
