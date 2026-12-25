package com.oplus.systemui.qs.media;

import android.app.PendingIntent;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.Icon;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Handler;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.media.MediaDataExtKt;
import com.android.systemui.media.NotificationMediaManager;
import com.android.systemui.media.controls.models.player.OplusMediaDataEx;
import com.android.systemui.media.controls.models.player.OplusMediaLyricData;
import com.android.systemui.media.controls.shared.model.MediaAction;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.shared.model.MediaDeviceData;
import com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel;
import com.android.systemui.media.dialog.MediaOutputDialogManager;
import com.android.systemui.plugins.qs.NullableObservableField;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.coui.appcompat.COUIMaterialStateManager;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.seekbar.COUIIntentSeekBar;
import com.oplus.graphics.OplusOutlineAdapter;
import com.oplus.systemui.blur.GaussBlurUtils;
import com.oplus.systemui.media.controls.ui.OplusMediaActions;
import com.oplus.systemui.notification.material.NotificationSpotLightEffectManager;
import com.oplus.systemui.qs.base.seek.OplusQsVolumeIconView;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.detail.OplusQSDetail;
import com.oplus.systemui.qs.media.OplusMediaViewPagerAdapter;
import com.oplus.systemui.qs.media.OplusMediaViewPagerAdapter$OplusMediaViewHolder$bindMediaView$1;
import com.oplus.systemui.qs.media.multilight.OplusMediaItemBackgroundDrawable;
import com.oplus.systemui.separate.OplusSeparateNotificationAndQSState;
import com.oplus.systemui.statusbar.observer.PowerSavingModeObserver;
import com.oplus.util.OplusContextUtil;
import com.oplus.util.OplusDarkModeUtil;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.blurability.drawable.AutoBlurDrawable;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.OplusQsSmoothRoundUtil;
import com.oplusos.systemui.common.util.OplusRoundParams;
import com.oplusos.systemui.common.util.ScrimUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusMediaViewPagerAdapter extends RecyclerView.Adapter {
    private static final String TAG = "OplusMediaViewPagerAdapter";
    public boolean coverClipDelegatedToMasterClip;
    public boolean enableStrokeLight;
    public boolean inAudioSharing;
    public final boolean isMiddleOrHighAnimLevel;
    public boolean isShowMediaOutput;
    public final boolean isSupportLightEffect;
    public final KeyguardStateController keyguardStateController;
    private final Runnable lightAvailabilityListener;
    private IClickListener mClickListener;
    private final Context mContext;
    public boolean mIsDestroyed;
    private List<MediaData> mMediaDataList;
    private List<OplusMediaViewHolder> mViewHolderList = new ArrayList();
    public final OplusSeparateNotificationAndQSState oplusSeparateNotificationAndQSState;
    public boolean photoClipForLaunchAnim;
    public int primaryColor80;
    private final CoroutineScope scope;
    private final SeekBarViewModel.Factory seekBarViewModelFactory;
    private final Lazy specialPackageNames$delegate;
    public boolean viewPagerScrolling;
    public static final Companion Companion = new Companion();
    private static final List<Double> TINE_LIST = CollectionsKt__CollectionsJVMKt.listOf(Double.valueOf(80.0d));

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
        public final float getPhotoCoverSmoothRadius(Context context) throws Resources.NotFoundException {
            float dimension = context.getResources().getDimension(R.dimen.media_panel_container_photo_radius);
            OplusRoundParams roundParams = OplusQsSmoothRoundUtil.getRoundParams(context, dimension);
            return roundParams != null ? roundParams.getRadius() : dimension;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface IClickListener {
        void onMediaOutputClick(View view);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class OplusMediaViewHolder extends RecyclerView.ViewHolder {
        public static final /* synthetic */ int $r8$clinit = 0;
        private SeekBarViewModel.AllowedProgressUpdateListener allowedProgressUpdateListener;
        private OplusOutlineAdapter appIconOplusOutlineAdapter;
        private Outline appIconOutlineLast;
        public float appIconOutlineRadius;
        public float appIconOutlineWeight;
        public float appIconSteadyOutlineRadius;
        public final float containerDesignCornerRadius;
        private final Lazy iconAlphaSpringAnimatorSets$delegate;
        private final Lazy iconAlphaSpringAnimatorSetsTwoToFive$delegate;
        private final Lazy iconHideAlphaSpringAnimatorSets$delegate;
        private final Lazy iconHideAlphaSpringAnimatorSetsTwoToFive$delegate;
        private final Lazy iconHideScaleSpringAnimatorSets$delegate;
        private final Lazy iconHideScaleSpringAnimatorSetsTwoToFive$delegate;
        private final Lazy iconScaleSpringAnimatorSets$delegate;
        private final Lazy iconScaleSpringAnimatorSetsTwoToFive$delegate;
        private ArrayList<ImageButton> imageButtonsFive;
        private ArrayList<ImageButton> imageButtonsTwo;
        public boolean isNewLayout;
        private final Lazy itemBackgroundDrawable$delegate;
        private OplusOutlineAdapter itemViewOplusOutlineAdapter;
        private Outline itemViewOutlineLast;
        public float itemViewOutlineRadius;
        public float itemViewOutlineWeight;
        private Boolean lastFromPreferNotificationActions;
        private Icon lastIcon;
        public int lastSize;
        private OplusOutlineAdapter lightOverlayOplusOutlineAdapter;
        private Outline lightOverlayOutlineLast;
        public float lightOverlayOutlineRadius;
        public float lightOverlayOutlineWeight;
        private FrameLayout mActionPlayOrPauseFrameLayout;
        private AppCompatImageView mAppIcon;
        private Pair<? extends Drawable, ? extends Drawable> mAppIconPair;
        private final Handler mBgHandler;
        private ImageButton mBtnAction1;
        private ImageButton mBtnAction2;
        private View mContainerView;
        private MediaController mController;
        private TextView mCurrentTime;
        private TextView mDefaultTip;
        private OplusDotProgressBar mDotLoading;
        private Handler mHandler;
        private Job mIconJob;
        private FrameLayout mLightOverlay;
        private final Runnable mLoadingRunnable;
        private ImageButton mLocalFavoriteButton;
        private ImageButton mLocalLyricBtn;
        private ViewGroup mMediaCoverLayout;
        private ImageButton mMediaOutputBtn;
        private ViewGroup mMediaOutputBtnContainer;
        private MediaOutputDialogManager mMediaOutputDialogFactory;
        private TextView mMediaOutputText;
        private final NullableObservableField<Unit> mMusicRouteChange;
        private final Mutex mMutex;
        private ImageButton mNextBtn;
        private OplusDotProgressBar mOplusDotActionAnimation;
        private FrameLayout mOplusMediaPanelContainerAction4;
        public boolean mPendingProgress;
        private ProgressiveBlurOverlay mPhotoBlurOverlay;
        private FrameLayout mPhotoBlurOverlayParent;
        private ImageView mPhotoCover;
        private ImageView mPhotoCoverOverlay;
        private ImageButton mPlayOrPauseBtn;
        private ImageButton mPreBtn;
        private COUIIntentSeekBar mSeekBar;
        private OplusQsSeekBarObserver mSeekBarObserver;
        private RelativeLayout mSeekBarPatent;
        public long mSeekBarProgressBlockUntilMs;
        private SeekBarViewModel mSeekBarViewModel;
        private SeekBarViewModel.ScrubbingChangeListener mSeekScrubbingChangeListener;
        private final Runnable mStopLoadingRunnable;
        private TextView mText;
        private TextView mTitle;
        private MediaSession.Token mToken;
        private TextView mTotalTime;
        private ImageView mVolumeMax;
        private ImageView mVolumeMin;
        private SeekBar mVolumeSeekBar;
        private VolumeSeekBarViewModel mVolumeSeekBarViewModel;
        private ConstraintLayout mediaButtonConstraintLayout;
        private List<View> mediaChildViews;
        private MediaData mediaData;
        public boolean needAnimation;
        private Drawable overLayStrokeBackground;
        public float photoCoverLaunchRadius;
        public float photoCoverLaunchWeight;
        private OplusOutlineAdapter photoCoverOplusOutlineAdapter;
        private Outline photoCoverOutlineLast;
        private final Runnable refreshPhotoCoverRunnable;
        private ViewBlurProxy viewBlurProxy;
        private RelativeLayout volumeSeekLayout;

        public static ScaleSpringAnimationHelper $r8$lambda$1SqqqkyzwfoD1F7XXNKfEGdJHYU(OplusMediaViewHolder oplusMediaViewHolder) {
            return new ScaleSpringAnimationHelper(oplusMediaViewHolder.imageButtonsFive, 0.0f, 0.2f);
        }

        public static Unit $r8$lambda$52WntmfoeczIlJdd0D49r2c3Qv8(OplusMediaViewHolder oplusMediaViewHolder) {
            ArrayList<ImageButton> arrayList = oplusMediaViewHolder.imageButtonsFive;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                ImageButton imageButton = arrayList.get(i);
                i++;
                ImageButton imageButton2 = imageButton;
                imageButton2.setAlpha(1.0f);
                imageButton2.setScaleX(1.0f);
                imageButton2.setScaleY(1.0f);
            }
            oplusMediaViewHolder.hideFiveButtonLayout();
            return Unit.INSTANCE;
        }

        public static AlphaSpringAnimatorHelper $r8$lambda$8f66dkJW3c4Z2afNUZy4jmegiMo(OplusMediaViewHolder oplusMediaViewHolder) {
            ArrayList<ImageButton> arrayList = oplusMediaViewHolder.imageButtonsFive;
            OplusMediaViewPagerAdapter$OplusMediaViewHolder$$ExternalSyntheticLambda0 oplusMediaViewPagerAdapter$OplusMediaViewHolder$$ExternalSyntheticLambda0 = new OplusMediaViewPagerAdapter$OplusMediaViewHolder$$ExternalSyntheticLambda0(2);
            oplusMediaViewPagerAdapter$OplusMediaViewHolder$$ExternalSyntheticLambda0.f$0 = oplusMediaViewHolder;
            VarHandle.storeStoreFence();
            return new AlphaSpringAnimatorHelper(arrayList, 0.0f, 0.2f, oplusMediaViewPagerAdapter$OplusMediaViewHolder$$ExternalSyntheticLambda0);
        }

        public static Unit $r8$lambda$J4ldsIYkvpUO778VDWYS503XgFE(OplusMediaViewHolder oplusMediaViewHolder) {
            ArrayList<ImageButton> arrayList = oplusMediaViewHolder.imageButtonsTwo;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                ImageButton imageButton = arrayList.get(i);
                i++;
                ImageButton imageButton2 = imageButton;
                imageButton2.setAlpha(1.0f);
                imageButton2.setScaleX(1.0f);
                imageButton2.setScaleY(1.0f);
            }
            ImageButton imageButton3 = oplusMediaViewHolder.mBtnAction1;
            if (imageButton3 != null) {
                imageButton3.setVisibility(8);
            }
            ImageButton imageButton4 = oplusMediaViewHolder.mBtnAction2;
            if (imageButton4 != null) {
                imageButton4.setVisibility(8);
            }
            FrameLayout frameLayout = oplusMediaViewHolder.mOplusMediaPanelContainerAction4;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            return Unit.INSTANCE;
        }

        public static ScaleSpringAnimationHelper $r8$lambda$Jw3zyl4SsuMiixI4c5HO5ySb4pU(OplusMediaViewHolder oplusMediaViewHolder) {
            return new ScaleSpringAnimationHelper(oplusMediaViewHolder.imageButtonsTwo, 0.0f, 0.2f);
        }

        public static AlphaSpringAnimatorHelper $r8$lambda$WUJ_iP2_E99j58JwDzsLnmjXCvs(OplusMediaViewHolder oplusMediaViewHolder) {
            return new AlphaSpringAnimatorHelper(oplusMediaViewHolder.imageButtonsTwo, 0.0f, 0.35f, new OplusMediaViewPagerAdapter$OplusMediaViewHolder$$ExternalSyntheticLambda10(0));
        }

        public static AlphaSpringAnimatorHelper $r8$lambda$aScBE25vwCSXW62qK8kQmvc_kT8(OplusMediaViewHolder oplusMediaViewHolder) {
            ArrayList<ImageButton> arrayList = oplusMediaViewHolder.imageButtonsTwo;
            OplusMediaViewPagerAdapter$OplusMediaViewHolder$$ExternalSyntheticLambda0 oplusMediaViewPagerAdapter$OplusMediaViewHolder$$ExternalSyntheticLambda0 = new OplusMediaViewPagerAdapter$OplusMediaViewHolder$$ExternalSyntheticLambda0(1);
            oplusMediaViewPagerAdapter$OplusMediaViewHolder$$ExternalSyntheticLambda0.f$0 = oplusMediaViewHolder;
            VarHandle.storeStoreFence();
            return new AlphaSpringAnimatorHelper(arrayList, 0.0f, 0.2f, oplusMediaViewPagerAdapter$OplusMediaViewHolder$$ExternalSyntheticLambda0);
        }

        public static ScaleSpringAnimationHelper $r8$lambda$isBO3hIHhpDmNnZaF4sNrQ8aI5g(OplusMediaViewHolder oplusMediaViewHolder) {
            return new ScaleSpringAnimationHelper(oplusMediaViewHolder.imageButtonsTwo, 0.0f, 0.35f);
        }

        public static AlphaSpringAnimatorHelper $r8$lambda$o6GMZ3eo8_Dvzy4LH5sEdwXuptg(OplusMediaViewHolder oplusMediaViewHolder) {
            return new AlphaSpringAnimatorHelper(oplusMediaViewHolder.imageButtonsFive, 0.0f, 0.35f, new OplusMediaViewPagerAdapter$OplusMediaViewHolder$$ExternalSyntheticLambda10(1));
        }

        public static ScaleSpringAnimationHelper $r8$lambda$wgN7q9PBgj0QIY97TLNhsIoxrxU(OplusMediaViewHolder oplusMediaViewHolder) {
            return new ScaleSpringAnimationHelper(oplusMediaViewHolder.imageButtonsFive, 0.0f, 0.35f);
        }

        /* JADX WARN: Removed duplicated region for block: B:39:0x01e3  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x023b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public OplusMediaViewHolder(android.view.View r15) throws android.content.res.Resources.NotFoundException {
            /*
                Method dump skipped, instructions count: 1417
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.media.OplusMediaViewPagerAdapter.OplusMediaViewHolder.<init>(com.oplus.systemui.qs.media.OplusMediaViewPagerAdapter, android.view.View):void");
        }

        public static final void access$applyItemBackgroundLightParams(OplusMediaViewHolder oplusMediaViewHolder) {
            OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = OplusMediaViewPagerAdapter.this;
            if (oplusMediaViewPagerAdapter.enableStrokeLight && oplusMediaViewPagerAdapter.isSupportLightEffect) {
                OplusMediaItemBackgroundDrawable itemBackgroundDrawable = oplusMediaViewHolder.getItemBackgroundDrawable();
                if (itemBackgroundDrawable != null) {
                    itemBackgroundDrawable.applyShadowAndOutlineLight(oplusMediaViewPagerAdapter.primaryColor80);
                    return;
                }
                return;
            }
            OplusMediaItemBackgroundDrawable itemBackgroundDrawable2 = oplusMediaViewHolder.getItemBackgroundDrawable();
            if (itemBackgroundDrawable2 != null) {
                itemBackgroundDrawable2.clearLight();
            }
        }

        public static final void access$dismissMediaDetailForAppLaunch(OplusMediaViewHolder oplusMediaViewHolder) {
            OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = OplusMediaViewPagerAdapter.this;
            IClickListener iClickListener = oplusMediaViewPagerAdapter.mClickListener;
            if (iClickListener == null) {
                return;
            }
            KeyguardStateController keyguardStateController = oplusMediaViewPagerAdapter.keyguardStateController;
            int i = 1;
            if (!((KeyguardStateControllerImpl) keyguardStateController).mShowing || keyguardStateController.isUnlocked()) {
                ((OplusQsMediaDetailPanelDialog) iClickListener).onCancelClick(true);
                return;
            }
            OplusNotificationLogger.logMediaPanel(OplusMediaViewPagerAdapter.TAG, "dismissMediaDetailForAppLaunch delay for keyguard");
            Handler handler = oplusMediaViewHolder.mHandler;
            OplusMediaViewPagerAdapter$lightAvailabilityListener$1 oplusMediaViewPagerAdapter$lightAvailabilityListener$1 = new OplusMediaViewPagerAdapter$lightAvailabilityListener$1(i);
            oplusMediaViewPagerAdapter$lightAvailabilityListener$1.this$0 = iClickListener;
            VarHandle.storeStoreFence();
            handler.post(oplusMediaViewPagerAdapter$lightAvailabilityListener$1);
        }

        /* JADX WARN: Removed duplicated region for block: B:40:0x00bd  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00d1  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x00d8 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static final java.lang.Object access$getAppIcon(com.oplus.systemui.qs.media.OplusMediaViewPagerAdapter.OplusMediaViewHolder r7, java.lang.String r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
            /*
                Method dump skipped, instructions count: 217
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.media.OplusMediaViewPagerAdapter.OplusMediaViewHolder.access$getAppIcon(com.oplus.systemui.qs.media.OplusMediaViewPagerAdapter$OplusMediaViewHolder, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
        }

        public static final void access$handleIconException(OplusMediaViewHolder oplusMediaViewHolder) {
            Handler handler = oplusMediaViewHolder.mHandler;
            OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = OplusMediaViewPagerAdapter.this;
            OplusMediaViewPagerAdapter$OplusMediaViewHolder$bindMediaView$1.AnonymousClass1 anonymousClass1 = new OplusMediaViewPagerAdapter$OplusMediaViewHolder$bindMediaView$1.AnonymousClass1(1);
            anonymousClass1.$mQsMediaData = oplusMediaViewPagerAdapter;
            anonymousClass1.this$0 = oplusMediaViewHolder;
            VarHandle.storeStoreFence();
            handler.post(anonymousClass1);
        }

        /* JADX WARN: Removed duplicated region for block: B:48:0x00f4  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0100  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x010c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static final void access$performMediaActionClick(com.oplus.systemui.qs.media.OplusMediaViewPagerAdapter.OplusMediaViewHolder r7, android.widget.ImageButton r8, com.android.systemui.media.controls.shared.model.MediaAction r9, com.android.systemui.media.controls.shared.model.MediaData r10, com.oplus.systemui.media.controls.ui.OplusMediaActions r11, boolean r12) {
            /*
                Method dump skipped, instructions count: 349
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.media.OplusMediaViewPagerAdapter.OplusMediaViewHolder.access$performMediaActionClick(com.oplus.systemui.qs.media.OplusMediaViewPagerAdapter$OplusMediaViewHolder, android.widget.ImageButton, com.android.systemui.media.controls.shared.model.MediaAction, com.android.systemui.media.controls.shared.model.MediaData, com.oplus.systemui.media.controls.ui.OplusMediaActions, boolean):void");
        }

        private final AlphaSpringAnimatorHelper getIconAlphaSpringAnimatorSets() {
            return (AlphaSpringAnimatorHelper) this.iconAlphaSpringAnimatorSets$delegate.getValue();
        }

        private final AlphaSpringAnimatorHelper getIconAlphaSpringAnimatorSetsTwoToFive() {
            return (AlphaSpringAnimatorHelper) this.iconAlphaSpringAnimatorSetsTwoToFive$delegate.getValue();
        }

        private final AlphaSpringAnimatorHelper getIconHideAlphaSpringAnimatorSets() {
            return (AlphaSpringAnimatorHelper) this.iconHideAlphaSpringAnimatorSets$delegate.getValue();
        }

        private final AlphaSpringAnimatorHelper getIconHideAlphaSpringAnimatorSetsTwoToFive() {
            return (AlphaSpringAnimatorHelper) this.iconHideAlphaSpringAnimatorSetsTwoToFive$delegate.getValue();
        }

        private final ScaleSpringAnimationHelper getIconHideScaleSpringAnimatorSets() {
            return (ScaleSpringAnimationHelper) this.iconHideScaleSpringAnimatorSets$delegate.getValue();
        }

        private final ScaleSpringAnimationHelper getIconHideScaleSpringAnimatorSetsTwoToFive() {
            return (ScaleSpringAnimationHelper) this.iconHideScaleSpringAnimatorSetsTwoToFive$delegate.getValue();
        }

        private final ScaleSpringAnimationHelper getIconScaleSpringAnimatorSets() {
            return (ScaleSpringAnimationHelper) this.iconScaleSpringAnimatorSets$delegate.getValue();
        }

        private final ScaleSpringAnimationHelper getIconScaleSpringAnimatorSetsTwoToFive() {
            return (ScaleSpringAnimationHelper) this.iconScaleSpringAnimatorSetsTwoToFive$delegate.getValue();
        }

        private final OplusMediaItemBackgroundDrawable getItemBackgroundDrawable() {
            return (OplusMediaItemBackgroundDrawable) this.itemBackgroundDrawable$delegate.getValue();
        }

        public static void resetNoPlayState(ImageButton imageButton, int i, boolean z) {
            if (imageButton != null) {
                imageButton.clearColorFilter();
            }
            if (imageButton != null) {
                imageButton.setImageResource(i);
            }
            if (imageButton != null) {
                imageButton.setContentDescription(null);
            }
            if (!z || imageButton == null) {
                return;
            }
            imageButton.setEnabled(false);
        }

        private final void setPhotoCoverIcon(Icon icon) {
            ImageView imageView = this.mPhotoCover;
            if (imageView != null) {
                imageView.setImageIcon(icon);
            }
            ImageView imageView2 = this.mPhotoCover;
            if (imageView2 != null) {
                imageView2.setImageTintList(null);
            }
            ImageView imageView3 = this.mPhotoCoverOverlay;
            if (imageView3 != null) {
                imageView3.setImageDrawable(null);
            }
            ImageView imageView4 = this.mPhotoCoverOverlay;
            if (imageView4 != null) {
                imageView4.setImageTintList(null);
            }
            ImageView imageView5 = this.mPhotoCoverOverlay;
            if (imageView5 != null) {
                imageView5.setVisibility(8);
            }
        }

        public static void setTintList(ImageView imageView, ColorStateList colorStateList) {
            if (imageView != null) {
                imageView.clearColorFilter();
            }
            if (imageView != null) {
                imageView.setImageTintList(colorStateList);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void applyActionImage(android.widget.ImageButton r6, com.android.systemui.media.controls.shared.model.MediaAction r7, com.oplus.systemui.media.controls.ui.OplusMediaActions r8) throws android.content.res.Resources.NotFoundException {
            /*
                Method dump skipped, instructions count: 387
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.media.OplusMediaViewPagerAdapter.OplusMediaViewHolder.applyActionImage(android.widget.ImageButton, com.android.systemui.media.controls.shared.model.MediaAction, com.oplus.systemui.media.controls.ui.OplusMediaActions):void");
        }

        public final void applyPhotoCoverLaunchOutline() {
            ViewGroup viewGroup = this.mMediaCoverLayout;
            if (viewGroup == null) {
                return;
            }
            Companion companion = OplusMediaViewPagerAdapter.Companion;
            final OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = OplusMediaViewPagerAdapter.this;
            float dimension = oplusMediaViewPagerAdapter.isLandscape$2() ? this.itemView.getContext().getResources().getDimension(R.dimen.media_panel_container_photo_radius) : this.containerDesignCornerRadius;
            OplusRoundParams roundParams = OplusQsSmoothRoundUtil.getRoundParams(this.itemView.getContext(), dimension);
            if (roundParams != null) {
                dimension = roundParams.getRadius();
            }
            this.photoCoverLaunchRadius = dimension;
            this.photoCoverLaunchWeight = roundParams != null ? roundParams.getWeight() : 3.0f;
            viewGroup.setClipChildren(true);
            viewGroup.setOutlineProvider(new ViewOutlineProvider() { // from class: com.oplus.systemui.qs.media.OplusMediaViewPagerAdapter$OplusMediaViewHolder$applyPhotoCoverLaunchOutline$1
                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View view, Outline outline) {
                    if (this.this$0.photoCoverOplusOutlineAdapter == null || !Intrinsics.areEqual(this.this$0.photoCoverOutlineLast, outline)) {
                        this.this$0.photoCoverOutlineLast = outline;
                        this.this$0.photoCoverOplusOutlineAdapter = new OplusOutlineAdapter(outline, 1);
                    }
                    OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter2 = oplusMediaViewPagerAdapter;
                    OplusMediaViewPagerAdapter.Companion companion2 = OplusMediaViewPagerAdapter.Companion;
                    int height = oplusMediaViewPagerAdapter2.isLandscape$2() ? view.getHeight() : view.getHeight() + ((int) this.this$0.photoCoverLaunchRadius);
                    OplusOutlineAdapter oplusOutlineAdapter = this.this$0.photoCoverOplusOutlineAdapter;
                    if (oplusOutlineAdapter != null) {
                        int width = view.getWidth();
                        OplusMediaViewPagerAdapter.OplusMediaViewHolder oplusMediaViewHolder = this.this$0;
                        oplusOutlineAdapter.setSmoothRoundRect(0, 0, width, height, oplusMediaViewHolder.photoCoverLaunchRadius, oplusMediaViewHolder.photoCoverLaunchWeight);
                    }
                }
            });
            viewGroup.setClipToOutline(true);
            viewGroup.invalidateOutline();
        }

        public final void applyPhotoCoverLayoutClip() throws Resources.NotFoundException {
            ViewGroup viewGroup = this.mMediaCoverLayout;
            if (viewGroup == null) {
                return;
            }
            Context context = this.itemView.getContext();
            final float radius = this.containerDesignCornerRadius;
            OplusRoundParams roundParams = OplusQsSmoothRoundUtil.getRoundParams(context, radius);
            if (roundParams != null) {
                radius = roundParams.getRadius();
            }
            final float dimension = this.itemView.getContext().getResources().getDimension(R.dimen.media_panel_container_photo_radius);
            OplusRoundParams roundParams2 = OplusQsSmoothRoundUtil.getRoundParams(this.itemView.getContext(), dimension);
            if (roundParams2 != null) {
                dimension = roundParams2.getRadius();
            }
            final float weight = roundParams2 != null ? roundParams2.getWeight() : 3.0f;
            ImageView imageView = this.mPhotoCover;
            if (imageView != null) {
                imageView.setClipToOutline(false);
            }
            ImageView imageView2 = this.mPhotoCover;
            if (imageView2 != null) {
                imageView2.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
            }
            viewGroup.setClipChildren(true);
            if (dimension >= radius) {
                viewGroup.setClipToOutline(false);
                viewGroup.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
            } else {
                viewGroup.setOutlineProvider(new ViewOutlineProvider() { // from class: com.oplus.systemui.qs.media.OplusMediaViewPagerAdapter$OplusMediaViewHolder$applyPhotoCoverLayoutClip$1
                    @Override // android.view.ViewOutlineProvider
                    public final void getOutline(View view, Outline outline) {
                        float f = dimension;
                        int i = f >= radius ? (int) f : 0;
                        if (this.photoCoverOplusOutlineAdapter == null || !Intrinsics.areEqual(this.photoCoverOutlineLast, outline)) {
                            this.photoCoverOutlineLast = outline;
                            this.photoCoverOplusOutlineAdapter = new OplusOutlineAdapter(outline, 1);
                        }
                        OplusOutlineAdapter oplusOutlineAdapter = this.photoCoverOplusOutlineAdapter;
                        if (oplusOutlineAdapter != null) {
                            oplusOutlineAdapter.setSmoothRoundRect(0, 0, view.getWidth(), view.getHeight() + i, dimension, weight);
                        }
                    }
                });
                viewGroup.setClipToOutline(true);
                viewGroup.invalidateOutline();
            }
        }

        public final void applySteadyContainerOutlineRadius() {
            Pair pairResolveContainerOutlineParams = resolveContainerOutlineParams();
            float fFloatValue = ((Number) pairResolveContainerOutlineParams.component1()).floatValue();
            float fFloatValue2 = ((Number) pairResolveContainerOutlineParams.component2()).floatValue();
            this.itemViewOutlineRadius = fFloatValue;
            this.itemViewOutlineWeight = fFloatValue2;
            this.lightOverlayOutlineRadius = fFloatValue;
            this.lightOverlayOutlineWeight = fFloatValue2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:197:0x0429  */
        /* JADX WARN: Type inference failed for: r16v0 */
        /* JADX WARN: Type inference failed for: r16v1, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r16v2 */
        /* JADX WARN: Type inference failed for: r16v3 */
        /* JADX WARN: Type inference failed for: r16v4 */
        /* JADX WARN: Type inference failed for: r16v5 */
        /* JADX WARN: Type inference failed for: r1v99, types: [android.widget.ImageButton] */
        /* JADX WARN: Type inference failed for: r2v81 */
        /* JADX WARN: Type inference failed for: r2v82 */
        /* JADX WARN: Type inference failed for: r2v91 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void bind(com.android.systemui.media.controls.shared.model.MediaData r20) throws android.content.res.Resources.NotFoundException {
            /*
                Method dump skipped, instructions count: 1313
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.media.OplusMediaViewPagerAdapter.OplusMediaViewHolder.bind(com.android.systemui.media.controls.shared.model.MediaData):void");
        }

        public final void bindDevice$1(MediaData mediaData) {
            CharSequence string;
            Drawable icon;
            if (mediaData == null) {
                ViewGroup viewGroup = this.mMediaOutputBtnContainer;
                if (viewGroup != null) {
                    viewGroup.setVisibility(4);
                    return;
                }
                return;
            }
            MediaDeviceData device = mediaData.getDevice();
            float f = ((device == null || device.getEnabled()) && !mediaData.getResumption()) ? 1.0f : 0.38f;
            ImageButton imageButton = this.mMediaOutputBtn;
            if (imageButton != null) {
                imageButton.setAlpha(f);
            }
            OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = OplusMediaViewPagerAdapter.this;
            if (device == null || (string = device.getName()) == null) {
                string = oplusMediaViewPagerAdapter.mContext.getString(R.string.media_seamless_other_device);
            }
            if (device == null || (icon = device.getIconWithoutTheme()) == null) {
                icon = device != null ? device.getIcon() : null;
            }
            ImageButton imageButton2 = this.mMediaOutputBtn;
            if (icon != null) {
                if (imageButton2 != null) {
                    imageButton2.setImageDrawable(icon);
                }
            } else if (imageButton2 != null) {
                imageButton2.setImageResource(R.drawable.status_bar_qs_bt_device_switch_no_theme);
            }
            ImageButton imageButton3 = this.mMediaOutputBtn;
            if (imageButton3 != null) {
                imageButton3.clearColorFilter();
            }
            int i = 0;
            boolean zIsMediaIconNeedUseLightColor = QsColorUtil.isMediaIconNeedUseLightColor(oplusMediaViewPagerAdapter.mContext, false);
            ImageButton imageButton4 = this.mMediaOutputBtn;
            if (zIsMediaIconNeedUseLightColor) {
                if (imageButton4 != null) {
                    imageButton4.setColorFilter(QsColorUtil.BRIGHTNESS_ICON_BG_LIGHT_COLOR, PorterDuff.Mode.SRC_IN);
                }
            } else if (imageButton4 != null) {
                imageButton4.setColorFilter(oplusMediaViewPagerAdapter.mContext.getColor(R.color.selected_device_tint), PorterDuff.Mode.SRC_IN);
            }
            ViewGroup viewGroup2 = this.mMediaOutputBtnContainer;
            if (viewGroup2 != null) {
                viewGroup2.setContentDescription(string);
            }
            ViewGroup viewGroup3 = this.mMediaOutputBtnContainer;
            if (viewGroup3 != null) {
                OplusMediaViewPagerAdapter$OplusMediaViewHolder$bindDevice$1 oplusMediaViewPagerAdapter$OplusMediaViewHolder$bindDevice$1 = new OplusMediaViewPagerAdapter$OplusMediaViewHolder$bindDevice$1(i);
                oplusMediaViewPagerAdapter$OplusMediaViewHolder$bindDevice$1.this$0 = oplusMediaViewPagerAdapter;
                oplusMediaViewPagerAdapter$OplusMediaViewHolder$bindDevice$1.this$1 = this;
                oplusMediaViewPagerAdapter$OplusMediaViewHolder$bindDevice$1.$data = mediaData;
                VarHandle.storeStoreFence();
                viewGroup3.setOnClickListener(oplusMediaViewPagerAdapter$OplusMediaViewHolder$bindDevice$1);
            }
        }

        public final void bindMediaIcon(MediaData mediaData) {
            if (mediaData == null) {
                AppCompatImageView appCompatImageView = this.mAppIcon;
                if (appCompatImageView != null) {
                    appCompatImageView.setVisibility(8);
                }
                setDefaultPhotoCover();
                setDefaultCoverIcon();
                return;
            }
            this.mHandler.removeCallbacks(this.refreshPhotoCoverRunnable);
            AppCompatImageView appCompatImageView2 = this.mAppIcon;
            if (appCompatImageView2 != null) {
                appCompatImageView2.clearColorFilter();
            }
            if (mediaData.getResumption()) {
                AppCompatImageView appCompatImageView3 = this.mAppIcon;
                if (appCompatImageView3 != null) {
                    appCompatImageView3.setVisibility(8);
                }
            } else {
                Job job = this.mIconJob;
                if (job != null) {
                    Job.Key key = Job.Key;
                    job.cancel(null);
                }
                OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = OplusMediaViewPagerAdapter.this;
                this.mIconJob = BuildersKt.launch$default(oplusMediaViewPagerAdapter.scope, null, null, new OplusMediaViewPagerAdapter$OplusMediaViewHolder$bindMediaIcon$1(this, mediaData, oplusMediaViewPagerAdapter, null), 3);
            }
            if (mediaData.getArtwork() != null && mediaData.getToken() != null) {
                setPhotoCoverIcon(mediaData.getArtwork());
                return;
            }
            ImageView imageView = this.mPhotoCover;
            if ((imageView != null ? imageView.getDrawable() : null) != null) {
                this.mHandler.postDelayed(this.refreshPhotoCoverRunnable, 200L);
            } else {
                setDefaultPhotoCover();
                setDefaultCoverIcon();
            }
        }

        public final void bindMediaProgress() {
            PlaybackState playbackState;
            if (this.mController != null) {
                SeekBarViewModel seekBarViewModel = this.mSeekBarViewModel;
                int i = 1;
                if ((seekBarViewModel != null && !seekBarViewModel.isAllowedProgressUpdate) || SystemClock.uptimeMillis() < this.mSeekBarProgressBlockUntilMs) {
                    this.mPendingProgress = true;
                    return;
                }
                this.mPendingProgress = false;
                MediaController mediaController = this.mController;
                if (mediaController == null || (playbackState = mediaController.getPlaybackState()) == null || playbackState.getState() != 3) {
                    COUIIntentSeekBar cOUIIntentSeekBar = this.mSeekBar;
                    if (cOUIIntentSeekBar != null) {
                        cOUIIntentSeekBar.setPlaybackState(com.coui.appcompat.seekbar.PlaybackState.PAUSED);
                    }
                } else {
                    COUIIntentSeekBar cOUIIntentSeekBar2 = this.mSeekBar;
                    if (cOUIIntentSeekBar2 != null) {
                        cOUIIntentSeekBar2.setPlaybackState(com.coui.appcompat.seekbar.PlaybackState.PLAYING);
                    }
                }
                OplusNotificationLogger.logMediaPanel(OplusMediaViewPagerAdapter.TAG, "bindMediaProgress via ViewModel, controller=" + this.mController);
                SeekBarViewModel seekBarViewModel2 = this.mSeekBarViewModel;
                if (seekBarViewModel2 != null) {
                    seekBarViewModel2.setListening(true);
                }
                Executor executor = (Executor) Dependency.sDependency.getDependencyInner(Dependency.BACKGROUND_EXECUTOR);
                OplusMediaViewPagerAdapter$OplusMediaViewHolder$mLoadingRunnable$1 oplusMediaViewPagerAdapter$OplusMediaViewHolder$mLoadingRunnable$1 = new OplusMediaViewPagerAdapter$OplusMediaViewHolder$mLoadingRunnable$1(i);
                oplusMediaViewPagerAdapter$OplusMediaViewHolder$mLoadingRunnable$1.this$0 = this;
                VarHandle.storeStoreFence();
                executor.execute(oplusMediaViewPagerAdapter$OplusMediaViewHolder$mLoadingRunnable$1);
            }
        }

        public final void bindPhotoClickEvent(MediaData mediaData) {
            PendingIntent clickIntent = mediaData != null ? mediaData.getClickIntent() : null;
            OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = OplusMediaViewPagerAdapter.this;
            if (clickIntent != null) {
                OplusNotificationLogger.logMediaPanel(OplusMediaViewPagerAdapter.TAG, "bindPhotoByClickIntent");
                ViewGroup viewGroup = this.mMediaCoverLayout;
                if (viewGroup != null) {
                    OplusMediaViewPagerAdapter$OplusMediaViewHolder$bindDevice$1 oplusMediaViewPagerAdapter$OplusMediaViewHolder$bindDevice$1 = new OplusMediaViewPagerAdapter$OplusMediaViewHolder$bindDevice$1(2);
                    oplusMediaViewPagerAdapter$OplusMediaViewHolder$bindDevice$1.this$1 = this;
                    oplusMediaViewPagerAdapter$OplusMediaViewHolder$bindDevice$1.$data = clickIntent;
                    oplusMediaViewPagerAdapter$OplusMediaViewHolder$bindDevice$1.this$0 = oplusMediaViewPagerAdapter;
                    VarHandle.storeStoreFence();
                    viewGroup.setOnClickListener(oplusMediaViewPagerAdapter$OplusMediaViewHolder$bindDevice$1);
                    return;
                }
                return;
            }
            OplusNotificationLogger.logMediaPanel(OplusMediaViewPagerAdapter.TAG, "bindPhotoByIntent");
            if ((mediaData != null ? mediaData.getPackageName() : null) == null) {
                OplusNotificationLogger.logMediaPanel(OplusMediaViewPagerAdapter.TAG, "bindPhotoByIntent packageName is null");
                return;
            }
            ViewGroup viewGroup2 = this.mMediaCoverLayout;
            if (viewGroup2 != null) {
                OplusMediaViewPagerAdapter$OplusMediaViewHolder$bindDevice$1 oplusMediaViewPagerAdapter$OplusMediaViewHolder$bindDevice$12 = new OplusMediaViewPagerAdapter$OplusMediaViewHolder$bindDevice$1(1);
                oplusMediaViewPagerAdapter$OplusMediaViewHolder$bindDevice$12.this$0 = oplusMediaViewPagerAdapter;
                oplusMediaViewPagerAdapter$OplusMediaViewHolder$bindDevice$12.$data = mediaData;
                oplusMediaViewPagerAdapter$OplusMediaViewHolder$bindDevice$12.this$1 = this;
                VarHandle.storeStoreFence();
                viewGroup2.setOnClickListener(oplusMediaViewPagerAdapter$OplusMediaViewHolder$bindDevice$12);
            }
        }

        public final void cancelActionLayoutAnimations() {
            getIconAlphaSpringAnimatorSets().cancelAnimation();
            getIconHideAlphaSpringAnimatorSets().cancelAnimation();
            getIconScaleSpringAnimatorSets().cancelAnimation();
            getIconHideScaleSpringAnimatorSets().cancelAnimation();
            getIconAlphaSpringAnimatorSetsTwoToFive().cancelAnimation();
            getIconHideAlphaSpringAnimatorSetsTwoToFive().cancelAnimation();
            getIconScaleSpringAnimatorSetsTwoToFive().cancelAnimation();
            getIconHideScaleSpringAnimatorSetsTwoToFive().cancelAnimation();
        }

        public final void clearContainerBackgroundSelfDrawnCornersIfOutlineClipped() {
            if (this.mContainerView.getBackground() instanceof AutoBlurDrawable) {
                return;
            }
            Drawable background = this.mContainerView.getBackground();
            GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
            if (gradientDrawable == null || gradientDrawable.getCornerRadius() == 0.0f) {
                return;
            }
            gradientDrawable.setCornerRadius(0.0f);
            gradientDrawable.invalidateSelf();
        }

        public final void clearPhotoCoverLaunchOutlineClip() {
            ImageView imageView = this.mPhotoCover;
            if (imageView != null) {
                imageView.setClipToOutline(false);
            }
            ImageView imageView2 = this.mPhotoCover;
            if (imageView2 != null) {
                imageView2.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
            }
            ViewGroup viewGroup = this.mMediaCoverLayout;
            if (viewGroup != null) {
                viewGroup.setClipToOutline(false);
            }
            ViewGroup viewGroup2 = this.mMediaCoverLayout;
            if (viewGroup2 != null) {
                viewGroup2.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
            }
        }

        public final void ensureItemViewOutlineProvider() {
            this.itemView.setOutlineProvider(new OplusMediaViewPagerAdapter$OplusMediaViewHolder$applyAppIconOutlineProvider$1(this, 1));
            this.itemView.setClipToOutline(true);
        }

        public final SeekBarViewModel.AllowedProgressUpdateListener getAllowedProgressUpdateListener() {
            return this.allowedProgressUpdateListener;
        }

        public final FrameLayout getMActionPlayOrPauseFrameLayout() {
            return this.mActionPlayOrPauseFrameLayout;
        }

        public final AppCompatImageView getMAppIcon() {
            return this.mAppIcon;
        }

        public final Handler getMBgHandler() {
            return this.mBgHandler;
        }

        public final ImageButton getMBtnAction1() {
            return this.mBtnAction1;
        }

        public final ImageButton getMBtnAction2() {
            return this.mBtnAction2;
        }

        public final View getMContainerView() {
            return this.mContainerView;
        }

        public final MediaController getMController() {
            return this.mController;
        }

        public final TextView getMCurrentTime() {
            return this.mCurrentTime;
        }

        public final TextView getMDefaultTip() {
            return this.mDefaultTip;
        }

        public final OplusDotProgressBar getMDotLoading() {
            return this.mDotLoading;
        }

        public final Handler getMHandler() {
            return this.mHandler;
        }

        public final FrameLayout getMLightOverlay() {
            return this.mLightOverlay;
        }

        public final Runnable getMLoadingRunnable() {
            return this.mLoadingRunnable;
        }

        public final ImageButton getMLocalFavoriteButton() {
            return this.mLocalFavoriteButton;
        }

        public final ImageButton getMLocalLyricBtn() {
            return this.mLocalLyricBtn;
        }

        public final ViewGroup getMMediaCoverLayout() {
            return this.mMediaCoverLayout;
        }

        public final ImageButton getMMediaOutputBtn() {
            return this.mMediaOutputBtn;
        }

        public final ViewGroup getMMediaOutputBtnContainer() {
            return this.mMediaOutputBtnContainer;
        }

        public final TextView getMMediaOutputText() {
            return this.mMediaOutputText;
        }

        public final NullableObservableField<Unit> getMMusicRouteChange() {
            return this.mMusicRouteChange;
        }

        public final ImageButton getMNextBtn() {
            return this.mNextBtn;
        }

        public final OplusDotProgressBar getMOplusDotActionAnimation() {
            return this.mOplusDotActionAnimation;
        }

        public final FrameLayout getMOplusMediaPanelContainerAction4() {
            return this.mOplusMediaPanelContainerAction4;
        }

        public final boolean getMPendingProgress() {
            return this.mPendingProgress;
        }

        public final ProgressiveBlurOverlay getMPhotoBlurOverlay() {
            return this.mPhotoBlurOverlay;
        }

        public final FrameLayout getMPhotoBlurOverlayParent() {
            return this.mPhotoBlurOverlayParent;
        }

        public final ImageView getMPhotoCover() {
            return this.mPhotoCover;
        }

        public final ImageView getMPhotoCoverOverlay() {
            return this.mPhotoCoverOverlay;
        }

        public final ImageButton getMPlayOrPauseBtn() {
            return this.mPlayOrPauseBtn;
        }

        public final ImageButton getMPreBtn() {
            return this.mPreBtn;
        }

        public final COUIIntentSeekBar getMSeekBar() {
            return this.mSeekBar;
        }

        public final OplusQsSeekBarObserver getMSeekBarObserver() {
            return this.mSeekBarObserver;
        }

        public final RelativeLayout getMSeekBarPatent() {
            return this.mSeekBarPatent;
        }

        public final SeekBarViewModel getMSeekBarViewModel() {
            return this.mSeekBarViewModel;
        }

        public final SeekBarViewModel.ScrubbingChangeListener getMSeekScrubbingChangeListener() {
            return this.mSeekScrubbingChangeListener;
        }

        public final Runnable getMStopLoadingRunnable() {
            return this.mStopLoadingRunnable;
        }

        public final TextView getMText() {
            return this.mText;
        }

        public final TextView getMTitle() {
            return this.mTitle;
        }

        public final MediaSession.Token getMToken() {
            return this.mToken;
        }

        public final TextView getMTotalTime() {
            return this.mTotalTime;
        }

        public final ImageView getMVolumeMax() {
            return this.mVolumeMax;
        }

        public final ImageView getMVolumeMin() {
            return this.mVolumeMin;
        }

        public final SeekBar getMVolumeSeekBar() {
            return this.mVolumeSeekBar;
        }

        public final VolumeSeekBarViewModel getMVolumeSeekBarViewModel() {
            return this.mVolumeSeekBarViewModel;
        }

        public final ConstraintLayout getMediaButtonConstraintLayout() {
            return this.mediaButtonConstraintLayout;
        }

        public final List<View> getMediaChildViews() {
            return this.mediaChildViews;
        }

        public final MediaData getMediaData() {
            return this.mediaData;
        }

        public final Runnable getRefreshPhotoCoverRunnable() {
            return this.refreshPhotoCoverRunnable;
        }

        public final ViewBlurProxy getViewBlurProxy() {
            return this.viewBlurProxy;
        }

        public final RelativeLayout getVolumeSeekLayout() {
            return this.volumeSeekLayout;
        }

        public final void hideAnimation() {
            int i = 0;
            if (this.lastSize > 2) {
                AlphaSpringAnimatorHelper iconHideAlphaSpringAnimatorSets = getIconHideAlphaSpringAnimatorSets();
                iconHideAlphaSpringAnimatorSets.setStartValue(1.0f);
                iconHideAlphaSpringAnimatorSets.animateTo(0.0f);
                ArrayList<ImageButton> arrayList = this.imageButtonsTwo;
                int size = arrayList.size();
                while (i < size) {
                    ImageButton imageButton = arrayList.get(i);
                    i++;
                    imageButton.setAlpha(0.0f);
                }
                ScaleSpringAnimationHelper iconHideScaleSpringAnimatorSets = getIconHideScaleSpringAnimatorSets();
                iconHideScaleSpringAnimatorSets.setStartValue(1.0f);
                iconHideScaleSpringAnimatorSets.animateTo(0.6f);
                return;
            }
            AlphaSpringAnimatorHelper iconHideAlphaSpringAnimatorSetsTwoToFive = getIconHideAlphaSpringAnimatorSetsTwoToFive();
            iconHideAlphaSpringAnimatorSetsTwoToFive.setStartValue(1.0f);
            iconHideAlphaSpringAnimatorSetsTwoToFive.animateTo(0.0f);
            ArrayList<ImageButton> arrayList2 = this.imageButtonsFive;
            int size2 = arrayList2.size();
            while (i < size2) {
                ImageButton imageButton2 = arrayList2.get(i);
                i++;
                imageButton2.setAlpha(0.0f);
            }
            ScaleSpringAnimationHelper iconHideScaleSpringAnimatorSetsTwoToFive = getIconHideScaleSpringAnimatorSetsTwoToFive();
            iconHideScaleSpringAnimatorSetsTwoToFive.setStartValue(1.0f);
            iconHideScaleSpringAnimatorSetsTwoToFive.animateTo(0.6f);
        }

        public final void hideFiveButtonLayout() {
            ImageButton imageButton = this.mLocalFavoriteButton;
            if (imageButton != null) {
                imageButton.setVisibility(8);
            }
            ImageButton imageButton2 = this.mLocalLyricBtn;
            if (imageButton2 != null) {
                imageButton2.setVisibility(8);
            }
            ImageButton imageButton3 = this.mPreBtn;
            if (imageButton3 != null) {
                imageButton3.setVisibility(8);
            }
            ImageButton imageButton4 = this.mNextBtn;
            if (imageButton4 != null) {
                imageButton4.setVisibility(8);
            }
            FrameLayout frameLayout = this.mActionPlayOrPauseFrameLayout;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
        }

        public final void initContainerLaunchOutlineRadius() {
            this.itemView.setClipToOutline(false);
            this.itemView.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
            FrameLayout frameLayout = this.mLightOverlay;
            if (frameLayout != null) {
                frameLayout.setOutlineProvider(null);
            }
            FrameLayout frameLayout2 = this.mLightOverlay;
            if (frameLayout2 != null) {
                frameLayout2.setClipToOutline(false);
            }
            clearContainerBackgroundSelfDrawnCornersIfOutlineClipped();
        }

        public final void invalidatePhotoCoverOutline() {
            ViewGroup viewGroup = this.mMediaCoverLayout;
            if (viewGroup != null) {
                viewGroup.invalidateOutline();
            }
            ViewGroup viewGroup2 = this.mMediaCoverLayout;
            if (viewGroup2 != null) {
                viewGroup2.invalidate();
            }
            ImageView imageView = this.mPhotoCover;
            if (imageView != null) {
                imageView.invalidate();
            }
        }

        public final void markSeekBarUserInteraction() {
            this.mSeekBarProgressBlockUntilMs = SystemClock.uptimeMillis() + 1000;
            OplusQsSeekBarObserver oplusQsSeekBarObserver = this.mSeekBarObserver;
            if (oplusQsSeekBarObserver != null) {
                oplusQsSeekBarObserver.lastUserSeekUptimeMs = SystemClock.uptimeMillis();
            }
        }

        public final void onDestroy() {
            SeekBarViewModel seekBarViewModel = this.mSeekBarViewModel;
            if (seekBarViewModel != null) {
                seekBarViewModel.onDestroy();
            }
            ImageButton imageButton = this.mMediaOutputBtn;
            if (imageButton != null) {
                imageButton.setImageDrawable(null);
            }
            ImageView imageView = this.mPhotoCover;
            if (imageView != null) {
                imageView.setImageDrawable(null);
            }
            ImageView imageView2 = this.mPhotoCover;
            if (imageView2 != null) {
                imageView2.setImageTintList(null);
            }
            ImageView imageView3 = this.mPhotoCoverOverlay;
            if (imageView3 != null) {
                imageView3.setImageDrawable(null);
            }
            ImageView imageView4 = this.mPhotoCoverOverlay;
            if (imageView4 != null) {
                imageView4.setImageTintList(null);
            }
            ImageView imageView5 = this.mPhotoCoverOverlay;
            if (imageView5 != null) {
                imageView5.setVisibility(8);
            }
            AppCompatImageView appCompatImageView = this.mAppIcon;
            if (appCompatImageView != null) {
                appCompatImageView.setImageDrawable(null);
            }
            ImageButton imageButton2 = this.mPreBtn;
            if (imageButton2 != null) {
                imageButton2.setOnClickListener(null);
            }
            ImageButton imageButton3 = this.mPreBtn;
            if (imageButton3 != null) {
                imageButton3.setImageDrawable(null);
            }
            ImageButton imageButton4 = this.mPlayOrPauseBtn;
            if (imageButton4 != null) {
                imageButton4.setOnClickListener(null);
            }
            ImageButton imageButton5 = this.mPlayOrPauseBtn;
            if (imageButton5 != null) {
                imageButton5.setImageDrawable(null);
            }
            ImageButton imageButton6 = this.mNextBtn;
            if (imageButton6 != null) {
                imageButton6.setOnClickListener(null);
            }
            ImageButton imageButton7 = this.mNextBtn;
            if (imageButton7 != null) {
                imageButton7.setImageDrawable(null);
            }
            ImageButton imageButton8 = this.mLocalFavoriteButton;
            if (imageButton8 != null) {
                imageButton8.setOnClickListener(null);
            }
            ImageButton imageButton9 = this.mLocalFavoriteButton;
            if (imageButton9 != null) {
                imageButton9.setImageDrawable(null);
            }
            ImageButton imageButton10 = this.mLocalLyricBtn;
            if (imageButton10 != null) {
                imageButton10.setOnClickListener(null);
            }
            ImageButton imageButton11 = this.mLocalLyricBtn;
            if (imageButton11 != null) {
                imageButton11.setImageDrawable(null);
            }
            ViewGroup viewGroup = this.mMediaCoverLayout;
            if (viewGroup != null) {
                viewGroup.setOnClickListener(null);
            }
            ViewGroup viewGroup2 = this.mMediaOutputBtnContainer;
            if (viewGroup2 != null) {
                viewGroup2.setOnClickListener(null);
            }
            ImageButton imageButton12 = this.mPlayOrPauseBtn;
            if (imageButton12 != null) {
                imageButton12.setVisibility(0);
            }
            this.mPreBtn = null;
            this.mPlayOrPauseBtn = null;
            this.mNextBtn = null;
            this.mBtnAction1 = null;
            this.mBtnAction2 = null;
            cancelActionLayoutAnimations();
            this.imageButtonsFive.clear();
            this.imageButtonsTwo.clear();
            OplusDotProgressBar oplusDotProgressBar = this.mDotLoading;
            if (oplusDotProgressBar != null) {
                oplusDotProgressBar.setVisibility(4);
            }
            OplusDotProgressBar oplusDotProgressBar2 = this.mOplusDotActionAnimation;
            if (oplusDotProgressBar2 != null) {
                oplusDotProgressBar2.setVisibility(4);
            }
            VolumeSeekBarViewModel volumeSeekBarViewModel = this.mVolumeSeekBarViewModel;
            if (volumeSeekBarViewModel != null) {
                volumeSeekBarViewModel.onViewDetached();
            }
            Companion companion = OplusMediaViewPagerAdapter.Companion;
            OplusMediaViewPagerAdapter.this.getClass();
            OplusMediaViewPagerAdapter.releaseHolderObserver(this);
            Job job = this.mIconJob;
            if (job != null) {
                Job.Key key = Job.Key;
                job.cancel(null);
            }
            this.mIconJob = null;
            this.mAppIconPair = null;
            this.itemView.setAccessibilityDelegate(null);
            this.itemView.setLayoutParams(new RecyclerView.LayoutParams(-1, -1));
            ViewParent parent = this.itemView.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.itemView);
            }
            this.mHandler.removeCallbacks(this.refreshPhotoCoverRunnable);
            this.mediaChildViews.clear();
            this.mContainerView.setBackground(null);
            FrameLayout frameLayout = this.mLightOverlay;
            if (frameLayout != null) {
                frameLayout.setBackground(null);
            }
            this.mLightOverlay = null;
            this.overLayStrokeBackground = null;
            this.lastIcon = null;
            OplusNotificationLogger.logMediaPanel(OplusMediaViewPagerAdapter.TAG, "stopClikAnim stopPhysicsMove");
            COUIIntentSeekBar cOUIIntentSeekBar = this.mSeekBar;
            if (cOUIIntentSeekBar != null) {
                cOUIIntentSeekBar.stopClikAnim();
            }
            COUIIntentSeekBar cOUIIntentSeekBar2 = this.mSeekBar;
            if (cOUIIntentSeekBar2 != null) {
                cOUIIntentSeekBar2.stopPhysicsMove();
            }
            this.itemViewOplusOutlineAdapter = null;
            this.itemViewOutlineLast = null;
            this.photoCoverOplusOutlineAdapter = null;
            this.photoCoverOutlineLast = null;
            this.lightOverlayOplusOutlineAdapter = null;
            this.lightOverlayOutlineLast = null;
        }

        public final void refreshItemMultiLightBackground() {
            MediaData mediaData = this.mediaData;
            MediaSession.Token token = mediaData != null ? mediaData.getToken() : null;
            OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = OplusMediaViewPagerAdapter.this;
            if (token != null) {
                Handler handler = this.mBgHandler;
                OplusMediaViewPagerAdapter$OplusMediaViewHolder$bindMediaView$1.AnonymousClass1 anonymousClass1 = new OplusMediaViewPagerAdapter$OplusMediaViewHolder$bindMediaView$1.AnonymousClass1(2);
                anonymousClass1.$mQsMediaData = oplusMediaViewPagerAdapter;
                anonymousClass1.this$0 = this;
                VarHandle.storeStoreFence();
                handler.post(anonymousClass1);
                return;
            }
            boolean zIsNightMode = OplusDarkModeUtil.isNightMode(oplusMediaViewPagerAdapter.mContext);
            OplusNotificationLogger.logMediaPanel(OplusMediaViewPagerAdapter.TAG, "applyDefaultItemBackgroundLightParams, nightMode=" + zIsNightMode);
            if (oplusMediaViewPagerAdapter.enableStrokeLight && oplusMediaViewPagerAdapter.isSupportLightEffect) {
                OplusMediaItemBackgroundDrawable itemBackgroundDrawable = getItemBackgroundDrawable();
                if (itemBackgroundDrawable != null) {
                    itemBackgroundDrawable.applyDefaultShadowAndOutlineLight(zIsNightMode);
                }
            } else {
                OplusMediaItemBackgroundDrawable itemBackgroundDrawable2 = getItemBackgroundDrawable();
                if (itemBackgroundDrawable2 != null) {
                    itemBackgroundDrawable2.clearLight();
                }
            }
            updateSeekBarColor();
        }

        public final void resetAppIconOutlineRadius() {
            this.appIconOutlineRadius = this.appIconSteadyOutlineRadius;
            AppCompatImageView appCompatImageView = this.mAppIcon;
            if (appCompatImageView != null) {
                appCompatImageView.invalidateOutline();
            }
        }

        public final Pair resolveContainerOutlineParams() {
            Context context = this.itemView.getContext();
            float radius = this.containerDesignCornerRadius;
            OplusRoundParams roundParams = OplusQsSmoothRoundUtil.getRoundParams(context, radius);
            if (roundParams != null) {
                radius = roundParams.getRadius();
            }
            return TuplesKt.to(Float.valueOf(radius), Float.valueOf(roundParams != null ? roundParams.getWeight() : 3.0f));
        }

        public final void restoreContainerOutlineRadius() {
            applySteadyContainerOutlineRadius();
            ensureItemViewOutlineProvider();
            FrameLayout frameLayout = this.mLightOverlay;
            if (frameLayout != null) {
                frameLayout.setOutlineProvider(new OplusMediaViewPagerAdapter$OplusMediaViewHolder$applyAppIconOutlineProvider$1(this, 2));
            }
            FrameLayout frameLayout2 = this.mLightOverlay;
            if (frameLayout2 != null) {
                frameLayout2.setClipToOutline(true);
            }
            FrameLayout frameLayout3 = this.mLightOverlay;
            if (frameLayout3 != null) {
                frameLayout3.invalidateOutline();
            }
            restoreLightOverlayDrawableCorner();
            clearContainerBackgroundSelfDrawnCornersIfOutlineClipped();
            this.itemView.invalidateOutline();
        }

        public final void restoreLightOverlayDrawableCorner() {
            if (OplusMediaViewPagerAdapter.this.isMiddleOrHighAnimLevel) {
                Pair pairResolveContainerOutlineParams = resolveContainerOutlineParams();
                float fFloatValue = ((Number) pairResolveContainerOutlineParams.component1()).floatValue();
                float fFloatValue2 = ((Number) pairResolveContainerOutlineParams.component2()).floatValue();
                OplusMediaItemBackgroundDrawable itemBackgroundDrawable = getItemBackgroundDrawable();
                if (itemBackgroundDrawable != null) {
                    itemBackgroundDrawable.setCornerParams(fFloatValue, fFloatValue2);
                }
            }
        }

        public final void setAllowedProgressUpdateListener(SeekBarViewModel.AllowedProgressUpdateListener allowedProgressUpdateListener) {
            this.allowedProgressUpdateListener = allowedProgressUpdateListener;
        }

        public final void setAppIconOutlineProvider() throws Resources.NotFoundException {
            AppCompatImageView appCompatImageView = this.mAppIcon;
            if (appCompatImageView == null) {
                return;
            }
            float dimension = this.itemView.getContext().getResources().getDimension(R.dimen.oplus_media_app_icon_radius);
            OplusRoundParams roundParams = OplusQsSmoothRoundUtil.getRoundParams(this.itemView.getContext(), dimension);
            if (roundParams != null) {
                dimension = roundParams.getRadius();
            }
            this.appIconSteadyOutlineRadius = dimension;
            this.appIconOutlineRadius = dimension;
            this.appIconOutlineWeight = roundParams != null ? roundParams.getWeight() : 3.0f;
            appCompatImageView.setElevation(0.0f);
            appCompatImageView.setOutlineProvider(new OplusMediaViewPagerAdapter$OplusMediaViewHolder$applyAppIconOutlineProvider$1(this, 0));
            appCompatImageView.setClipToOutline(true);
        }

        public final void setDefaultCoverIcon() {
            ImageView imageView = this.mPhotoCoverOverlay;
            if (imageView != null) {
                OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = OplusMediaViewPagerAdapter.this;
                imageView.setImageResource(oplusMediaViewPagerAdapter.getDefaultCoverIconRes());
                imageView.setImageTintList(ColorStateList.valueOf(oplusMediaViewPagerAdapter.getDefaultIconTint()));
                imageView.setVisibility(0);
            }
        }

        public final void setDefaultPhotoCover() {
            ImageView imageView = this.mPhotoCover;
            if (imageView != null) {
                OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = OplusMediaViewPagerAdapter.this;
                imageView.setImageResource(oplusMediaViewPagerAdapter.getDefaultPhotoDrawable());
                imageView.setImageTintList(ColorStateList.valueOf(oplusMediaViewPagerAdapter.getDefaultPhotoTint()));
            }
            ImageView imageView2 = this.mPhotoCoverOverlay;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
        }

        public final void setFixedSlotSemanticButton(ImageButton imageButton, MediaAction mediaAction, MediaData mediaData, OplusMediaActions oplusMediaActions) throws Resources.NotFoundException {
            Integer numValueOf;
            this.mHandler.removeCallbacks(this.mLoadingRunnable);
            this.mHandler.removeCallbacks(this.mStopLoadingRunnable);
            if (mediaAction != null) {
                applyActionImage(imageButton, mediaAction, oplusMediaActions);
                if (imageButton != null) {
                    imageButton.setVisibility(0);
                }
            } else {
                if (Intrinsics.areEqual(imageButton, this.mPreBtn)) {
                    numValueOf = Integer.valueOf(R.drawable.qs_media_container_action_pre);
                } else if (Intrinsics.areEqual(imageButton, this.mPlayOrPauseBtn)) {
                    PlaybackState state = mediaData.getMediaDataEx().getState();
                    Integer numValueOf2 = state != null ? Integer.valueOf(state.getState()) : null;
                    numValueOf = Integer.valueOf((Intrinsics.areEqual(mediaData.isPlaying(), Boolean.TRUE) || (numValueOf2 != null && NotificationMediaManager.CONNECTING_MEDIA_STATES.contains(numValueOf2) && NotificationMediaManager.isPlayingState(mediaData.getMediaDataEx().getPreState()))) ? R.drawable.qs_media_container_action_pause : R.drawable.qs_media_container_action_play);
                } else {
                    numValueOf = Intrinsics.areEqual(imageButton, this.mNextBtn) ? Integer.valueOf(R.drawable.qs_media_container_action_after) : null;
                }
                if (numValueOf != null) {
                    if (imageButton != null) {
                        imageButton.setImageResource(numValueOf.intValue());
                    }
                    if (imageButton != null) {
                        imageButton.setVisibility(0);
                    }
                } else if (imageButton != null) {
                    imageButton.setVisibility(4);
                }
            }
            boolean z = this.needAnimation;
            if (mediaAction != null) {
                if (!z && imageButton != null) {
                    imageButton.setAlpha(1.0f);
                }
                int i = 1;
                if (imageButton != null) {
                    imageButton.setEnabled(true);
                }
                if (imageButton != null) {
                    OplusMediaViewPagerAdapter$OplusMediaViewHolder$setSemanticButton$1 oplusMediaViewPagerAdapter$OplusMediaViewHolder$setSemanticButton$1 = new OplusMediaViewPagerAdapter$OplusMediaViewHolder$setSemanticButton$1(i);
                    oplusMediaViewPagerAdapter$OplusMediaViewHolder$setSemanticButton$1.this$0 = this;
                    oplusMediaViewPagerAdapter$OplusMediaViewHolder$setSemanticButton$1.$imageButton = imageButton;
                    oplusMediaViewPagerAdapter$OplusMediaViewHolder$setSemanticButton$1.$mediaAction = mediaAction;
                    oplusMediaViewPagerAdapter$OplusMediaViewHolder$setSemanticButton$1.$data = mediaData;
                    oplusMediaViewPagerAdapter$OplusMediaViewHolder$setSemanticButton$1.$oplusMediaActions = oplusMediaActions;
                    VarHandle.storeStoreFence();
                    imageButton.setOnClickListener(oplusMediaViewPagerAdapter$OplusMediaViewHolder$setSemanticButton$1);
                }
            } else {
                if (!z && imageButton != null) {
                    imageButton.setAlpha(0.15f);
                }
                if (imageButton != null) {
                    imageButton.setEnabled(false);
                }
            }
            if (imageButton != null) {
                imageButton.setContentDescription(null);
            }
        }

        public final void setLayoutVisibility(List list, boolean z) {
            if (list.size() > 4) {
                OplusDotProgressBar oplusDotProgressBar = this.mOplusDotActionAnimation;
                if (oplusDotProgressBar != null) {
                    oplusDotProgressBar.stopAnimation();
                }
                if (!this.needAnimation) {
                    ImageButton imageButton = this.mBtnAction2;
                    if (imageButton != null) {
                        imageButton.setVisibility(8);
                    }
                    FrameLayout frameLayout = this.mOplusMediaPanelContainerAction4;
                    if (frameLayout != null) {
                        frameLayout.setVisibility(8);
                    }
                }
                showFixedPlaybackActions();
                return;
            }
            if (list.size() == 3) {
                OplusDotProgressBar oplusDotProgressBar2 = this.mOplusDotActionAnimation;
                if (oplusDotProgressBar2 != null) {
                    oplusDotProgressBar2.stopAnimation();
                }
                if (!this.needAnimation) {
                    ImageButton imageButton2 = this.mBtnAction2;
                    if (imageButton2 != null) {
                        imageButton2.setVisibility(8);
                    }
                    FrameLayout frameLayout2 = this.mOplusMediaPanelContainerAction4;
                    if (frameLayout2 != null) {
                        frameLayout2.setVisibility(8);
                    }
                }
                showFixedPlaybackActions();
                ImageButton imageButton3 = this.mLocalFavoriteButton;
                if (imageButton3 != null) {
                    imageButton3.setVisibility(4);
                }
                ImageButton imageButton4 = this.mLocalLyricBtn;
                if (imageButton4 != null) {
                    imageButton4.setVisibility(4);
                    return;
                }
                return;
            }
            if (list.size() != 4) {
                if (list.isEmpty()) {
                    return;
                }
                OplusDotProgressBar oplusDotProgressBar3 = this.mDotLoading;
                if (oplusDotProgressBar3 != null) {
                    oplusDotProgressBar3.stopAnimation();
                }
                if (!this.needAnimation) {
                    hideFiveButtonLayout();
                }
                FrameLayout frameLayout3 = this.mOplusMediaPanelContainerAction4;
                if (frameLayout3 != null) {
                    frameLayout3.setVisibility(0);
                }
                ImageButton imageButton5 = this.mBtnAction1;
                if (imageButton5 != null) {
                    imageButton5.setVisibility(8);
                }
                ImageButton imageButton6 = this.mBtnAction2;
                if (imageButton6 != null) {
                    imageButton6.setVisibility(8);
                    return;
                }
                return;
            }
            OplusDotProgressBar oplusDotProgressBar4 = this.mOplusDotActionAnimation;
            if (oplusDotProgressBar4 != null) {
                oplusDotProgressBar4.stopAnimation();
            }
            if (!this.needAnimation) {
                ImageButton imageButton7 = this.mBtnAction2;
                if (imageButton7 != null) {
                    imageButton7.setVisibility(8);
                }
                FrameLayout frameLayout4 = this.mOplusMediaPanelContainerAction4;
                if (frameLayout4 != null) {
                    frameLayout4.setVisibility(8);
                }
            }
            showFixedPlaybackActions();
            if (z) {
                ImageButton imageButton8 = this.mLocalLyricBtn;
                if (imageButton8 != null) {
                    imageButton8.setVisibility(0);
                }
                ImageButton imageButton9 = this.mLocalFavoriteButton;
                if (imageButton9 != null) {
                    imageButton9.setVisibility(4);
                    return;
                }
                return;
            }
            ImageButton imageButton10 = this.mLocalFavoriteButton;
            if (imageButton10 != null) {
                imageButton10.setVisibility(0);
            }
            ImageButton imageButton11 = this.mLocalLyricBtn;
            if (imageButton11 != null) {
                imageButton11.setVisibility(4);
            }
        }

        public final void setMActionPlayOrPauseFrameLayout(FrameLayout frameLayout) {
            this.mActionPlayOrPauseFrameLayout = frameLayout;
        }

        public final void setMAppIcon(AppCompatImageView appCompatImageView) {
            this.mAppIcon = appCompatImageView;
        }

        public final void setMBtnAction1(ImageButton imageButton) {
            this.mBtnAction1 = imageButton;
        }

        public final void setMBtnAction2(ImageButton imageButton) {
            this.mBtnAction2 = imageButton;
        }

        public final void setMContainerView(View view) {
            this.mContainerView = view;
        }

        public final void setMController(MediaController mediaController) {
            this.mController = mediaController;
        }

        public final void setMCurrentTime(TextView textView) {
            this.mCurrentTime = textView;
        }

        public final void setMDefaultTip(TextView textView) {
            this.mDefaultTip = textView;
        }

        public final void setMDotLoading(OplusDotProgressBar oplusDotProgressBar) {
            this.mDotLoading = oplusDotProgressBar;
        }

        public final void setMHandler(Handler handler) {
            this.mHandler = handler;
        }

        public final void setMLightOverlay(FrameLayout frameLayout) {
            this.mLightOverlay = frameLayout;
        }

        public final void setMLocalFavoriteButton(ImageButton imageButton) {
            this.mLocalFavoriteButton = imageButton;
        }

        public final void setMLocalLyricBtn(ImageButton imageButton) {
            this.mLocalLyricBtn = imageButton;
        }

        public final void setMMediaCoverLayout(ViewGroup viewGroup) {
            this.mMediaCoverLayout = viewGroup;
        }

        public final void setMMediaOutputBtn(ImageButton imageButton) {
            this.mMediaOutputBtn = imageButton;
        }

        public final void setMMediaOutputBtnContainer(ViewGroup viewGroup) {
            this.mMediaOutputBtnContainer = viewGroup;
        }

        public final void setMMediaOutputText(TextView textView) {
            this.mMediaOutputText = textView;
        }

        public final void setMNextBtn(ImageButton imageButton) {
            this.mNextBtn = imageButton;
        }

        public final void setMOplusDotActionAnimation(OplusDotProgressBar oplusDotProgressBar) {
            this.mOplusDotActionAnimation = oplusDotProgressBar;
        }

        public final void setMOplusMediaPanelContainerAction4(FrameLayout frameLayout) {
            this.mOplusMediaPanelContainerAction4 = frameLayout;
        }

        public final void setMPendingProgress(boolean z) {
            this.mPendingProgress = z;
        }

        public final void setMPhotoBlurOverlay(ProgressiveBlurOverlay progressiveBlurOverlay) {
            this.mPhotoBlurOverlay = progressiveBlurOverlay;
        }

        public final void setMPhotoBlurOverlayParent(FrameLayout frameLayout) {
            this.mPhotoBlurOverlayParent = frameLayout;
        }

        public final void setMPhotoCover(ImageView imageView) {
            this.mPhotoCover = imageView;
        }

        public final void setMPhotoCoverOverlay(ImageView imageView) {
            this.mPhotoCoverOverlay = imageView;
        }

        public final void setMPlayOrPauseBtn(ImageButton imageButton) {
            this.mPlayOrPauseBtn = imageButton;
        }

        public final void setMPreBtn(ImageButton imageButton) {
            this.mPreBtn = imageButton;
        }

        public final void setMSeekBar(COUIIntentSeekBar cOUIIntentSeekBar) {
            this.mSeekBar = cOUIIntentSeekBar;
        }

        public final void setMSeekBarObserver(OplusQsSeekBarObserver oplusQsSeekBarObserver) {
            this.mSeekBarObserver = oplusQsSeekBarObserver;
        }

        public final void setMSeekBarPatent(RelativeLayout relativeLayout) {
            this.mSeekBarPatent = relativeLayout;
        }

        public final void setMSeekBarViewModel(SeekBarViewModel seekBarViewModel) {
            this.mSeekBarViewModel = seekBarViewModel;
        }

        public final void setMSeekScrubbingChangeListener(SeekBarViewModel.ScrubbingChangeListener scrubbingChangeListener) {
            this.mSeekScrubbingChangeListener = scrubbingChangeListener;
        }

        public final void setMText(TextView textView) {
            this.mText = textView;
        }

        public final void setMTitle(TextView textView) {
            this.mTitle = textView;
        }

        public final void setMToken(MediaSession.Token token) {
            this.mToken = token;
        }

        public final void setMTotalTime(TextView textView) {
            this.mTotalTime = textView;
        }

        public final void setMVolumeMax(ImageView imageView) {
            this.mVolumeMax = imageView;
        }

        public final void setMVolumeMin(ImageView imageView) {
            this.mVolumeMin = imageView;
        }

        public final void setMVolumeSeekBar(SeekBar seekBar) {
            this.mVolumeSeekBar = seekBar;
        }

        public final void setMVolumeSeekBarViewModel(VolumeSeekBarViewModel volumeSeekBarViewModel) {
            this.mVolumeSeekBarViewModel = volumeSeekBarViewModel;
        }

        public final void setMediaButtonConstraintLayout(ConstraintLayout constraintLayout) {
            this.mediaButtonConstraintLayout = constraintLayout;
        }

        public final void setMediaChildViews(List<View> list) {
            this.mediaChildViews = list;
        }

        public final void setMediaData(MediaData mediaData) {
            this.mediaData = mediaData;
        }

        public final void setNewLayout(boolean z) {
            this.isNewLayout = z;
        }

        public final void setSemanticButton(ImageButton imageButton, MediaAction mediaAction, MediaData mediaData, OplusMediaActions oplusMediaActions, boolean z) throws Resources.NotFoundException {
            int i = 0;
            if (mediaAction == null) {
                if (imageButton != null) {
                    imageButton.setContentDescription(null);
                }
                if (imageButton != null) {
                    imageButton.setEnabled(false);
                    return;
                }
                return;
            }
            if (!this.needAnimation && imageButton != null) {
                imageButton.setAlpha(1.0f);
            }
            this.isNewLayout = z;
            if (Intrinsics.areEqual(imageButton, this.mPlayOrPauseBtn) || Intrinsics.areEqual(imageButton, this.mBtnAction1)) {
                this.mHandler.removeCallbacks(this.mLoadingRunnable);
                this.mHandler.removeCallbacks(this.mStopLoadingRunnable);
                this.mStopLoadingRunnable.run();
            }
            applyActionImage(imageButton, mediaAction, oplusMediaActions);
            if (imageButton != null) {
                imageButton.setVisibility(0);
            }
            if (imageButton != null) {
                imageButton.setContentDescription(mediaAction.getContentDescription());
            }
            if (imageButton != null) {
                imageButton.setEnabled(mediaAction.getAction() != null);
            }
            if (imageButton != null) {
                OplusMediaViewPagerAdapter$OplusMediaViewHolder$setSemanticButton$1 oplusMediaViewPagerAdapter$OplusMediaViewHolder$setSemanticButton$1 = new OplusMediaViewPagerAdapter$OplusMediaViewHolder$setSemanticButton$1(i);
                oplusMediaViewPagerAdapter$OplusMediaViewHolder$setSemanticButton$1.$imageButton = imageButton;
                oplusMediaViewPagerAdapter$OplusMediaViewHolder$setSemanticButton$1.this$0 = this;
                oplusMediaViewPagerAdapter$OplusMediaViewHolder$setSemanticButton$1.$mediaAction = mediaAction;
                oplusMediaViewPagerAdapter$OplusMediaViewHolder$setSemanticButton$1.$oplusMediaActions = oplusMediaActions;
                oplusMediaViewPagerAdapter$OplusMediaViewHolder$setSemanticButton$1.$data = mediaData;
                VarHandle.storeStoreFence();
                imageButton.setOnClickListener(oplusMediaViewPagerAdapter$OplusMediaViewHolder$setSemanticButton$1);
            }
        }

        public final void setViewBlurProxy(ViewBlurProxy viewBlurProxy) {
            this.viewBlurProxy = viewBlurProxy;
        }

        public final void setVolumeSeekLayout(RelativeLayout relativeLayout) {
            this.volumeSeekLayout = relativeLayout;
        }

        public final void showAnimation() {
            if (this.lastSize > 2) {
                AlphaSpringAnimatorHelper iconAlphaSpringAnimatorSets = getIconAlphaSpringAnimatorSets();
                iconAlphaSpringAnimatorSets.setStartValue(0.0f);
                iconAlphaSpringAnimatorSets.animateTo(1.0f);
                ScaleSpringAnimationHelper iconScaleSpringAnimatorSets = getIconScaleSpringAnimatorSets();
                iconScaleSpringAnimatorSets.setStartValue(0.6f);
                iconScaleSpringAnimatorSets.animateTo(1.0f);
                return;
            }
            AlphaSpringAnimatorHelper iconAlphaSpringAnimatorSetsTwoToFive = getIconAlphaSpringAnimatorSetsTwoToFive();
            iconAlphaSpringAnimatorSetsTwoToFive.setStartValue(0.0f);
            iconAlphaSpringAnimatorSetsTwoToFive.animateTo(1.0f);
            ScaleSpringAnimationHelper iconScaleSpringAnimatorSetsTwoToFive = getIconScaleSpringAnimatorSetsTwoToFive();
            iconScaleSpringAnimatorSetsTwoToFive.setStartValue(0.6f);
            iconScaleSpringAnimatorSetsTwoToFive.animateTo(1.0f);
        }

        public final void showFixedPlaybackActions() {
            FrameLayout frameLayout = this.mActionPlayOrPauseFrameLayout;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            ImageButton imageButton = this.mPlayOrPauseBtn;
            if (imageButton != null) {
                imageButton.setVisibility(0);
            }
            ImageButton imageButton2 = this.mPreBtn;
            if (imageButton2 != null) {
                imageButton2.setVisibility(0);
            }
            ImageButton imageButton3 = this.mNextBtn;
            if (imageButton3 != null) {
                imageButton3.setVisibility(0);
            }
        }

        public final void showNoPlayView() {
            OplusNotificationLogger.logMediaPanel(OplusMediaViewPagerAdapter.TAG, "showNoPlayView");
            updateMediaOutputBtn$1(OplusQsVolumeIconView.Companion.getMusicStreamRoute().get().intValue());
            ImageButton imageButton = this.mPreBtn;
            if (imageButton != null) {
                resetNoPlayState(imageButton, R.drawable.qs_media_container_action_pre, true);
            }
            ImageButton imageButton2 = this.mPlayOrPauseBtn;
            if (imageButton2 != null) {
                resetNoPlayState(imageButton2, R.drawable.qs_media_container_action_play, false);
            }
            ImageButton imageButton3 = this.mNextBtn;
            if (imageButton3 != null) {
                resetNoPlayState(imageButton3, R.drawable.qs_media_container_action_after, true);
            }
            FeatureOption.INSTANCE.getClass();
            boolean zIsExpRegion = FeatureOption.isExpRegion();
            ImageButton imageButton4 = this.mLocalLyricBtn;
            if (zIsExpRegion) {
                if (imageButton4 != null) {
                    imageButton4.setVisibility(4);
                }
                ImageButton imageButton5 = this.mLocalFavoriteButton;
                if (imageButton5 != null) {
                    imageButton5.setVisibility(4);
                }
            } else {
                if (imageButton4 != null) {
                    resetNoPlayState(imageButton4, R.drawable.oplus_media_dialog_lyric, true);
                }
                ImageButton imageButton6 = this.mLocalFavoriteButton;
                if (imageButton6 != null) {
                    resetNoPlayState(imageButton6, R.drawable.qs_media_container_like_song, true);
                }
            }
            TextView textView = this.mDefaultTip;
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = this.mTitle;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            TextView textView3 = this.mText;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            OplusNotificationLogger.logMediaPanel(OplusMediaViewPagerAdapter.TAG, "resetProgressSeekbar");
            this.mPendingProgress = false;
            SeekBarViewModel seekBarViewModel = this.mSeekBarViewModel;
            if (seekBarViewModel != null) {
                seekBarViewModel.setListening(false);
            }
            SeekBarViewModel seekBarViewModel2 = this.mSeekBarViewModel;
            if (seekBarViewModel2 != null) {
                seekBarViewModel2.clearController();
            }
            if (OplusMediaViewPagerAdapter.this.mContext.getResources().getConfiguration().getLayoutDirection() == 1) {
                ImageButton imageButton7 = this.mLocalFavoriteButton;
                if (imageButton7 != null) {
                    imageButton7.setImageResource(R.drawable.oplus_media_dialog_lyric);
                }
                ImageButton imageButton8 = this.mLocalLyricBtn;
                if (imageButton8 != null) {
                    imageButton8.setImageResource(R.drawable.qs_media_container_like_song);
                }
            }
        }

        public final void updateAppIconLaunchRadius(float f) {
            if (f <= 0.0f) {
                return;
            }
            this.appIconOutlineRadius = f;
            AppCompatImageView appCompatImageView = this.mAppIcon;
            if (appCompatImageView != null) {
                appCompatImageView.invalidateOutline();
            }
        }

        public final void updateMediaOutputBtn$1(int i) {
            if (OplusMediaViewPagerAdapter.this.inAudioSharing) {
                ImageButton imageButton = this.mMediaOutputBtn;
                if (imageButton != null) {
                    imageButton.setImageResource(R.drawable.status_bar_qs_bt_device_switch_sharing);
                    return;
                }
                return;
            }
            if (i == 1) {
                ImageButton imageButton2 = this.mMediaOutputBtn;
                if (imageButton2 != null) {
                    imageButton2.setImageResource(R.drawable.status_bar_qs_bt_headphones_a2dp_ic_no_theme);
                    return;
                }
                return;
            }
            ImageButton imageButton3 = this.mMediaOutputBtn;
            if (i == 0) {
                if (imageButton3 != null) {
                    imageButton3.setImageResource(R.drawable.status_bar_qs_icon_music_wired_no_theme);
                }
            } else if (imageButton3 != null) {
                imageButton3.setImageResource(R.drawable.status_bar_qs_bt_device_switch_no_theme);
            }
        }

        public final void updatePhotoCoverLaunchRadius(float f) {
            if (OplusMediaViewPagerAdapter.this.photoClipForLaunchAnim && f > 0.0f) {
                this.photoCoverLaunchRadius = f;
                ViewGroup viewGroup = this.mMediaCoverLayout;
                if (viewGroup != null) {
                    viewGroup.invalidateOutline();
                }
            }
        }

        public final void updateSeekBarColor() {
            boolean z = PowerSavingModeObserver.Companion.getInstance().batterySavingMode;
            QsColorUtil.INSTANCE.getClass();
            boolean z2 = QsColorUtil.isSuperPowerSaveState;
            OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = OplusMediaViewPagerAdapter.this;
            Context applicationContext = oplusMediaViewPagerAdapter.mContext.getApplicationContext();
            Context context = oplusMediaViewPagerAdapter.mContext;
            int i = OplusQSDetail.$r8$clinit;
            int attrColor = OplusContextUtil.getAttrColor(QsColorUtil.createDarkColorContext(applicationContext, QsColorUtil.isNeedDarkThemeColor(context, false)), R.attr.couiColorDivider);
            if (z2) {
                COUIIntentSeekBar cOUIIntentSeekBar = this.mSeekBar;
                if (cOUIIntentSeekBar != null) {
                    cOUIIntentSeekBar.setSeekBarColors(ColorStateList.valueOf(attrColor), ColorStateList.valueOf(-1), null);
                    return;
                }
                return;
            }
            if (!oplusMediaViewPagerAdapter.isSupportLightEffect || z) {
                COUIIntentSeekBar cOUIIntentSeekBar2 = this.mSeekBar;
                if (cOUIIntentSeekBar2 != null) {
                    cOUIIntentSeekBar2.setSeekBarColors(ColorStateList.valueOf(attrColor), ColorStateList.valueOf(oplusMediaViewPagerAdapter.primaryColor80), null);
                    return;
                }
                return;
            }
            COUIIntentSeekBar cOUIIntentSeekBar3 = this.mSeekBar;
            if (cOUIIntentSeekBar3 != null) {
                cOUIIntentSeekBar3.setConicLightColor(oplusMediaViewPagerAdapter.primaryColor80);
            }
            COUIIntentSeekBar cOUIIntentSeekBar4 = this.mSeekBar;
            if (cOUIIntentSeekBar4 != null) {
                cOUIIntentSeekBar4.setSeekBarColors(ColorStateList.valueOf(attrColor), null, null);
            }
        }

        public final void updateTextContent(Integer num) {
            OplusMediaDataEx mediaDataEx;
            OplusMediaLyricData lyricData;
            if (OplusMediaViewPagerAdapter.this.isShowMediaOutput) {
                return;
            }
            if (num == null) {
                LogUtil.w$default("Media", OplusMediaViewPagerAdapter.TAG, "update qs text content, position is null.", null, 8);
                return;
            }
            MediaData mediaData = this.mediaData;
            if (mediaData != null && (mediaDataEx = mediaData.getMediaDataEx()) != null && (lyricData = mediaDataEx.getLyricData()) != null && lyricData.isEnabled(32)) {
                TextView textView = this.mTitle;
                if (textView != null) {
                    textView.setText(lyricData.getCurrentLyric(num.intValue()));
                }
                TextView textView2 = this.mText;
                if (textView2 != null) {
                    textView2.setText(lyricData.getSongInfo());
                    return;
                }
                return;
            }
            MediaData mediaData2 = this.mediaData;
            if (mediaData2 != null) {
                TextView textView3 = this.mTitle;
                if (textView3 != null) {
                    textView3.setText(mediaData2.getSong());
                }
                TextView textView4 = this.mText;
                if (textView4 != null) {
                    textView4.setText(mediaData2.getArtist());
                }
            }
        }

        public final void updateViewColor$1() {
            boolean zIsWallpaperBlurDisable = ScrimUtil.isWallpaperBlurDisable();
            OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = OplusMediaViewPagerAdapter.this;
            int color = QsColorUtil.isGlobalThemeApplied(oplusMediaViewPagerAdapter.mContext) ? oplusMediaViewPagerAdapter.mContext.getColor(R.color.status_bar_qs_highlight_tile_label_color) : zIsWallpaperBlurDisable ? !OplusDarkModeUtil.isNightMode(oplusMediaViewPagerAdapter.mContext) ? OplusContextUtil.getAttrColor(oplusMediaViewPagerAdapter.mContext.getApplicationContext(), R.attr.couiColorPrimaryNeutral) : oplusMediaViewPagerAdapter.mContext.getColor(R.color.qs_sep_media_view_inactive_color_default) : QsColorUtil.isNeedDarkThemeColor(oplusMediaViewPagerAdapter.mContext, false) ? oplusMediaViewPagerAdapter.mContext.getColor(R.color.qs_sep_media_view_inactive_color_default) : OplusContextUtil.getAttrColor(oplusMediaViewPagerAdapter.mContext.getApplicationContext(), R.attr.couiColorPrimaryNeutral);
            TextView textView = this.mDefaultTip;
            if (textView != null) {
                textView.setTextColor(color);
            }
            TextView textView2 = this.mTitle;
            if (textView2 != null) {
                textView2.setTextColor(color);
            }
            TextView textView3 = this.mText;
            if (textView3 != null) {
                textView3.setTextColor(color);
            }
            if (QsColorUtil.isGlobalThemeApplied(oplusMediaViewPagerAdapter.mContext)) {
                int attrColor = OplusContextUtil.getAttrColor(oplusMediaViewPagerAdapter.mContext.getApplicationContext(), R.attr.couiColorHintNeutral);
                ImageButton imageButton = this.mMediaOutputBtn;
                if (imageButton != null) {
                    setTintList(imageButton, ColorStateList.valueOf(attrColor));
                }
                TextView textView4 = this.mMediaOutputText;
                if (textView4 != null) {
                    textView4.setTextColor(ColorStateList.valueOf(attrColor));
                }
                ImageView imageView = this.mVolumeMin;
                if (imageView != null) {
                    imageView.setImageTintList(ColorStateList.valueOf(attrColor));
                }
                ImageView imageView2 = this.mVolumeMax;
                if (imageView2 != null) {
                    imageView2.setImageTintList(ColorStateList.valueOf(attrColor));
                }
                TextView textView5 = this.mCurrentTime;
                if (textView5 != null) {
                    textView5.setTextColor(ColorStateList.valueOf(attrColor));
                }
                TextView textView6 = this.mTotalTime;
                if (textView6 != null) {
                    textView6.setTextColor(ColorStateList.valueOf(attrColor));
                }
                SeekBar seekBar = this.mVolumeSeekBar;
                if (seekBar != null) {
                    seekBar.setProgressBackgroundTintList(ColorStateList.valueOf(OplusContextUtil.getAttrColor(oplusMediaViewPagerAdapter.mContext.getApplicationContext(), R.attr.couiColorDivider)));
                }
                SeekBar seekBar2 = this.mVolumeSeekBar;
                if (seekBar2 != null) {
                    seekBar2.setProgressTintList(ColorStateList.valueOf(OplusContextUtil.getAttrColor(oplusMediaViewPagerAdapter.mContext.getApplicationContext(), R.attr.couiColorPrimaryNeutral)));
                }
                SeekBar seekBar3 = this.mVolumeSeekBar;
                if (seekBar3 != null) {
                    seekBar3.setThumbTintList(ColorStateList.valueOf(OplusContextUtil.getAttrColor(oplusMediaViewPagerAdapter.mContext.getApplicationContext(), R.attr.couiColorPrimaryNeutral)));
                }
            } else if (QsColorUtil.isNeedDarkThemeColor(oplusMediaViewPagerAdapter.mContext, false)) {
                ImageButton imageButton2 = this.mMediaOutputBtn;
                if (imageButton2 != null) {
                    setTintList(imageButton2, ColorStateList.valueOf(oplusMediaViewPagerAdapter.mContext.getColor(R.color.coui_color_primary_neutral_night)));
                }
                TextView textView7 = this.mMediaOutputText;
                if (textView7 != null) {
                    textView7.setTextColor(ColorStateList.valueOf(oplusMediaViewPagerAdapter.mContext.getColor(R.color.coui_color_primary_neutral_night)));
                }
                ImageView imageView3 = this.mVolumeMin;
                if (imageView3 != null) {
                    imageView3.setImageTintList(ColorStateList.valueOf(oplusMediaViewPagerAdapter.mContext.getColor(R.color.coui_color_primary_neutral_night)));
                }
                ImageView imageView4 = this.mVolumeMax;
                if (imageView4 != null) {
                    imageView4.setImageTintList(ColorStateList.valueOf(oplusMediaViewPagerAdapter.mContext.getColor(R.color.coui_color_primary_neutral_night)));
                }
                OplusDotProgressBar oplusDotProgressBar = this.mDotLoading;
                if (oplusDotProgressBar != null) {
                    oplusDotProgressBar.setDotBackground(oplusMediaViewPagerAdapter.mContext.getColor(R.color.coui_color_primary_neutral_night));
                }
                OplusDotProgressBar oplusDotProgressBar2 = this.mOplusDotActionAnimation;
                if (oplusDotProgressBar2 != null) {
                    oplusDotProgressBar2.setDotBackground(oplusMediaViewPagerAdapter.mContext.getColor(R.color.coui_color_primary_neutral_night));
                }
            }
            Context contextCreateDarkColorContext = QsColorUtil.createDarkColorContext(oplusMediaViewPagerAdapter.mContext.getApplicationContext(), QsColorUtil.isNeedDarkThemeColor(oplusMediaViewPagerAdapter.mContext, false));
            ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{android.R.attr.state_enabled}, new int[]{-16842910}}, new int[]{COUIContextUtil.getAttrColor(contextCreateDarkColorContext, R.attr.couiColorPrimaryNeutral), COUIContextUtil.getAttrColor(contextCreateDarkColorContext, R.attr.couiColorDisabledNeutral)});
            ImageButton imageButton3 = this.mLocalFavoriteButton;
            if (imageButton3 != null) {
                setTintList(imageButton3, colorStateList);
            }
            ImageButton imageButton4 = this.mBtnAction2;
            if (imageButton4 != null) {
                setTintList(imageButton4, colorStateList);
            }
            ImageButton imageButton5 = this.mBtnAction1;
            if (imageButton5 != null) {
                setTintList(imageButton5, colorStateList);
            }
            ImageButton imageButton6 = this.mPreBtn;
            if (imageButton6 != null) {
                setTintList(imageButton6, colorStateList);
            }
            ImageButton imageButton7 = this.mPlayOrPauseBtn;
            if (imageButton7 != null) {
                setTintList(imageButton7, colorStateList);
            }
            ImageButton imageButton8 = this.mNextBtn;
            if (imageButton8 != null) {
                setTintList(imageButton8, colorStateList);
            }
            ImageButton imageButton9 = this.mLocalLyricBtn;
            if (imageButton9 != null) {
                setTintList(imageButton9, colorStateList);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.media.OplusMediaViewPagerAdapter$ensureSeekBarScrubbingListener$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements SeekBarViewModel.AllowedProgressUpdateListener, SeekBarViewModel.ScrubbingChangeListener {
        public /* synthetic */ OplusMediaViewHolder $holder;

        @Override // com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel.ScrubbingChangeListener
        public void onScrubbingChanged(boolean z) {
            this.$holder.markSeekBarUserInteraction();
        }
    }

    public OplusMediaViewPagerAdapter(Context context, SeekBarViewModel.Factory factory, CoroutineScope coroutineScope) {
        this.mContext = context;
        this.seekBarViewModelFactory = factory;
        this.scope = coroutineScope;
        int i = 0;
        boolean zIsMiddleOrHighAnimLevel = ScrimUtil.isMiddleOrHighAnimLevel(context, false);
        this.isMiddleOrHighAnimLevel = zIsMiddleOrHighAnimLevel;
        this.isSupportLightEffect = FeatureOption.getEnableMaterialFeature() && zIsMiddleOrHighAnimLevel && FeatureOption.getEnableLiveAlertEffectLight();
        OplusMediaViewPagerAdapter$$ExternalSyntheticLambda0 oplusMediaViewPagerAdapter$$ExternalSyntheticLambda0 = new OplusMediaViewPagerAdapter$$ExternalSyntheticLambda0(i);
        oplusMediaViewPagerAdapter$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.specialPackageNames$delegate = LazyKt__LazyJVMKt.lazy(oplusMediaViewPagerAdapter$$ExternalSyntheticLambda0);
        OplusMediaViewPagerAdapter$lightAvailabilityListener$1 oplusMediaViewPagerAdapter$lightAvailabilityListener$1 = new OplusMediaViewPagerAdapter$lightAvailabilityListener$1(i);
        oplusMediaViewPagerAdapter$lightAvailabilityListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.lightAvailabilityListener = oplusMediaViewPagerAdapter$lightAvailabilityListener$1;
        COUIMaterialStateManager.INSTANCE.getClass();
        this.enableStrokeLight = COUIMaterialStateManager.MATERIAL_STROKE_ENABLE;
        NotificationSpotLightEffectManager.addOnSpotLightAvailabilityChangedListener(oplusMediaViewPagerAdapter$lightAvailabilityListener$1);
        this.oplusSeparateNotificationAndQSState = (OplusSeparateNotificationAndQSState) DependencyEx.sDependency.getDependency(OplusSeparateNotificationAndQSState.class);
        this.keyguardStateController = (KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class);
    }

    public static void ensureSeekBarScrubbingListener(OplusMediaViewHolder oplusMediaViewHolder) {
        SeekBarViewModel mSeekBarViewModel;
        if (oplusMediaViewHolder.getMSeekScrubbingChangeListener() == null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$holder = oplusMediaViewHolder;
            VarHandle.storeStoreFence();
            oplusMediaViewHolder.setMSeekScrubbingChangeListener(anonymousClass1);
        }
        SeekBarViewModel.ScrubbingChangeListener mSeekScrubbingChangeListener = oplusMediaViewHolder.getMSeekScrubbingChangeListener();
        if (mSeekScrubbingChangeListener == null || (mSeekBarViewModel = oplusMediaViewHolder.getMSeekBarViewModel()) == null) {
            return;
        }
        mSeekBarViewModel.setScrubbingChangeListener(mSeekScrubbingChangeListener);
    }

    public static final float getPhotoCoverSmoothRadius(Context context) {
        return Companion.getPhotoCoverSmoothRadius(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Set<String> getSpecialPackageNames() {
        return (Set) this.specialPackageNames$delegate.getValue();
    }

    public static void releaseHolderObserver(OplusMediaViewHolder oplusMediaViewHolder) {
        SeekBarViewModel mSeekBarViewModel;
        SeekBarViewModel mSeekBarViewModel2;
        LiveData progress;
        OplusNotificationLogger.logMediaPanel(TAG, "releaseHolderObserver");
        OplusQsSeekBarObserver mSeekBarObserver = oplusMediaViewHolder.getMSeekBarObserver();
        if (mSeekBarObserver != null && (mSeekBarViewModel2 = oplusMediaViewHolder.getMSeekBarViewModel()) != null && (progress = mSeekBarViewModel2.getProgress()) != null) {
            progress.removeObserver(mSeekBarObserver);
        }
        SeekBarViewModel.ScrubbingChangeListener mSeekScrubbingChangeListener = oplusMediaViewHolder.getMSeekScrubbingChangeListener();
        if (mSeekScrubbingChangeListener != null && (mSeekBarViewModel = oplusMediaViewHolder.getMSeekBarViewModel()) != null) {
            mSeekBarViewModel.removeScrubbingChangeListener(mSeekScrubbingChangeListener);
        }
        oplusMediaViewHolder.setMSeekScrubbingChangeListener(null);
        oplusMediaViewHolder.getMHandler().removeCallbacks(oplusMediaViewHolder.getMLoadingRunnable());
        oplusMediaViewHolder.getMHandler().removeCallbacks(oplusMediaViewHolder.getMStopLoadingRunnable());
        SeekBarViewModel mSeekBarViewModel3 = oplusMediaViewHolder.getMSeekBarViewModel();
        if (mSeekBarViewModel3 != null) {
            mSeekBarViewModel3.setAllowedProgressUpdateListener(null);
        }
        oplusMediaViewHolder.getMMusicRouteChange().detach();
    }

    public final void applyPhotoCoverClipPolicyToHolders() throws Resources.NotFoundException {
        for (OplusMediaViewHolder oplusMediaViewHolder : this.mViewHolderList) {
            if (this.viewPagerScrolling) {
                oplusMediaViewHolder.applySteadyContainerOutlineRadius();
                oplusMediaViewHolder.ensureItemViewOutlineProvider();
                oplusMediaViewHolder.restoreLightOverlayDrawableCorner();
                oplusMediaViewHolder.itemView.invalidateOutline();
            } else {
                oplusMediaViewHolder.applyPhotoCoverLayoutClip();
            }
        }
    }

    public final void clearHolder() {
        for (OplusMediaViewHolder oplusMediaViewHolder : this.mViewHolderList) {
            oplusMediaViewHolder.onDestroy();
            OplusQsMediaItemViewCache.INSTANCE.saveItemView(oplusMediaViewHolder.itemView);
        }
        this.mViewHolderList.clear();
    }

    public final void delegateCoverClipToMasterClip() {
        if (this.coverClipDelegatedToMasterClip) {
            return;
        }
        this.coverClipDelegatedToMasterClip = true;
        if (isLandscape$2()) {
            return;
        }
        Iterator<T> it = this.mViewHolderList.iterator();
        while (it.hasNext()) {
            ((OplusMediaViewHolder) it.next()).clearPhotoCoverLaunchOutlineClip();
        }
    }

    public final int getDefaultCoverIconRes() {
        return isLandscape$2() ? R.drawable.qs_media_container_photo_cover_icon_land_base : R.drawable.ic_oplus_media_panel_cover_icon_base;
    }

    public final int getDefaultIconTint() {
        boolean zIsLandscape$2 = isLandscape$2();
        if (!QsColorUtil.isGlobalThemeApplied(this.mContext) && !ScrimUtil.isLowGaussianLevel(this.mContext, false) && !GaussBlurUtils.isQSGaussBlurDisabled()) {
            return this.mContext.getColor(zIsLandscape$2 ? R.color.media_cover_icon_land_light_sensation : R.color.media_cover_icon_light_sensation);
        }
        if (QsColorUtil.isNeedDarkThemeColor(this.mContext, false) || OplusDarkModeUtil.isNightMode(this.mContext)) {
            return this.mContext.getColor(zIsLandscape$2 ? R.color.media_cover_icon_land_night : R.color.media_cover_icon_night);
        }
        return this.mContext.getColor(zIsLandscape$2 ? R.color.media_cover_icon_land_default : R.color.media_cover_icon_default);
    }

    public final int getDefaultPhotoDrawable() {
        return isLandscape$2() ? R.drawable.qs_media_container_photo_cover_bg_land_base : R.drawable.ic_oplus_media_panel_cover_bg_base;
    }

    public final int getDefaultPhotoTint() {
        boolean zIsLandscape$2 = isLandscape$2();
        if (!QsColorUtil.isGlobalThemeApplied(this.mContext) && !ScrimUtil.isLowGaussianLevel(this.mContext, false) && !GaussBlurUtils.isQSGaussBlurDisabled()) {
            return this.mContext.getColor(zIsLandscape$2 ? R.color.media_cover_bg_land_light_sensation : R.color.media_cover_bg_port_light_sensation);
        }
        if (QsColorUtil.isNeedDarkThemeColor(this.mContext, false) || OplusDarkModeUtil.isNightMode(this.mContext)) {
            return this.mContext.getColor(zIsLandscape$2 ? R.color.media_cover_bg_land_night : R.color.media_cover_bg_port_night);
        }
        return this.mContext.getColor(zIsLandscape$2 ? R.color.media_cover_bg_land_default : R.color.media_cover_bg_port_default);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<MediaData> list = this.mMediaDataList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final OplusMediaViewHolder getViewHolderByPosition(int i) {
        Object obj = null;
        if (i < 0 || i >= this.mViewHolderList.size()) {
            return null;
        }
        for (Object obj2 : this.mViewHolderList) {
            OplusMediaViewHolder oplusMediaViewHolder = (OplusMediaViewHolder) obj2;
            if (oplusMediaViewHolder.getBindingAdapterPosition() == i || oplusMediaViewHolder.getAbsoluteAdapterPosition() == i) {
                obj = obj2;
                break;
            }
        }
        return (OplusMediaViewHolder) obj;
    }

    public final void invalidatePhotoCoverOutlineOnScroll() {
        for (OplusMediaViewHolder oplusMediaViewHolder : this.mViewHolderList) {
            if (!this.photoClipForLaunchAnim || this.viewPagerScrolling) {
                oplusMediaViewHolder.applySteadyContainerOutlineRadius();
                oplusMediaViewHolder.ensureItemViewOutlineProvider();
                oplusMediaViewHolder.restoreLightOverlayDrawableCorner();
                oplusMediaViewHolder.itemView.invalidateOutline();
            }
            oplusMediaViewHolder.invalidatePhotoCoverOutline();
            oplusMediaViewHolder.itemView.invalidateOutline();
        }
    }

    public final boolean isLandscape$2() {
        boolean z = this.mContext.getResources().getConfiguration().orientation == 2;
        FeatureOption.INSTANCE.getClass();
        return z && !((FeatureOption.isFoldDevice() && !FeatureOption.isFoldRemapDisabled() && DeviceStateController.getInstance().isOpenOrHalfOpen()) || FeatureOption.isTablet());
    }

    public final void notifyData(List<MediaData> list) {
        this.mMediaDataList = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(OplusMediaViewHolder oplusMediaViewHolder, int i) throws Resources.NotFoundException {
        MediaData mediaData;
        List<MediaData> list = this.mMediaDataList;
        if (list == null || !list.isEmpty()) {
            List<MediaData> list2 = this.mMediaDataList;
            OplusNotificationLogger.logMediaPanel(TAG, "onBindViewHolder ----position is -->" + i + " -----current media data is " + ((list2 == null || (mediaData = list2.get(i)) == null) ? null : MediaDataExtKt.printInfo(mediaData, true)));
            List<MediaData> list3 = this.mMediaDataList;
            oplusMediaViewHolder.bind(list3 != null ? list3.get(i) : null);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public OplusMediaViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Resources.NotFoundException {
        VolumeSeekBarViewModel mVolumeSeekBarViewModel;
        SeekBarViewModel mSeekBarViewModel;
        OplusNotificationLogger.logMediaPanel(TAG, " onCreateViewHolder");
        Context context = this.mContext;
        Context contextCreateDarkColorContext = QsColorUtil.createDarkColorContext(context, QsColorUtil.isNeedDarkThemeColor(context, false));
        View itemView = OplusQsMediaItemViewCache.INSTANCE.getItemView();
        if (itemView == null) {
            itemView = LayoutInflater.from(contextCreateDarkColorContext).inflate(R.layout.qs_media_container_dialog_layout, viewGroup, false);
        }
        OplusMediaViewHolder oplusMediaViewHolder = new OplusMediaViewHolder(this, itemView);
        if (!this.mViewHolderList.contains(oplusMediaViewHolder)) {
            this.mViewHolderList.add(oplusMediaViewHolder);
        }
        oplusMediaViewHolder.applyPhotoCoverLayoutClip();
        SeekBarViewModel seekBarViewModelCreate = this.seekBarViewModelFactory.create();
        seekBarViewModelCreate.setInterceptUpdateWhenTrack(true);
        oplusMediaViewHolder.setMSeekBarViewModel(seekBarViewModelCreate);
        oplusMediaViewHolder.setMSeekBarObserver(new OplusQsSeekBarObserver(this.mContext, oplusMediaViewHolder));
        ensureSeekBarScrubbingListener(oplusMediaViewHolder);
        COUIIntentSeekBar mSeekBar = oplusMediaViewHolder.getMSeekBar();
        if (mSeekBar != null && (mSeekBarViewModel = oplusMediaViewHolder.getMSeekBarViewModel()) != null) {
            mSeekBarViewModel.attachTouchSeekBarHandlers(mSeekBar);
        }
        oplusMediaViewHolder.setMVolumeSeekBarViewModel(new VolumeSeekBarViewModel(this.mContext, oplusMediaViewHolder.getMBgHandler()));
        SeekBar mVolumeSeekBar = oplusMediaViewHolder.getMVolumeSeekBar();
        if (mVolumeSeekBar != null && (mVolumeSeekBarViewModel = oplusMediaViewHolder.getMVolumeSeekBarViewModel()) != null) {
            mVolumeSeekBarViewModel.onViewAttached(mVolumeSeekBar);
        }
        return oplusMediaViewHolder;
    }

    public final void onDestroy() {
        NotificationSpotLightEffectManager.removeOnSpotLightAvailabilityChangedListener(this.lightAvailabilityListener);
        this.mIsDestroyed = true;
        List<MediaData> list = this.mMediaDataList;
        if (list != null) {
            list.clear();
        }
        notifyDataSetChanged();
        clearHolder();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(OplusMediaViewHolder oplusMediaViewHolder) {
        SeekBarViewModel mSeekBarViewModel;
        LiveData progress;
        super.onViewAttachedToWindow((RecyclerView.ViewHolder) oplusMediaViewHolder);
        OplusNotificationLogger.logMediaPanel(TAG, "onViewAttachedToWindow");
        OplusQsSeekBarObserver mSeekBarObserver = oplusMediaViewHolder.getMSeekBarObserver();
        if (mSeekBarObserver != null && (mSeekBarViewModel = oplusMediaViewHolder.getMSeekBarViewModel()) != null && (progress = mSeekBarViewModel.getProgress()) != null) {
            progress.observeForever(mSeekBarObserver);
        }
        SeekBarViewModel mSeekBarViewModel2 = oplusMediaViewHolder.getMSeekBarViewModel();
        if (mSeekBarViewModel2 != null) {
            mSeekBarViewModel2.setAllowedProgressUpdateListener(oplusMediaViewHolder.getAllowedProgressUpdateListener());
        }
        ensureSeekBarScrubbingListener(oplusMediaViewHolder);
        oplusMediaViewHolder.getMMusicRouteChange().attach();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(OplusMediaViewHolder oplusMediaViewHolder) {
        super.onViewDetachedFromWindow((RecyclerView.ViewHolder) oplusMediaViewHolder);
        OplusNotificationLogger.logMediaPanel(TAG, "onViewDetachedFromWindow");
        releaseHolderObserver(oplusMediaViewHolder);
    }

    public final void setIClickListener(IClickListener iClickListener) {
        this.mClickListener = iClickListener;
    }

    public final void setPhotoClipForLaunchAnimation(boolean z) throws Resources.NotFoundException {
        if (this.photoClipForLaunchAnim == z) {
            return;
        }
        this.photoClipForLaunchAnim = z;
        if (!z) {
            this.coverClipDelegatedToMasterClip = false;
            Iterator<T> it = this.mViewHolderList.iterator();
            while (it.hasNext()) {
                ((OplusMediaViewHolder) it.next()).restoreContainerOutlineRadius();
            }
            applyPhotoCoverClipPolicyToHolders();
            return;
        }
        this.coverClipDelegatedToMasterClip = false;
        Iterator<T> it2 = this.mViewHolderList.iterator();
        while (it2.hasNext()) {
            ((OplusMediaViewHolder) it2.next()).initContainerLaunchOutlineRadius();
        }
        Iterator<T> it3 = this.mViewHolderList.iterator();
        while (it3.hasNext()) {
            ((OplusMediaViewHolder) it3.next()).applyPhotoCoverLaunchOutline();
        }
    }

    public final void setShowMediaOutput(boolean z) {
        this.isShowMediaOutput = z;
    }

    public final void setViewPagerScrolling(boolean z) throws Resources.NotFoundException {
        if (this.viewPagerScrolling == z) {
            return;
        }
        this.viewPagerScrolling = z;
        if (!this.photoClipForLaunchAnim) {
            applyPhotoCoverClipPolicyToHolders();
            return;
        }
        for (OplusMediaViewHolder oplusMediaViewHolder : this.mViewHolderList) {
            if (z) {
                oplusMediaViewHolder.applySteadyContainerOutlineRadius();
                oplusMediaViewHolder.ensureItemViewOutlineProvider();
                oplusMediaViewHolder.restoreLightOverlayDrawableCorner();
                oplusMediaViewHolder.itemView.invalidateOutline();
                if (!isLandscape$2()) {
                    oplusMediaViewHolder.clearPhotoCoverLaunchOutlineClip();
                    this.coverClipDelegatedToMasterClip = true;
                }
            } else {
                oplusMediaViewHolder.initContainerLaunchOutlineRadius();
                if (this.coverClipDelegatedToMasterClip && !isLandscape$2()) {
                    oplusMediaViewHolder.clearPhotoCoverLaunchOutlineClip();
                } else if (this.photoClipForLaunchAnim) {
                    oplusMediaViewHolder.applyPhotoCoverLaunchOutline();
                }
            }
        }
    }

    public final void updateAllPhotoCoverAnimationRadii(float f) {
        if (this.photoClipForLaunchAnim) {
            if (!this.coverClipDelegatedToMasterClip || isLandscape$2()) {
                Iterator<T> it = this.mViewHolderList.iterator();
                while (it.hasNext()) {
                    ((OplusMediaViewHolder) it.next()).updatePhotoCoverLaunchRadius(f);
                }
            }
        }
    }
}
