package com.oplus.systemui.media.qsdetail;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.media.AudioManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.RecyclerView;
import com.android.settingslib.media.InputMediaDevice;
import com.android.settingslib.media.MediaDevice;
import com.android.systemui.R;
import com.android.systemui.media.dialog.MediaItem;
import com.android.systemui.media.dialog.MediaOutputAdapterBase;
import com.android.systemui.media.dialog.MediaSwitchingController;
import com.android.systemui.qs.deprecated.PagedTileLayout$2$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusExpMediaOutputAdapterLegacy extends MediaOutputAdapterBase {
    public static final /* synthetic */ int $r8$clinit = 0;
    public AudioManager mAudioManager;
    public Executor mBackgroundExecutor;
    public int mCurrentVolumeLevel;
    public View mHolderView;
    public Executor mMainExecutor;
    public OplusExpMediaOutputColorSchemeLegacy mMediaOutputColorSchemeLegacy;
    public OplusExpMediaVolumeController mOplusExpMediaVolumeController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MediaDeviceViewHolderLegacy extends MediaOutputAdapterBase.MediaDeviceViewHolderBase {
        public static final /* synthetic */ int $r8$clinit = 0;
        public final float mActiveRadius;
        public final CheckBox mCheckBox;
        public final ViewGroup mContainerLayout;
        public final Context mContext;
        public final ValueAnimator mCornerAnimator;
        public String mDeviceId;
        public final ImageButton mEndClickIcon;
        public final ViewGroup mEndTouchArea;
        public final FrameLayout mIconAreaLayout;
        public final FrameLayout mItemLayout;
        public int mLatestUpdateVolume;
        public final ProgressBar mProgressBar;
        public final OplusExpMediaOutputSeekbar mSeekBar;
        public final ImageView mStatusIcon;
        public final TextView mSubTitleText;
        public final ViewGroup mTextContent;
        public final ImageView mTitleIcon;
        public final TextView mTitleText;
        public final ValueAnimator mVolumeAnimator;
        public final TextView mVolumeValueText;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.media.qsdetail.OplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$1, reason: invalid class name */
        public final class AnonymousClass1 implements SeekBarVolumeControl {
            public /* synthetic */ MediaDeviceViewHolderLegacy this$1;
            public /* synthetic */ MediaDevice val$device;

            @Override // com.oplus.systemui.media.qsdetail.OplusExpMediaOutputAdapterLegacy.MediaDeviceViewHolderLegacy.SeekBarVolumeControl
            public int getVolume() {
                return this.val$device.getCurrentVolume();
            }

            @Override // com.oplus.systemui.media.qsdetail.OplusExpMediaOutputAdapterLegacy.MediaDeviceViewHolderLegacy.SeekBarVolumeControl
            public final void onMute() {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_QS, "OplusExpMediaOutputAdapterLegacy", "SeekBar onMute");
                }
            }

            @Override // com.oplus.systemui.media.qsdetail.OplusExpMediaOutputAdapterLegacy.MediaDeviceViewHolderLegacy.SeekBarVolumeControl
            public final void onUnmute() {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_QS, "OplusExpMediaOutputAdapterLegacy", "SeekBar onUnmute");
                }
            }

            @Override // com.oplus.systemui.media.qsdetail.OplusExpMediaOutputAdapterLegacy.MediaDeviceViewHolderLegacy.SeekBarVolumeControl
            public void setVolume(int i) {
                OplusExpMediaOutputAdapterLegacy oplusExpMediaOutputAdapterLegacy = OplusExpMediaOutputAdapterLegacy.this;
                int i2 = OplusExpMediaOutputAdapterLegacy.$r8$clinit;
                oplusExpMediaOutputAdapterLegacy.getMController().adjustVolume(this.val$device, i);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.media.qsdetail.OplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$2, reason: invalid class name */
        public final class AnonymousClass2 implements SeekBar.OnSeekBarChangeListener {
            public final /* synthetic */ int $r8$classId;
            public final MediaDevice mMediaDevice;
            public boolean mStartFromMute = false;
            public final SeekBarVolumeControl mVolumeControl;
            public final /* synthetic */ MediaDeviceViewHolderLegacy this$1;

            public AnonymousClass2(MediaDeviceViewHolderLegacy mediaDeviceViewHolderLegacy, MediaDevice mediaDevice, SeekBarVolumeControl seekBarVolumeControl, int i) {
                this.$r8$classId = i;
                this.this$1 = mediaDeviceViewHolderLegacy;
                this.mMediaDevice = mediaDevice;
                this.mVolumeControl = seekBarVolumeControl;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                boolean z2;
                MediaDevice mediaDevice;
                switch (this.$r8$classId) {
                    default:
                        if (this.mMediaDevice == null) {
                            z2 = false;
                            break;
                        }
                    case 1:
                        z2 = true;
                        break;
                }
                if (z2 && z) {
                    this.this$1.mVolumeValueText.setText(this.this$1.mContext.getResources().getString(R.string.media_output_dialog_volume_percentage, Integer.valueOf(this.this$1.mSeekBar.getPercentage())));
                    if (this.mStartFromMute) {
                        this.this$1.updateUnmutedVolumeIcon(this.mMediaDevice);
                        this.mStartFromMute = false;
                    }
                    int i2 = i / 1000;
                    if (i2 != this.mVolumeControl.getVolume()) {
                        MediaDeviceViewHolderLegacy mediaDeviceViewHolderLegacy = this.this$1;
                        mediaDeviceViewHolderLegacy.mLatestUpdateVolume = i2;
                        if (OplusExpMediaOutputAdapterLegacy.this.mOplusExpMediaVolumeController == null || (mediaDevice = this.mMediaDevice) == null || !(5 == mediaDevice.getDeviceType() || 1 == this.mMediaDevice.getDeviceType() || 2 == this.mMediaDevice.getDeviceType())) {
                            this.mVolumeControl.setVolume(i2);
                        } else {
                            OplusExpMediaOutputAdapterLegacy.this.mOplusExpMediaVolumeController.sendUpdateMusicVolumeLevelMsg(i2, 0L);
                        }
                    }
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
                this.this$1.mTitleIcon.setVisibility(4);
                this.this$1.mVolumeValueText.setVisibility(0);
                int progress = seekBar.getProgress();
                int i = OplusExpMediaOutputSeekbar.$r8$clinit;
                this.mStartFromMute = progress / 1000 == 0;
                OplusExpMediaOutputAdapterLegacy.this.setIsDragging(true);
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                switch (this.$r8$classId) {
                    case 0:
                        onStopTrackingTouch$com$oplus$systemui$media$qsdetail$OplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$MediaSeekBarChangedListener(seekBar);
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_QS, "OplusExpMediaOutputAdapterLegacy", "SeekBar onStopTrackingTouch");
                            break;
                        }
                        break;
                    default:
                        onStopTrackingTouch$com$oplus$systemui$media$qsdetail$OplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$MediaSeekBarChangedListener(seekBar);
                        break;
                }
            }

            public final void onStopTrackingTouch$com$oplus$systemui$media$qsdetail$OplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$MediaSeekBarChangedListener(SeekBar seekBar) {
                MediaDevice mediaDevice;
                int progress = seekBar.getProgress();
                int i = OplusExpMediaOutputSeekbar.$r8$clinit;
                int i2 = progress / 1000;
                if (OplusExpMediaOutputAdapterLegacy.this.mOplusExpMediaVolumeController != null && (mediaDevice = this.mMediaDevice) != null && (5 == mediaDevice.getDeviceType() || 1 == this.mMediaDevice.getDeviceType() || 2 == this.mMediaDevice.getDeviceType())) {
                    OplusExpMediaOutputAdapterLegacy.this.mOplusExpMediaVolumeController.updateStreamMusicVolumeLevelDirectly(i2);
                }
                if (i2 == 0) {
                    seekBar.setProgress(0);
                    this.this$1.updateMutedVolumeIcon(this.mMediaDevice);
                } else {
                    this.this$1.updateUnmutedVolumeIcon(this.mMediaDevice);
                }
                this.this$1.mTitleIcon.setVisibility(0);
                this.this$1.mVolumeValueText.setVisibility(8);
                OplusExpMediaOutputAdapterLegacy.this.setIsDragging(false);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.media.qsdetail.OplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$3, reason: invalid class name */
        public final class AnonymousClass3 implements SeekBarVolumeControl {
            public /* synthetic */ MediaDeviceViewHolderLegacy this$1;

            @Override // com.oplus.systemui.media.qsdetail.OplusExpMediaOutputAdapterLegacy.MediaDeviceViewHolderLegacy.SeekBarVolumeControl
            public int getVolume() {
                OplusExpMediaOutputAdapterLegacy oplusExpMediaOutputAdapterLegacy = OplusExpMediaOutputAdapterLegacy.this;
                int i = OplusExpMediaOutputAdapterLegacy.$r8$clinit;
                return oplusExpMediaOutputAdapterLegacy.getMController().getSessionVolume();
            }

            @Override // com.oplus.systemui.media.qsdetail.OplusExpMediaOutputAdapterLegacy.MediaDeviceViewHolderLegacy.SeekBarVolumeControl
            public final void onMute() {
            }

            @Override // com.oplus.systemui.media.qsdetail.OplusExpMediaOutputAdapterLegacy.MediaDeviceViewHolderLegacy.SeekBarVolumeControl
            public final void onUnmute() {
            }

            @Override // com.oplus.systemui.media.qsdetail.OplusExpMediaOutputAdapterLegacy.MediaDeviceViewHolderLegacy.SeekBarVolumeControl
            public void setVolume(int i) {
                OplusExpMediaOutputAdapterLegacy oplusExpMediaOutputAdapterLegacy = OplusExpMediaOutputAdapterLegacy.this;
                int i2 = OplusExpMediaOutputAdapterLegacy.$r8$clinit;
                oplusExpMediaOutputAdapterLegacy.getMController().adjustSessionVolume(i);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.media.qsdetail.OplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$5, reason: invalid class name */
        public final class AnonymousClass5 implements Animator.AnimatorListener {
            public /* synthetic */ MediaDeviceViewHolderLegacy this$1;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                this.this$1.mSeekBar.setEnabled(true);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.this$1.mSeekBar.setEnabled(true);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                this.this$1.mSeekBar.setEnabled(false);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public interface SeekBarVolumeControl {
            int getVolume();

            void onMute();

            void onUnmute();

            void setVolume(int i);
        }

        public MediaDeviceViewHolderLegacy(View view, Context context) throws Resources.NotFoundException {
            super(view, context);
            this.mLatestUpdateVolume = -1;
            this.mContext = context;
            this.mContainerLayout = (ViewGroup) view.requireViewById(R.id.device_container);
            this.mItemLayout = (FrameLayout) view.requireViewById(R.id.item_layout);
            this.mTextContent = (ViewGroup) view.requireViewById(R.id.text_content);
            this.mTitleText = (TextView) view.requireViewById(R.id.title);
            this.mSubTitleText = (TextView) view.requireViewById(R.id.subtitle);
            this.mTitleIcon = (ImageView) view.requireViewById(R.id.title_icon);
            this.mProgressBar = (ProgressBar) view.requireViewById(R.id.volume_indeterminate_progress);
            this.mSeekBar = (OplusExpMediaOutputSeekbar) view.requireViewById(R.id.volume_seekbar);
            this.mStatusIcon = (ImageView) view.requireViewById(R.id.media_output_item_status);
            this.mCheckBox = (CheckBox) view.requireViewById(R.id.check_box);
            this.mEndTouchArea = (ViewGroup) view.requireViewById(R.id.end_action_area);
            this.mEndClickIcon = (ImageButton) view.requireViewById(R.id.end_area_image_button);
            this.mVolumeValueText = (TextView) view.requireViewById(R.id.volume_value);
            this.mIconAreaLayout = (FrameLayout) view.requireViewById(R.id.icon_area);
            float dimension = context.getResources().getDimension(R.dimen.media_output_dialog_background_radius);
            float dimension2 = context.getResources().getDimension(R.dimen.media_output_dialog_active_background_radius);
            this.mActiveRadius = dimension2;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(dimension, dimension2);
            this.mCornerAnimator = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(500L);
            this.mCornerAnimator.setInterpolator(new LinearInterpolator());
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(new int[0]);
            this.mVolumeAnimator = valueAnimatorOfInt;
            OplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda0 oplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda0 = new OplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda0();
            oplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            valueAnimatorOfInt.addUpdateListener(oplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda0);
            this.mVolumeAnimator.setDuration(500L);
            this.mVolumeAnimator.setInterpolator(new LinearInterpolator());
            ValueAnimator valueAnimator = this.mVolumeAnimator;
            AnonymousClass5 anonymousClass5 = new AnonymousClass5();
            anonymousClass5.this$1 = this;
            VarHandle.storeStoreFence();
            valueAnimator.addListener(anonymousClass5);
        }

        @Override // com.android.systemui.media.dialog.MediaOutputAdapterBase.MediaDeviceViewHolderBase
        public final void disableSeekBar() {
            OplusExpMediaOutputSeekbar oplusExpMediaOutputSeekbar = this.mSeekBar;
            oplusExpMediaOutputSeekbar.setEnabled(false);
            oplusExpMediaOutputSeekbar.setOnTouchListener(new OplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda3(0));
            this.mIconAreaLayout.setOnClickListener(null);
            this.mIconAreaLayout.setClickable(false);
        }

        public final void enableSeekBar(SeekBarVolumeControl seekBarVolumeControl) {
            OplusExpMediaOutputSeekbar oplusExpMediaOutputSeekbar = this.mSeekBar;
            oplusExpMediaOutputSeekbar.setEnabled(true);
            oplusExpMediaOutputSeekbar.setOnTouchListener(new OplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda3(1));
            FrameLayout frameLayout = this.mIconAreaLayout;
            OplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda8 oplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda8 = new OplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda8(0);
            oplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda8.f$0 = this;
            VarHandle.storeStoreFence();
            frameLayout.setOnTouchListener(oplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda8);
            OplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda4 oplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda4 = new OplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda4(1);
            oplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda4.f$0 = this;
            oplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda4.f$1 = seekBarVolumeControl;
            VarHandle.storeStoreFence();
            this.mIconAreaLayout.setOnClickListener(oplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda4);
        }

        public final void initializeSeekbarVolume$1(MediaDevice mediaDevice, int i) {
            int i2;
            if (OplusExpMediaOutputAdapterLegacy.this.mIsDragging) {
                return;
            }
            OplusExpMediaOutputSeekbar oplusExpMediaOutputSeekbar = this.mSeekBar;
            if (oplusExpMediaOutputSeekbar.getVolume() == i || !((i2 = this.mLatestUpdateVolume) == -1 || i == i2)) {
                if (i == 0) {
                    oplusExpMediaOutputSeekbar.setProgress(oplusExpMediaOutputSeekbar.getMin());
                    updateMutedVolumeIcon(mediaDevice);
                }
            } else if (!this.mVolumeAnimator.isStarted()) {
                if (i == 0) {
                    updateMutedVolumeIcon(mediaDevice);
                } else {
                    updateUnmutedVolumeIcon(mediaDevice);
                }
                oplusExpMediaOutputSeekbar.setVolume(i);
                this.mLatestUpdateVolume = -1;
            }
            if (i == this.mLatestUpdateVolume) {
                this.mLatestUpdateVolume = -1;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:75:0x018b  */
        @Override // com.android.systemui.media.dialog.MediaOutputAdapterBase.MediaDeviceViewHolderBase
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void renderDeviceItem(com.android.settingslib.media.MediaDevice r17, com.android.systemui.media.dialog.MediaOutputAdapterBase.ConnectionState r18, boolean r19, com.android.systemui.media.dialog.MediaOutputAdapterBase.GroupStatus r20, com.android.systemui.media.dialog.MediaOutputAdapterBase.OngoingSessionStatus r21, android.view.View.OnClickListener r22, boolean r23, java.lang.String r24, android.graphics.drawable.Drawable r25) {
            /*
                Method dump skipped, instructions count: 569
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.media.qsdetail.OplusExpMediaOutputAdapterLegacy.MediaDeviceViewHolderLegacy.renderDeviceItem(com.android.settingslib.media.MediaDevice, com.android.systemui.media.dialog.MediaOutputAdapterBase$ConnectionState, boolean, com.android.systemui.media.dialog.MediaOutputAdapterBase$GroupStatus, com.android.systemui.media.dialog.MediaOutputAdapterBase$OngoingSessionStatus, android.view.View$OnClickListener, boolean, java.lang.String, android.graphics.drawable.Drawable):void");
        }

        public void setUpDeviceIcon(MediaDevice mediaDevice) {
            Executor executor = OplusExpMediaOutputAdapterLegacy.this.mBackgroundExecutor;
            OplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda2 oplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda2 = new OplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda2();
            oplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda2.f$0 = this;
            oplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda2.f$1 = mediaDevice;
            VarHandle.storeStoreFence();
            executor.execute(oplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda2);
        }

        public final void updateContainerContentA11yImportance(boolean z) {
            this.mContainerLayout.setFocusable(z);
            this.mContainerLayout.setImportantForAccessibility(z ? 1 : 2);
            this.mTextContent.setImportantForAccessibility(z ? 1 : 4);
        }

        public final void updateEndAreaVisibility(boolean z, boolean z2) {
            this.mEndTouchArea.setVisibility(z ? 0 : 8);
            if (z) {
                this.mCheckBox.setVisibility(z2 ? 0 : 8);
                this.mEndClickIcon.setVisibility(z2 ? 8 : 0);
            }
        }

        public final void updateEndAreaWithIcon(int i, int i2, View.OnClickListener onClickListener) {
            OplusExpMediaOutputAdapterLegacy oplusExpMediaOutputAdapterLegacy = OplusExpMediaOutputAdapterLegacy.this;
            this.mEndTouchArea.setBackgroundTintList(ColorStateList.valueOf(oplusExpMediaOutputAdapterLegacy.mMediaOutputColorSchemeLegacy.getColorSeekbarProgress()));
            this.mEndClickIcon.setImageTintList(ColorStateList.valueOf(oplusExpMediaOutputAdapterLegacy.mMediaOutputColorSchemeLegacy.getColorItemContent()));
            this.mEndClickIcon.setOnClickListener(onClickListener);
            Drawable drawable = this.mContext.getDrawable(i);
            this.mEndClickIcon.setImageDrawable(drawable);
            if (drawable instanceof AnimatedVectorDrawable) {
                ((AnimatedVectorDrawable) drawable).start();
            }
            this.mEndClickIcon.setContentDescription(this.mContext.getString(i2));
        }

        public final void updateItemBackground$1(MediaOutputAdapterBase.ConnectionState connectionState) {
            boolean z = connectionState == MediaOutputAdapterBase.ConnectionState.CONNECTED;
            boolean z2 = connectionState == MediaOutputAdapterBase.ConnectionState.CONNECTING;
            if (!this.mCornerAnimator.isRunning()) {
                this.mItemLayout.setBackground(this.mContext.getDrawable(z ? R.drawable.media_output_item_background_active : R.drawable.media_output_item_background).mutate());
            }
            OplusExpMediaOutputAdapterLegacy oplusExpMediaOutputAdapterLegacy = OplusExpMediaOutputAdapterLegacy.this;
            this.mItemLayout.setBackgroundTintList(ColorStateList.valueOf((z || z2) ? oplusExpMediaOutputAdapterLegacy.mMediaOutputColorSchemeLegacy.getColorConnectedItemBackground() : oplusExpMediaOutputAdapterLegacy.mMediaOutputColorSchemeLegacy.getColorItemBackground()));
        }

        public final void updateMutedVolumeIcon(MediaDevice mediaDevice) {
            this.mIconAreaLayout.setBackground(this.mContext.getDrawable(R.drawable.media_output_item_background_active));
            updateVolumeIcon(true, mediaDevice);
        }

        public final void updateSeekbarProgressBackground() {
            GradientDrawable gradientDrawable = (GradientDrawable) ((ClipDrawable) ((LayerDrawable) this.mSeekBar.getProgressDrawable()).findDrawableByLayerId(android.R.id.progress)).getDrawable();
            float f = this.mActiveRadius;
            gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, f, f, f, f, 0.0f, 0.0f});
        }

        public final void updateUnmutedVolumeIcon(MediaDevice mediaDevice) {
            this.mIconAreaLayout.setBackground(this.mContext.getDrawable(R.drawable.media_output_title_icon_area));
            updateVolumeIcon(false, mediaDevice);
        }

        public final void updateVolumeIcon(boolean z, MediaDevice mediaDevice) {
            this.mTitleIcon.setImageDrawable(this.mContext.getDrawable(mediaDevice instanceof InputMediaDevice ? z ? R.drawable.ic_mic_off : R.drawable.ic_mic_26dp : z ? R.drawable.media_output_icon_volume_off : R.drawable.media_output_icon_volume));
            ImageView imageView = this.mTitleIcon;
            OplusExpMediaOutputAdapterLegacy oplusExpMediaOutputAdapterLegacy = OplusExpMediaOutputAdapterLegacy.this;
            imageView.setImageTintList(ColorStateList.valueOf(oplusExpMediaOutputAdapterLegacy.mMediaOutputColorSchemeLegacy.getColorItemContent()));
            this.mIconAreaLayout.setBackgroundTintList(ColorStateList.valueOf(oplusExpMediaOutputAdapterLegacy.mMediaOutputColorSchemeLegacy.getColorSeekbarProgress()));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MediaGroupDividerViewHolderLegacy extends RecyclerView.ViewHolder {
        public final TextView mTitleText;

        public MediaGroupDividerViewHolderLegacy(View view) {
            super(view);
            this.mTitleText = (TextView) view.requireViewById(R.id.title);
        }
    }

    public MediaItem getConnectNewDeviceItem() {
        return MediaItem.PairMediaItem.INSTANCE;
    }

    public MediaSwitchingController getController() {
        return getMController();
    }

    public void getCurrentVolumeLevel() {
        AudioManager audioManager = this.mAudioManager;
        if (audioManager != null) {
            this.mCurrentVolumeLevel = audioManager.getStreamVolume(3);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i >= getMMediaItemList().size()) {
            PagedTileLayout$2$$ExternalSyntheticOutline0.m(i, "Incorrect position for item type: ", LogUtil.TAG_QS, "OplusExpMediaOutputAdapterLegacy");
            return 1;
        }
        MediaItem mediaItem = getMMediaItemList().get(i);
        if (mediaItem instanceof MediaItem.DeviceMediaItem) {
            return 0;
        }
        if (mediaItem instanceof MediaItem.GroupDividerMediaItem) {
            return 1;
        }
        if (mediaItem instanceof MediaItem.DeviceGroupMediaItem) {
            return 2;
        }
        return mediaItem instanceof MediaItem.PairMediaItem ? 3 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (i >= getItemCount()) {
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Incorrect position: ", " list size: ");
            sbM.append(getItemCount());
            LogUtil.i(LogUtil.TAG_QS, "OplusExpMediaOutputAdapterLegacy", sbM.toString());
            return;
        }
        MediaItem mediaItem = getMMediaItemList().get(i);
        LogUtil.i(LogUtil.TAG_QS, "OplusExpMediaOutputAdapterLegacy", "onBindViewHolder currentMediaItem: " + mediaItem);
        Objects.requireNonNull(mediaItem);
        int i2 = 0;
        Objects.checkIndex(0, 5);
        int i3 = 1;
        if (mediaItem instanceof MediaItem.DeviceMediaItem) {
            MediaItem.DeviceMediaItem deviceMediaItem = (MediaItem.DeviceMediaItem) mediaItem;
            MediaDeviceViewHolderLegacy mediaDeviceViewHolderLegacy = (MediaDeviceViewHolderLegacy) viewHolder;
            mediaDeviceViewHolderLegacy.getClass();
            mediaDeviceViewHolderLegacy.mDeviceId = deviceMediaItem.getMediaDevice().getId();
            mediaDeviceViewHolderLegacy.mItemLayout.setVisibility(0);
            mediaDeviceViewHolderLegacy.mCheckBox.setVisibility(8);
            mediaDeviceViewHolderLegacy.mStatusIcon.setVisibility(8);
            mediaDeviceViewHolderLegacy.mEndTouchArea.setVisibility(8);
            mediaDeviceViewHolderLegacy.mEndClickIcon.setVisibility(8);
            mediaDeviceViewHolderLegacy.mContainerLayout.setOnClickListener(null);
            TextView textView = mediaDeviceViewHolderLegacy.mTitleText;
            OplusExpMediaOutputAdapterLegacy oplusExpMediaOutputAdapterLegacy = OplusExpMediaOutputAdapterLegacy.this;
            textView.setTextColor(oplusExpMediaOutputAdapterLegacy.mMediaOutputColorSchemeLegacy.getColorItemContent());
            mediaDeviceViewHolderLegacy.mSubTitleText.setTextColor(oplusExpMediaOutputAdapterLegacy.mMediaOutputColorSchemeLegacy.getColorItemContent());
            mediaDeviceViewHolderLegacy.mVolumeValueText.setTextColor(oplusExpMediaOutputAdapterLegacy.mMediaOutputColorSchemeLegacy.getColorItemContent());
            mediaDeviceViewHolderLegacy.mIconAreaLayout.setBackground(null);
            mediaDeviceViewHolderLegacy.mIconAreaLayout.setOnClickListener(null);
            mediaDeviceViewHolderLegacy.mIconAreaLayout.setClickable(false);
            OplusExpMediaOutputSeekbar oplusExpMediaOutputSeekbar = mediaDeviceViewHolderLegacy.mSeekBar;
            oplusExpMediaOutputSeekbar.setProgressTintList(ColorStateList.valueOf(oplusExpMediaOutputAdapterLegacy.mMediaOutputColorSchemeLegacy.getColorSeekbarProgress()));
            ((LayerDrawable) oplusExpMediaOutputSeekbar.getProgressDrawable()).findDrawableByLayerId(R.id.contrast_dot).setTintList(ColorStateList.valueOf(oplusExpMediaOutputAdapterLegacy.mMediaOutputColorSchemeLegacy.getColorItemContent()));
            mediaDeviceViewHolderLegacy.updateContainerContentA11yImportance(true);
            mediaDeviceViewHolderLegacy.renderItem(deviceMediaItem, i);
            return;
        }
        if (mediaItem instanceof MediaItem.GroupDividerMediaItem) {
            MediaGroupDividerViewHolderLegacy mediaGroupDividerViewHolderLegacy = (MediaGroupDividerViewHolderLegacy) viewHolder;
            String title = ((MediaItem.GroupDividerMediaItem) mediaItem).getTitle();
            mediaGroupDividerViewHolderLegacy.mTitleText.setTextColor(OplusExpMediaOutputAdapterLegacy.this.mMediaOutputColorSchemeLegacy.getColorItemContent());
            mediaGroupDividerViewHolderLegacy.mTitleText.setText(title);
            return;
        }
        if (mediaItem instanceof MediaItem.PairMediaItem) {
            MediaDeviceViewHolderLegacy mediaDeviceViewHolderLegacy2 = (MediaDeviceViewHolderLegacy) viewHolder;
            TextView textView2 = mediaDeviceViewHolderLegacy2.mTitleText;
            OplusExpMediaOutputAdapterLegacy oplusExpMediaOutputAdapterLegacy2 = OplusExpMediaOutputAdapterLegacy.this;
            textView2.setTextColor(oplusExpMediaOutputAdapterLegacy2.mMediaOutputColorSchemeLegacy.getColorItemContent());
            mediaDeviceViewHolderLegacy2.mCheckBox.setVisibility(8);
            mediaDeviceViewHolderLegacy2.mTitleText.setText(mediaDeviceViewHolderLegacy2.mContext.getText(R.string.media_output_dialog_pairing_new));
            mediaDeviceViewHolderLegacy2.updateItemBackground$1(MediaOutputAdapterBase.ConnectionState.DISCONNECTED);
            mediaDeviceViewHolderLegacy2.mTitleIcon.setImageDrawable(mediaDeviceViewHolderLegacy2.mContext.getDrawable(R.drawable.ic_add));
            mediaDeviceViewHolderLegacy2.mTitleIcon.setImageTintList(ColorStateList.valueOf(oplusExpMediaOutputAdapterLegacy2.mMediaOutputColorSchemeLegacy.getColorItemContent()));
            ViewGroup viewGroup = mediaDeviceViewHolderLegacy2.mContainerLayout;
            MediaSwitchingController mController = oplusExpMediaOutputAdapterLegacy2.getMController();
            Objects.requireNonNull(mController);
            OplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda6 oplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda6 = new OplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda6(i3);
            oplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda6.f$0 = mController;
            VarHandle.storeStoreFence();
            viewGroup.setOnClickListener(oplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda6);
            return;
        }
        if (mediaItem instanceof MediaItem.DeviceGroupMediaItem) {
            MediaDeviceViewHolderLegacy mediaDeviceViewHolderLegacy3 = (MediaDeviceViewHolderLegacy) viewHolder;
            OplusExpMediaOutputAdapterLegacy oplusExpMediaOutputAdapterLegacy3 = OplusExpMediaOutputAdapterLegacy.this;
            String string = oplusExpMediaOutputAdapterLegacy3.getMController().getSessionName() == null ? "" : oplusExpMediaOutputAdapterLegacy3.getMController().getSessionName().toString();
            mediaDeviceViewHolderLegacy3.mTitleText.setText(string);
            mediaDeviceViewHolderLegacy3.updateUnmutedVolumeIcon(null);
            String string2 = mediaDeviceViewHolderLegacy3.mContext.getString(R.string.accessibility_cast_name, string);
            mediaDeviceViewHolderLegacy3.updateSeekbarProgressBackground();
            OplusExpMediaOutputSeekbar oplusExpMediaOutputSeekbar2 = mediaDeviceViewHolderLegacy3.mSeekBar;
            oplusExpMediaOutputSeekbar2.setVisibility(0);
            MediaDeviceViewHolderLegacy.AnonymousClass3 anonymousClass3 = new MediaDeviceViewHolderLegacy.AnonymousClass3();
            anonymousClass3.this$1 = mediaDeviceViewHolderLegacy3;
            VarHandle.storeStoreFence();
            if (oplusExpMediaOutputAdapterLegacy3.getMController().isVolumeControlEnabledForSession()) {
                mediaDeviceViewHolderLegacy3.enableSeekBar(anonymousClass3);
            } else {
                mediaDeviceViewHolderLegacy3.disableSeekBar();
            }
            oplusExpMediaOutputSeekbar2.setMaxVolume(oplusExpMediaOutputAdapterLegacy3.getMController().getSessionVolumeMax());
            mediaDeviceViewHolderLegacy3.initializeSeekbarVolume$1(null, oplusExpMediaOutputAdapterLegacy3.getMController().getSessionVolume());
            oplusExpMediaOutputSeekbar2.setOnSeekBarChangeListener(new MediaDeviceViewHolderLegacy.AnonymousClass2(mediaDeviceViewHolderLegacy3, null, anonymousClass3, 1));
            mediaDeviceViewHolderLegacy3.updateContainerContentA11yImportance(false);
            oplusExpMediaOutputSeekbar2.setContentDescription(string2);
            OplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda6 oplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda62 = new OplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda6(i2);
            oplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda62.f$0 = mediaDeviceViewHolderLegacy3;
            VarHandle.storeStoreFence();
            mediaDeviceViewHolderLegacy3.updateEndAreaWithIcon(R.drawable.media_output_item_expand_group, R.string.accessibility_expand_group, oplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda62);
            mediaDeviceViewHolderLegacy3.updateEndAreaVisibility(true, false);
            mediaDeviceViewHolderLegacy3.updateItemBackground$1(MediaOutputAdapterBase.ConnectionState.CONNECTED);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        this.mHolderView = LayoutInflater.from(viewGroup.getContext()).inflate((i == 0 || i == 2 || i == 3) ? R.layout.media_output_list_item_advanced : R.layout.media_output_list_group_divider, viewGroup, false);
        return i != 1 ? new MediaDeviceViewHolderLegacy(this.mHolderView, context) : new MediaGroupDividerViewHolderLegacy(this.mHolderView);
    }

    public void setCurrentVolumeLevel(int i) {
        this.mCurrentVolumeLevel = i;
    }

    public void setMediaOutputColorSchemeLegacy(OplusExpMediaOutputColorSchemeLegacy oplusExpMediaOutputColorSchemeLegacy) {
        this.mMediaOutputColorSchemeLegacy = oplusExpMediaOutputColorSchemeLegacy;
    }

    public final void updateItems() {
        getMMediaItemList().clear();
        getMMediaItemList().addAll(getMController().getMediaItemList());
        List<MediaItem> mMediaItemList = getMMediaItemList();
        MediaItem connectNewDeviceItem = getConnectNewDeviceItem();
        if (connectNewDeviceItem != null) {
            mMediaItemList.add(connectNewDeviceItem);
        }
        notifyDataSetChanged();
    }
}
