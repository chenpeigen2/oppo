package com.android.systemui.media.controls.ui.binder;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.graphics.drawable.Drawable;
import android.text.format.DateUtils;
import androidx.lifecycle.Observer;
import com.android.app.animation.Interpolators;
import com.android.app.tracing.TraceStateLogger;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.R;
import com.android.systemui.media.controls.ui.drawable.SquigglyProgress;
import com.android.systemui.media.controls.ui.view.MediaViewHolder;
import com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel;
import com.google.android.setupdesign.view.GradientCircularProgressIndicator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class SeekBarObserver implements Observer {
    public static final Companion Companion = new Companion();
    private final MediaViewHolder holder;
    public final int seekBarDisabledHeight;
    public final int seekBarDisabledVerticalPadding;
    public final int seekBarEnabledMaxHeight;
    public final int seekBarEnabledVerticalPadding;
    private Animator seekBarResetAnimator;
    private final TraceStateLogger playingStateLogger = new TraceStateLogger("SeekBarObserver#playing", false, false, false, 14);
    private final TraceStateLogger listeningStateLogger = new TraceStateLogger("SeekBarObserver#listening", false, false, false, 14);
    public boolean animationEnabled = true;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getRESET_ANIMATION_DURATION_MS$annotations() {
        }

        public static /* synthetic */ void getRESET_ANIMATION_THRESHOLD_MS$annotations() {
        }

        public final int getRESET_ANIMATION_DURATION_MS() {
            return 750;
        }

        public final int getRESET_ANIMATION_THRESHOLD_MS() {
            return 250;
        }
    }

    public SeekBarObserver(MediaViewHolder mediaViewHolder) {
        this.holder = mediaViewHolder;
        this.seekBarEnabledMaxHeight = mediaViewHolder.getSeekBar().getContext().getResources().getDimensionPixelSize(R.dimen.qs_media_enabled_seekbar_height);
        this.seekBarDisabledHeight = mediaViewHolder.getSeekBar().getContext().getResources().getDimensionPixelSize(R.dimen.qs_media_disabled_seekbar_height);
        this.seekBarEnabledVerticalPadding = mediaViewHolder.getSeekBar().getContext().getResources().getDimensionPixelSize(R.dimen.qs_media_session_enabled_seekbar_vertical_padding);
        this.seekBarDisabledVerticalPadding = mediaViewHolder.getSeekBar().getContext().getResources().getDimensionPixelSize(R.dimen.qs_media_session_disabled_seekbar_vertical_padding);
        float dimensionPixelSize = mediaViewHolder.getSeekBar().getContext().getResources().getDimensionPixelSize(R.dimen.qs_media_seekbar_progress_wavelength);
        float dimensionPixelSize2 = mediaViewHolder.getSeekBar().getContext().getResources().getDimensionPixelSize(R.dimen.qs_media_seekbar_progress_amplitude);
        float dimensionPixelSize3 = mediaViewHolder.getSeekBar().getContext().getResources().getDimensionPixelSize(R.dimen.qs_media_seekbar_progress_phase);
        float dimensionPixelSize4 = mediaViewHolder.getSeekBar().getContext().getResources().getDimensionPixelSize(R.dimen.qs_media_seekbar_progress_stroke_width);
        Drawable progressDrawable = mediaViewHolder.getSeekBar().getProgressDrawable();
        SquigglyProgress squigglyProgress = progressDrawable instanceof SquigglyProgress ? (SquigglyProgress) progressDrawable : null;
        if (squigglyProgress != null) {
            squigglyProgress.setWaveLength(dimensionPixelSize);
            squigglyProgress.setLineAmplitude(dimensionPixelSize2);
            squigglyProgress.setPhaseSpeed(dimensionPixelSize3);
            squigglyProgress.setStrokeWidth(dimensionPixelSize4);
        }
    }

    public static final int getRESET_ANIMATION_DURATION_MS() {
        return Companion.getRESET_ANIMATION_DURATION_MS();
    }

    public static final int getRESET_ANIMATION_THRESHOLD_MS() {
        return Companion.getRESET_ANIMATION_THRESHOLD_MS();
    }

    @VisibleForTesting
    public Animator buildResetAnimator(int i) {
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this.holder.getSeekBar(), GradientCircularProgressIndicator.STATE_PROGRESS, this.holder.getSeekBar().getProgress(), i + 750);
        objectAnimatorOfInt.setAutoCancel(true);
        objectAnimatorOfInt.setDuration(750L);
        objectAnimatorOfInt.setInterpolator(Interpolators.EMPHASIZED);
        return objectAnimatorOfInt;
    }

    public final boolean getAnimationEnabled() {
        return this.animationEnabled;
    }

    public final int getSeekBarDisabledHeight() {
        return this.seekBarDisabledHeight;
    }

    public final int getSeekBarDisabledVerticalPadding() {
        return this.seekBarDisabledVerticalPadding;
    }

    public final int getSeekBarEnabledMaxHeight() {
        return this.seekBarEnabledMaxHeight;
    }

    public final int getSeekBarEnabledVerticalPadding() {
        return this.seekBarEnabledVerticalPadding;
    }

    public final Animator getSeekBarResetAnimator() {
        return this.seekBarResetAnimator;
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(SeekBarViewModel.Progress progress) {
        Drawable progressDrawable = this.holder.getSeekBar().getProgressDrawable();
        SquigglyProgress squigglyProgress = progressDrawable instanceof SquigglyProgress ? (SquigglyProgress) progressDrawable : null;
        if (!progress.getEnabled()) {
            int maxHeight = this.holder.getSeekBar().getMaxHeight();
            int i = this.seekBarDisabledHeight;
            if (maxHeight != i) {
                this.holder.getSeekBar().setMaxHeight(i);
                setVerticalPadding(this.seekBarDisabledVerticalPadding);
            }
            this.holder.getSeekBar().setEnabled(false);
            if (squigglyProgress != null) {
                squigglyProgress.setAnimate(false);
            }
            this.holder.getSeekBar().getThumb().setAlpha(0);
            this.holder.getSeekBar().setProgress(0);
            this.holder.getSeekBar().setContentDescription("");
            this.holder.getScrubbingElapsedTimeView().setText("");
            this.holder.getScrubbingTotalTimeView().setText("");
            return;
        }
        this.playingStateLogger.log(String.valueOf(progress.getPlaying()));
        this.listeningStateLogger.log(String.valueOf(progress.getListening()));
        this.holder.getSeekBar().getThumb().setAlpha(progress.getSeekAvailable() ? 255 : 0);
        this.holder.getSeekBar().setEnabled(progress.getSeekAvailable());
        if (squigglyProgress != null) {
            squigglyProgress.setAnimate(progress.getPlaying() && !progress.getScrubbing() && this.animationEnabled && progress.getListening());
        }
        if (squigglyProgress != null) {
            squigglyProgress.setTransitionEnabled(true ^ progress.getSeekAvailable());
        }
        int maxHeight2 = this.holder.getSeekBar().getMaxHeight();
        int i2 = this.seekBarEnabledMaxHeight;
        if (maxHeight2 != i2) {
            this.holder.getSeekBar().setMaxHeight(i2);
            setVerticalPadding(this.seekBarEnabledVerticalPadding);
        }
        this.holder.getSeekBar().setMax(progress.getDuration());
        if (progress.getScrubbing()) {
            this.holder.getScrubbingTotalTimeView().setText(DateUtils.formatElapsedTime(progress.getDuration() / 1000));
        }
        Integer elapsedTime = progress.getElapsedTime();
        if (elapsedTime != null) {
            int iIntValue = elapsedTime.intValue();
            if (!progress.getScrubbing()) {
                Animator animator = this.seekBarResetAnimator;
                if (!(animator != null ? animator.isRunning() : false)) {
                    if (iIntValue > 250 || this.holder.getSeekBar().getProgress() <= 250) {
                        this.holder.getSeekBar().setProgress(iIntValue);
                    } else {
                        Animator animatorBuildResetAnimator = buildResetAnimator(iIntValue);
                        animatorBuildResetAnimator.start();
                        this.seekBarResetAnimator = animatorBuildResetAnimator;
                    }
                }
            }
            if (progress.getScrubbing()) {
                this.holder.getScrubbingElapsedTimeView().setText(DateUtils.formatElapsedTime(iIntValue / 1000));
            }
        }
    }

    public final void setAnimationEnabled(boolean z) {
        this.animationEnabled = z;
    }

    public final void setSeekBarResetAnimator(Animator animator) {
        this.seekBarResetAnimator = animator;
    }

    public final void setVerticalPadding(int i) {
        this.holder.getSeekBar().setPadding(this.holder.getSeekBar().getPaddingLeft(), i, this.holder.getSeekBar().getPaddingRight(), this.holder.getSeekBar().getPaddingBottom());
    }

    public final void updateContentDescription(CharSequence charSequence, CharSequence charSequence2) {
        this.holder.getSeekBar().setContentDescription(this.holder.getSeekBar().getContext().getString(R.string.controls_media_seekbar_description, charSequence, charSequence2));
    }
}
