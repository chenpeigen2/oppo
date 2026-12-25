package com.oplus.systemui.keyguard.clockstyle;

import com.google.gson.GsonBuilder;
import com.oplus.systemui.keyguard.data.personalise.WallpaperColorInfo;
import com.oplus.systemui.keyguard.data.personalise.WallpaperColorInfoTypeAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class KeyguardWallpaperDeliveryController$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                break;
            case 1:
                break;
            default:
                ((GsonBuilder) obj).registerTypeAdapter(new WallpaperColorInfoTypeAdapter(), WallpaperColorInfo.class);
                break;
        }
        return Unit.INSTANCE;
    }
}
