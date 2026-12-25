package com.oplus.media;

import android.content.Context;
import android.view.ViewGroup;
import com.android.systemui.media.controls.ui.MediaCarouselScrollHandlerExt;
import com.android.systemui.media.controls.ui.view.MediaCarouselScrollHandler;
import com.oplus.systemui.media.PageIndicator;
import com.oplus.systemui.media.controls.ui.OplusMediaCarouselView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MediaCarouselScrollHandlerExtImp extends MediaCarouselScrollHandlerExt {
    private final Context context;
    public float contextViewTransitionX;
    public PageIndicator oplusPageIndicator;
    public int scrollAmount;
    public int viewIndex;

    public MediaCarouselScrollHandlerExtImp(Context context) {
        this.context = context;
    }

    public final PageIndicator getOplusPageIndicator() {
        PageIndicator pageIndicator = this.oplusPageIndicator;
        if (pageIndicator != null) {
            return pageIndicator;
        }
        return null;
    }

    @Override // com.android.systemui.media.controls.ui.MediaCarouselScrollHandlerExt
    public final void onContentTranslation(float f) {
        MediaCarouselScrollHandler mediaCarouselScrollHandler = getMediaCarouselScrollHandler();
        if (mediaCarouselScrollHandler.getMediaContent() instanceof OplusMediaCarouselView) {
            this.contextViewTransitionX = f;
            OplusMediaCarouselView oplusMediaCarouselView = (OplusMediaCarouselView) mediaCarouselScrollHandler.getMediaContent();
            int i = this.scrollAmount;
            float f2 = this.contextViewTransitionX;
            oplusMediaCarouselView.bgScrollerAmount = (((ViewGroup) oplusMediaCarouselView.getParent()).getWidth() * this.viewIndex) + i;
            oplusMediaCarouselView.contextViewTransitionX = f2;
            oplusMediaCarouselView.invalidate();
        }
    }

    @Override // com.android.systemui.media.controls.ui.MediaCarouselScrollHandlerExt
    public final void onMediaScrollingChangedEx(int i, int i2, int i3) {
        MediaCarouselScrollHandler mediaCarouselScrollHandler = getMediaCarouselScrollHandler();
        boolean z = mediaCarouselScrollHandler.getScrollIntoCurrentMedia() != 0;
        mediaCarouselScrollHandler.setScrollIntoCurrentMedia(i2);
        boolean z2 = mediaCarouselScrollHandler.getScrollIntoCurrentMedia() != 0;
        if (i != mediaCarouselScrollHandler.getVisibleMediaIndex() || z != z2) {
            mediaCarouselScrollHandler.setVisibleMediaIndex(i);
            mediaCarouselScrollHandler.updatePlayerVisibilities();
        }
        float visibleMediaIndex = mediaCarouselScrollHandler.getVisibleMediaIndex() + (mediaCarouselScrollHandler.getPlayerWidthPlusPadding() > 0 ? i2 / mediaCarouselScrollHandler.getPlayerWidthPlusPadding() : 0.0f);
        if (mediaCarouselScrollHandler.isRtl()) {
            visibleMediaIndex = (mediaCarouselScrollHandler.getMediaContent().getChildCount() - visibleMediaIndex) - 1.0f;
        }
        int i4 = (int) visibleMediaIndex;
        getOplusPageIndicator().setActiveMarker(i4);
        PageIndicator oplusPageIndicator = getOplusPageIndicator();
        int playerWidthPlusPadding = mediaCarouselScrollHandler.getPlayerWidthPlusPadding();
        if (oplusPageIndicator.mNumPages > 1) {
            if (oplusPageIndicator.getLayoutDirection() == 1) {
                i3 = ((oplusPageIndicator.mNumPages - 1) * playerWidthPlusPadding) - i3;
            }
            int i5 = oplusPageIndicator.mActivePage;
            int i6 = i5 * playerWidthPlusPadding;
            float f = playerWidthPlusPadding * 0.1f;
            if (i6 - i3 > f) {
                oplusPageIndicator.animateToPosition(i5 - 0.5f);
            } else if (i3 - i6 > f) {
                oplusPageIndicator.animateToPosition(i5 + 0.5f);
            } else {
                oplusPageIndicator.animateToPosition(i5);
            }
        }
        mediaCarouselScrollHandler.updateClipToOutline();
        if (mediaCarouselScrollHandler.getMediaContent() instanceof OplusMediaCarouselView) {
            this.scrollAmount = mediaCarouselScrollHandler.getScrollIntoCurrentMedia();
            this.viewIndex = i4;
            OplusMediaCarouselView oplusMediaCarouselView = (OplusMediaCarouselView) mediaCarouselScrollHandler.getMediaContent();
            int i7 = this.scrollAmount;
            float f2 = this.contextViewTransitionX;
            oplusMediaCarouselView.bgScrollerAmount = (((ViewGroup) oplusMediaCarouselView.getParent()).getWidth() * this.viewIndex) + i7;
            oplusMediaCarouselView.contextViewTransitionX = f2;
            oplusMediaCarouselView.invalidate();
        }
    }

    @Override // com.android.systemui.media.controls.ui.MediaCarouselScrollHandlerExt
    public void setOplusIndicator(ViewGroup viewGroup) {
        setOplusPageIndicator((PageIndicator) viewGroup);
    }

    public final void setOplusPageIndicator(PageIndicator pageIndicator) {
        this.oplusPageIndicator = pageIndicator;
    }
}
