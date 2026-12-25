package com.oplus.systemui.keyguard.wallpaper.pictorial.factory;

import android.content.Context;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialFunctionContainer;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialGuideEntity;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMessageView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface PictorialBottomViewHelper {
    PictorialMessageView createPictorialMessageView(Context context);

    default void destory() {
    }

    default void onPictorialGuideInfoChanged(Context context, PictorialGuideEntity pictorialGuideEntity, PictorialFunctionContainer pictorialFunctionContainer) {
    }

    default void updatePictorialGuideView(Context context) {
    }

    default void updatePictorialGuideView(Context context, PictorialFunctionContainer pictorialFunctionContainer) {
    }
}
