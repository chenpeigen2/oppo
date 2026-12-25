package com.android.systemui.animation;

import android.media.session.MediaSession;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface MediaViewProvider {
    default void delegateCoverClipToMasterClip() {
    }

    default View getAppIcon() {
        return getMediaOutputSwitchBtn();
    }

    default Float getAppIconRadius() {
        return null;
    }

    default View getBgView() {
        return null;
    }

    default View getBlurOverlayPlaceholder() {
        return null;
    }

    default View getCarouselLayout() {
        return null;
    }

    default List<View> getChildViews() {
        return new ArrayList();
    }

    View getContainer();

    default Float getContainerCornerRadius() {
        return null;
    }

    default View getCouiSeekBar() {
        return null;
    }

    default View getCoverIconOverlay() {
        return null;
    }

    View getCoverImg();

    default Float getCoverImgBottomRadius() {
        return null;
    }

    Float getCoverImgRadius();

    View getDefaultTip();

    View getDotLoadingView();

    default View getFavoritePlaceholder() {
        return null;
    }

    default View getLyricPlaceholder() {
        return null;
    }

    View getMediaOutputBtn();

    default View getMediaOutputSwitchBtn() {
        return null;
    }

    default View getMediaPageIndicator() {
        return null;
    }

    View getNextButton();

    default int getOffsetPixels() {
        return 0;
    }

    View getPlayOrPauseButton();

    View getPreButton();

    default float getPressScale() {
        return 1.0f;
    }

    default View getProgressiveBlurOverlay() {
        return null;
    }

    default View getSeekBarPlaceholder() {
        return null;
    }

    View getText();

    View getTitle();

    MediaSession.Token getToken();

    default View getVolumeSeekBarPlaceholder() {
        return null;
    }

    boolean isMediaLoading(View view);

    default boolean isMediaPageIndicatorBesideCarousel() {
        return false;
    }

    default void prepareContainerMasterClip() {
    }

    default void resetAppIconCornerRadius() {
    }

    void resetCoverImgCornerRadius();

    void resetView();

    default void restoreCarouselContainerOutline() {
    }

    default void restoreContainerMasterClip() {
    }

    void setLaunchingAnimating(boolean z);

    default void settleViewPagerForCollapse() {
    }

    default void updateAppIconCornerRadius(float f) {
    }

    default void updateBlurProgress(float f) {
    }

    default void updateContainerMasterClip(float f, int i, int i2, float f2, int i3, int i4) {
    }

    default void updateCoverImgCornerRadii(float f, float f2, float f3, float f4) {
        updateCoverImgCornerRadius(f2, 0.0f);
    }

    void updateCoverImgCornerRadius(float f, float f2);

    default void updateFinishExpand(String str) {
    }
}
