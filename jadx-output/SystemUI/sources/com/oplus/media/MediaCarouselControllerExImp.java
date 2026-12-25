package com.oplus.media;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Outline;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.media.MediaCarouselControllerEx;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.ui.controller.MediaCarouselController;
import com.android.systemui.media.controls.ui.controller.MediaPlayerData;
import com.android.systemui.media.controls.ui.view.MediaScrollView;
import com.oplus.systemui.media.PageIndicator;
import com.oplus.systemui.media.controls.ui.OplusMediaCarouselView;
import com.oplus.systemui.notification.aod.OplusPanoramicAodRepository;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class MediaCarouselControllerExImp extends MediaCarouselControllerEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "MediaCarouselController";
    private final Context context;
    private final Handler handle;
    public boolean isScreenOn;
    private OplusMediaCarouselView oplusMediaCarousel;
    private PageIndicator oplusPageIndicator;
    private final OplusPanoramicAodRepository oplusPanoramicAodRepository;
    private ViewOutlineProvider outlineProvider;
    private final OplusPanoramicAodRepository.PanoramicAodProgressChangeListener panoramicAodObserver;
    public boolean panoramicAodState;
    private Function1 updatePanoramicAodState;
    private final Runnable updateRunnable;
    private Function1 updateScreenState;
    private final WakefulnessLifecycle.Observer wakefulnessObserver;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public MediaCarouselControllerExImp(Context context, OplusPanoramicAodRepository oplusPanoramicAodRepository) {
        super(context);
        this.context = context;
        this.oplusPanoramicAodRepository = oplusPanoramicAodRepository;
        this.handle = new Handler(Looper.getMainLooper());
        MediaCarouselControllerExImp$updateRunnable$1 mediaCarouselControllerExImp$updateRunnable$1 = new MediaCarouselControllerExImp$updateRunnable$1();
        mediaCarouselControllerExImp$updateRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.updateRunnable = mediaCarouselControllerExImp$updateRunnable$1;
        MediaCarouselControllerExImp$panoramicAodObserver$1 mediaCarouselControllerExImp$panoramicAodObserver$1 = new MediaCarouselControllerExImp$panoramicAodObserver$1();
        mediaCarouselControllerExImp$panoramicAodObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.panoramicAodObserver = mediaCarouselControllerExImp$panoramicAodObserver$1;
        MediaCarouselControllerExImp$wakefulnessObserver$1 mediaCarouselControllerExImp$wakefulnessObserver$1 = new MediaCarouselControllerExImp$wakefulnessObserver$1();
        mediaCarouselControllerExImp$wakefulnessObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wakefulnessObserver = mediaCarouselControllerExImp$wakefulnessObserver$1;
        oplusPanoramicAodRepository.addCallback(mediaCarouselControllerExImp$panoramicAodObserver$1);
        ((WakefulnessLifecycle) Dependency.sDependency.getDependencyInner(WakefulnessLifecycle.class)).addObserver(mediaCarouselControllerExImp$wakefulnessObserver$1);
    }

    private final void setOutlineIfNeed(ViewGroup viewGroup) {
        if (this.outlineProvider == null) {
            ViewOutlineProvider viewOutlineProvider = new ViewOutlineProvider() { // from class: com.oplus.media.MediaCarouselControllerExImp.setOutlineIfNeed.1
                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View view, Outline outline) {
                    float dimensionPixelSize = MediaCarouselControllerExImp.this.context.getResources().getDimensionPixelSize(R.dimen.notification_corner_radius);
                    if (outline != null) {
                        outline.setRoundRect(0, 0, view != null ? view.getWidth() : 0, view != null ? view.getHeight() : 0, dimensionPixelSize);
                    }
                }
            };
            this.outlineProvider = viewOutlineProvider;
            if (viewGroup != null) {
                viewGroup.setOutlineProvider(viewOutlineProvider);
            }
            if (viewGroup != null) {
                viewGroup.setClipToOutline(true);
            }
        }
    }

    @Override // com.android.systemui.media.MediaCarouselControllerEx
    public void addUpdatePanoramicAodState(Function1 function1) {
        this.updatePanoramicAodState = function1;
    }

    @Override // com.android.systemui.media.MediaCarouselControllerEx
    public void addUpdateScreenState(Function1 function1) {
        this.updateScreenState = function1;
    }

    @Override // com.android.systemui.media.MediaCarouselControllerEx
    public float calculateIndicatorAlpha(boolean z, float f, com.android.systemui.qs.PageIndicator pageIndicator, MediaScrollView mediaScrollView) {
        PageIndicator pageIndicator2 = this.oplusPageIndicator;
        if (pageIndicator2 == null) {
            return z ? 1.0f : 0.0f;
        }
        float f2 = z ? 1.0f : 0.0f;
        MediaCarouselController.Companion companion = MediaCarouselController.Companion;
        float translationY = (pageIndicator2.getTranslationY() + pageIndicator2.getHeight()) / mediaScrollView.getMeasuredHeight();
        companion.getClass();
        return MediaCarouselController.Companion.calculateAlpha(f, translationY, 1.0f) * f2;
    }

    @Override // com.android.systemui.media.MediaCarouselControllerEx
    public String findExistingEntry(String str) {
        for (MediaPlayerData.MediaSortKey mediaSortKey : CollectionsKt___CollectionsKt.take(MediaPlayerData.INSTANCE.playerKeys(), 3)) {
            if (Intrinsics.areEqual(mediaSortKey.getData().getPackageName(), str) && mediaSortKey.getData().getInitialized()) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("findExistingEntry, foundKey=", mediaSortKey.getData().getNotificationKey(), "MediaCarouselController-->", "SystemUi--Notification");
                }
                return mediaSortKey.getData().getNotificationKey();
            }
        }
        return super.findExistingEntry(str);
    }

    @Override // com.android.systemui.media.MediaCarouselControllerEx
    public boolean forceReorderingAllowed(MediaData mediaData, ViewGroup viewGroup, String str) {
        boolean z = viewGroup.getChildCount() == 0 && viewGroup.isShown();
        if (z && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("Force reordering, key is ", str, "MediaCarouselController-->", "SystemUi--Notification");
        }
        return z;
    }

    @Override // com.android.systemui.media.MediaCarouselControllerEx
    public ViewGroup getOplusIndicator() {
        return this.oplusPageIndicator;
    }

    public final ViewBlurProxy getViewBlurProxy() {
        OplusMediaCarouselView oplusMediaCarouselView = this.oplusMediaCarousel;
        if (oplusMediaCarouselView != null) {
            return oplusMediaCarouselView.getViewBlurProxy();
        }
        return null;
    }

    @Override // com.android.systemui.media.MediaCarouselControllerEx
    public void initView(ViewGroup viewGroup) {
        this.oplusPageIndicator = (PageIndicator) viewGroup.findViewById(R.id.media_page_indicator_oplus);
        this.oplusMediaCarousel = (OplusMediaCarouselView) viewGroup.findViewById(R.id.media_carousel);
    }

    @Override // com.android.systemui.media.MediaCarouselControllerEx
    public final boolean isPanoramicAod() {
        return this.panoramicAodState;
    }

    @Override // com.android.systemui.media.MediaCarouselControllerEx
    public final boolean isScreenONOrPanoramicAod() {
        return this.isScreenOn || this.panoramicAodState;
    }

    @Override // com.android.systemui.media.MediaCarouselControllerEx
    public boolean needAddOrUpdatePlayer(MediaData mediaData) {
        if (mediaData.isPlaying() != null || mediaData.getToken() != null) {
            return true;
        }
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "isPlaying and token is null, so not needAddOrUpdatePlayer", null, 8);
        return false;
    }

    @Override // com.android.systemui.media.MediaCarouselControllerEx
    public final void onConfigChanged() {
        OplusMediaCarouselView oplusMediaCarouselView = this.oplusMediaCarousel;
        if (oplusMediaCarouselView != null) {
            oplusMediaCarouselView.updateBgColor();
        }
    }

    @Override // com.android.systemui.media.MediaCarouselControllerEx
    public final boolean proxyUpdatePageIndicatorLocation() {
        int currentCarouselWidth;
        int width;
        PageIndicator pageIndicator = this.oplusPageIndicator;
        if (pageIndicator == null) {
            return true;
        }
        MediaCarouselController mediaCarouselController = getMediaCarouselController();
        if (mediaCarouselController.isRtl) {
            currentCarouselWidth = pageIndicator.getWidth();
            width = mediaCarouselController.getCurrentCarouselWidth();
        } else {
            currentCarouselWidth = mediaCarouselController.getCurrentCarouselWidth();
            width = pageIndicator.getWidth();
        }
        pageIndicator.setTranslationX(mediaCarouselController.getMediaCarouselScrollHandler().getContentTranslation() + ((currentCarouselWidth - width) / 2.0f));
        pageIndicator.setTranslationY((mediaCarouselController.getMediaCarousel().getMeasuredHeight() - pageIndicator.getHeight()) - ((ViewGroup.MarginLayoutParams) pageIndicator.getLayoutParams()).bottomMargin);
        return true;
    }

    @Override // com.android.systemui.media.MediaCarouselControllerEx
    public final void refreshMediaCarousel() throws Resources.NotFoundException {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "MediaCarouselController-->refreshMediaCarousel success by ui-modeChange or onThemeChanged");
        }
        getMediaCarouselController().updatePlayers();
        PageIndicator pageIndicator = this.oplusPageIndicator;
        if (pageIndicator != null) {
            pageIndicator.updatePageIndicatorColor();
        }
    }

    @Override // com.android.systemui.media.MediaCarouselControllerEx
    public void setMediaContentRadiusOutline(ViewGroup viewGroup) {
        setOutlineIfNeed(viewGroup);
    }

    @Override // com.android.systemui.media.MediaCarouselControllerEx
    public void updatePageIndicator(com.android.systemui.qs.PageIndicator pageIndicator, int i) {
        pageIndicator.setNumPages(0);
        PageIndicator pageIndicator2 = this.oplusPageIndicator;
        if (pageIndicator2 != null) {
            pageIndicator2.setMarkersCount(i);
        }
    }

    @Override // com.android.systemui.media.MediaCarouselControllerEx
    public final void updatePageIndicatorAlpha(float f) {
        PageIndicator pageIndicator = this.oplusPageIndicator;
        if (pageIndicator != null) {
            pageIndicator.setAlpha(f);
        }
    }
}
