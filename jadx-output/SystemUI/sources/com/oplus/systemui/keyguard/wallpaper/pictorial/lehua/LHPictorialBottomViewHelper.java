package com.oplus.systemui.keyguard.wallpaper.pictorial.lehua;

import android.content.Context;
import com.android.systemui.R;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMessageView;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.RmPictorialBottomViewHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class LHPictorialBottomViewHelper extends RmPictorialBottomViewHelper {
    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialBottomViewHelper
    public final PictorialMessageView createPictorialMessageView(Context context) {
        updatePictorialBottomView(context);
        return createBottomView(R.layout.kgd_pictorial_lh_vertical_message_view, R.layout.kgd_pictorial_tagline_message_view, context);
    }
}
