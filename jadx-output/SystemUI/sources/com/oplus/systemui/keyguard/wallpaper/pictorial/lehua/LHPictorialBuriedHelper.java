package com.oplus.systemui.keyguard.wallpaper.pictorial.lehua;

import android.content.Context;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialBuriedHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.RmPictorialBuriedUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class LHPictorialBuriedHelper implements PictorialBuriedHelper {
    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialBuriedHelper
    public final void onStatistic(Context context) {
        RmPictorialBuriedUtils.uploadRmPictorialEvent(context);
    }
}
