package com.oplus.systemui.notification.aod.notification;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import com.android.systemui.R;
import com.android.systemui.media.controls.ui.drawable.IlluminationDrawable;
import com.oplus.systemui.media.controls.ui.OplusMediaCarouselView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MediaAodBackgroundChanger {
    private static final Companion Companion = new Companion();
    private final Drawable mediaBg;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.graphics.drawable.ColorDrawable, com.oplus.systemui.notification.aod.notification.OplusAodRowBackgroundDrawable] */
    public MediaAodBackgroundChanger(Context context) {
        ?? drawable = context.getDrawable(R.drawable.qs_media_background);
        if (drawable instanceof IlluminationDrawable) {
            ((IlluminationDrawable) drawable).setTintList(ColorStateList.valueOf(context.getColor(R.color.notification_panoramic_aod_bg)));
        }
        if (drawable == 0) {
            drawable = new OplusAodRowBackgroundDrawable(context);
            drawable.setColor(context.getColor(R.color.notification_panoramic_aod_bg));
        }
        this.mediaBg = drawable;
    }

    public final void changeAodViewColor(OplusMediaCarouselView oplusMediaCarouselView, float f) {
        this.mediaBg.setAlpha((int) (255.0f * f));
        if (f == 0.0f) {
            oplusMediaCarouselView.setPanoramicAodDrawable(null);
        } else {
            oplusMediaCarouselView.setPanoramicAodDrawable(this.mediaBg);
        }
        oplusMediaCarouselView.invalidate();
    }
}
