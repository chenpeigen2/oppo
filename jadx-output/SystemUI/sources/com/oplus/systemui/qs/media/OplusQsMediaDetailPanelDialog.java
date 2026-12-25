package com.oplus.systemui.qs.media;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Rect;
import android.media.session.MediaSession;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.util.Preconditions;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.MarginPageTransformer;
import androidx.viewpager2.widget.ViewPager2;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.animation.MediaViewProvider;
import com.android.systemui.common.ui.view.LaunchableConstraintLayout;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.media.MediaDataExtKt;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.oplus.graphics.OplusOutlineAdapter;
import com.oplus.systemui.media.OplusMediaDataFilterExImpl;
import com.oplus.systemui.media.output.data.OutputAudioSharingInteractor;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.base.widget.OplusQSPageIndicator;
import com.oplus.systemui.qs.media.OplusMediaViewPagerAdapter;
import com.oplus.systemui.qs.pipeline.data.repository.SuperPowerSaveRepositoryImpl;
import com.oplus.systemui.viewdialog.ui.animation.DetailAnimationManager;
import com.oplusos.systemui.animation.MediaDialogLaunchAnimatorController;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.OplusQsSmoothRoundUtil;
import com.oplusos.systemui.common.util.OplusRoundParams;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusQsMediaDetailPanelDialog extends LaunchableConstraintLayout implements OplusMediaViewPagerAdapter.IClickListener, MediaViewProvider {
    public static final Companion Companion = new Companion();
    private static final String SUPER_POWER_SAVE_DESKTOP_APP_LIST = "super_power_save_desktop_app_list";
    private static final String TAG = "OplusQsMediaDetailPanelDialog";
    public final OplusMediaViewPagerAdapter adapter;
    private final OutputAudioSharingInteractor audioSharingInteractor;
    private Callback callback;
    private final Comparator<MediaData> comparator;
    private final Context context;
    public int currentOrientation;
    public final ConstraintLayout frameContainerLayout;
    public final ConstraintLayout frameLayout;
    public boolean isAnimating;
    public boolean isLaunching;
    public boolean isLaunchingAnimating;
    public int mCurrentPosition;
    public boolean mIsMediaDetailStatus;
    private OplusOutlineAdapter masterClipAdapter;
    public boolean masterClipEnabled;
    private final int[] masterClipLocation;
    private Outline masterClipOutlineLast;
    public float masterClipRadius;
    public int masterClipScreenBottom;
    public int masterClipScreenLeft;
    public int masterClipScreenRight;
    public int masterClipScreenTop;
    public float masterClipWeight;
    private List<MediaData> mediaDataList;
    private DetailAnimationManager mediaOutputAnimationManager;
    private View mediaOutputDialogView;
    public final OplusQSPageIndicator mediaPageIndicator;
    public final ViewPager2 mediaViewPager;
    private OplusOutlineAdapter outlineAdapter;
    private Outline outlineLast;
    public float pageScrollOffset;
    public int pageScrollPosition;
    private SparseArray<MediaData> pendingUpdateData;
    public int positionOffsetPixels;
    private final CoroutineScope scope;
    private final SeekBarViewModel.Factory seekBarViewModelFactory;
    private String superPowerListString;
    private ViewBlurProxy viewBlurProxy;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public interface Callback {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public OplusQsMediaDetailPanelDialog(Context context, SeekBarViewModel.Factory factory, CoroutineScope coroutineScope, OutputAudioSharingInteractor outputAudioSharingInteractor, Callback callback, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        this.context = context;
        this.seekBarViewModelFactory = factory;
        this.scope = coroutineScope;
        this.audioSharingInteractor = outputAudioSharingInteractor;
        this.callback = callback;
        this.superPowerListString = "";
        this.mediaDataList = new ArrayList();
        this.mIsMediaDetailStatus = true;
        OplusQsMediaDetailPanelDialog$special$$inlined$compareByDescending$1 oplusQsMediaDetailPanelDialog$special$$inlined$compareByDescending$1 = new OplusQsMediaDetailPanelDialog$special$$inlined$compareByDescending$1();
        OplusQsMediaDetailPanelDialog$special$$inlined$thenByDescending$1 oplusQsMediaDetailPanelDialog$special$$inlined$thenByDescending$1 = new OplusQsMediaDetailPanelDialog$special$$inlined$thenByDescending$1(0);
        oplusQsMediaDetailPanelDialog$special$$inlined$thenByDescending$1.$this_thenByDescending = oplusQsMediaDetailPanelDialog$special$$inlined$compareByDescending$1;
        VarHandle.storeStoreFence();
        OplusQsMediaDetailPanelDialog$special$$inlined$thenByDescending$1 oplusQsMediaDetailPanelDialog$special$$inlined$thenByDescending$12 = new OplusQsMediaDetailPanelDialog$special$$inlined$thenByDescending$1(1);
        oplusQsMediaDetailPanelDialog$special$$inlined$thenByDescending$12.$this_thenByDescending = oplusQsMediaDetailPanelDialog$special$$inlined$thenByDescending$1;
        VarHandle.storeStoreFence();
        OplusQsMediaDetailPanelDialog$special$$inlined$thenByDescending$1 oplusQsMediaDetailPanelDialog$special$$inlined$thenByDescending$13 = new OplusQsMediaDetailPanelDialog$special$$inlined$thenByDescending$1(2);
        oplusQsMediaDetailPanelDialog$special$$inlined$thenByDescending$13.$this_thenByDescending = oplusQsMediaDetailPanelDialog$special$$inlined$thenByDescending$12;
        VarHandle.storeStoreFence();
        OplusQsMediaDetailPanelDialog$special$$inlined$thenByDescending$1 oplusQsMediaDetailPanelDialog$special$$inlined$thenByDescending$14 = new OplusQsMediaDetailPanelDialog$special$$inlined$thenByDescending$1(3);
        oplusQsMediaDetailPanelDialog$special$$inlined$thenByDescending$14.$this_thenByDescending = oplusQsMediaDetailPanelDialog$special$$inlined$thenByDescending$13;
        VarHandle.storeStoreFence();
        this.comparator = oplusQsMediaDetailPanelDialog$special$$inlined$thenByDescending$14;
        this.isLaunching = true;
        this.masterClipWeight = 3.0f;
        this.masterClipLocation = new int[2];
        ViewGroup.inflate(context, R.layout.oplus_media_dialog_wrapper, this);
        this.frameLayout = (ConstraintLayout) requireViewById(R.id.oplus_media_carousel_layout);
        this.frameContainerLayout = (ConstraintLayout) requireViewById(R.id.oplus_media_content_container);
        ConstraintLayout constraintLayout = this.frameLayout;
        applyCarouselContainerOutline(constraintLayout == null ? null : constraintLayout);
        this.mediaViewPager = (ViewPager2) requireViewById(R.id.oplus_media_carousel);
        OplusQSPageIndicator oplusQSPageIndicator = (OplusQSPageIndicator) requireViewById(R.id.oplus_media_page_indicator);
        this.mediaPageIndicator = oplusQSPageIndicator;
        (oplusQSPageIndicator == null ? null : oplusQSPageIndicator).setUseOriginalRTL(true);
        OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = new OplusMediaViewPagerAdapter(context, factory, coroutineScope);
        this.adapter = oplusMediaViewPagerAdapter;
        ViewPager2 viewPager2 = this.mediaViewPager;
        (viewPager2 == null ? null : viewPager2).setAdapter(oplusMediaViewPagerAdapter);
        OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter2 = this.adapter;
        (oplusMediaViewPagerAdapter2 == null ? null : oplusMediaViewPagerAdapter2).setIClickListener(this);
        ViewPager2 viewPager22 = this.mediaViewPager;
        (viewPager22 == null ? null : viewPager22).setOrientation(getViewPagerOrientation());
        ConstraintLayout constraintLayout2 = this.frameLayout;
        (constraintLayout2 == null ? null : constraintLayout2).setOnTouchListener(OplusQsMediaDetailPanelDialog$initCarouselView$1.INSTANCE);
        ViewPager2 viewPager23 = this.mediaViewPager;
        viewPager23 = viewPager23 == null ? null : viewPager23;
        OplusQsMediaDetailPanelDialog$initCarouselView$2 oplusQsMediaDetailPanelDialog$initCarouselView$2 = new OplusQsMediaDetailPanelDialog$initCarouselView$2();
        oplusQsMediaDetailPanelDialog$initCarouselView$2.this$0 = this;
        VarHandle.storeStoreFence();
        viewPager23.registerOnPageChangeCallback(oplusQsMediaDetailPanelDialog$initCarouselView$2);
        updatePageIndicatorOnConfigChanged();
        if (TextUtils.isEmpty(this.superPowerListString)) {
            updateSuperPowerList();
        }
        List<MediaData> historyPlayList = OplusQsMediaUtil.getHistoryPlayList(this.superPowerListString);
        OplusNotificationLogger.logMediaPanel(TAG, "bindData---> historyData is " + historyPlayList + ", history data size is " + historyPlayList.size());
        TreeSet<OplusMediaDataFilterExImpl.MediaPlayerData.MediaSortKey> mediaSortKeySet = OplusMediaDataFilterExImpl.MediaPlayerData.INSTANCE.getMediaSortKeySet();
        this.mediaDataList.clear();
        if (mediaSortKeySet.isEmpty() && historyPlayList.isEmpty()) {
            OplusNotificationLogger.logMediaPanel(TAG, "integrateHisAndRecData---his and cur is empty");
        } else {
            for (OplusMediaDataFilterExImpl.MediaPlayerData.MediaSortKey mediaSortKey : mediaSortKeySet) {
                OplusQsMediaDetailPanelDialog$integrateHisAndRecData$1$1 oplusQsMediaDetailPanelDialog$integrateHisAndRecData$1$1 = new OplusQsMediaDetailPanelDialog$integrateHisAndRecData$1$1();
                oplusQsMediaDetailPanelDialog$integrateHisAndRecData$1$1.$it = mediaSortKey;
                VarHandle.storeStoreFence();
                historyPlayList.removeIf(oplusQsMediaDetailPanelDialog$integrateHisAndRecData$1$1);
            }
            Iterator<T> it = mediaSortKeySet.iterator();
            while (it.hasNext()) {
                this.mediaDataList.add(((OplusMediaDataFilterExImpl.MediaPlayerData.MediaSortKey) it.next()).getData());
            }
            Iterator it2 = historyPlayList.iterator();
            while (it2.hasNext()) {
                this.mediaDataList.add((MediaData) it2.next());
            }
            CollectionsKt___CollectionsKt.sortedWith(this.mediaDataList, this.comparator);
            Iterator<T> it3 = this.mediaDataList.iterator();
            while (it3.hasNext()) {
                OplusNotificationLogger.logMediaPanel(TAG, "integrateHisAndRecData:: player order,current package: " + ((MediaData) it3.next()).getPackageName());
            }
            if (this.mediaDataList.size() >= 3) {
                this.mediaDataList = this.mediaDataList.subList(0, 3);
            }
        }
        int size = this.mediaDataList.size();
        OplusQSPageIndicator oplusQSPageIndicator2 = this.mediaPageIndicator;
        if (size > 1) {
            (oplusQSPageIndicator2 == null ? null : oplusQSPageIndicator2).setVisibility(0);
            int size2 = this.mediaDataList.size();
            OplusQSPageIndicator oplusQSPageIndicator3 = this.mediaPageIndicator;
            if ((oplusQSPageIndicator3 == null ? null : oplusQSPageIndicator3).getDotsCount() != size2) {
                OplusQSPageIndicator oplusQSPageIndicator4 = this.mediaPageIndicator;
                (oplusQSPageIndicator4 == null ? null : oplusQSPageIndicator4).setDotsCount(size2);
            }
        } else {
            (oplusQSPageIndicator2 == null ? null : oplusQSPageIndicator2).setVisibility(8);
        }
        OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter3 = this.adapter;
        (oplusMediaViewPagerAdapter3 == null ? null : oplusMediaViewPagerAdapter3).notifyData(this.mediaDataList);
        OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter4 = this.adapter;
        (oplusMediaViewPagerAdapter4 == null ? null : oplusMediaViewPagerAdapter4).notifyDataSetChanged();
        if (QsColorUtil.isNeedDarkThemeColor(this.context, false)) {
            OplusQSPageIndicator oplusQSPageIndicator5 = this.mediaPageIndicator;
            (oplusQSPageIndicator5 == null ? null : oplusQSPageIndicator5).setTraceDotColor(this.context.getColor(R.color.status_bar_qs_page_indicator_color_night));
            OplusQSPageIndicator oplusQSPageIndicator6 = this.mediaPageIndicator;
            (oplusQSPageIndicator6 == null ? null : oplusQSPageIndicator6).setPageIndicatorDotsColor(this.context.getColor(R.color.qs_flashlight_secondary_brightness_border_off_night));
        }
        ConstraintLayout constraintLayout3 = this.frameLayout;
        RepeatWhenAttachedKt.repeatWhenAttached$default(constraintLayout3 == null ? null : constraintLayout3, Dispatchers.getMain().getImmediate(), new OplusQsMediaDetailPanelDialog$collectAudioSharingState$1(this, null), 2);
        OplusNotificationLogger.logMediaPanel(TAG, "setMediaOutputView current userid is : " + OsBinderCacheUtils.getCurrentUserId());
        applyCarouselLayoutSize();
        updatePageIndicatorOnConfigChanged();
    }

    public static final void access$finishLaunchAnimationOnViewPagerDrag(OplusQsMediaDetailPanelDialog oplusQsMediaDetailPanelDialog) {
        Callback callback;
        if (oplusQsMediaDetailPanelDialog.isLaunchingAnimating && (callback = oplusQsMediaDetailPanelDialog.callback) != null) {
            OplusQsMediaDialogController.access$finishMediaPanelAnimationEarly(((OplusQsMediaDialogController$createQsMediaDialog$1) callback).this$0);
        }
    }

    public static final void access$refreshCarouselClipOnScroll(OplusQsMediaDetailPanelDialog oplusQsMediaDetailPanelDialog) {
        if (oplusQsMediaDetailPanelDialog.isLaunchingAnimating) {
            ConstraintLayout constraintLayout = oplusQsMediaDetailPanelDialog.frameContainerLayout;
            if (constraintLayout == null) {
                constraintLayout = null;
            }
            constraintLayout.invalidateOutline();
            OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = oplusQsMediaDetailPanelDialog.adapter;
            (oplusMediaViewPagerAdapter != null ? oplusMediaViewPagerAdapter : null).invalidatePhotoCoverOutlineOnScroll();
            return;
        }
        ConstraintLayout constraintLayout2 = oplusQsMediaDetailPanelDialog.frameLayout;
        if (constraintLayout2 == null) {
            constraintLayout2 = null;
        }
        constraintLayout2.invalidateOutline();
        ConstraintLayout constraintLayout3 = oplusQsMediaDetailPanelDialog.frameLayout;
        if (constraintLayout3 == null) {
            constraintLayout3 = null;
        }
        constraintLayout3.invalidate();
        ConstraintLayout constraintLayout4 = oplusQsMediaDetailPanelDialog.frameContainerLayout;
        if (constraintLayout4 == null) {
            constraintLayout4 = null;
        }
        constraintLayout4.invalidateOutline();
        OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter2 = oplusQsMediaDetailPanelDialog.adapter;
        (oplusMediaViewPagerAdapter2 != null ? oplusMediaViewPagerAdapter2 : null).invalidatePhotoCoverOutlineOnScroll();
    }

    private final int getCarouselLayoutHeight() throws Resources.NotFoundException {
        if (isLandscape$1() || isLargeScreen()) {
            return this.context.getResources().getDimensionPixelSize(R.dimen.oplus_qs_media_dialog_height);
        }
        Resources resources = this.context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.oplus_qs_media_portrait_bottom_block_height);
        if (OsBinderCacheUtils.getCurrentUserId() == 0) {
            dimensionPixelSize += resources.getDimensionPixelSize(R.dimen.oplus_qs_media_portrait_output_block_height);
        }
        return getCarouselContentWidthPx() + dimensionPixelSize;
    }

    private final int getCarouselLayoutWidth() {
        if (isLandscape$1() || isLargeScreen()) {
            return this.context.getResources().getDimensionPixelSize(R.dimen.oplus_qs_media_dialog_width);
        }
        return -1;
    }

    private final int getContentContainerWidth() {
        return (isLandscape$1() || isLargeScreen()) ? -2 : -1;
    }

    private final int getViewPagerOrientation() {
        return (!isLandscape$1() || isLargeScreen()) ? 0 : 1;
    }

    public static boolean isLargeScreen() {
        FeatureOption.INSTANCE.getClass();
        return (FeatureOption.isFoldDevice() && !FeatureOption.isFoldRemapDisabled() && DeviceStateController.getInstance().isOpenOrHalfOpen()) || FeatureOption.isTablet();
    }

    public final void applyCarouselContainerOutline(ConstraintLayout constraintLayout) throws Resources.NotFoundException {
        final float dimension = this.context.getResources().getDimension(R.dimen.oplus_media_panel_container_photo_radius);
        OplusRoundParams roundParams = OplusQsSmoothRoundUtil.getRoundParams(this.context, dimension);
        if (roundParams != null) {
            dimension = roundParams.getRadius();
        }
        final float weight = roundParams != null ? roundParams.getWeight() : 3.0f;
        constraintLayout.setOutlineProvider(new ViewOutlineProvider() { // from class: com.oplus.systemui.qs.media.OplusQsMediaDetailPanelDialog.applyCarouselContainerOutline.1
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                if (OplusQsMediaDetailPanelDialog.this.outlineAdapter == null || !Intrinsics.areEqual(OplusQsMediaDetailPanelDialog.this.outlineLast, outline)) {
                    OplusQsMediaDetailPanelDialog.this.outlineLast = outline;
                    OplusQsMediaDetailPanelDialog.this.outlineAdapter = new OplusOutlineAdapter(outline, 1);
                }
                OplusOutlineAdapter oplusOutlineAdapter = OplusQsMediaDetailPanelDialog.this.outlineAdapter;
                if (oplusOutlineAdapter != null) {
                    oplusOutlineAdapter.setSmoothRoundRect(0, 0, view.getWidth(), view.getHeight(), dimension, weight);
                }
            }
        });
        constraintLayout.setClipToOutline(true);
        constraintLayout.setClipChildren(false);
    }

    public final void applyCarouselLayoutSize() {
        ConstraintLayout constraintLayout = this.frameLayout;
        if (constraintLayout == null) {
            constraintLayout = null;
        }
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        layoutParams.width = getCarouselLayoutWidth();
        layoutParams.height = getCarouselLayoutHeight();
        ConstraintLayout constraintLayout2 = this.frameLayout;
        (constraintLayout2 != null ? constraintLayout2 : null).setLayoutParams(layoutParams);
        int i = layoutParams.width;
        int carouselContentWidthPx = getCarouselContentWidthPx();
        int i2 = layoutParams.height;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("applyCarouselLayoutSize: width=", i, carouselContentWidthPx, " contentWidthPx=", " height=");
        sbM.append(i2);
        OplusNotificationLogger.logMediaPanel(TAG, sbM.toString());
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public final void delegateCoverClipToMasterClip() {
        OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = this.adapter;
        if (oplusMediaViewPagerAdapter == null) {
            oplusMediaViewPagerAdapter = null;
        }
        oplusMediaViewPagerAdapter.delegateCoverClipToMasterClip();
        float f = this.masterClipRadius;
        if (f > 0.0f) {
            updateContainerMasterClip(f, this.masterClipScreenLeft, this.masterClipScreenTop, this.masterClipWeight, this.masterClipScreenRight, this.masterClipScreenBottom);
        }
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getAppIcon() {
        OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = this.adapter;
        if (oplusMediaViewPagerAdapter == null) {
            oplusMediaViewPagerAdapter = null;
        }
        OplusMediaViewPagerAdapter.OplusMediaViewHolder viewHolderByPosition = oplusMediaViewPagerAdapter.getViewHolderByPosition(this.mCurrentPosition);
        if (viewHolderByPosition != null) {
            return viewHolderByPosition.getMAppIcon();
        }
        return null;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public Float getAppIconRadius() throws Resources.NotFoundException {
        float dimension = this.context.getResources().getDimension(R.dimen.oplus_media_app_icon_radius);
        OplusRoundParams roundParams = OplusQsSmoothRoundUtil.getRoundParams(this.context, dimension);
        if (roundParams != null) {
            dimension = roundParams.getRadius();
        }
        return Float.valueOf(dimension);
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getBgView() {
        OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = this.adapter;
        if (oplusMediaViewPagerAdapter == null) {
            oplusMediaViewPagerAdapter = null;
        }
        OplusMediaViewPagerAdapter.OplusMediaViewHolder viewHolderByPosition = oplusMediaViewPagerAdapter.getViewHolderByPosition(this.mCurrentPosition);
        if (viewHolderByPosition != null) {
            return viewHolderByPosition.getMLightOverlay();
        }
        return null;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getBlurOverlayPlaceholder() {
        OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = this.adapter;
        if (oplusMediaViewPagerAdapter == null) {
            oplusMediaViewPagerAdapter = null;
        }
        OplusMediaViewPagerAdapter.OplusMediaViewHolder viewHolderByPosition = oplusMediaViewPagerAdapter.getViewHolderByPosition(this.mCurrentPosition);
        if (viewHolderByPosition != null) {
            return viewHolderByPosition.getMPhotoBlurOverlayParent();
        }
        return null;
    }

    public final int getCarouselContentWidthPx() {
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.qs_detail_background_side_margin) * 2;
        if (isLandscape$1() || isLargeScreen()) {
            return this.context.getResources().getDimensionPixelSize(R.dimen.oplus_qs_media_dialog_width);
        }
        int i = this.context.getResources().getDisplayMetrics().widthPixels - dimensionPixelSize;
        if (i < 0) {
            i = 0;
        }
        if (getWidth() <= 0) {
            OplusNotificationLogger.logMediaPanel(TAG, "getCarouselContentWidthPx parentWidth <0");
            return i;
        }
        int width = getWidth() - dimensionPixelSize;
        int i2 = width >= 0 ? width : 0;
        return i2 > i ? i : i2;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getCarouselLayout() {
        ConstraintLayout constraintLayout = this.frameLayout;
        if (constraintLayout == null) {
            return null;
        }
        return constraintLayout;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public List<View> getChildViews() {
        List<View> mediaChildViews;
        OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = this.adapter;
        if (oplusMediaViewPagerAdapter == null) {
            oplusMediaViewPagerAdapter = null;
        }
        OplusMediaViewPagerAdapter.OplusMediaViewHolder viewHolderByPosition = oplusMediaViewPagerAdapter.getViewHolderByPosition(this.mCurrentPosition);
        return (viewHolderByPosition == null || (mediaChildViews = viewHolderByPosition.getMediaChildViews()) == null) ? new ArrayList() : mediaChildViews;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getContainer() {
        OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = this.adapter;
        if (oplusMediaViewPagerAdapter == null) {
            oplusMediaViewPagerAdapter = null;
        }
        OplusMediaViewPagerAdapter.OplusMediaViewHolder viewHolderByPosition = oplusMediaViewPagerAdapter.getViewHolderByPosition(this.mCurrentPosition);
        if (viewHolderByPosition != null) {
            return viewHolderByPosition.getMContainerView();
        }
        return null;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public Float getContainerCornerRadius() throws Resources.NotFoundException {
        float dimension = this.context.getResources().getDimension(R.dimen.oplus_media_panel_container_photo_radius);
        OplusRoundParams roundParams = OplusQsSmoothRoundUtil.getRoundParams(this.context, dimension);
        if (roundParams != null) {
            dimension = roundParams.getRadius();
        }
        return Float.valueOf(dimension);
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getCouiSeekBar() {
        return null;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getCoverIconOverlay() {
        OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = this.adapter;
        if (oplusMediaViewPagerAdapter == null) {
            oplusMediaViewPagerAdapter = null;
        }
        OplusMediaViewPagerAdapter.OplusMediaViewHolder viewHolderByPosition = oplusMediaViewPagerAdapter.getViewHolderByPosition(this.mCurrentPosition);
        if (viewHolderByPosition != null) {
            return viewHolderByPosition.getMPhotoCoverOverlay();
        }
        return null;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getCoverImg() {
        OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = this.adapter;
        if (oplusMediaViewPagerAdapter == null) {
            oplusMediaViewPagerAdapter = null;
        }
        OplusMediaViewPagerAdapter.OplusMediaViewHolder viewHolderByPosition = oplusMediaViewPagerAdapter.getViewHolderByPosition(this.mCurrentPosition);
        if (viewHolderByPosition != null) {
            return viewHolderByPosition.getMMediaCoverLayout();
        }
        return null;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public Float getCoverImgBottomRadius() {
        return Float.valueOf(0.0f);
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public Float getCoverImgRadius() {
        return Float.valueOf(OplusMediaViewPagerAdapter.Companion.getPhotoCoverSmoothRadius(this.context));
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getDefaultTip() {
        OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = this.adapter;
        if (oplusMediaViewPagerAdapter == null) {
            oplusMediaViewPagerAdapter = null;
        }
        OplusMediaViewPagerAdapter.OplusMediaViewHolder viewHolderByPosition = oplusMediaViewPagerAdapter.getViewHolderByPosition(this.mCurrentPosition);
        if (viewHolderByPosition != null) {
            return viewHolderByPosition.getMDefaultTip();
        }
        return null;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getDotLoadingView() {
        OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = this.adapter;
        if (oplusMediaViewPagerAdapter == null) {
            oplusMediaViewPagerAdapter = null;
        }
        OplusMediaViewPagerAdapter.OplusMediaViewHolder viewHolderByPosition = oplusMediaViewPagerAdapter.getViewHolderByPosition(this.mCurrentPosition);
        if (viewHolderByPosition != null) {
            return viewHolderByPosition.getMDotLoading();
        }
        return null;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getFavoritePlaceholder() {
        OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = this.adapter;
        if (oplusMediaViewPagerAdapter == null) {
            oplusMediaViewPagerAdapter = null;
        }
        OplusMediaViewPagerAdapter.OplusMediaViewHolder viewHolderByPosition = oplusMediaViewPagerAdapter.getViewHolderByPosition(this.mCurrentPosition);
        if (viewHolderByPosition != null) {
            return viewHolderByPosition.getMLocalFavoriteButton();
        }
        return null;
    }

    public final boolean getIsMediaDetailStatus() {
        return this.mIsMediaDetailStatus;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getLyricPlaceholder() {
        OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = this.adapter;
        if (oplusMediaViewPagerAdapter == null) {
            oplusMediaViewPagerAdapter = null;
        }
        OplusMediaViewPagerAdapter.OplusMediaViewHolder viewHolderByPosition = oplusMediaViewPagerAdapter.getViewHolderByPosition(this.mCurrentPosition);
        if (viewHolderByPosition != null) {
            return viewHolderByPosition.getMLocalLyricBtn();
        }
        return null;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getMediaOutputBtn() {
        OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = this.adapter;
        if (oplusMediaViewPagerAdapter == null) {
            oplusMediaViewPagerAdapter = null;
        }
        OplusMediaViewPagerAdapter.OplusMediaViewHolder viewHolderByPosition = oplusMediaViewPagerAdapter.getViewHolderByPosition(this.mCurrentPosition);
        if (viewHolderByPosition != null) {
            return viewHolderByPosition.getMMediaOutputBtnContainer();
        }
        return null;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public /* bridge */ /* synthetic */ View getMediaOutputSwitchBtn() {
        return super.getMediaOutputSwitchBtn();
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getMediaPageIndicator() {
        OplusQSPageIndicator oplusQSPageIndicator = this.mediaPageIndicator;
        if (oplusQSPageIndicator == null) {
            return null;
        }
        return oplusQSPageIndicator;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getNextButton() {
        OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = this.adapter;
        if (oplusMediaViewPagerAdapter == null) {
            oplusMediaViewPagerAdapter = null;
        }
        OplusMediaViewPagerAdapter.OplusMediaViewHolder viewHolderByPosition = oplusMediaViewPagerAdapter.getViewHolderByPosition(this.mCurrentPosition);
        if (viewHolderByPosition == null) {
            return null;
        }
        ImageButton mBtnAction2 = viewHolderByPosition.getMBtnAction2();
        if (mBtnAction2 != null) {
            if (mBtnAction2.getVisibility() != 0) {
                mBtnAction2 = null;
            }
            if (mBtnAction2 != null) {
                return mBtnAction2;
            }
        }
        ImageButton mNextBtn = viewHolderByPosition.getMNextBtn();
        if (mNextBtn == null || mNextBtn.getVisibility() != 0) {
            return null;
        }
        return mNextBtn;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public int getOffsetPixels() {
        return this.positionOffsetPixels;
    }

    @Override // com.android.systemui.common.ui.view.LaunchableConstraintLayout, com.android.systemui.animation.LaunchableView
    public /* bridge */ /* synthetic */ Rect getPaddingForLaunchAnimation() {
        return super.getPaddingForLaunchAnimation();
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getPlayOrPauseButton() {
        ImageButton mBtnAction1;
        OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = this.adapter;
        if (oplusMediaViewPagerAdapter == null) {
            oplusMediaViewPagerAdapter = null;
        }
        OplusMediaViewPagerAdapter.OplusMediaViewHolder viewHolderByPosition = oplusMediaViewPagerAdapter.getViewHolderByPosition(this.mCurrentPosition);
        if (viewHolderByPosition != null && (mBtnAction1 = viewHolderByPosition.getMBtnAction1()) != null) {
            if (mBtnAction1.getVisibility() != 0) {
                mBtnAction1 = null;
            }
            if (mBtnAction1 != null) {
                return mBtnAction1;
            }
        }
        if (viewHolderByPosition != null) {
            return viewHolderByPosition.getMPlayOrPauseBtn();
        }
        return null;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getPreButton() {
        OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = this.adapter;
        if (oplusMediaViewPagerAdapter == null) {
            oplusMediaViewPagerAdapter = null;
        }
        OplusMediaViewPagerAdapter.OplusMediaViewHolder viewHolderByPosition = oplusMediaViewPagerAdapter.getViewHolderByPosition(this.mCurrentPosition);
        if (viewHolderByPosition != null) {
            return viewHolderByPosition.getMPreBtn();
        }
        return null;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public /* bridge */ /* synthetic */ float getPressScale() {
        return super.getPressScale();
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getProgressiveBlurOverlay() {
        OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = this.adapter;
        if (oplusMediaViewPagerAdapter == null) {
            oplusMediaViewPagerAdapter = null;
        }
        OplusMediaViewPagerAdapter.OplusMediaViewHolder viewHolderByPosition = oplusMediaViewPagerAdapter.getViewHolderByPosition(this.mCurrentPosition);
        if (viewHolderByPosition != null) {
            return viewHolderByPosition.getMPhotoBlurOverlay();
        }
        return null;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getSeekBarPlaceholder() {
        OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = this.adapter;
        if (oplusMediaViewPagerAdapter == null) {
            oplusMediaViewPagerAdapter = null;
        }
        OplusMediaViewPagerAdapter.OplusMediaViewHolder viewHolderByPosition = oplusMediaViewPagerAdapter.getViewHolderByPosition(this.mCurrentPosition);
        if (viewHolderByPosition != null) {
            return viewHolderByPosition.getMSeekBarPatent();
        }
        return null;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getText() {
        OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = this.adapter;
        if (oplusMediaViewPagerAdapter == null) {
            oplusMediaViewPagerAdapter = null;
        }
        OplusMediaViewPagerAdapter.OplusMediaViewHolder viewHolderByPosition = oplusMediaViewPagerAdapter.getViewHolderByPosition(this.mCurrentPosition);
        if (viewHolderByPosition != null) {
            return viewHolderByPosition.getMText();
        }
        return null;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getTitle() {
        OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = this.adapter;
        if (oplusMediaViewPagerAdapter == null) {
            oplusMediaViewPagerAdapter = null;
        }
        OplusMediaViewPagerAdapter.OplusMediaViewHolder viewHolderByPosition = oplusMediaViewPagerAdapter.getViewHolderByPosition(this.mCurrentPosition);
        if (viewHolderByPosition != null) {
            return viewHolderByPosition.getMTitle();
        }
        return null;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public MediaSession.Token getToken() {
        if (!this.mIsMediaDetailStatus || this.mCurrentPosition >= this.mediaDataList.size()) {
            return null;
        }
        return this.mediaDataList.get(this.mCurrentPosition).getToken();
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getVolumeSeekBarPlaceholder() {
        OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = this.adapter;
        if (oplusMediaViewPagerAdapter == null) {
            oplusMediaViewPagerAdapter = null;
        }
        OplusMediaViewPagerAdapter.OplusMediaViewHolder viewHolderByPosition = oplusMediaViewPagerAdapter.getViewHolderByPosition(this.mCurrentPosition);
        if (viewHolderByPosition != null) {
            return viewHolderByPosition.getVolumeSeekLayout();
        }
        return null;
    }

    public final boolean isLandscape$1() {
        return this.context.getResources().getConfiguration().orientation == 2;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public boolean isMediaLoading(View view) {
        if (view instanceof OplusDotProgressBar) {
            return ((OplusDotProgressBar) view).isAnimationRunning();
        }
        return false;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public final boolean isMediaPageIndicatorBesideCarousel() {
        return isLandscape$1() && !isLargeScreen();
    }

    public final void onAnimationEnd(boolean z, boolean z2) {
        SparseArray<MediaData> sparseArray;
        SparseArray<MediaData> sparseArray2;
        OplusNotificationLogger.logMediaPanel(TAG, "onAnimationEnd: isLaunching:" + z + ", isCancel:" + z2);
        this.isLaunching = z;
        this.isAnimating = false;
        if (!z || z2 || (sparseArray = this.pendingUpdateData) == null || sparseArray.size() == 0 || (sparseArray2 = this.pendingUpdateData) == null) {
            return;
        }
        int size = sparseArray2.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = sparseArray2.keyAt(i);
            MediaData mediaDataValueAt = sparseArray2.valueAt(i);
            OplusNotificationLogger.logMediaPanel(TAG, "onAnimationEnd: index:" + iKeyAt);
            this.mediaDataList.set(iKeyAt, mediaDataValueAt);
            OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = this.adapter;
            if (oplusMediaViewPagerAdapter == null) {
                oplusMediaViewPagerAdapter = null;
            }
            oplusMediaViewPagerAdapter.notifyItemChanged(iKeyAt, 0);
        }
    }

    public final void onCancelClick(boolean z) {
        Callback callback = this.callback;
        if (callback != null) {
            ((OplusQsMediaDialogController$createQsMediaDialog$1) callback).this$0.destroy(z);
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        int i = configuration != null ? configuration.orientation : this.context.getResources().getConfiguration().orientation;
        OplusNotificationLogger.logMediaPanel(TAG, "onConfigurationChanged newOrientation:" + i + " currentOrientation:" + this.currentOrientation);
        if (i == this.currentOrientation) {
            super.onConfigurationChanged(configuration);
            return;
        }
        this.currentOrientation = i;
        if (!this.mIsMediaDetailStatus) {
            resetMediaOutputAfterRotation();
        }
        suppressLayout(true);
        try {
            super.onConfigurationChanged(configuration);
            applyCarouselLayoutSize();
            updatePageIndicatorOnConfigChanged();
            OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = this.adapter;
            OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter2 = null;
            if (oplusMediaViewPagerAdapter == null) {
                oplusMediaViewPagerAdapter = null;
            }
            oplusMediaViewPagerAdapter.clearHolder();
            ViewPager2 viewPager2 = this.mediaViewPager;
            if (viewPager2 == null) {
                viewPager2 = null;
            }
            viewPager2.setOrientation(getViewPagerOrientation());
            ViewPager2 viewPager22 = this.mediaViewPager;
            if (viewPager22 == null) {
                viewPager22 = null;
            }
            viewPager22.setAdapter(null);
            ViewPager2 viewPager23 = this.mediaViewPager;
            if (viewPager23 == null) {
                viewPager23 = null;
            }
            OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter3 = this.adapter;
            if (oplusMediaViewPagerAdapter3 == null) {
                oplusMediaViewPagerAdapter3 = null;
            }
            viewPager23.setAdapter(oplusMediaViewPagerAdapter3);
            OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter4 = this.adapter;
            if (oplusMediaViewPagerAdapter4 != null) {
                oplusMediaViewPagerAdapter2 = oplusMediaViewPagerAdapter4;
            }
            oplusMediaViewPagerAdapter2.notifyDataSetChanged();
            if (!this.mIsMediaDetailStatus) {
                resetMediaOutputAfterRotation();
            }
        } finally {
            suppressLayout(false);
        }
    }

    public final void onMediaDataLoaded(MediaData mediaData) {
        OplusNotificationLogger.logMediaPanel(TAG, "bindData --> data is : " + MediaDataExtKt.printInfo(mediaData, true));
        if (mediaData == null) {
            return;
        }
        if (this.mediaDataList.isEmpty()) {
            OplusNotificationLogger.logMediaPanel(TAG, "onMediaDataLoaded, mMediaDataList is empty");
            return;
        }
        int i = 0;
        for (Object obj : this.mediaDataList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            MediaData mediaData2 = (MediaData) obj;
            if (Intrinsics.areEqual(mediaData2.getNotificationKey(), mediaData.getNotificationKey()) || (Intrinsics.areEqual(mediaData2.getPackageName(), mediaData.getPackageName()) && mediaData2.getUserId() == mediaData.getUserId())) {
                boolean z = this.isAnimating;
                boolean z2 = this.isLaunching;
                StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("onMediaDataLoaded: index:", i, ", isAnimating:", ", isLaunching:", z);
                sbM.append(z2);
                OplusNotificationLogger.logMediaPanel(TAG, sbM.toString());
                if (!getIsMediaDetailStatus()) {
                    return;
                }
                if (!this.isAnimating) {
                    this.mediaDataList.set(i, mediaData);
                    OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = this.adapter;
                    (oplusMediaViewPagerAdapter != null ? oplusMediaViewPagerAdapter : null).notifyItemChanged(i, 0);
                } else if (this.isLaunching) {
                    SparseArray<MediaData> sparseArray = this.pendingUpdateData;
                    if (sparseArray == null) {
                        sparseArray = new SparseArray<>(3);
                        this.pendingUpdateData = sparseArray;
                    }
                    sparseArray.put(i, mediaData);
                }
            }
            i = i2;
        }
    }

    public final void onMediaDataRemoved(String str, boolean z) {
        Object next;
        OplusNotificationLogger.logMediaPanel(TAG, "onMediaDataRemoved --> key is : " + str);
        if (this.mediaDataList.isEmpty()) {
            OplusNotificationLogger.logMediaPanel(TAG, "onMediaDataRemoved, mMediaDataList is empty");
            return;
        }
        List<MediaData> historyPlayList = OplusQsMediaUtil.getHistoryPlayList(this.superPowerListString);
        int i = 0;
        for (Object obj : this.mediaDataList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            MediaData mediaData = (MediaData) obj;
            if (Intrinsics.areEqual(mediaData.getNotificationKey(), str)) {
                Iterator<T> it = historyPlayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((MediaData) next).getPackageName(), mediaData.getPackageName())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                MediaData mediaData2 = (MediaData) next;
                OplusNotificationLogger.logMediaPanel(TAG, "onMediaDataRemoved-->index:" + i + " historyMediaData:" + mediaData2 + " mediaData:" + mediaData);
                List<MediaData> list = this.mediaDataList;
                list.set(i, new MediaData(list.get(i).getUserId(), false, null, null, null, null, null, null, null, null, this.mediaDataList.get(i).getPackageName(), null, null, null, false, null, 0, mediaData2 != null ? mediaData2.getNotificationKey() : null, false, null, false, 0L, 0L, null, 0, false, null, null, 2146956286));
                OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = this.adapter;
                (oplusMediaViewPagerAdapter != null ? oplusMediaViewPagerAdapter : null).notifyItemChanged(i);
            }
            i = i2;
        }
    }

    @Override // com.oplus.systemui.qs.media.OplusMediaViewPagerAdapter.IClickListener
    public void onMediaOutputClick(View view) {
        if (!this.mIsMediaDetailStatus) {
            OplusNotificationLogger.logMediaPanel(TAG, "onMediaOutputClick: ignored, already in media output mode");
            return;
        }
        this.mIsMediaDetailStatus = false;
        Callback callback = this.callback;
        if (callback != null) {
            OplusNotificationLogger.logMediaPanel(OplusQsMediaDialogController.TAG, "OplusQsMediaDialogController::onShowMediaOutputStart");
            OplusQsMediaDialogController oplusQsMediaDialogController = ((OplusQsMediaDialogController$createQsMediaDialog$1) callback).this$0;
            oplusQsMediaDialogController.viewDialogInteractor.cancelDetailAnimation();
            MediaDialogLaunchAnimatorController mediaDialogAnimatorController = oplusQsMediaDialogController.getMediaDialogAnimatorController();
            if (mediaDialogAnimatorController != null) {
                mediaDialogAnimatorController.onShowMediaOutputDialog();
            }
            oplusQsMediaDialogController.mediaOutputDetailAdapter.setMediaDetailToMediaOutputAnimating(true);
        }
        OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = this.adapter;
        if (oplusMediaViewPagerAdapter == null) {
            oplusMediaViewPagerAdapter = null;
        }
        oplusMediaViewPagerAdapter.setShowMediaOutput(true);
        Callback callback2 = this.callback;
        if (callback2 != null) {
            ((OplusQsMediaDialogController$createQsMediaDialog$1) callback2).this$0.clearMediaPanelAnimator();
        }
        this.mediaOutputDialogView = view;
        OplusQsMediaDetailPanelDialog$showMediaOutputDialog$1 oplusQsMediaDetailPanelDialog$showMediaOutputDialog$1 = new OplusQsMediaDetailPanelDialog$showMediaOutputDialog$1();
        oplusQsMediaDetailPanelDialog$showMediaOutputDialog$1.$mediaOutputDialog = view;
        VarHandle.storeStoreFence();
        OplusNotificationLogger.logMediaPanelDebug(TAG, oplusQsMediaDetailPanelDialog$showMediaOutputDialog$1);
        addView(view, new FrameLayout.LayoutParams(-1, -1, 17));
        OplusQsMediaDetailPanelDialog$showMediaOutputDialog$animationCallback$1 oplusQsMediaDetailPanelDialog$showMediaOutputDialog$animationCallback$1 = new OplusQsMediaDetailPanelDialog$showMediaOutputDialog$animationCallback$1();
        oplusQsMediaDetailPanelDialog$showMediaOutputDialog$animationCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        DetailAnimationManager detailAnimationManager = new DetailAnimationManager((LinearLayout) view.requireViewById(R.id.detail_container));
        this.mediaOutputAnimationManager = detailAnimationManager;
        ConstraintLayout constraintLayout = this.frameLayout;
        if (constraintLayout == null) {
            constraintLayout = null;
        }
        constraintLayout.suppressLayout(true);
        ConstraintLayout constraintLayout2 = this.frameContainerLayout;
        if (constraintLayout2 == null) {
            constraintLayout2 = null;
        }
        constraintLayout2.suppressLayout(true);
        ConstraintLayout constraintLayout3 = this.frameLayout;
        if (constraintLayout3 == null) {
            constraintLayout3 = null;
        }
        detailAnimationManager.showDetailFromView(constraintLayout3, 0, null, oplusQsMediaDetailPanelDialog$showMediaOutputDialog$animationCallback$1);
    }

    public final void onStop() {
        DetailAnimationManager detailAnimationManager = this.mediaOutputAnimationManager;
        if (detailAnimationManager != null) {
            detailAnimationManager.cancel();
        }
        this.mediaOutputAnimationManager = null;
        this.mediaOutputDialogView = null;
        OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = this.adapter;
        if (oplusMediaViewPagerAdapter == null) {
            oplusMediaViewPagerAdapter = null;
        }
        oplusMediaViewPagerAdapter.onDestroy();
        this.mediaDataList.clear();
        ViewPager2 viewPager2 = this.mediaViewPager;
        if (viewPager2 == null) {
            viewPager2 = null;
        }
        viewPager2.removeAllViews();
        this.callback = null;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public final void prepareContainerMasterClip() {
        if (this.masterClipEnabled) {
            return;
        }
        this.masterClipEnabled = true;
        this.masterClipWeight = 3.0f;
        ConstraintLayout constraintLayout = this.frameContainerLayout;
        if (constraintLayout == null) {
            constraintLayout = null;
        }
        constraintLayout.setClipChildren(true);
        ConstraintLayout constraintLayout2 = this.frameContainerLayout;
        if (constraintLayout2 == null) {
            constraintLayout2 = null;
        }
        constraintLayout2.setOutlineProvider(new ViewOutlineProvider() { // from class: com.oplus.systemui.qs.media.OplusQsMediaDetailPanelDialog.prepareContainerMasterClip.1
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                OplusQsMediaDetailPanelDialog oplusQsMediaDetailPanelDialog = OplusQsMediaDetailPanelDialog.this;
                ConstraintLayout constraintLayout3 = oplusQsMediaDetailPanelDialog.frameContainerLayout;
                if (constraintLayout3 == null) {
                    constraintLayout3 = null;
                }
                constraintLayout3.getLocationOnScreen(oplusQsMediaDetailPanelDialog.masterClipLocation);
                OplusQsMediaDetailPanelDialog oplusQsMediaDetailPanelDialog2 = OplusQsMediaDetailPanelDialog.this;
                int i = oplusQsMediaDetailPanelDialog2.masterClipScreenLeft - oplusQsMediaDetailPanelDialog2.masterClipLocation[0];
                OplusQsMediaDetailPanelDialog oplusQsMediaDetailPanelDialog3 = OplusQsMediaDetailPanelDialog.this;
                int i2 = oplusQsMediaDetailPanelDialog3.masterClipScreenTop - oplusQsMediaDetailPanelDialog3.masterClipLocation[1];
                OplusQsMediaDetailPanelDialog oplusQsMediaDetailPanelDialog4 = OplusQsMediaDetailPanelDialog.this;
                int i3 = oplusQsMediaDetailPanelDialog4.masterClipScreenRight - oplusQsMediaDetailPanelDialog4.masterClipLocation[0];
                OplusQsMediaDetailPanelDialog oplusQsMediaDetailPanelDialog5 = OplusQsMediaDetailPanelDialog.this;
                int i4 = oplusQsMediaDetailPanelDialog5.masterClipScreenBottom - oplusQsMediaDetailPanelDialog5.masterClipLocation[1];
                if (OplusQsMediaDetailPanelDialog.this.masterClipAdapter == null || OplusQsMediaDetailPanelDialog.this.masterClipOutlineLast != outline) {
                    OplusQsMediaDetailPanelDialog.this.masterClipOutlineLast = outline;
                    OplusQsMediaDetailPanelDialog.this.masterClipAdapter = new OplusOutlineAdapter(outline, 1);
                }
                OplusOutlineAdapter oplusOutlineAdapter = OplusQsMediaDetailPanelDialog.this.masterClipAdapter;
                if (oplusOutlineAdapter != null) {
                    OplusQsMediaDetailPanelDialog oplusQsMediaDetailPanelDialog6 = OplusQsMediaDetailPanelDialog.this;
                    oplusOutlineAdapter.setSmoothRoundRect(i, i2, i3, i4, oplusQsMediaDetailPanelDialog6.masterClipRadius, oplusQsMediaDetailPanelDialog6.masterClipWeight);
                }
            }
        });
        ConstraintLayout constraintLayout3 = this.frameContainerLayout;
        (constraintLayout3 != null ? constraintLayout3 : null).setClipToOutline(true);
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public final void resetAppIconCornerRadius() {
        OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = this.adapter;
        if (oplusMediaViewPagerAdapter == null) {
            oplusMediaViewPagerAdapter = null;
        }
        OplusMediaViewPagerAdapter.OplusMediaViewHolder viewHolderByPosition = oplusMediaViewPagerAdapter.getViewHolderByPosition(this.mCurrentPosition);
        if (viewHolderByPosition != null) {
            viewHolderByPosition.resetAppIconOutlineRadius();
        }
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public final void resetCoverImgCornerRadius() {
    }

    public final void resetMediaOutputAfterRotation() {
        View view = this.mediaOutputDialogView;
        OplusNotificationLogger.logMediaPanel(TAG, "resetMediaOutputAfterRotation hasDialog=" + (view != null));
        DetailAnimationManager detailAnimationManager = this.mediaOutputAnimationManager;
        if (detailAnimationManager != null) {
            detailAnimationManager.cancel();
        }
        ConstraintLayout constraintLayout = this.frameLayout;
        if (constraintLayout == null) {
            constraintLayout = null;
        }
        constraintLayout.suppressLayout(false);
        ConstraintLayout constraintLayout2 = this.frameContainerLayout;
        (constraintLayout2 != null ? constraintLayout2 : null).suppressLayout(false);
        if (view == null) {
            return;
        }
        View viewFindViewById = view.findViewById(R.id.detail_container);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
            viewFindViewById.setAlpha(1.0f);
            viewFindViewById.setTranslationX(0.0f);
            viewFindViewById.setTranslationY(0.0f);
            viewFindViewById.setScaleX(1.0f);
            viewFindViewById.setScaleY(1.0f);
            viewFindViewById.forceLayout();
        }
        requestLayout();
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public final void resetView() {
        OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = this.adapter;
        if (oplusMediaViewPagerAdapter == null) {
            oplusMediaViewPagerAdapter = null;
        }
        OplusMediaViewPagerAdapter.OplusMediaViewHolder viewHolderByPosition = oplusMediaViewPagerAdapter.getViewHolderByPosition(0);
        if (viewHolderByPosition != null) {
            MediaData mediaData = viewHolderByPosition.getMediaData();
            if ((mediaData != null ? mediaData.getToken() : null) == null) {
                TextView mDefaultTip = viewHolderByPosition.getMDefaultTip();
                if (mDefaultTip != null) {
                    mDefaultTip.setVisibility(0);
                }
                TextView mTitle = viewHolderByPosition.getMTitle();
                if (mTitle != null) {
                    mTitle.setVisibility(8);
                }
                TextView mText = viewHolderByPosition.getMText();
                if (mText != null) {
                    mText.setVisibility(8);
                    return;
                }
                return;
            }
            TextView mDefaultTip2 = viewHolderByPosition.getMDefaultTip();
            if (mDefaultTip2 != null) {
                mDefaultTip2.setVisibility(8);
            }
            TextView mTitle2 = viewHolderByPosition.getMTitle();
            if (mTitle2 != null) {
                mTitle2.setVisibility(0);
            }
            TextView mText2 = viewHolderByPosition.getMText();
            if (mText2 != null) {
                mText2.setVisibility(0);
            }
        }
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public final void restoreCarouselContainerOutline() throws Resources.NotFoundException {
        ConstraintLayout constraintLayout = this.frameLayout;
        if (constraintLayout == null) {
            constraintLayout = null;
        }
        applyCarouselContainerOutline(constraintLayout);
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public final void restoreContainerMasterClip() {
        if (this.masterClipEnabled) {
            this.masterClipEnabled = false;
            ConstraintLayout constraintLayout = this.frameContainerLayout;
            if (constraintLayout == null) {
                constraintLayout = null;
            }
            constraintLayout.setClipToOutline(false);
            ConstraintLayout constraintLayout2 = this.frameContainerLayout;
            if (constraintLayout2 == null) {
                constraintLayout2 = null;
            }
            constraintLayout2.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
            this.masterClipAdapter = null;
            this.masterClipOutlineLast = null;
            this.masterClipScreenLeft = 0;
            this.masterClipScreenTop = 0;
            this.masterClipScreenRight = 0;
            this.masterClipScreenBottom = 0;
        }
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public void setLaunchingAnimating(boolean z) throws Resources.NotFoundException {
        if (this.isLaunchingAnimating == z) {
            return;
        }
        this.isLaunchingAnimating = z;
        OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = this.adapter;
        if (oplusMediaViewPagerAdapter == null) {
            oplusMediaViewPagerAdapter = null;
        }
        oplusMediaViewPagerAdapter.setPhotoClipForLaunchAnimation(z);
    }

    @Override // android.view.View
    public void setLayerType(int i, Paint paint) {
        super.setLayerType(1, null);
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public final void settleViewPagerForCollapse() {
        RecyclerView.LayoutManager layoutManager;
        ViewPager2 viewPager2 = this.mediaViewPager;
        if (viewPager2 == null) {
            return;
        }
        if (viewPager2.getScrollState() == 0 && this.positionOffsetPixels == 0 && this.pageScrollOffset <= 0.0f) {
            return;
        }
        OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = this.adapter;
        if (oplusMediaViewPagerAdapter == null) {
            oplusMediaViewPagerAdapter = null;
        }
        int itemCount = oplusMediaViewPagerAdapter.getItemCount() - 1;
        if (itemCount < 0) {
            itemCount = 0;
        }
        float f = this.pageScrollOffset;
        int i = this.pageScrollPosition;
        int iCoerceIn = f >= 0.5f ? RangesKt___RangesKt.coerceIn(i + 1, 0, itemCount) : RangesKt___RangesKt.coerceIn(i, 0, itemCount);
        ViewPager2 viewPager22 = this.mediaViewPager;
        if (viewPager22 == null) {
            viewPager22 = null;
        }
        int scrollState = viewPager22.getScrollState();
        int i2 = this.pageScrollPosition;
        float f2 = this.pageScrollOffset;
        int i3 = this.positionOffsetPixels;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("settleViewPagerForCollapse: state=", scrollState, i2, " pos=", " offset=");
        ChildHelper$$ExternalSyntheticOutline0.m(f2, i3, " offsetPx=", " → ", sbM);
        sbM.append(iCoerceIn);
        OplusNotificationLogger.logMediaPanel(TAG, sbM.toString());
        ViewPager2 viewPager23 = this.mediaViewPager;
        if (viewPager23 == null) {
            viewPager23 = null;
        }
        View childAt = viewPager23.getChildAt(0);
        RecyclerView recyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
        if (recyclerView != null) {
            recyclerView.stopScroll();
        }
        ViewPager2 viewPager24 = this.mediaViewPager;
        if (viewPager24 == null) {
            viewPager24 = null;
        }
        viewPager24.setCurrentItem(iCoerceIn, false);
        if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
            layoutManager.scrollToPosition(iCoerceIn);
        }
        if (recyclerView != null && recyclerView.getWidth() > 0 && recyclerView.getHeight() > 0) {
            recyclerView.measure(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
            recyclerView.layout(recyclerView.getLeft(), recyclerView.getTop(), recyclerView.getRight(), recyclerView.getBottom());
        }
        this.mCurrentPosition = iCoerceIn;
        this.pageScrollPosition = iCoerceIn;
        this.pageScrollOffset = 0.0f;
        this.positionOffsetPixels = 0;
        OplusQSPageIndicator oplusQSPageIndicator = this.mediaPageIndicator;
        (oplusQSPageIndicator != null ? oplusQSPageIndicator : null).mModel.mAccessCurrentIndex = iCoerceIn;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public final void updateAppIconCornerRadius(float f) {
        OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = this.adapter;
        if (oplusMediaViewPagerAdapter == null) {
            oplusMediaViewPagerAdapter = null;
        }
        OplusMediaViewPagerAdapter.OplusMediaViewHolder viewHolderByPosition = oplusMediaViewPagerAdapter.getViewHolderByPosition(this.mCurrentPosition);
        if (viewHolderByPosition != null) {
            viewHolderByPosition.updateAppIconLaunchRadius(f);
        }
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public final void updateBlurProgress(float f) {
        OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = this.adapter;
        if (oplusMediaViewPagerAdapter == null) {
            oplusMediaViewPagerAdapter = null;
        }
        OplusMediaViewPagerAdapter.OplusMediaViewHolder viewHolderByPosition = oplusMediaViewPagerAdapter.getViewHolderByPosition(this.mCurrentPosition);
        ProgressiveBlurOverlay mPhotoBlurOverlay = viewHolderByPosition != null ? viewHolderByPosition.getMPhotoBlurOverlay() : null;
        if (mPhotoBlurOverlay != null) {
            mPhotoBlurOverlay.setBlurProgress(f);
        }
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public final void updateContainerMasterClip(float f, int i, int i2, float f2, int i3, int i4) {
        if (f <= 0.0f) {
            return;
        }
        this.masterClipRadius = f;
        if (f2 <= 0.0f) {
            f2 = 3.0f;
        }
        this.masterClipWeight = f2;
        this.masterClipScreenLeft = i;
        this.masterClipScreenTop = i2;
        this.masterClipScreenRight = i3;
        this.masterClipScreenBottom = i4;
        if (this.masterClipEnabled) {
            ConstraintLayout constraintLayout = this.frameContainerLayout;
            if (constraintLayout == null) {
                constraintLayout = null;
            }
            constraintLayout.invalidateOutline();
        }
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public final void updateCoverImgCornerRadii(float f, float f2, float f3, float f4) {
        OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = this.adapter;
        if (oplusMediaViewPagerAdapter == null) {
            oplusMediaViewPagerAdapter = null;
        }
        oplusMediaViewPagerAdapter.updateAllPhotoCoverAnimationRadii(f2);
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public final void updateCoverImgCornerRadius(float f, float f2) {
        updateCoverImgCornerRadii(f, f, f2, f2);
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public void updateFinishExpand(String str) {
    }

    public final void updatePageIndicatorOnConfigChanged() throws Resources.NotFoundException {
        View viewRequireViewById = requireViewById(R.id.oplus_media_page_indicator);
        ConstraintLayout constraintLayout = this.frameLayout;
        if (constraintLayout == null) {
            constraintLayout = null;
        }
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) constraintLayout.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) viewRequireViewById.getLayoutParams();
        layoutParams.topToTop = -1;
        layoutParams.topToBottom = -1;
        layoutParams.bottomToTop = -1;
        layoutParams.bottomToBottom = -1;
        layoutParams.startToStart = -1;
        layoutParams.startToEnd = -1;
        layoutParams.endToStart = -1;
        layoutParams.endToEnd = -1;
        layoutParams.horizontalBias = 0.5f;
        layoutParams.verticalBias = 0.5f;
        layoutParams2.topToTop = -1;
        layoutParams2.topToBottom = -1;
        layoutParams2.bottomToTop = -1;
        layoutParams2.bottomToBottom = -1;
        layoutParams2.startToStart = -1;
        layoutParams2.startToEnd = -1;
        layoutParams2.endToStart = -1;
        layoutParams2.endToEnd = -1;
        ConstraintLayout constraintLayout2 = this.frameContainerLayout;
        if (constraintLayout2 == null) {
            constraintLayout2 = null;
        }
        ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) constraintLayout2.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams3).width = getContentContainerWidth();
        ((ViewGroup.MarginLayoutParams) layoutParams3).height = -2;
        layoutParams3.topToTop = 0;
        layoutParams3.bottomToBottom = 0;
        layoutParams3.startToStart = 0;
        layoutParams3.endToEnd = 0;
        ConstraintLayout constraintLayout3 = this.frameContainerLayout;
        if (constraintLayout3 == null) {
            constraintLayout3 = null;
        }
        constraintLayout3.setLayoutParams(layoutParams3);
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.qs_media_bottom_indicator_margin_top);
        int dimensionPixelSize2 = this.context.getResources().getDimensionPixelSize(R.dimen.qs_bottom_indicator_height);
        int dimensionPixelSize3 = this.context.getResources().getDimensionPixelSize(R.dimen.qs_detail_view_24dp);
        ViewPager2 viewPager2 = this.mediaViewPager;
        if (viewPager2 == null) {
            viewPager2 = null;
        }
        MarginPageTransformer marginPageTransformer = new MarginPageTransformer();
        Preconditions.checkArgumentNonnegative(dimensionPixelSize3, "Margin must be non-negative");
        marginPageTransformer.mMarginPx = dimensionPixelSize3;
        VarHandle.storeStoreFence();
        viewPager2.setPageTransformer(marginPageTransformer);
        if (!isLandscape$1() || isLargeScreen()) {
            viewRequireViewById.setRotation(0.0f);
            layoutParams.startToStart = 0;
            layoutParams.endToEnd = 0;
            layoutParams.topToTop = 0;
            layoutParams.bottomToBottom = 0;
            layoutParams.verticalBias = 0.5f;
            layoutParams2.topToBottom = R.id.oplus_media_content_container;
            layoutParams2.startToStart = 0;
            layoutParams2.endToEnd = 0;
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = dimensionPixelSize;
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = this.context.getResources().getDimensionPixelSize(R.dimen.qs_media_bottom_indicator_margin_bottom);
            layoutParams2.setMarginStart(0);
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = -2;
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = dimensionPixelSize2;
        } else {
            viewRequireViewById.setRotation(90.0f);
            layoutParams.startToStart = 0;
            layoutParams.endToEnd = 0;
            layoutParams.topToTop = 0;
            layoutParams.bottomToBottom = 0;
            layoutParams.horizontalBias = 0.5f;
            layoutParams.verticalBias = 0.5f;
            layoutParams2.startToEnd = R.id.oplus_media_content_container;
            layoutParams2.topToTop = R.id.oplus_media_content_container;
            layoutParams2.bottomToBottom = R.id.oplus_media_content_container;
            layoutParams2.setMarginStart(0);
            layoutParams2.setMarginEnd(0);
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = 0;
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = -2;
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = dimensionPixelSize2;
        }
        ConstraintLayout constraintLayout4 = this.frameLayout;
        (constraintLayout4 != null ? constraintLayout4 : null).setLayoutParams(layoutParams);
        viewRequireViewById.setLayoutParams(layoutParams2);
    }

    public final void updateSuperPowerList() {
        SuperPowerSaveRepositoryImpl.Companion.getClass();
        if (SuperPowerSaveRepositoryImpl.Companion.isSuperPowerSaveModel()) {
            String stringForUser = Settings.System.getStringForUser(this.context.getContentResolver(), "super_power_save_desktop_app_list", 0);
            if (stringForUser == null) {
                stringForUser = "";
            }
            this.superPowerListString = stringForUser;
        }
    }
}
