package com.android.systemui.media.controls.ui;

import android.view.ViewGroup;
import com.android.systemui.media.controls.ui.view.MediaCarouselScrollHandler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class MediaCarouselScrollHandlerExt {
    public MediaCarouselScrollHandler mediaCarouselScrollHandler;

    public final void bind(MediaCarouselScrollHandler mediaCarouselScrollHandler) {
        setMediaCarouselScrollHandler(mediaCarouselScrollHandler);
    }

    public final MediaCarouselScrollHandler getMediaCarouselScrollHandler() {
        MediaCarouselScrollHandler mediaCarouselScrollHandler = this.mediaCarouselScrollHandler;
        if (mediaCarouselScrollHandler != null) {
            return mediaCarouselScrollHandler;
        }
        return null;
    }

    public void onContentTranslation(float f) {
    }

    public void onMediaScrollingChangedEx(int i, int i2, int i3) {
        getMediaCarouselScrollHandler().onMediaScrollingChanged(i, i2);
    }

    public final void setMediaCarouselScrollHandler(MediaCarouselScrollHandler mediaCarouselScrollHandler) {
        this.mediaCarouselScrollHandler = mediaCarouselScrollHandler;
    }

    public void setOplusIndicator(ViewGroup viewGroup) {
    }
}
