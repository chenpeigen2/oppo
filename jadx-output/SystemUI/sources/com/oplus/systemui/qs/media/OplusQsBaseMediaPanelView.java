package com.oplus.systemui.qs.media;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.databinding.ObservableField;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.devicesettings.DeviceSettingItem$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.animation.MediaViewProvider;
import com.android.systemui.common.ui.view.LaunchableConstraintLayout;
import com.android.systemui.media.NotificationMediaManager;
import com.android.systemui.media.controls.domain.pipeline.MediaActionsKt;
import com.android.systemui.media.controls.models.player.OplusMediaActionEx;
import com.android.systemui.media.controls.shared.model.MediaAction;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.shared.model.MediaDeviceData;
import com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel;
import com.android.systemui.media.dialog.MediaOutputDialogManager;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.qs.IEditableView;
import com.android.systemui.plugins.qs.IHostAbility;
import com.android.systemui.plugins.qs.IQSSpotLightConfig;
import com.android.systemui.plugins.qs.NullableObservableField;
import com.coui.appcompat.COUIMaterialStateManager;
import com.oplus.graphics.OplusOutlineAdapter;
import com.oplus.systemui.blur.GaussBlurUtils;
import com.oplus.systemui.media.OplusMediaDataFilterExImpl;
import com.oplus.systemui.media.seedling.MediaSeedlingBgThread;
import com.oplus.systemui.notification.material.NotificationSpotLightEffectManager;
import com.oplus.systemui.notification.mediapanel.util.AodMediaStatisticUtil;
import com.oplus.systemui.qs.OplusQSSmallSpaceController;
import com.oplus.systemui.qs.base.res.BaseQSResPool;
import com.oplus.systemui.qs.base.res.SepQSResPool;
import com.oplus.systemui.qs.base.res.StdQSResPool;
import com.oplus.systemui.qs.base.res.drawable.TileDrawableWrapper;
import com.oplus.systemui.qs.base.res.model.InterestingViewFlag;
import com.oplus.systemui.qs.base.res.model.QSDrawableBuilder;
import com.oplus.systemui.qs.base.res.model.TileViewFlag;
import com.oplus.systemui.qs.base.res.util.ViewTagUtils;
import com.oplus.systemui.qs.base.seek.OplusQsVolumeIconView;
import com.oplus.systemui.qs.base.springtransition.AlphaTransitionProperty;
import com.oplus.systemui.qs.base.springtransition.ColorTransitionProperty;
import com.oplus.systemui.qs.base.springtransition.DrawableTransitionAlphaTarget;
import com.oplus.systemui.qs.base.springtransition.ITransitionDesc;
import com.oplus.systemui.qs.base.springtransition.ImageViewColorFilterTarget;
import com.oplus.systemui.qs.base.springtransition.TextViewColorTarget;
import com.oplus.systemui.qs.base.tile.PressFeedbackHelper;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.media.multilight.OplusQsMediaBackgroundDrawable;
import com.oplus.systemui.qs.pipeline.data.repository.SuperPowerSaveRepositoryImpl;
import com.oplus.systemui.qs.utils.MediaDeviceIconHelper;
import com.oplus.systemui.qs.utils.OplusQSDisplayModeUtils;
import com.oplus.systemui.qs.utils.OplusQsMediaCacheUtil;
import com.oplus.systemui.qs.utils.QsUtil;
import com.oplus.systemui.separate.OplusSeparateNotificationAndQSState;
import com.oplus.systemui.separate.OplusSeparateQSManager;
import com.oplus.util.OplusContextUtil;
import com.oplus.util.OplusDarkModeUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.QSFeatureOption;
import com.oplusos.systemui.common.model.MediaPanelData;
import com.oplusos.systemui.common.model.SpanCache;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.outline.CornerOutlineProvider;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.OplusQsSmoothRoundUtil;
import com.oplusos.systemui.common.util.OplusRoundParams;
import com.oplusos.systemui.common.util.ScrimUtil;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import com.oplusos.systemui.qs.util.QsStatisticUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class OplusQsBaseMediaPanelView extends LaunchableConstraintLayout implements ITransitionDesc, IEditableView, MediaViewProvider, IQSSpotLightConfig {
    private static final String SUPER_POWER_SAVE_DESKTOP_APP_LIST = "super_power_save_desktop_app_list";
    private static final String TAG = "OplusQsBaseMediaPanelView";
    public int artworkLoadToken;
    public boolean avoidRefresh;
    public View bg;
    private final TileDrawableWrapper bgDrawable;
    private Handler bgHandler;
    private final DrawableTransitionAlphaTarget bgTransitionTarget;
    private View blurOverlayPlaceholderView;
    private final Runnable cancelSuppressSelectPlayingOnes;
    private View couiSeekBarView;
    public float coverCornerRadius;
    public float coverCornerWeight;
    private AppCompatImageView coverImg;
    private AppCompatImageView coverImgOverlay;
    public boolean defaultCover;
    private TextView defaultTip;
    private TextViewColorTarget defaultTipColorProperty;
    private OplusDotProgressBar dotLoading;
    public boolean enableStrokeLight;
    public int expectPlayState;
    private View favoritePlaceholderView;
    private Handler handler;
    private List<MediaData> historyList;
    public boolean inAudioSharing;
    public boolean isBeingDragged;
    public boolean isCurPauseAction;
    public boolean isEditMode;
    public boolean isLaunchingAnimating;
    public final boolean isMiddleOrHighAnimLevel;
    public final boolean isSupportLightEffect;
    public boolean isViewVisible;
    private OplusOutlineAdapter itemViewOplusOutlineAdapter;
    private Outline itemViewOutlineLast;
    public int lastMeasureHeight;
    public int lastMeasureWidth;
    private String lastMultiLightTrackKey;
    private MediaData launchingPendingData;
    private final Runnable lightAvailabilityListener;
    private final Runnable loadingRunnable;
    private View lyricPlaceholderView;
    private MediaController mediaController;
    private MediaOutputDialogManager mediaOutPutDialogFactory;
    private ImageButton mediaOutputBtn;
    private ImageViewColorFilterTarget mediaOutputBtnColorProperty;
    private View mediaOutputPlaceholderView;
    private MediaPanelData mediaPanelData;
    private ConstraintLayout mediaPanelLayout;
    private final NullableObservableField<Unit> musicRouteChange;
    private OplusLottieButton nextBtn;
    private ImageViewColorFilterTarget nextBtnColorProperty;
    private MediaData pendingMediaData;
    private MediaData pendingRefreshMediaData;
    private OplusQsPlayPauseButton playOrPauseBtn;
    private ImageViewColorFilterTarget playOrPauseBtnColorProperty;
    private OplusLottieButton preBtn;
    private ImageViewColorFilterTarget preBtnColorProperty;
    public int primaryColor80;
    private final OplusQsBaseMediaPanelView$refreshActionButtonRunnable$1 refreshActionButtonRunnable;
    private final Runnable refreshPhotoCoverRunnable;
    private View seekBarPlaceholderView;
    private final Runnable stopLoadingRunnable;
    private String superPowerListString;
    public boolean suppressSelectPlayingOnes;
    private String supressPackageName;
    private MediaSession.Token supressToken;
    private TextView text;
    private TextViewColorTarget textColorProperty;
    private final TileDrawableWrapper themeBgDrawable;
    private MediaData themeMediaData;
    private TextView title;
    private TextViewColorTarget titleColorProperty;
    private final ConstraintSet tmpConstrainSet;
    private MediaSession.Token token;
    private final OplusQsMediaBackgroundDrawable transitionDrawable;
    private final InterestingViewFlag viewFlag;
    public final float viewRadius;
    private View volumeSeekBarPlaceholderView;
    public static final Companion Companion = new Companion();
    private static final SpanSize DEFAULT_SIZE = SpanCache.INSTANCE.spanSize(2, 2);
    private static final List<Double> TINE_LIST = CollectionsKt__CollectionsJVMKt.listOf(Double.valueOf(80.0d));

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.media.OplusQsBaseMediaPanelView$bindCoverImg$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Icon.OnDrawableLoadedListener {
        public /* synthetic */ int $token;
        public /* synthetic */ OplusQsBaseMediaPanelView this$0;

        @Override // android.graphics.drawable.Icon.OnDrawableLoadedListener
        public final void onDrawableLoaded(Drawable drawable) {
            AppCompatImageView coverImg;
            int i = this.$token;
            OplusQsBaseMediaPanelView oplusQsBaseMediaPanelView = this.this$0;
            if (i != oplusQsBaseMediaPanelView.artworkLoadToken || (coverImg = oplusQsBaseMediaPanelView.getCoverImg()) == null) {
                return;
            }
            coverImg.setImageDrawable(drawable);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.media.OplusQsBaseMediaPanelView$setSemanticButton$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    public final class ViewOnClickListenerC22091 implements View.OnClickListener {
        public /* synthetic */ MediaData $data;
        public /* synthetic */ OplusLottieButton $imageButton;
        public /* synthetic */ MediaAction $mediaAction;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusQsBaseMediaPanelView this$0;

        public /* synthetic */ ViewOnClickListenerC22091(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Runnable action;
            int i = this.$r8$classId;
            String str = "5";
            String str2 = AodMediaStatisticUtil.EVENT_NEXT;
            switch (i) {
                case 0:
                    OplusLottieButton oplusLottieButton = this.$imageButton;
                    if (Intrinsics.areEqual(oplusLottieButton, this.this$0.getPreBtn())) {
                        str2 = "pre";
                    } else if (Intrinsics.areEqual(oplusLottieButton, this.this$0.getPlayOrPauseBtn())) {
                        str2 = "pauseOrPlay";
                    } else if (!Intrinsics.areEqual(oplusLottieButton, this.this$0.getNextBtn())) {
                        str2 = "";
                    }
                    OplusNotificationLogger.logMediaPanel(OplusQsBaseMediaPanelView.TAG, "click event ".concat(str2));
                    OplusQsBaseMediaPanelView.access$avoidRefreshActionButton(this.this$0);
                    if (Intrinsics.areEqual(this.$imageButton, this.this$0.getPreBtn()) || Intrinsics.areEqual(this.$imageButton, this.this$0.getNextBtn())) {
                        OplusQsBaseMediaPanelView.access$tempSuppressSelectPlayingOnes(this.this$0, this.$data);
                    }
                    if (this.this$0.isBuffering()) {
                        OplusNotificationLogger.logMediaPanel(OplusQsBaseMediaPanelView.TAG, "Currently buffering media data, please wait for buffering to complete , pkg= " + LogUtil.encryptionNotificationKey(this.$data.getNotificationKey()));
                        if (NotificationMediaManager.isPlayingState(this.$data.getMediaDataEx().getPreState())) {
                            OplusNotificationLogger.logMediaPanel(OplusQsBaseMediaPanelView.TAG, "setSemanticButton: preState is playing");
                            this.this$0.handler.post(this.this$0.loadingRunnable);
                            this.this$0.handler.postDelayed(this.this$0.stopLoadingRunnable, 3000L);
                            break;
                        }
                    }
                    if (Intrinsics.areEqual(this.$imageButton, this.this$0.getPlayOrPauseBtn())) {
                        OplusQsBaseMediaPanelView oplusQsBaseMediaPanelView = this.this$0;
                        oplusQsBaseMediaPanelView.expectPlayState = oplusQsBaseMediaPanelView.isCurPauseAction ? 2 : 3;
                    }
                    Runnable action2 = this.$mediaAction.getAction();
                    if (action2 != null) {
                        action2.run();
                    }
                    Context context = this.this$0.getContext();
                    OplusLottieButton oplusLottieButton2 = this.$imageButton;
                    if (Intrinsics.areEqual(oplusLottieButton2, this.this$0.getPreBtn())) {
                        str = "3";
                    } else if (Intrinsics.areEqual(oplusLottieButton2, this.this$0.getPlayOrPauseBtn())) {
                        str = "4";
                    } else if (!Intrinsics.areEqual(oplusLottieButton2, this.this$0.getNextBtn())) {
                        str = "";
                    }
                    QsStatisticUtil.collectMediaPanelActionClick(context, str);
                    break;
                default:
                    OplusLottieButton oplusLottieButton3 = this.$imageButton;
                    if (Intrinsics.areEqual(oplusLottieButton3, this.this$0.getPreBtn())) {
                        str2 = "pre";
                    } else if (Intrinsics.areEqual(oplusLottieButton3, this.this$0.getPlayOrPauseBtn())) {
                        str2 = "pauseOrPlay";
                    } else if (!Intrinsics.areEqual(oplusLottieButton3, this.this$0.getNextBtn())) {
                        str2 = "";
                    }
                    OplusNotificationLogger.logMediaPanel(OplusQsBaseMediaPanelView.TAG, "click event ".concat(str2));
                    if (Intrinsics.areEqual(this.$imageButton, this.this$0.getPreBtn()) || Intrinsics.areEqual(this.$imageButton, this.this$0.getNextBtn())) {
                        OplusQsBaseMediaPanelView.access$tempSuppressSelectPlayingOnes(this.this$0, this.$data);
                    }
                    if (this.this$0.isBuffering()) {
                        OplusNotificationLogger.logMediaPanel(OplusQsBaseMediaPanelView.TAG, "Currently buffering media data, please wait for buffering to complete ");
                        if (NotificationMediaManager.isPlayingState(this.$data.getMediaDataEx().getPreState())) {
                            OplusNotificationLogger.logMediaPanel(OplusQsBaseMediaPanelView.TAG, "bindViewWithAction: preState is playing");
                            this.this$0.handler.post(this.this$0.loadingRunnable);
                            this.this$0.handler.postDelayed(this.this$0.stopLoadingRunnable, 3000L);
                            break;
                        }
                    }
                    this.this$0.handler.postDelayed(this.this$0.loadingRunnable, 1000L);
                    this.this$0.handler.postDelayed(this.this$0.stopLoadingRunnable, 3000L);
                    MediaAction mediaAction = this.$mediaAction;
                    if (mediaAction != null && (action = mediaAction.getAction()) != null) {
                        action.run();
                    }
                    Context context2 = this.this$0.getContext();
                    OplusLottieButton oplusLottieButton4 = this.$imageButton;
                    if (Intrinsics.areEqual(oplusLottieButton4, this.this$0.getPreBtn())) {
                        str = "3";
                    } else if (Intrinsics.areEqual(oplusLottieButton4, this.this$0.getPlayOrPauseBtn())) {
                        str = "4";
                    } else if (!Intrinsics.areEqual(oplusLottieButton4, this.this$0.getNextBtn())) {
                        str = "";
                    }
                    QsStatisticUtil.collectMediaPanelActionClick(context2, str);
                    break;
            }
        }
    }

    public static Unit $r8$lambda$A6RnVVz7l68iaMQ5SO4_TDnhNR8(OplusQsBaseMediaPanelView oplusQsBaseMediaPanelView) {
        if (oplusQsBaseMediaPanelView.mediaPanelData == null) {
            oplusQsBaseMediaPanelView.updateMediaOutputBtn(OplusQsVolumeIconView.Companion.getMusicStreamRoute().get().intValue());
        }
        return Unit.INSTANCE;
    }

    public OplusQsBaseMediaPanelView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.handler = new Handler(Looper.getMainLooper());
        this.bgHandler = new Handler(MediaSeedlingBgThread.INSTANCE.getThreadLooper());
        this.historyList = new ArrayList();
        int i3 = 1;
        this.defaultCover = true;
        ObservableField[] observableFieldArr = {OplusQsVolumeIconView.Companion.getMusicStreamRoute()};
        OplusQsBaseMediaPanelView$$ExternalSyntheticLambda0 oplusQsBaseMediaPanelView$$ExternalSyntheticLambda0 = new OplusQsBaseMediaPanelView$$ExternalSyntheticLambda0();
        oplusQsBaseMediaPanelView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        int i4 = 0;
        this.musicRouteChange = new NullableObservableField<>((ObservableField<?>[]) observableFieldArr, false, (Function1) oplusQsBaseMediaPanelView$$ExternalSyntheticLambda0);
        this.superPowerListString = "";
        TileDrawableWrapper tileDrawableWrapper = new TileDrawableWrapper(null);
        this.bgDrawable = tileDrawableWrapper;
        TileDrawableWrapper tileDrawableWrapper2 = new TileDrawableWrapper(null);
        this.themeBgDrawable = tileDrawableWrapper2;
        OplusQsMediaBackgroundDrawable oplusQsMediaBackgroundDrawable = new OplusQsMediaBackgroundDrawable(context, tileDrawableWrapper, tileDrawableWrapper2);
        this.transitionDrawable = oplusQsMediaBackgroundDrawable;
        this.bgTransitionTarget = new DrawableTransitionAlphaTarget(oplusQsMediaBackgroundDrawable);
        this.viewFlag = new InterestingViewFlag();
        this.tmpConstrainSet = new ConstraintSet();
        this.coverCornerWeight = 3.0f;
        boolean zIsMiddleOrHighAnimLevel = ScrimUtil.isMiddleOrHighAnimLevel(((ViewGroup) this).mContext, false);
        this.isMiddleOrHighAnimLevel = zIsMiddleOrHighAnimLevel;
        this.isSupportLightEffect = FeatureOption.getEnableMaterialFeature() && zIsMiddleOrHighAnimLevel && FeatureOption.getEnableLiveAlertEffectLight();
        OplusQsBaseMediaPanelView$loadingRunnable$1 oplusQsBaseMediaPanelView$loadingRunnable$1 = new OplusQsBaseMediaPanelView$loadingRunnable$1(2);
        oplusQsBaseMediaPanelView$loadingRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.lightAvailabilityListener = oplusQsBaseMediaPanelView$loadingRunnable$1;
        OplusQsBaseMediaPanelView$loadingRunnable$1 oplusQsBaseMediaPanelView$loadingRunnable$12 = new OplusQsBaseMediaPanelView$loadingRunnable$1(7);
        oplusQsBaseMediaPanelView$loadingRunnable$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.refreshPhotoCoverRunnable = oplusQsBaseMediaPanelView$loadingRunnable$12;
        this.viewRadius = ((ViewGroup) this).mContext.getResources().getDimension(R.dimen.oplus_qs_media_panel_bg_corner_radius);
        OplusQsBaseMediaPanelView$refreshActionButtonRunnable$1 oplusQsBaseMediaPanelView$refreshActionButtonRunnable$1 = new OplusQsBaseMediaPanelView$refreshActionButtonRunnable$1();
        oplusQsBaseMediaPanelView$refreshActionButtonRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.refreshActionButtonRunnable = oplusQsBaseMediaPanelView$refreshActionButtonRunnable$1;
        OplusQsBaseMediaPanelView$loadingRunnable$1 oplusQsBaseMediaPanelView$loadingRunnable$13 = new OplusQsBaseMediaPanelView$loadingRunnable$1(i4);
        oplusQsBaseMediaPanelView$loadingRunnable$13.this$0 = this;
        VarHandle.storeStoreFence();
        this.loadingRunnable = oplusQsBaseMediaPanelView$loadingRunnable$13;
        OplusQsBaseMediaPanelView$loadingRunnable$1 oplusQsBaseMediaPanelView$loadingRunnable$14 = new OplusQsBaseMediaPanelView$loadingRunnable$1(8);
        oplusQsBaseMediaPanelView$loadingRunnable$14.this$0 = this;
        VarHandle.storeStoreFence();
        this.stopLoadingRunnable = oplusQsBaseMediaPanelView$loadingRunnable$14;
        OplusQsBaseMediaPanelView$loadingRunnable$1 oplusQsBaseMediaPanelView$loadingRunnable$15 = new OplusQsBaseMediaPanelView$loadingRunnable$1(i3);
        oplusQsBaseMediaPanelView$loadingRunnable$15.this$0 = this;
        VarHandle.storeStoreFence();
        this.cancelSuppressSelectPlayingOnes = oplusQsBaseMediaPanelView$loadingRunnable$15;
    }

    public static final void access$avoidRefreshActionButton(OplusQsBaseMediaPanelView oplusQsBaseMediaPanelView) {
        if (!oplusQsBaseMediaPanelView.avoidRefresh) {
            oplusQsBaseMediaPanelView.pendingRefreshMediaData = null;
            oplusQsBaseMediaPanelView.avoidRefresh = true;
        }
        oplusQsBaseMediaPanelView.handler.removeCallbacks(oplusQsBaseMediaPanelView.refreshActionButtonRunnable);
        oplusQsBaseMediaPanelView.handler.postDelayed(oplusQsBaseMediaPanelView.refreshActionButtonRunnable, 1300L);
    }

    public static final void access$handleClickMediaOutputBtn(OplusQsBaseMediaPanelView oplusQsBaseMediaPanelView, MediaData mediaData) {
        OplusQsBaseMediaPanelView oplusQsBaseMediaPanelView2;
        if (oplusQsBaseMediaPanelView.mediaOutPutDialogFactory == null) {
            oplusQsBaseMediaPanelView.mediaOutPutDialogFactory = (MediaOutputDialogManager) DependencyEx.sDependency.getDependency(MediaOutputDialogManager.class);
        }
        MediaOutputDialogManager mediaOutputDialogManager = oplusQsBaseMediaPanelView.mediaOutPutDialogFactory;
        if (mediaOutputDialogManager != null) {
            oplusQsBaseMediaPanelView2 = oplusQsBaseMediaPanelView;
            MediaOutputDialogManager.create$default(mediaOutputDialogManager, mediaData != null ? mediaData.getPackageName() : null, true, oplusQsBaseMediaPanelView2, true, false, mediaData != null ? mediaData.getToken() : null, false, 160);
        } else {
            oplusQsBaseMediaPanelView2 = oplusQsBaseMediaPanelView;
        }
        QsStatisticUtil.collectMediaPanelActionClick(oplusQsBaseMediaPanelView2.getContext(), "6");
    }

    public static final void access$tempSuppressSelectPlayingOnes(OplusQsBaseMediaPanelView oplusQsBaseMediaPanelView, MediaData mediaData) {
        if (mediaData == null) {
            return;
        }
        oplusQsBaseMediaPanelView.handler.removeCallbacks(oplusQsBaseMediaPanelView.cancelSuppressSelectPlayingOnes);
        oplusQsBaseMediaPanelView.suppressSelectPlayingOnes = true;
        oplusQsBaseMediaPanelView.supressPackageName = mediaData.getPackageName();
        oplusQsBaseMediaPanelView.supressToken = mediaData.getToken();
        oplusQsBaseMediaPanelView.handler.postDelayed(oplusQsBaseMediaPanelView.cancelSuppressSelectPlayingOnes, 1000L);
        OplusNotificationLogger.logMediaPanel(TAG, "tempSuppressSelectPlayingOnes pkg=" + mediaData.getPackageName());
    }

    private final int getCoverBgTint() {
        return this.isEditMode ? getContext().getColor(R.color.media_cover_bg_no_theme) : (QsColorUtil.isGlobalThemeApplied(getContext()) || ScrimUtil.isLowGaussianLevel(getContext(), false) || GaussBlurUtils.isQSGaussBlurDisabled()) ? (QsColorUtil.isNeedDarkThemeColor(getContext(), this.isEditMode) || OplusDarkModeUtil.isNightMode(getContext())) ? getContext().getColor(R.color.media_cover_bg_night) : getContext().getColor(R.color.media_cover_bg_default) : getContext().getColor(R.color.media_cover_bg_light_sensation);
    }

    private final int getCoverIconTint() {
        return this.isEditMode ? getContext().getColor(R.color.media_cover_icon_no_theme) : (QsColorUtil.isGlobalThemeApplied(getContext()) || ScrimUtil.isLowGaussianLevel(getContext(), false) || GaussBlurUtils.isQSGaussBlurDisabled()) ? (QsColorUtil.isNeedDarkThemeColor(getContext(), this.isEditMode) || OplusDarkModeUtil.isNightMode(getContext())) ? getContext().getColor(R.color.media_cover_icon_night) : getContext().getColor(R.color.media_cover_icon_default) : getContext().getColor(R.color.media_cover_icon_light_sensation);
    }

    private final int getDeviceHeadphonesRes() {
        return this.isEditMode ? R.drawable.status_bar_qs_bt_headphones_a2dp_ic_no_theme : R.drawable.status_bar_qs_bt_headphones_a2dp_ic;
    }

    private final int getDeviceSwitchRes() {
        return this.isEditMode ? R.drawable.status_bar_qs_bt_device_switch_no_theme : R.drawable.status_bar_qs_bt_device_switch;
    }

    private final int getDeviceWiredRes() {
        return this.isEditMode ? R.drawable.status_bar_qs_icon_music_wired_no_theme : R.drawable.status_bar_qs_icon_music_wired;
    }

    private final Pair<Float, Float> getDiffusionPositionOffsets() {
        Float fValueOf = Float.valueOf(0.0f);
        AppCompatImageView appCompatImageView = this.coverImg;
        if (appCompatImageView == null) {
            return new Pair<>(fValueOf, fValueOf);
        }
        appCompatImageView.getLocationOnScreen(new int[2]);
        getLocationOnScreen(new int[2]);
        return new Pair<>(Float.valueOf(((appCompatImageView.getWidth() / 2.0f) + r2[0]) - ((getWidth() / 2.0f) + r0[0])), Float.valueOf(((appCompatImageView.getHeight() / 2.0f) + r2[1]) - ((getHeight() / 2.0f) + r0[1])));
    }

    private final int getNextBtnRes() {
        return this.isEditMode ? R.drawable.ic_oplus_media_panel_action_next_no_theme : R.drawable.ic_oplus_media_panel_action_next;
    }

    private final int getPreBtnRes() {
        return this.isEditMode ? R.drawable.ic_oplus_media_panel_action_pre_no_theme : R.drawable.ic_oplus_media_panel_action_pre;
    }

    public static void updateTalkBackEnable(View view, boolean z) {
        if (z) {
            view.setImportantForAccessibility(2);
        } else {
            view.setImportantForAccessibility(1);
        }
    }

    public final void bindCoverImg(MediaData mediaData, boolean z) {
        if (mediaData == null || mediaData.getResumption()) {
            this.artworkLoadToken++;
            this.handler.removeCallbacks(this.refreshPhotoCoverRunnable);
            AppCompatImageView appCompatImageView = this.coverImg;
            if (appCompatImageView != null) {
                appCompatImageView.setImageDrawable(null);
            }
            AppCompatImageView appCompatImageView2 = this.coverImg;
            if (appCompatImageView2 != null) {
                appCompatImageView2.setImageTintList(null);
            }
            AppCompatImageView appCompatImageView3 = this.coverImgOverlay;
            if (appCompatImageView3 != null) {
                appCompatImageView3.setImageDrawable(null);
            }
            AppCompatImageView appCompatImageView4 = this.coverImgOverlay;
            if (appCompatImageView4 != null) {
                appCompatImageView4.setImageTintList(null);
            }
            AppCompatImageView appCompatImageView5 = this.coverImg;
            if (appCompatImageView5 != null) {
                appCompatImageView5.setVisibility(4);
            }
            AppCompatImageView appCompatImageView6 = this.coverImgOverlay;
            if (appCompatImageView6 != null) {
                appCompatImageView6.setVisibility(4);
            }
            this.defaultCover = true;
            return;
        }
        this.handler.removeCallbacks(this.refreshPhotoCoverRunnable);
        AppCompatImageView appCompatImageView7 = this.coverImg;
        if (appCompatImageView7 != null) {
            appCompatImageView7.setVisibility(0);
        }
        Icon artwork = mediaData.getArtwork();
        int i = this.artworkLoadToken;
        if (artwork == null) {
            this.artworkLoadToken = i + 1;
            this.handler.postDelayed(this.refreshPhotoCoverRunnable, 200L);
            resetCoverImg();
            return;
        }
        if (z) {
            int i2 = i + 1;
            this.artworkLoadToken = i2;
            Context context = getContext();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$token = i2;
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            artwork.loadDrawableAsync(context, anonymousClass1, this.handler);
        } else {
            this.artworkLoadToken = i + 1;
            AppCompatImageView appCompatImageView8 = this.coverImg;
            if (appCompatImageView8 != null) {
                appCompatImageView8.setImageIcon(artwork);
            }
        }
        AppCompatImageView appCompatImageView9 = this.coverImg;
        if (appCompatImageView9 != null) {
            appCompatImageView9.setImageTintList(null);
        }
        AppCompatImageView appCompatImageView10 = this.coverImgOverlay;
        if (appCompatImageView10 != null) {
            appCompatImageView10.setImageDrawable(null);
        }
        AppCompatImageView appCompatImageView11 = this.coverImgOverlay;
        if (appCompatImageView11 != null) {
            appCompatImageView11.setImageTintList(null);
        }
        AppCompatImageView appCompatImageView12 = this.coverImgOverlay;
        if (appCompatImageView12 != null) {
            appCompatImageView12.setVisibility(8);
        }
        this.defaultCover = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bindMediaAction(com.android.systemui.media.controls.shared.model.MediaData r10) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.media.OplusQsBaseMediaPanelView.bindMediaAction(com.android.systemui.media.controls.shared.model.MediaData):void");
    }

    public final void bindMediaData(MediaData mediaData, String str) {
        if (this.isViewVisible || mediaData == null) {
            bindMediaDataInner(mediaData, str, false);
            return;
        }
        this.pendingMediaData = mediaData;
        this.lastMultiLightTrackKey = ((Object) mediaData.getSong()) + "|" + ((Object) mediaData.getArtist());
        StringBuilder sb = new StringBuilder("bindMediaData reason=");
        sb.append(str);
        sb.append(", delayed for invisible");
        OplusNotificationLogger.logMediaPanel(TAG, sb.toString());
    }

    public final void bindMediaDataInner(MediaData mediaData, String str, boolean z) {
        MediaPanelData mediaPanelData;
        CharSequence string;
        int i = 0;
        OplusNotificationLogger.logMediaPanel(TAG, "bindMediaDataInner reason=" + str);
        this.pendingMediaData = null;
        OplusQsMediaItemViewCache.INSTANCE.setShowMedia(true);
        if (mediaData != null) {
            String artist = mediaData.getMediaDataEx().getLyricData().getArtist();
            if (artist == null) {
                CharSequence artist2 = mediaData.getArtist();
                artist = artist2 != null ? artist2.toString() : null;
            }
            String song = mediaData.getMediaDataEx().getLyricData().getSong();
            if (song == null) {
                CharSequence song2 = mediaData.getSong();
                song = song2 != null ? song2.toString() : null;
            }
            mediaPanelData = new MediaPanelData(artist, song, getContext().getString(R.string.qs_media_time_string_none), getContext().getString(R.string.qs_media_time_string_none), 0, 0);
        } else {
            mediaPanelData = null;
        }
        this.mediaPanelData = mediaPanelData;
        if (this.isLaunchingAnimating) {
            this.launchingPendingData = mediaData;
            return;
        }
        this.launchingPendingData = null;
        MediaSession.Token token = mediaData != null ? mediaData.getToken() : null;
        if (!Intrinsics.areEqual(this.token, token)) {
            this.token = token;
            this.mediaController = token != null ? new MediaController(getContext(), token) : null;
        }
        MediaController mediaController = this.mediaController;
        if (mediaController != null) {
            bindMediaProgress(mediaController);
        }
        bindCoverImg(mediaData, z);
        bindTitleAndText(this.mediaPanelData);
        ImageButton imageButton = this.mediaOutputBtn;
        if (mediaData != null) {
            if (imageButton != null) {
                imageButton.setEnabled(true);
            }
            MediaDeviceData device = mediaData.getDevice();
            float f = ((device == null || device.getEnabled()) && !mediaData.getResumption()) ? 1.0f : 0.38f;
            ImageButton imageButton2 = this.mediaOutputBtn;
            if (imageButton2 != null) {
                imageButton2.setAlpha(f);
            }
            if (device == null || (string = device.getName()) == null) {
                string = ((ViewGroup) this).mContext.getString(R.string.media_seamless_other_device);
            }
            int noThemeResId = R.drawable.status_bar_qs_bt_device_switch;
            if (device == null || device.getIconResId() == 0) {
                ImageButton imageButton3 = this.mediaOutputBtn;
                if (imageButton3 != null) {
                    imageButton3.setImageResource(R.drawable.status_bar_qs_bt_device_switch);
                }
            } else {
                if (device.getIconResId() != R.drawable.status_bar_qs_bt_cellphone_ic) {
                    noThemeResId = device.getIconResId();
                }
                if (this.isEditMode) {
                    noThemeResId = MediaDeviceIconHelper.toNoThemeResId(noThemeResId);
                }
                ImageButton imageButton4 = this.mediaOutputBtn;
                if (imageButton4 != null) {
                    imageButton4.setImageResource(noThemeResId);
                }
            }
            int color = QsColorUtil.isNeedDarkThemeColor(getContext(), this.isEditMode) ? getContext().getColor(R.color.qs_sep_media_view_inactive_color_default) : QsColorUtil.isMediaIconNeedUseLightColor(((ViewGroup) this).mContext, this.isEditMode) ? QsColorUtil.BRIGHTNESS_ICON_BG_LIGHT_COLOR : ((ViewGroup) this).mContext.getColor(R.color.selected_device_tint);
            ImageViewColorFilterTarget imageViewColorFilterTarget = this.mediaOutputBtnColorProperty;
            if (imageViewColorFilterTarget != null) {
                imageViewColorFilterTarget.set(color);
            }
            ImageButton imageButton5 = this.mediaOutputBtn;
            if (imageButton5 != null) {
                imageButton5.setContentDescription(string);
            }
            ImageButton imageButton6 = this.mediaOutputBtn;
            if (imageButton6 != null) {
                OplusQsBaseMediaPanelView$bindDevice$1 oplusQsBaseMediaPanelView$bindDevice$1 = new OplusQsBaseMediaPanelView$bindDevice$1(i);
                oplusQsBaseMediaPanelView$bindDevice$1.this$0 = this;
                oplusQsBaseMediaPanelView$bindDevice$1.$data = mediaData;
                VarHandle.storeStoreFence();
                imageButton6.setOnClickListener(oplusQsBaseMediaPanelView$bindDevice$1);
            }
        } else if (imageButton != null) {
            imageButton.setEnabled(false);
        }
        bindMediaAction(mediaData);
        setBtnColor();
        updateMultiLightForCurrentTrack(mediaData);
    }

    public final void bindMediaNotificationAction(MediaData mediaData) {
        List<Integer> actionsToShowInCompact = mediaData.getActionsToShowInCompact();
        List<MediaAction> notificationActions = MediaActionsKt.getNotificationActions(mediaData.getActions(), (ActivityStarter) DependencyEx.sDependency.getDependency(ActivityStarter.class));
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new OplusLottieButton[]{this.preBtn, this.playOrPauseBtn, this.nextBtn});
        int i = 0;
        for (int i2 = 0; i2 < notificationActions.size(); i2++) {
            if (actionsToShowInCompact.contains(Integer.valueOf(i2)) && i < listListOf.size()) {
                bindViewWithAction((OplusLottieButton) listListOf.get(i), notificationActions.get(i2), mediaData);
                i++;
            }
        }
        while (i < listListOf.size()) {
            bindViewWithAction((OplusLottieButton) listListOf.get(i), null, mediaData);
            i++;
        }
    }

    public void bindMediaProgress(MediaController mediaController) {
    }

    public final void bindOrResetMediaData(String str, boolean z) {
        MediaData mediaDataSelectPlayingOnes = OplusQsMediaUtil.selectPlayingOnes();
        Boolean boolIsPlaying = mediaDataSelectPlayingOnes != null ? mediaDataSelectPlayingOnes.isPlaying() : null;
        String packageName = mediaDataSelectPlayingOnes != null ? mediaDataSelectPlayingOnes.getPackageName() : null;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("bindOrResetMediaData reason: ", str, ", bindMedia=", z, ", selectData.isPlaying=");
        sbM.append(boolIsPlaying);
        sbM.append(", pkg=");
        sbM.append(packageName);
        sbM.append(", selectData: ");
        sbM.append(mediaDataSelectPlayingOnes);
        OplusNotificationLogger.logMediaPanel(TAG, sbM.toString());
        if (mediaDataSelectPlayingOnes == null) {
            resetButtonEnableState(str);
        } else if (z) {
            bindMediaAction(mediaDataSelectPlayingOnes);
            setBtnColor();
        }
    }

    public final void bindTitleAndText(MediaPanelData mediaPanelData) {
        TextView textView = this.defaultTip;
        if (mediaPanelData == null) {
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = this.title;
            if (textView2 != null) {
                textView2.setVisibility(4);
            }
            TextView textView3 = this.text;
            if (textView3 != null) {
                textView3.setVisibility(4);
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView4 = this.title;
        if (textView4 != null) {
            textView4.setVisibility(0);
        }
        TextView textView5 = this.title;
        if (textView5 != null) {
            textView5.setText(mediaPanelData.getSong());
        }
        TextView textView6 = this.text;
        if (textView6 != null) {
            textView6.setVisibility(0);
        }
        TextView textView7 = this.text;
        if (textView7 != null) {
            textView7.setText(mediaPanelData.getArtist());
        }
    }

    public final void bindViewWithAction(OplusLottieButton oplusLottieButton, MediaAction mediaAction, MediaData mediaData) {
        Drawable icon;
        OplusMediaActionEx mediaActionEx;
        Icon icon2;
        stopLoading();
        if (mediaAction == null || (mediaActionEx = mediaAction.getMediaActionEx()) == null || (icon2 = mediaActionEx.getIcon()) == null || (icon = icon2.loadDrawableAsUser(((ViewGroup) this).mContext, OsBinderCacheUtils.getCurrentUserId())) == null) {
            icon = mediaAction != null ? mediaAction.getIcon() : null;
        }
        if (icon != null) {
            if (oplusLottieButton != null) {
                oplusLottieButton.setImageDrawable(icon);
            }
            if (oplusLottieButton != null) {
                oplusLottieButton.setColorFilter(getContext().getColor(R.color.coui_color_primary_neutral));
            }
        }
        if (oplusLottieButton != null) {
            oplusLottieButton.setVisibility((mediaAction != null ? mediaAction.getAction() : null) != null ? 0 : 4);
        }
        if (oplusLottieButton != null) {
            oplusLottieButton.setContentDescription(mediaAction != null ? mediaAction.getContentDescription() : null);
        }
        int i = 1;
        if (oplusLottieButton != null) {
            oplusLottieButton.setEnabled((mediaAction != null ? mediaAction.getAction() : null) != null);
        }
        if (oplusLottieButton != null) {
            ViewOnClickListenerC22091 viewOnClickListenerC22091 = new ViewOnClickListenerC22091(i);
            viewOnClickListenerC22091.$imageButton = oplusLottieButton;
            viewOnClickListenerC22091.this$0 = this;
            viewOnClickListenerC22091.$data = mediaData;
            viewOnClickListenerC22091.$mediaAction = mediaAction;
            VarHandle.storeStoreFence();
            oplusLottieButton.setOnClickListener(viewOnClickListenerC22091);
        }
    }

    public final void clearSuppressSelectPlayingOnes() {
        this.handler.removeCallbacks(this.cancelSuppressSelectPlayingOnes);
        this.suppressSelectPlayingOnes = false;
        this.supressPackageName = null;
        this.supressToken = null;
    }

    @Override // com.oplus.systemui.qs.base.springtransition.ITransitionDesc
    public List<Pair<Object, Class<?>>> collectProperties(String str, List<Pair<Object, Class<?>>> list) {
        if ("进入退出编辑态-默认动画".equals(str) && BaseQSResPool.globalThemeApplied()) {
            list.add(new Pair<>(this.bgTransitionTarget, AlphaTransitionProperty.class));
            ImageViewColorFilterTarget imageViewColorFilterTarget = this.mediaOutputBtnColorProperty;
            if (imageViewColorFilterTarget != null) {
                list.add(new Pair<>(imageViewColorFilterTarget, ColorTransitionProperty.class));
            }
            TextViewColorTarget textViewColorTarget = this.defaultTipColorProperty;
            if (textViewColorTarget != null) {
                list.add(new Pair<>(textViewColorTarget, ColorTransitionProperty.class));
            }
            TextViewColorTarget textViewColorTarget2 = this.titleColorProperty;
            if (textViewColorTarget2 != null) {
                list.add(new Pair<>(textViewColorTarget2, ColorTransitionProperty.class));
            }
            TextViewColorTarget textViewColorTarget3 = this.textColorProperty;
            if (textViewColorTarget3 != null) {
                list.add(new Pair<>(textViewColorTarget3, ColorTransitionProperty.class));
            }
            ImageViewColorFilterTarget imageViewColorFilterTarget2 = this.preBtnColorProperty;
            if (imageViewColorFilterTarget2 != null) {
                list.add(new Pair<>(imageViewColorFilterTarget2, ColorTransitionProperty.class));
            }
            ImageViewColorFilterTarget imageViewColorFilterTarget3 = this.playOrPauseBtnColorProperty;
            if (imageViewColorFilterTarget3 != null) {
                list.add(new Pair<>(imageViewColorFilterTarget3, ColorTransitionProperty.class));
            }
            ImageViewColorFilterTarget imageViewColorFilterTarget4 = this.nextBtnColorProperty;
            if (imageViewColorFilterTarget4 != null) {
                list.add(new Pair<>(imageViewColorFilterTarget4, ColorTransitionProperty.class));
            }
        }
        return list;
    }

    public void editModeChange(boolean z) {
        setClickable(!z);
        setLongClickable(!z);
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getAppIcon() {
        return this.mediaOutputBtn;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public Float getAppIconRadius() throws Resources.NotFoundException {
        float dimension = getContext().getResources().getDimension(R.dimen.oplus_media_app_icon_radius);
        OplusRoundParams roundParams = OplusQsSmoothRoundUtil.getRoundParams(getContext(), dimension);
        if (roundParams != null) {
            dimension = roundParams.getRadius();
        }
        return Float.valueOf(dimension);
    }

    public final View getBg() {
        View view = this.bg;
        if (view != null) {
            return view;
        }
        return null;
    }

    public final TileDrawableWrapper getBgDrawable() {
        return this.bgDrawable;
    }

    public final Handler getBgHandler() {
        return this.bgHandler;
    }

    public final DrawableTransitionAlphaTarget getBgTransitionTarget() {
        return this.bgTransitionTarget;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getBgView() {
        return getBg();
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getBlurOverlayPlaceholder() {
        return this.blurOverlayPlaceholderView;
    }

    public final View getBlurOverlayPlaceholderView() {
        return this.blurOverlayPlaceholderView;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public /* bridge */ /* synthetic */ View getCarouselLayout() {
        return super.getCarouselLayout();
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public /* bridge */ /* synthetic */ List getChildViews() {
        return super.getChildViews();
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getContainer() {
        return this;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public Float getContainerCornerRadius() {
        OplusRoundParams roundParams = OplusQsSmoothRoundUtil.getRoundParams(getContext(), getViewRadius());
        return Float.valueOf(roundParams != null ? roundParams.getRadius() : getViewRadius());
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getCouiSeekBar() {
        return null;
    }

    public final View getCouiSeekBarView() {
        return this.couiSeekBarView;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getCoverIconOverlay() {
        return this.coverImgOverlay;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public final AppCompatImageView getCoverImg() {
        return this.coverImg;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public Float getCoverImgBottomRadius() {
        return getCoverImgRadius();
    }

    public final AppCompatImageView getCoverImgOverlay() {
        return this.coverImgOverlay;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public Float getCoverImgRadius() throws Resources.NotFoundException {
        float dimension = getContext().getResources().getDimension(R.dimen.oplus_media_cover_image_radius);
        OplusRoundParams roundParams = OplusQsSmoothRoundUtil.getRoundParams(getContext(), dimension);
        if (roundParams != null) {
            dimension = roundParams.getRadius();
        }
        return Float.valueOf(dimension);
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public final TextView getDefaultTip() {
        return this.defaultTip;
    }

    public final int getDimensionPixelSize(int i, IHostAbility.LayoutConstraint layoutConstraint, boolean z) throws Resources.NotFoundException {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i);
        Float fValueOf = layoutConstraint != null ? Float.valueOf(layoutConstraint.getInnerContentRatio()) : null;
        if (z) {
            fValueOf = layoutConstraint != null ? Float.valueOf(layoutConstraint.getInnerMarginRatio()) : null;
        }
        if (fValueOf != null) {
            return (int) (fValueOf.floatValue() * dimensionPixelSize);
        }
        return dimensionPixelSize;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getDotLoadingView() {
        return this.dotLoading;
    }

    @Override // com.android.systemui.plugins.qs.IEditableView
    public boolean getEnablePressFeedback() {
        return this.isEditMode;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getFavoritePlaceholder() {
        return this.favoritePlaceholderView;
    }

    public final View getFavoritePlaceholderView() {
        return this.favoritePlaceholderView;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getLyricPlaceholder() {
        return this.lyricPlaceholderView;
    }

    public final View getLyricPlaceholderView() {
        return this.lyricPlaceholderView;
    }

    public final MediaController getMediaController() {
        return this.mediaController;
    }

    public final MediaPanelData getMediaData() {
        this.handler.removeCallbacks(this.stopLoadingRunnable);
        this.handler.post(this.stopLoadingRunnable);
        return this.mediaPanelData;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public final ImageButton getMediaOutputBtn() {
        return this.mediaOutputBtn;
    }

    public final View getMediaOutputPlaceholderView() {
        return this.mediaOutputPlaceholderView;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getMediaOutputSwitchBtn() {
        return this.mediaOutputBtn;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public /* bridge */ /* synthetic */ View getMediaPageIndicator() {
        return super.getMediaPageIndicator();
    }

    public final MediaPanelData getMediaPanelData() {
        return this.mediaPanelData;
    }

    public final ConstraintLayout getMediaPanelLayout() {
        return this.mediaPanelLayout;
    }

    public final OplusLottieButton getNextBtn() {
        return this.nextBtn;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getNextButton() {
        return this.nextBtn;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public /* bridge */ /* synthetic */ int getOffsetPixels() {
        return super.getOffsetPixels();
    }

    @Override // com.android.systemui.common.ui.view.LaunchableConstraintLayout, com.android.systemui.animation.LaunchableView
    public /* bridge */ /* synthetic */ Rect getPaddingForLaunchAnimation() {
        return super.getPaddingForLaunchAnimation();
    }

    public final OplusQsPlayPauseButton getPlayOrPauseBtn() {
        return this.playOrPauseBtn;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getPlayOrPauseButton() {
        return this.playOrPauseBtn;
    }

    public final OplusLottieButton getPreBtn() {
        return this.preBtn;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getPreButton() {
        return this.preBtn;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public float getPressScale() {
        return getScaleX();
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public /* bridge */ /* synthetic */ View getProgressiveBlurOverlay() {
        return super.getProgressiveBlurOverlay();
    }

    public IHostAbility.LayoutConstraint getQSCapsuleLayoutConstraint() {
        return ((OplusSeparateQSManager) DependencyEx.sDependency.getDependency(OplusSeparateQSManager.class)).getLayoutConstraint(getContext(), DEFAULT_SIZE, this.isEditMode);
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getSeekBarPlaceholder() {
        return this.seekBarPlaceholderView;
    }

    public final View getSeekBarPlaceholderView() {
        return this.seekBarPlaceholderView;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public final TextView getText() {
        return this.text;
    }

    public final TileDrawableWrapper getThemeBgDrawable() {
        return this.themeBgDrawable;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public final TextView getTitle() {
        return this.title;
    }

    public final ConstraintSet getTmpConstrainSet() {
        return this.tmpConstrainSet;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public MediaSession.Token getToken() {
        return this.token;
    }

    public final OplusQsMediaBackgroundDrawable getTransitionDrawable() {
        return this.transitionDrawable;
    }

    public final InterestingViewFlag getViewFlag() {
        return this.viewFlag;
    }

    @Override // com.android.systemui.plugins.qs.IEditableView
    public float getViewRadius() {
        return this.viewRadius;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getVolumeSeekBarPlaceholder() {
        return this.volumeSeekBarPlaceholderView;
    }

    public final View getVolumeSeekBarPlaceholderView() {
        return this.volumeSeekBarPlaceholderView;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public void initSeekBarParams(SeekBarViewModel.Factory factory) {
    }

    public void initView() {
    }

    public final boolean isBuffering() {
        MediaController mediaController = this.mediaController;
        if (mediaController == null) {
            return true;
        }
        PlaybackState playbackState = mediaController.getPlaybackState();
        return playbackState != null && playbackState.getState() == 6;
    }

    @Override // com.android.systemui.plugins.qs.IEditableView
    public final boolean isEditMode() {
        return this.isEditMode;
    }

    public final boolean isHistoryListEmpty() {
        return this.historyList.isEmpty() && OplusMediaDataFilterExImpl.MediaPlayerData.INSTANCE.getMediaSortKeySet().isEmpty();
    }

    public final boolean isMediaDataExpected(MediaData mediaData) {
        if (mediaData == null) {
            return false;
        }
        boolean zAreEqual = Intrinsics.areEqual(mediaData.isPlaying(), Boolean.TRUE);
        int i = this.expectPlayState;
        if (!zAreEqual) {
            return i == 2;
        }
        if (i != 3) {
            String packageName = mediaData.getPackageName();
            MediaData mediaData2 = this.themeMediaData;
            if (Intrinsics.areEqual(packageName, mediaData2 != null ? mediaData2.getPackageName() : null)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public boolean isMediaLoading(View view) {
        if (view instanceof OplusDotProgressBar) {
            return ((OplusDotProgressBar) view).isAnimationRunning();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.musicRouteChange.attach();
        getBg().setBackground(this.transitionDrawable);
        if (ViewTagUtils.getSepQSViewTag(this)) {
            onThemeApplied(BaseQSResPool.globalThemeApplied());
            onDrawableUpdate(false);
            onDrawableUpdate(true);
        } else {
            onDrawableUpdate(true);
        }
        onOutlineUpdate();
        if (this.isMiddleOrHighAnimLevel) {
            COUIMaterialStateManager.INSTANCE.getClass();
            this.enableStrokeLight = COUIMaterialStateManager.MATERIAL_STROKE_ENABLE;
            NotificationSpotLightEffectManager.addOnSpotLightAvailabilityChangedListener(this.lightAvailabilityListener);
            onSpotLightEnableChanged();
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        super.onConfigurationChanged(configuration);
        updateResource$2();
        setOutlineProvider();
        bindOrResetMediaData("onConfigurationChanged", false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] drawableState = this.viewFlag.getDrawableState();
        if (!this.viewFlag.setDragged(this.isBeingDragged) && drawableState != null) {
            return drawableState;
        }
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (this.isBeingDragged) {
            ViewGroup.mergeDrawableStates(iArrOnCreateDrawableState, TileViewFlag.Dragged.getFlag());
        }
        this.viewFlag.setDrawableState(iArrOnCreateDrawableState);
        iArrOnCreateDrawableState.getClass();
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.pendingMediaData = null;
        this.handler.removeCallbacks(this.loadingRunnable);
        this.handler.removeCallbacks(this.stopLoadingRunnable);
        this.musicRouteChange.detach();
        this.handler.removeCallbacks(this.refreshPhotoCoverRunnable);
        this.handler.removeCallbacks(this.refreshActionButtonRunnable);
        clearSuppressSelectPlayingOnes();
        if (this.isMiddleOrHighAnimLevel) {
            NotificationSpotLightEffectManager.removeOnSpotLightAvailabilityChangedListener(this.lightAvailabilityListener);
        }
    }

    public final void onDrawableUpdate(boolean z) {
        if (!ViewTagUtils.getSepQSViewTag(this)) {
            this.bgDrawable.setDrawable(QSDrawableBuilder.build$default((QSDrawableBuilder) StdQSResPool.mediaPanelDrawable.getValue(), getBg(), false, 6));
        } else if (z) {
            this.themeBgDrawable.setDrawable(QSDrawableBuilder.build$default((QSDrawableBuilder) SepQSResPool.INSTANCE.getMediaPanelThemeDrawable().getValue(), getBg(), false, 4));
        } else {
            this.bgDrawable.setDrawable(QSDrawableBuilder.build$default((QSDrawableBuilder) SepQSResPool.INSTANCE.getMediaPanelDrawable().getValue(), getBg(), false, 6));
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() throws Resources.NotFoundException {
        super.onFinishInflate();
        setBg(requireViewById(R.id.bg));
        this.coverImg = (AppCompatImageView) requireViewById(R.id.oplus_media_cover_image);
        this.coverImgOverlay = (AppCompatImageView) requireViewById(R.id.oplus_media_cover_image_overlay);
        setOutlineProvider();
        ImageButton imageButton = (ImageButton) requireViewById(R.id.oplus_media_output_switch_btn);
        imageButton.getClass();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.mediaOutputBtnColorProperty = new ImageViewColorFilterTarget(imageButton, mode);
        this.mediaOutputBtn = imageButton;
        TextView textView = (TextView) requireViewById(R.id.oplus_media_panel_title);
        textView.getClass();
        this.titleColorProperty = new TextViewColorTarget(textView);
        this.title = textView;
        TextView textView2 = (TextView) requireViewById(R.id.oplus_media_panel_text);
        textView2.getClass();
        this.textColorProperty = new TextViewColorTarget(textView2);
        this.text = textView2;
        TextView textView3 = (TextView) requireViewById(R.id.oplus_media_panel_defaulttip);
        textView3.getClass();
        this.defaultTipColorProperty = new TextViewColorTarget(textView3);
        this.defaultTip = textView3;
        OplusLottieButton oplusLottieButton = (OplusLottieButton) requireViewById(R.id.oplus_media_panel_action_pre);
        this.preBtnColorProperty = new ImageViewColorFilterTarget(oplusLottieButton.getImageView(), mode);
        oplusLottieButton.setLottieRes(Integer.valueOf(R.raw.play_previous_button_lottie));
        this.preBtn = oplusLottieButton;
        OplusQsPlayPauseButton oplusQsPlayPauseButton = (OplusQsPlayPauseButton) requireViewById(R.id.oplus_media_panel_action_play_or_pause);
        this.playOrPauseBtnColorProperty = new ImageViewColorFilterTarget(oplusQsPlayPauseButton.getImageView(), mode);
        this.playOrPauseBtn = oplusQsPlayPauseButton;
        this.dotLoading = (OplusDotProgressBar) requireViewById(R.id.oplus_dot_animation);
        OplusLottieButton oplusLottieButton2 = (OplusLottieButton) requireViewById(R.id.oplus_media_panel_action_next);
        this.nextBtnColorProperty = new ImageViewColorFilterTarget(oplusLottieButton2.getImageView(), mode);
        oplusLottieButton2.setLottieRes(Integer.valueOf(R.raw.play_next_button_lottie));
        this.nextBtn = oplusLottieButton2;
        this.blurOverlayPlaceholderView = requireViewById(R.id.oplus_media_blur_overlay_placeholder);
        this.volumeSeekBarPlaceholderView = requireViewById(R.id.oplus_media_volume_seekbar_placeholder);
        this.seekBarPlaceholderView = requireViewById(R.id.oplus_media_container_seekbar_placeholder);
        this.couiSeekBarView = requireViewById(R.id.oplus_media_container_couiseekbar_placeholder);
        this.favoritePlaceholderView = requireViewById(R.id.oplus_media_favorite_placeholder);
        this.lyricPlaceholderView = requireViewById(R.id.oplus_media_lyric_placeholder);
        this.mediaOutputPlaceholderView = requireViewById(R.id.oplus_media_output_placeholder);
        this.mediaPanelLayout = (ConstraintLayout) requireViewById(R.id.oplus_qs_media_panel_layout);
        initView();
        updateResource$2();
        if (QsColorUtil.isIconNeedUseLightColor(((ViewGroup) this).mContext, this.isEditMode)) {
            updateColor();
        }
        setOnTouchListener(new PressFeedbackHelper.QsTilePressFeedback() { // from class: com.oplus.systemui.qs.media.OplusQsBaseMediaPanelView.onFinishInflate.8
            @Override // com.oplus.systemui.qs.base.tile.PressFeedbackHelper.QsTilePressFeedback, android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (OplusQsBaseMediaPanelView.this.isEditMode) {
                    return false;
                }
                return super.onTouch(view, motionEvent);
            }
        });
        setMediaOutputView();
        Handler handler = this.bgHandler;
        OplusQsBaseMediaPanelView$loadingRunnable$1 oplusQsBaseMediaPanelView$loadingRunnable$1 = new OplusQsBaseMediaPanelView$loadingRunnable$1(4);
        oplusQsBaseMediaPanelView$loadingRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        handler.post(oplusQsBaseMediaPanelView$loadingRunnable$1);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i, int i2) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (size != this.lastMeasureWidth || size2 != this.lastMeasureHeight) {
            this.lastMeasureWidth = size;
            this.lastMeasureHeight = size2;
            if (((Boolean) ((OplusSeparateNotificationAndQSState) DependencyEx.sDependency.getDependency(OplusSeparateNotificationAndQSState.class)).getEnableSeparateNotificationAndQS().getValue()).booleanValue()) {
                updateCapsuleLayout();
            }
        }
        super.onMeasure(i, i2);
    }

    public final void onMediaPlayerRemoveByPackage() {
        Handler handler = this.bgHandler;
        OplusQsBaseMediaPanelView$loadingRunnable$1 oplusQsBaseMediaPanelView$loadingRunnable$1 = new OplusQsBaseMediaPanelView$loadingRunnable$1(6);
        oplusQsBaseMediaPanelView$loadingRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        handler.post(oplusQsBaseMediaPanelView$loadingRunnable$1);
    }

    public final void onOutlineUpdate() {
        this.transitionDrawable.setPathProvider((CornerOutlineProvider) (ViewTagUtils.getSepQSViewTag(this) ? SepQSResPool.INSTANCE.getMediaPanelOutline() : StdQSResPool.INSTANCE.getMediaPanelOutline()).getValue());
        this.transitionDrawable.setCornerParams(this.transitionDrawable.getPathProvider().getCornerRadius(this.transitionDrawable), this.transitionDrawable.getPathProvider().getCornerWeight(this.transitionDrawable));
    }

    public final void onShadeExpanded(float f) {
        OplusLottieButton oplusLottieButton = this.preBtn;
        if (oplusLottieButton != null && oplusLottieButton.qsState != f) {
            oplusLottieButton.qsState = f;
            oplusLottieButton.updateBackground();
        }
        OplusQsPlayPauseButton oplusQsPlayPauseButton = this.playOrPauseBtn;
        if (oplusQsPlayPauseButton != null && oplusQsPlayPauseButton.qsState != f) {
            oplusQsPlayPauseButton.qsState = f;
            oplusQsPlayPauseButton.updateBackground();
        }
        OplusLottieButton oplusLottieButton2 = this.nextBtn;
        if (oplusLottieButton2 == null || oplusLottieButton2.qsState == f) {
            return;
        }
        oplusLottieButton2.qsState = f;
        oplusLottieButton2.updateBackground();
    }

    public final void onSpotLightEnableChanged() {
        boolean z = NotificationSpotLightEffectManager.spotLightEnabled;
        OplusNotificationLogger.logMediaPanel(TAG, "onSpotLightEnableChanged spotLightEnable=" + z);
        OplusLottieButton oplusLottieButton = this.preBtn;
        if (oplusLottieButton != null && oplusLottieButton.spotLightEnable != z) {
            oplusLottieButton.spotLightEnable = z;
            oplusLottieButton.updateBackground();
        }
        OplusQsPlayPauseButton oplusQsPlayPauseButton = this.playOrPauseBtn;
        if (oplusQsPlayPauseButton != null && oplusQsPlayPauseButton.spotLightEnable != z) {
            oplusQsPlayPauseButton.spotLightEnable = z;
            oplusQsPlayPauseButton.updateBackground();
        }
        OplusLottieButton oplusLottieButton2 = this.nextBtn;
        if (oplusLottieButton2 == null || oplusLottieButton2.spotLightEnable == z) {
            return;
        }
        oplusLottieButton2.spotLightEnable = z;
        oplusLottieButton2.updateBackground();
    }

    public final void onThemeApplied(boolean z) {
        updateBgVisibility();
        refreshMultiLightEffect("UpdateGlobalTheme", false);
        MediaData mediaData = this.themeMediaData;
        if (mediaData != null) {
            bindMediaAction(mediaData);
        } else {
            OplusLottieButton oplusLottieButton = this.preBtn;
            if (oplusLottieButton != null) {
                oplusLottieButton.setImageResource(getPreBtnRes());
            }
            OplusLottieButton oplusLottieButton2 = this.nextBtn;
            if (oplusLottieButton2 != null) {
                oplusLottieButton2.setImageResource(getNextBtnRes());
            }
        }
        updateMediaOutputBtn(OplusQsVolumeIconView.Companion.getMusicStreamRoute().get().intValue());
        setBtnColor();
    }

    @Override // android.view.View
    public final void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        boolean z2 = this.isViewVisible;
        if (z2 != z) {
            OplusNotificationLogger.logMediaPanel(TAG, "onVisibilityAggregated, " + z2 + "->" + z);
            this.isViewVisible = z;
            if (z) {
                String strM = KeyguardLogger$$ExternalSyntheticOutline0.m("flush pending for visible pendingMediaData is not null =", this.pendingMediaData == null);
                MediaData mediaData = this.pendingMediaData;
                if (mediaData != null) {
                    bindMediaDataInner(mediaData, strM, true);
                }
            }
        }
    }

    public final void queryHistoryMediaData() {
        if (TextUtils.isEmpty(this.superPowerListString)) {
            updateSuperPowerList();
        }
        this.historyList = OplusQsMediaUtil.getHistoryPlayList(this.superPowerListString);
    }

    public final void refreshActionButton() {
        OplusNotificationLogger.logMediaPanel(TAG, "refreshActionButton avoidRefresh=" + this.avoidRefresh);
        if (this.avoidRefresh) {
            this.avoidRefresh = false;
            MediaData mediaData = this.pendingRefreshMediaData;
            if (mediaData != null) {
                bindMediaAction(mediaData);
                setBtnColor();
            } else {
                bindOrResetMediaData("refreshActionButton pendingRefreshMediaData null", true);
            }
            this.pendingRefreshMediaData = null;
        }
    }

    public final void refreshMultiLightEffect(String str, boolean z) {
        if (this.isMiddleOrHighAnimLevel) {
            boolean zIsGlobalThemeApplied = QsColorUtil.isGlobalThemeApplied(getContext());
            boolean z2 = this.enableStrokeLight;
            String str2 = this.lastMultiLightTrackKey;
            boolean z3 = this.isSupportLightEffect;
            boolean z4 = this.isEditMode;
            boolean zIsPowerSavingMode = QsUtil.isPowerSavingMode();
            boolean zIsC3AnimLevel = ScrimUtil.isC3AnimLevel();
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("refreshMultiLightEffect reason =", str, " spotLightEffectAvailable=", z2, ", lastMultiLightTrackKey=");
            DeviceSettingItem$$ExternalSyntheticOutline0.m(str2, ", isGlobalThemeApplied=", ", shouldUseDiffusion=", sbM, zIsGlobalThemeApplied);
            KeyguardLogger$$ExternalSyntheticOutline0.m(", isSupportLightEffect=", ", isEditMode=", sbM, z, z3);
            KeyguardLogger$$ExternalSyntheticOutline0.m(" isPowerSavingMode:", " isC3AnimLevel:", sbM, z4, zIsPowerSavingMode);
            sbM.append(zIsC3AnimLevel);
            OplusNotificationLogger.logMediaPanel(TAG, sbM.toString());
            if (this.lastMultiLightTrackKey == null || zIsGlobalThemeApplied || !this.isSupportLightEffect || QsUtil.isPowerSavingMode() || !(ScrimUtil.isC3AnimLevel() || this.enableStrokeLight)) {
                OplusQsMediaBackgroundDrawable oplusQsMediaBackgroundDrawable = this.transitionDrawable;
                OplusQsMediaBackgroundDrawable.Companion companion = OplusQsMediaBackgroundDrawable.Companion;
                oplusQsMediaBackgroundDrawable.clearLight(true);
                return;
            }
            if (this.enableStrokeLight) {
                this.transitionDrawable.applyShadowAndOutlineLight(this.primaryColor80, OplusDarkModeUtil.isNightMode(getContext()));
            }
            if (z && !this.isEditMode && isShown()) {
                Pair<Float, Float> diffusionPositionOffsets = getDiffusionPositionOffsets();
                this.transitionDrawable.applySpreadLight(((Number) diffusionPositionOffsets.component1()).floatValue(), ((Number) diffusionPositionOffsets.component2()).floatValue());
            }
        }
    }

    public void removeObserver$1() {
    }

    public final void resetButtonEnableState(String str) {
        OplusNotificationLogger.logMediaPanel(TAG, "resetButtonEnableState reason=" + str);
        OplusQsMediaItemViewCache.INSTANCE.setShowMedia(false);
        this.launchingPendingData = null;
        updateMediaOutputBtn(OplusQsVolumeIconView.Companion.getMusicStreamRoute().get().intValue());
        OplusLottieButton oplusLottieButton = this.preBtn;
        if (oplusLottieButton != null) {
            oplusLottieButton.setImageResource(getPreBtnRes());
        }
        OplusLottieButton oplusLottieButton2 = this.preBtn;
        if (oplusLottieButton2 != null) {
            oplusLottieButton2.setLottieRes(Integer.valueOf(R.raw.play_previous_button_lottie));
        }
        OplusLottieButton oplusLottieButton3 = this.preBtn;
        if (oplusLottieButton3 != null) {
            oplusLottieButton3.setEnabled(false);
        }
        OplusLottieButton oplusLottieButton4 = this.preBtn;
        if (oplusLottieButton4 != null) {
            oplusLottieButton4.setOnClickListener(null);
        }
        OplusLottieButton oplusLottieButton5 = this.nextBtn;
        if (oplusLottieButton5 != null) {
            oplusLottieButton5.setImageResource(getNextBtnRes());
        }
        OplusLottieButton oplusLottieButton6 = this.nextBtn;
        if (oplusLottieButton6 != null) {
            oplusLottieButton6.setLottieRes(Integer.valueOf(R.raw.play_next_button_lottie));
        }
        OplusLottieButton oplusLottieButton7 = this.nextBtn;
        if (oplusLottieButton7 != null) {
            oplusLottieButton7.setEnabled(false);
        }
        OplusLottieButton oplusLottieButton8 = this.nextBtn;
        if (oplusLottieButton8 != null) {
            oplusLottieButton8.setOnClickListener(null);
        }
        OplusQsPlayPauseButton oplusQsPlayPauseButton = this.playOrPauseBtn;
        if (oplusQsPlayPauseButton != null) {
            oplusQsPlayPauseButton.setPlaybackState(2);
        }
        OplusQsPlayPauseButton oplusQsPlayPauseButton2 = this.playOrPauseBtn;
        int i = 1;
        if (oplusQsPlayPauseButton2 != null) {
            oplusQsPlayPauseButton2.setEnabled(!this.historyList.isEmpty());
        }
        TextView textView = this.text;
        if (textView != null) {
            textView.setVisibility(4);
        }
        TextView textView2 = this.title;
        if (textView2 != null) {
            textView2.setVisibility(4);
        }
        TextView textView3 = this.defaultTip;
        if (textView3 != null) {
            textView3.setVisibility(0);
        }
        this.handler.removeCallbacks(this.refreshPhotoCoverRunnable);
        resetCoverImg();
        this.pendingRefreshMediaData = null;
        this.themeMediaData = null;
        this.avoidRefresh = false;
        clearSuppressSelectPlayingOnes();
        ImageButton imageButton = this.mediaOutputBtn;
        if (imageButton != null) {
            OplusQsBaseMediaPanelView$handleDefaultClickListener$1 oplusQsBaseMediaPanelView$handleDefaultClickListener$1 = new OplusQsBaseMediaPanelView$handleDefaultClickListener$1();
            oplusQsBaseMediaPanelView$handleDefaultClickListener$1.this$0 = this;
            VarHandle.storeStoreFence();
            imageButton.setOnClickListener(oplusQsBaseMediaPanelView$handleDefaultClickListener$1);
        }
        if (this.historyList.isEmpty()) {
            OplusNotificationLogger.logMediaPanel(TAG, "history list is empty");
        } else {
            MediaData mediaData = this.historyList.get(0);
            bindCoverImg(mediaData, false);
            OplusQsPlayPauseButton oplusQsPlayPauseButton3 = this.playOrPauseBtn;
            if (oplusQsPlayPauseButton3 != null) {
                OplusQsBaseMediaPanelView$bindDevice$1 oplusQsBaseMediaPanelView$bindDevice$1 = new OplusQsBaseMediaPanelView$bindDevice$1(i);
                oplusQsBaseMediaPanelView$bindDevice$1.this$0 = this;
                oplusQsBaseMediaPanelView$bindDevice$1.$data = mediaData;
                VarHandle.storeStoreFence();
                oplusQsPlayPauseButton3.setOnClickListener(oplusQsBaseMediaPanelView$bindDevice$1);
            }
        }
        editModeChange(this.isEditMode);
        updateColor();
        setMediaData(null);
        this.primaryColor80 = 0;
        updateMultiLightForCurrentTrack(null);
    }

    public final void resetCoverImg() {
        AppCompatImageView appCompatImageView = this.coverImg;
        if (appCompatImageView != null) {
            appCompatImageView.setImageDrawable(null);
        }
        AppCompatImageView appCompatImageView2 = this.coverImg;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setImageResource(R.drawable.ic_oplus_media_panel_cover_bg_base);
            appCompatImageView2.setImageTintList(ColorStateList.valueOf(getCoverBgTint()));
        }
        AppCompatImageView appCompatImageView3 = this.coverImgOverlay;
        if (appCompatImageView3 != null) {
            appCompatImageView3.setImageResource(R.drawable.ic_oplus_media_panel_cover_icon_base);
            appCompatImageView3.setImageTintList(ColorStateList.valueOf(getCoverIconTint()));
            appCompatImageView3.setVisibility(0);
        }
        this.defaultCover = true;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public final void resetCoverImgCornerRadius() throws Resources.NotFoundException {
        setOutlineProvider();
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public final void resetView() {
        MediaPanelData mediaPanelData = this.mediaPanelData;
        TextView textView = this.defaultTip;
        if (mediaPanelData == null) {
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = this.title;
            if (textView2 != null) {
                textView2.setVisibility(4);
            }
            TextView textView3 = this.text;
            if (textView3 != null) {
                textView3.setVisibility(4);
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView4 = this.title;
        if (textView4 != null) {
            textView4.setVisibility(0);
        }
        TextView textView5 = this.text;
        if (textView5 != null) {
            textView5.setVisibility(0);
        }
    }

    public final MediaData selectMediaDataForBind() {
        if (this.suppressSelectPlayingOnes) {
            MediaData mediaDataSelectByPackageOrToken = OplusQsMediaUtil.selectByPackageOrToken(this.supressPackageName, this.supressToken);
            if (mediaDataSelectByPackageOrToken != null) {
                OplusNotificationLogger.logMediaPanel(TAG, "selectMediaDataForBind pkg=" + mediaDataSelectByPackageOrToken.getPackageName() + ", isPlaying=" + mediaDataSelectByPackageOrToken.isPlaying());
                return mediaDataSelectByPackageOrToken;
            }
            OplusNotificationLogger.logMediaPanel(TAG, "selectMediaDataForBind suppress miss pkg=" + this.supressPackageName + ", fallback selectPlayingOnes");
            clearSuppressSelectPlayingOnes();
        }
        return OplusQsMediaUtil.selectPlayingOnes();
    }

    public final void setBeingDragged(boolean z) {
        if (this.isBeingDragged != z) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                OplusLockIconView$$ExternalSyntheticOutline0.m("[isBeingDragged] ", "OplusQsBaseMediaPanelView-->", "SystemUi--QuickSettings", z);
            }
            this.isBeingDragged = z;
            refreshDrawableState();
        }
    }

    public final void setBg(View view) {
        this.bg = view;
    }

    public final void setBgHandler(Handler handler) {
        this.bgHandler = handler;
    }

    public final void setBlurOverlayPlaceholderView(View view) {
        this.blurOverlayPlaceholderView = view;
    }

    public final void setBtnColor() {
        int[] iArr;
        int[] iArr2;
        int color;
        int color2;
        boolean zIsWallpaperBlurDisable = ScrimUtil.isWallpaperBlurDisable();
        boolean zIsNightMode = OplusDarkModeUtil.isNightMode(getContext());
        int[][] iArr3 = {new int[]{android.R.attr.state_enabled}, new int[]{-16842910}};
        int attrColor = OplusContextUtil.getAttrColor(getContext(), R.attr.couiColorPrimaryNeutral);
        int attrColor2 = OplusContextUtil.getAttrColor(getContext(), R.attr.couiColorDisabledNeutral);
        int color3 = getContext().getColor(R.color.qs_sep_media_view_inactive_color_default);
        int color4 = getContext().getColor(R.color.qs_sep_media_view_disable_color);
        if (zIsWallpaperBlurDisable) {
            if (!zIsNightMode) {
                color3 = QsColorUtil.BRIGHTNESS_ICON_BG_LIGHT_COLOR;
            }
            if (zIsNightMode) {
                attrColor2 = color4;
            }
            iArr2 = new int[]{color3, attrColor2};
        } else if (QsColorUtil.isNeedDarkThemeColor(getContext(), this.isEditMode)) {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, "setBtnColor isNeedSeparateDarkThemeColor", null, 8);
            iArr2 = new int[]{color3, color4};
        } else {
            if (QsColorUtil.isGlobalThemeApplied(getContext())) {
                LogUtil.i$default(LogUtil.TAG_QS, TAG, "setBtnColor isGlobalThemeApplied", null, 8);
                if (this.isEditMode) {
                    color = getContext().getColor(R.color.status_bar_qs_tile_icon_color_inactive_default);
                    color2 = getContext().getColor(R.color.status_bar_qs_tile_icon_color_unavailable_default);
                } else {
                    color = getContext().getColor(R.color.status_bar_qs_tile_icon_color_inactive);
                    color2 = getContext().getColor(R.color.status_bar_qs_tile_icon_color_unavailable);
                }
                iArr = new int[]{color, color2};
            } else if (QsColorUtil.isMediaIconNeedUseLightColor(getContext(), this.isEditMode)) {
                LogUtil.i$default(LogUtil.TAG_QS, TAG, "setBtnColor isMediaIconNeedUseLightColor", null, 8);
                iArr2 = new int[]{QsColorUtil.BRIGHTNESS_ICON_BG_LIGHT_COLOR, attrColor2};
            } else {
                LogUtil.i$default(LogUtil.TAG_QS, TAG, "setBtnColor default", null, 8);
                iArr = new int[]{attrColor, attrColor2};
            }
            iArr2 = iArr;
        }
        ColorStateList colorStateList = new ColorStateList(iArr3, iArr2);
        ImageButton imageButton = this.mediaOutputBtn;
        int i = (imageButton == null || !imageButton.isEnabled()) ? iArr2[1] : iArr2[0];
        ImageViewColorFilterTarget imageViewColorFilterTarget = this.mediaOutputBtnColorProperty;
        if (imageViewColorFilterTarget != null) {
            imageViewColorFilterTarget.set(i);
        }
        OplusLottieButton oplusLottieButton = this.preBtn;
        int i2 = (oplusLottieButton == null || !oplusLottieButton.isEnabled()) ? iArr2[1] : iArr2[0];
        ImageViewColorFilterTarget imageViewColorFilterTarget2 = this.preBtnColorProperty;
        if (imageViewColorFilterTarget2 != null) {
            imageViewColorFilterTarget2.set(i2);
        }
        OplusLottieButton oplusLottieButton2 = this.preBtn;
        if (oplusLottieButton2 != null) {
            oplusLottieButton2.setLottieColorFilter(i2);
        }
        OplusQsPlayPauseButton oplusQsPlayPauseButton = this.playOrPauseBtn;
        int i3 = (oplusQsPlayPauseButton == null || !oplusQsPlayPauseButton.isEnabled()) ? iArr2[1] : iArr2[0];
        ImageViewColorFilterTarget imageViewColorFilterTarget3 = this.playOrPauseBtnColorProperty;
        if (imageViewColorFilterTarget3 != null) {
            imageViewColorFilterTarget3.set(i3);
        }
        OplusQsPlayPauseButton oplusQsPlayPauseButton2 = this.playOrPauseBtn;
        if (oplusQsPlayPauseButton2 != null) {
            oplusQsPlayPauseButton2.setLottieColorFilter(i3);
        }
        OplusLottieButton oplusLottieButton3 = this.nextBtn;
        int i4 = (oplusLottieButton3 == null || !oplusLottieButton3.isEnabled()) ? iArr2[1] : iArr2[0];
        ImageViewColorFilterTarget imageViewColorFilterTarget4 = this.nextBtnColorProperty;
        if (imageViewColorFilterTarget4 != null) {
            imageViewColorFilterTarget4.set(i4);
        }
        OplusLottieButton oplusLottieButton4 = this.nextBtn;
        if (oplusLottieButton4 != null) {
            oplusLottieButton4.setLottieColorFilter(i4);
        }
        int color5 = zIsWallpaperBlurDisable ? zIsNightMode ? getContext().getColor(R.color.coui_color_primary_neutral_night) : QsColorUtil.BRIGHTNESS_ICON_BG_LIGHT_COLOR : QsColorUtil.isNeedDarkThemeColor(getContext(), this.isEditMode) ? getContext().getColor(R.color.coui_color_primary_neutral_night) : QsColorUtil.isIconNeedUseLightColor(getContext(), this.isEditMode) ? QsColorUtil.BRIGHTNESS_ICON_BG_LIGHT_COLOR : getContext().getColor(R.color.coui_color_primary_neutral);
        OplusDotProgressBar oplusDotProgressBar = this.dotLoading;
        if (oplusDotProgressBar != null) {
            oplusDotProgressBar.setDotBackground(color5);
        }
        setSeekBarColor(colorStateList);
    }

    public final void setCouiSeekBarView(View view) {
        this.couiSeekBarView = view;
    }

    public final void setCoverImg(AppCompatImageView appCompatImageView) {
        this.coverImg = appCompatImageView;
    }

    public final void setCoverImgOverlay(AppCompatImageView appCompatImageView) {
        this.coverImgOverlay = appCompatImageView;
    }

    public final void setDefaultTip(TextView textView) {
        this.defaultTip = textView;
    }

    @Override // com.android.systemui.plugins.qs.IEditableView
    public void setEditMode(boolean z) {
        if (this.isEditMode != z) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                OplusLockIconView$$ExternalSyntheticOutline0.m("[isEditMode] ", "OplusQsBaseMediaPanelView-->", "SystemUi--QuickSettings", z);
            }
            this.isEditMode = z;
            OplusQsPlayPauseButton oplusQsPlayPauseButton = this.playOrPauseBtn;
            if (oplusQsPlayPauseButton != null) {
                oplusQsPlayPauseButton.setEditMode(z);
            }
            updateBgVisibility();
            if (BaseQSResPool.globalThemeApplied()) {
                updateMediaOutputBtn(OplusQsVolumeIconView.Companion.getMusicStreamRoute().get().intValue());
                updateColor();
                bindMediaAction(this.themeMediaData);
            }
            editModeChange(z);
            ImageButton imageButton = this.mediaOutputBtn;
            if (imageButton != null) {
                updateTalkBackEnable(imageButton, z);
            }
            TextView textView = this.text;
            if (textView != null) {
                updateTalkBackEnable(textView, z);
            }
            TextView textView2 = this.title;
            if (textView2 != null) {
                updateTalkBackEnable(textView2, z);
            }
            TextView textView3 = this.defaultTip;
            if (textView3 != null) {
                updateTalkBackEnable(textView3, z);
            }
            OplusDotProgressBar oplusDotProgressBar = this.dotLoading;
            if (oplusDotProgressBar != null) {
                updateTalkBackEnable(oplusDotProgressBar, z);
            }
        }
    }

    public final void setFavoritePlaceholderView(View view) {
        this.favoritePlaceholderView = view;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public void setLaunchingAnimating(boolean z) {
        MediaData mediaData;
        if (z != this.isLaunchingAnimating) {
            this.isLaunchingAnimating = z;
            if (z || (mediaData = this.launchingPendingData) == null) {
                return;
            }
            bindMediaData(mediaData, "isLaunchingAnimating false");
        }
    }

    @Override // android.view.View
    public void setLayerType(int i, Paint paint) {
        MediaData mediaData = this.themeMediaData;
        if ((mediaData != null ? Intrinsics.areEqual(mediaData.isPlaying(), Boolean.TRUE) : false) && i == 2) {
            return;
        }
        if (!BaseQSResPool.supportMixColor()) {
            super.setLayerType(i, paint);
            return;
        }
        ConstraintLayout constraintLayout = this.mediaPanelLayout;
        if (constraintLayout != null) {
            constraintLayout.setLayerType(i, paint);
        }
    }

    public final void setLyricPlaceholderView(View view) {
        this.lyricPlaceholderView = view;
    }

    public final void setMediaController(MediaController mediaController) {
        this.mediaController = mediaController;
    }

    public void setMediaData(MediaPanelData mediaPanelData) {
        if (mediaPanelData == null) {
            this.mediaPanelData = null;
        }
        bindTitleAndText(mediaPanelData);
    }

    public final boolean setMediaLayout(int i, int i2, int i3) {
        this.tmpConstrainSet.clone(this.mediaPanelLayout);
        AppCompatImageView appCompatImageView = this.coverImg;
        boolean z = false;
        if (appCompatImageView != null) {
            ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
            ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 == null || ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin != i) {
                this.tmpConstrainSet.constrainWidth(appCompatImageView.getId(), i2);
                this.tmpConstrainSet.constrainHeight(appCompatImageView.getId(), i2);
                this.tmpConstrainSet.connect(appCompatImageView.getId(), 3, 0, 3, i);
                z = true;
            }
            ViewGroup.LayoutParams layoutParams3 = appCompatImageView.getLayoutParams();
            ConstraintLayout.LayoutParams layoutParams4 = layoutParams3 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams3 : null;
            if (layoutParams4 == null || layoutParams4.getMarginStart() != i) {
                this.tmpConstrainSet.connect(appCompatImageView.getId(), 6, 0, 6, i);
                z = true;
            }
        }
        ImageButton imageButton = this.mediaOutputBtn;
        if (imageButton == null) {
            return z;
        }
        ViewGroup.LayoutParams layoutParams5 = imageButton.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams6 = layoutParams5 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams5 : null;
        if (layoutParams6 == null || ((ViewGroup.MarginLayoutParams) layoutParams6).topMargin != i) {
            this.tmpConstrainSet.constrainWidth(imageButton.getId(), i3);
            this.tmpConstrainSet.constrainHeight(imageButton.getId(), i3);
            this.tmpConstrainSet.connect(imageButton.getId(), 3, 0, 3, i);
            z = true;
        }
        ViewGroup.LayoutParams layoutParams7 = imageButton.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams8 = layoutParams7 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams7 : null;
        if (layoutParams8 != null && layoutParams8.getMarginEnd() == i) {
            return z;
        }
        this.tmpConstrainSet.connect(imageButton.getId(), 7, 0, 7, i);
        return true;
    }

    public final void setMediaOutputBtn(ImageButton imageButton) {
        this.mediaOutputBtn = imageButton;
    }

    public final void setMediaOutputDialogFactory(MediaOutputDialogManager mediaOutputDialogManager) {
        this.mediaOutPutDialogFactory = mediaOutputDialogManager;
    }

    public final void setMediaOutputPlaceholderView(View view) {
        this.mediaOutputPlaceholderView = view;
    }

    public final void setMediaOutputView() {
        OplusNotificationLogger.logMediaPanel(TAG, "current userid is : " + OsBinderCacheUtils.getCurrentUserId());
        int currentUserId = OsBinderCacheUtils.getCurrentUserId();
        ImageButton imageButton = this.mediaOutputBtn;
        if (currentUserId != 0) {
            if (imageButton != null) {
                imageButton.setVisibility(8);
            }
        } else if (imageButton != null) {
            imageButton.setVisibility(0);
        }
    }

    public final void setMediaPanelData(MediaPanelData mediaPanelData) {
        this.mediaPanelData = mediaPanelData;
    }

    public final void setMediaPanelLayout(ConstraintLayout constraintLayout) {
        this.mediaPanelLayout = constraintLayout;
    }

    public final void setMediaTextSize(int i, int i2) {
        TextView textView = this.defaultTip;
        if (textView != null && textView != null) {
            textView.setTextSize(0, i);
        }
        TextView textView2 = this.title;
        if (textView2 != null && textView2 != null) {
            textView2.setTextSize(0, i);
        }
        TextView textView3 = this.text;
        if (textView3 == null || textView3 == null) {
            return;
        }
        textView3.setTextSize(0, i2);
    }

    public final void setNextBtn(OplusLottieButton oplusLottieButton) {
        this.nextBtn = oplusLottieButton;
    }

    public final void setOutlineProvider() throws Resources.NotFoundException {
        if (this.coverImg == null) {
            return;
        }
        float dimension = getContext().getResources().getDimension(R.dimen.oplus_media_cover_image_radius);
        OplusRoundParams roundParams = OplusQsSmoothRoundUtil.getRoundParams(((ViewGroup) this).mContext, dimension);
        if (roundParams != null) {
            dimension = roundParams.getRadius();
        }
        this.coverCornerRadius = dimension;
        this.coverCornerWeight = roundParams != null ? roundParams.getWeight() : 3.0f;
        AppCompatImageView appCompatImageView = this.coverImg;
        if (appCompatImageView == null) {
            appCompatImageView = null;
        }
        if (appCompatImageView == null) {
            return;
        }
        appCompatImageView.setElevation(0.0f);
        appCompatImageView.setOutlineProvider(new ViewOutlineProvider() { // from class: com.oplus.systemui.qs.media.OplusQsBaseMediaPanelView$applyCoverOutlineProvider$1
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                if (view.getWidth() <= 0 || view.getHeight() <= 0) {
                    outline.setEmpty();
                    return;
                }
                if (this.this$0.itemViewOplusOutlineAdapter == null || !Intrinsics.areEqual(this.this$0.itemViewOutlineLast, outline)) {
                    this.this$0.itemViewOutlineLast = outline;
                    this.this$0.itemViewOplusOutlineAdapter = new OplusOutlineAdapter(outline, 1);
                }
                OplusOutlineAdapter oplusOutlineAdapter = this.this$0.itemViewOplusOutlineAdapter;
                if (oplusOutlineAdapter != null) {
                    int width = view.getWidth();
                    int height = view.getHeight();
                    OplusQsBaseMediaPanelView oplusQsBaseMediaPanelView = this.this$0;
                    oplusOutlineAdapter.setSmoothRoundRect(0, 0, width, height, oplusQsBaseMediaPanelView.coverCornerRadius, oplusQsBaseMediaPanelView.coverCornerWeight);
                }
            }
        });
        appCompatImageView.setClipToOutline(true);
    }

    public final void setPlayOrPauseBtn(OplusQsPlayPauseButton oplusQsPlayPauseButton) {
        this.playOrPauseBtn = oplusQsPlayPauseButton;
    }

    public final void setPreBtn(OplusLottieButton oplusLottieButton) {
        this.preBtn = oplusLottieButton;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        if (this.isEditMode) {
            return;
        }
        super.setPressed(z);
    }

    public void setSeekBarColor(ColorStateList colorStateList) {
    }

    public final void setSeekBarPlaceholderView(View view) {
        this.seekBarPlaceholderView = view;
    }

    public final void setSemanticButton(OplusLottieButton oplusLottieButton, int i, MediaAction mediaAction, MediaData mediaData) {
        stopLoading();
        int i2 = 0;
        if (oplusLottieButton != null) {
            oplusLottieButton.setVisibility(0);
        }
        if (oplusLottieButton != null) {
            oplusLottieButton.setImageResource(i);
        }
        if (mediaAction == null) {
            if (oplusLottieButton != null) {
                oplusLottieButton.setContentDescription(null);
            }
            if (oplusLottieButton != null) {
                oplusLottieButton.setEnabled(false);
                return;
            }
            return;
        }
        if (oplusLottieButton != null) {
            oplusLottieButton.setContentDescription(mediaAction.getContentDescription());
        }
        if (Intrinsics.areEqual(oplusLottieButton, this.playOrPauseBtn)) {
            if (oplusLottieButton != null) {
                oplusLottieButton.setEnabled(true);
            }
        } else if (oplusLottieButton != null) {
            oplusLottieButton.setEnabled(mediaAction.getAction() != null && mediaAction.getMediaActionEx().isStandardAction);
        }
        if (oplusLottieButton != null) {
            ViewOnClickListenerC22091 viewOnClickListenerC22091 = new ViewOnClickListenerC22091(i2);
            viewOnClickListenerC22091.$imageButton = oplusLottieButton;
            viewOnClickListenerC22091.this$0 = this;
            viewOnClickListenerC22091.$data = mediaData;
            viewOnClickListenerC22091.$mediaAction = mediaAction;
            VarHandle.storeStoreFence();
            oplusLottieButton.setOnClickListener(viewOnClickListenerC22091);
        }
        editModeChange(this.isEditMode);
    }

    public final void setText(TextView textView) {
        this.text = textView;
    }

    public final void setTitle(TextView textView) {
        this.title = textView;
    }

    public final void setVolumeSeekBarPlaceholderView(View view) {
        this.volumeSeekBarPlaceholderView = view;
    }

    public final void stopLoading() {
        this.handler.removeCallbacks(this.loadingRunnable);
        this.handler.removeCallbacks(this.stopLoadingRunnable);
        this.handler.post(this.stopLoadingRunnable);
    }

    public final void unBindMediaData() {
        this.pendingMediaData = null;
        Handler handler = this.bgHandler;
        OplusQsBaseMediaPanelView$loadingRunnable$1 oplusQsBaseMediaPanelView$loadingRunnable$1 = new OplusQsBaseMediaPanelView$loadingRunnable$1(10);
        oplusQsBaseMediaPanelView$loadingRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        handler.post(oplusQsBaseMediaPanelView$loadingRunnable$1);
    }

    public final void updateBgVisibility() {
        if (ViewTagUtils.getSepQSViewTag(this)) {
            if (!BaseQSResPool.globalThemeApplied() || this.isEditMode) {
                this.transitionDrawable.setTransitionAlpha(255);
            } else {
                this.transitionDrawable.setTransitionAlpha(0);
            }
        }
    }

    public void updateCapsuleLayout() {
    }

    public final void updateColor() {
        int color;
        int color2;
        AppCompatImageView appCompatImageView;
        setBtnColor();
        boolean zIsWallpaperBlurDisable = ScrimUtil.isWallpaperBlurDisable();
        boolean zIsNightMode = OplusDarkModeUtil.isNightMode(getContext());
        if (zIsWallpaperBlurDisable) {
            color = !zIsNightMode ? getContext().getColor(R.color.coui_color_primary_neutral) : getContext().getColor(R.color.qs_sep_media_view_inactive_color_default);
            color2 = color;
        } else if (QsColorUtil.isNeedDarkThemeColor(getContext(), this.isEditMode)) {
            color = getContext().getColor(R.color.qs_sep_media_view_inactive_color_default);
            color2 = getContext().getColor(R.color.qs_sep_media_view_inactive_color_default);
        } else if (!QsColorUtil.isGlobalThemeApplied(getContext())) {
            color = getContext().getColor(R.color.coui_color_primary_neutral);
            color2 = getContext().getColor(R.color.coui_color_primary_neutral);
        } else if (this.isEditMode) {
            color = getContext().getColor(R.color.status_bar_qs_sep_media_view_title_color_default);
            color2 = getContext().getColor(R.color.status_bar_qs_sep_media_view_hint_text_color_default);
        } else {
            color = getContext().getColor(R.color.status_bar_qs_highlight_tile_label_color);
            color2 = getContext().getColor(R.color.status_bar_qs_highlight_tile_label_color);
        }
        TextViewColorTarget textViewColorTarget = this.titleColorProperty;
        if (textViewColorTarget != null) {
            textViewColorTarget.set(color);
        }
        TextViewColorTarget textViewColorTarget2 = this.textColorProperty;
        if (textViewColorTarget2 != null) {
            textViewColorTarget2.set(color2);
        }
        TextViewColorTarget textViewColorTarget3 = this.defaultTipColorProperty;
        if (textViewColorTarget3 != null) {
            textViewColorTarget3.set(color2);
        }
        if (this.defaultCover && (appCompatImageView = this.coverImg) != null && appCompatImageView.getVisibility() == 0) {
            AppCompatImageView appCompatImageView2 = this.coverImg;
            if (appCompatImageView2 != null) {
                appCompatImageView2.setImageResource(R.drawable.ic_oplus_media_panel_cover_bg_base);
                appCompatImageView2.setImageTintList(ColorStateList.valueOf(getCoverBgTint()));
            }
            AppCompatImageView appCompatImageView3 = this.coverImgOverlay;
            if (appCompatImageView3 != null) {
                appCompatImageView3.setImageResource(R.drawable.ic_oplus_media_panel_cover_icon_base);
                appCompatImageView3.setImageTintList(ColorStateList.valueOf(getCoverIconTint()));
                appCompatImageView3.setVisibility(0);
            }
        }
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public final void updateCoverImgCornerRadius(float f, float f2) {
        if (f < 0.0f) {
            f = 0.0f;
        }
        this.coverCornerRadius = f;
        AppCompatImageView appCompatImageView = this.coverImg;
        if (appCompatImageView != null) {
            appCompatImageView.invalidateOutline();
        }
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public /* bridge */ /* synthetic */ void updateFinishExpand(String str) {
        super.updateFinishExpand(str);
    }

    public final void updateMediaOutputBtn(int i) {
        if (this.inAudioSharing) {
            ImageButton imageButton = this.mediaOutputBtn;
            if (imageButton != null) {
                imageButton.setImageResource(R.drawable.status_bar_qs_bt_device_switch_sharing);
            }
        } else if (i == 1) {
            ImageButton imageButton2 = this.mediaOutputBtn;
            if (imageButton2 != null) {
                imageButton2.setImageResource(getDeviceHeadphonesRes());
            }
        } else {
            ImageButton imageButton3 = this.mediaOutputBtn;
            if (i == 0) {
                if (imageButton3 != null) {
                    imageButton3.setImageResource(getDeviceWiredRes());
                }
            } else if (imageButton3 != null) {
                imageButton3.setImageResource(getDeviceSwitchRes());
            }
        }
        ImageButton imageButton4 = this.mediaOutputBtn;
        if (imageButton4 != null) {
            imageButton4.setEnabled(true);
        }
    }

    public final void updateMultiLightForCurrentTrack(MediaData mediaData) {
        if (this.isMiddleOrHighAnimLevel) {
            if (mediaData == null || mediaData.getArtwork() == null) {
                this.lastMultiLightTrackKey = null;
                this.transitionDrawable.clearLight(false);
                if (mediaData == null) {
                    OplusQsMediaCacheUtil.INSTANCE.clearCache();
                    return;
                }
                return;
            }
            Handler handler = this.bgHandler;
            OplusQsBaseMediaPanelView$handleDefaultClickListener$2$1 oplusQsBaseMediaPanelView$handleDefaultClickListener$2$1 = new OplusQsBaseMediaPanelView$handleDefaultClickListener$2$1(1);
            oplusQsBaseMediaPanelView$handleDefaultClickListener$2$1.$selectMediaData = mediaData;
            oplusQsBaseMediaPanelView$handleDefaultClickListener$2$1.this$0 = this;
            VarHandle.storeStoreFence();
            handler.post(oplusQsBaseMediaPanelView$handleDefaultClickListener$2$1);
        }
    }

    public final void updateResource$2() throws Resources.NotFoundException {
        if (((Boolean) ((OplusSeparateNotificationAndQSState) DependencyEx.sDependency.getDependency(OplusSeparateNotificationAndQSState.class)).getEnableSeparateNotificationAndQS().getValue()).booleanValue()) {
            return;
        }
        boolean z = false;
        boolean z2 = true;
        boolean z3 = OplusQSSmallSpaceController.Companion.isSmallSpace(((ViewGroup) this).mContext, false) && OplusQSDisplayModeUtils.isBigDisplayMode(((ViewGroup) this).mContext);
        QSFeatureOption.INSTANCE.getClass();
        int dimensionPixelSize = (z3 || (QSFeatureOption.isSupportVolumeSeekBar() && OplusQSDisplayModeUtils.isBigDisplayMode(((ViewGroup) this).mContext))) ? getResources().getDimensionPixelSize(R.dimen.oplus_qs_media_panel_action_margin_bottom_smallspace) : getResources().getDimensionPixelSize(R.dimen.oplus_qs_media_panel_action_margin_bottom);
        this.tmpConstrainSet.clone(this.mediaPanelLayout);
        OplusLottieButton oplusLottieButton = this.preBtn;
        if (oplusLottieButton != null) {
            ViewGroup.LayoutParams layoutParams = oplusLottieButton.getLayoutParams();
            ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 == null || ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin != dimensionPixelSize) {
                this.tmpConstrainSet.connect(oplusLottieButton.getId(), 4, 0, 4, dimensionPixelSize);
                z = true;
            }
        }
        OplusQsPlayPauseButton oplusQsPlayPauseButton = this.playOrPauseBtn;
        if (oplusQsPlayPauseButton != null) {
            ViewGroup.LayoutParams layoutParams3 = oplusQsPlayPauseButton.getLayoutParams();
            ConstraintLayout.LayoutParams layoutParams4 = layoutParams3 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams3 : null;
            if (layoutParams4 == null || ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin != dimensionPixelSize) {
                this.tmpConstrainSet.connect(oplusQsPlayPauseButton.getId(), 4, 0, 4, dimensionPixelSize);
                z = true;
            }
        }
        OplusLottieButton oplusLottieButton2 = this.nextBtn;
        if (oplusLottieButton2 != null) {
            ViewGroup.LayoutParams layoutParams5 = oplusLottieButton2.getLayoutParams();
            ConstraintLayout.LayoutParams layoutParams6 = layoutParams5 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams5 : null;
            if (layoutParams6 == null || ((ViewGroup.MarginLayoutParams) layoutParams6).bottomMargin != dimensionPixelSize) {
                this.tmpConstrainSet.connect(oplusLottieButton2.getId(), 4, 0, 4, dimensionPixelSize);
                z = true;
            }
        }
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.oplus_qs_media_panel_app_icon_margin_top);
        int dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.oplus_qs_media_panel_cover_size);
        AppCompatImageView appCompatImageView = this.coverImg;
        if (appCompatImageView != null) {
            ViewGroup.LayoutParams layoutParams7 = appCompatImageView.getLayoutParams();
            ConstraintLayout.LayoutParams layoutParams8 = layoutParams7 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams7 : null;
            if (layoutParams8 == null || ((ViewGroup.MarginLayoutParams) layoutParams8).topMargin != dimensionPixelSize2) {
                this.tmpConstrainSet.constrainWidth(appCompatImageView.getId(), dimensionPixelSize3);
                this.tmpConstrainSet.constrainHeight(appCompatImageView.getId(), dimensionPixelSize3);
                this.tmpConstrainSet.connect(appCompatImageView.getId(), 3, 0, 3, dimensionPixelSize2);
                z = true;
            }
        }
        int dimensionPixelSize4 = getResources().getDimensionPixelSize(R.dimen.oplus_media_output_switch_btn_margin_top);
        ImageButton imageButton = this.mediaOutputBtn;
        if (imageButton != null) {
            ViewGroup.LayoutParams layoutParams9 = imageButton.getLayoutParams();
            ConstraintLayout.LayoutParams layoutParams10 = layoutParams9 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams9 : null;
            if (layoutParams10 == null || ((ViewGroup.MarginLayoutParams) layoutParams10).topMargin != dimensionPixelSize4) {
                this.tmpConstrainSet.connect(imageButton.getId(), 3, 0, 3, dimensionPixelSize4);
            } else {
                z2 = z;
            }
            z = z2;
        }
        if (z) {
            this.tmpConstrainSet.applyTo(this.mediaPanelLayout);
        }
    }

    public final void updateSuperPowerList() {
        SuperPowerSaveRepositoryImpl.Companion.getClass();
        if (SuperPowerSaveRepositoryImpl.Companion.isSuperPowerSaveModel()) {
            Context context = ((ViewGroup) this).mContext;
            String stringForUser = Settings.System.getStringForUser(context != null ? context.getContentResolver() : null, "super_power_save_desktop_app_list", 0);
            if (stringForUser == null) {
                stringForUser = "";
            }
            this.superPowerListString = stringForUser;
        }
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getCoverImg() {
        return this.coverImg;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getDefaultTip() {
        return this.defaultTip;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getMediaOutputBtn() {
        return this.mediaOutputPlaceholderView;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getText() {
        return this.text;
    }

    @Override // com.android.systemui.animation.MediaViewProvider
    public View getTitle() {
        return this.title;
    }

    public OplusQsBaseMediaPanelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
    }

    public OplusQsBaseMediaPanelView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8, 0);
    }

    public /* synthetic */ OplusQsBaseMediaPanelView(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, 0);
    }

    public OplusQsBaseMediaPanelView(Context context) {
        this(context, null, 0, 14, 0);
    }
}
