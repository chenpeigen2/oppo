package com.android.systemui.media;

import android.content.Context;
import android.view.ViewGroup;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.ui.controller.MediaCarouselController;
import com.android.systemui.media.controls.ui.view.MediaScrollView;
import com.android.systemui.qs.PageIndicator;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class MediaCarouselControllerEx {
    public MediaCarouselController mediaCarouselController;

    public MediaCarouselControllerEx(Context context) {
    }

    public void addUpdatePanoramicAodState(Function1 function1) {
    }

    public void addUpdateScreenState(Function1 function1) {
    }

    public final void bind(MediaCarouselController mediaCarouselController) {
        setMediaCarouselController(mediaCarouselController);
    }

    public float calculateIndicatorAlpha(boolean z, float f, PageIndicator pageIndicator, MediaScrollView mediaScrollView) {
        float f2 = z ? 1.0f : 0.0f;
        MediaCarouselController.Companion companion = MediaCarouselController.Companion;
        float translationY = (pageIndicator.getTranslationY() + pageIndicator.getHeight()) / mediaScrollView.getMeasuredHeight();
        companion.getClass();
        return MediaCarouselController.Companion.calculateAlpha(f, translationY, 1.0f) * f2;
    }

    public String findExistingEntry(String str) {
        return null;
    }

    public boolean forceReorderingAllowed(MediaData mediaData, ViewGroup viewGroup, String str) {
        return false;
    }

    public final MediaCarouselController getMediaCarouselController() {
        MediaCarouselController mediaCarouselController = this.mediaCarouselController;
        if (mediaCarouselController != null) {
            return mediaCarouselController;
        }
        return null;
    }

    public ViewGroup getOplusIndicator() {
        return null;
    }

    public void initView(ViewGroup viewGroup) {
    }

    public boolean isPanoramicAod() {
        return true;
    }

    public boolean isScreenONOrPanoramicAod() {
        return true;
    }

    public boolean needAddOrUpdatePlayer(MediaData mediaData) {
        return true;
    }

    public void onConfigChanged() {
    }

    public boolean proxyUpdatePageIndicatorLocation() {
        return false;
    }

    public void refreshMediaCarousel() {
    }

    public final void setMediaCarouselController(MediaCarouselController mediaCarouselController) {
        this.mediaCarouselController = mediaCarouselController;
    }

    public void setMediaContentRadiusOutline(ViewGroup viewGroup) {
    }

    public void updatePageIndicator(PageIndicator pageIndicator, int i) {
        pageIndicator.setNumPages(i);
        if (i == 1) {
            pageIndicator.setLocation(0.0f);
        }
    }

    public void updatePageIndicatorAlpha(float f) {
    }
}
