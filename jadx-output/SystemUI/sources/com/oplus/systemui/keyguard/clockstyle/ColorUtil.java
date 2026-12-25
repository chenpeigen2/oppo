package com.oplus.systemui.keyguard.clockstyle;

import android.content.Context;
import com.oplus.materialsdk.uxcolor.UxWallpaperColors;
import com.oplus.materialsdk.uxcolor.color.Material3ColorManager;
import com.oplus.materialsdk.uxcolor.color.MaterialStyle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ColorUtil {
    public static final ColorUtil INSTANCE = new ColorUtil();

    public final WidgetColorEntity getMaterialColorEntity(Context context, int i, boolean z) {
        int i2 = UxWallpaperColors.COLOR_MIDDLE_GRAY;
        Material3ColorManager material3ColorManager = new Material3ColorManager();
        MaterialStyle materialStyle = MaterialStyle.CONTENT;
        int background = material3ColorManager.setColorInt(context, i, false, materialStyle).getBackground();
        int background2 = new Material3ColorManager().setColorInt(context, i, true, materialStyle).getBackground();
        return new WidgetColorEntity(z ? background : background2, background, background2);
    }
}
