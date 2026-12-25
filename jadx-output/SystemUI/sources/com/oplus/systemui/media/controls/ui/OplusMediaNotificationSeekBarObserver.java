package com.oplus.systemui.media.controls.ui;

import android.animation.Animator;
import android.widget.AbsSeekBar;
import android.widget.TextView;
import com.android.systemui.R;
import com.android.systemui.media.controls.models.player.OplusMediaLyricData;
import com.android.systemui.media.controls.ui.binder.SeekBarObserver;
import com.android.systemui.media.controls.ui.view.MediaViewHolder;
import com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel;
import com.oplus.systemui.utils.Util;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaNotificationSeekBarObserver extends SeekBarObserver {
    public static final Companion Companion = new Companion();
    private static final String PROGRESS_TEXT = "--:--";
    private final MediaViewHolder holder;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusMediaNotificationSeekBarObserver(MediaViewHolder mediaViewHolder) {
        super(mediaViewHolder);
        this.holder = mediaViewHolder;
    }

    @Override // com.android.systemui.media.controls.ui.binder.SeekBarObserver, androidx.lifecycle.Observer
    public void onChanged(SeekBarViewModel.Progress progress) {
        String string;
        this.holder.getSeekBar().getThumb().setAlpha(0);
        boolean enabled = progress.getEnabled();
        boolean z = progress.isPanoramicAod;
        MediaViewHolder mediaViewHolder = this.holder;
        String string2 = PROGRESS_TEXT;
        if (!enabled) {
            mediaViewHolder.getSeekBar().setEnabled(false);
            AbsSeekBar seekBar = this.holder.getSeekBar();
            Integer elapsedTime = progress.getElapsedTime();
            seekBar.setProgress(elapsedTime != null ? elapsedTime.intValue() : 0);
            this.holder.getSeekBar().setMax(progress.getDuration());
            this.holder.getSeekBar().setContentDescription("");
            TextView scrubbingElapsedTimeView = this.holder.getScrubbingElapsedTimeView();
            if (z || !progress.getSeekAvailable()) {
                string = PROGRESS_TEXT;
            } else {
                string = this.holder.getPlayer().getContext().getString(R.string.qs_media_start_time_string);
                string.getClass();
            }
            scrubbingElapsedTimeView.setText(string);
            TextView scrubbingTotalTimeView = this.holder.getScrubbingTotalTimeView();
            if (!z && progress.getSeekAvailable()) {
                string2 = this.holder.getPlayer().getContext().getString(R.string.qs_media_end_time_string);
                string2.getClass();
            }
            scrubbingTotalTimeView.setText(string2);
            return;
        }
        mediaViewHolder.getSeekBar().setEnabled(progress.getSeekAvailable());
        this.holder.getSeekBar().setMax(progress.getDuration());
        String duration = Util.formatDuration(progress.getDuration());
        this.holder.getScrubbingTotalTimeView().setText((z || !progress.getSeekAvailable()) ? PROGRESS_TEXT : duration);
        Integer elapsedTime2 = progress.getElapsedTime();
        if (elapsedTime2 != null) {
            int iIntValue = elapsedTime2.intValue();
            if (!progress.getScrubbing()) {
                Animator seekBarResetAnimator = getSeekBarResetAnimator();
                if (!(seekBarResetAnimator != null ? seekBarResetAnimator.isRunning() : false)) {
                    SeekBarObserver.Companion companion = SeekBarObserver.Companion;
                    if (iIntValue > companion.getRESET_ANIMATION_THRESHOLD_MS() || this.holder.getSeekBar().getProgress() <= companion.getRESET_ANIMATION_THRESHOLD_MS()) {
                        boolean seekAvailable = progress.getSeekAvailable();
                        MediaViewHolder mediaViewHolder2 = this.holder;
                        if (seekAvailable) {
                            mediaViewHolder2.getSeekBar().setProgress(iIntValue);
                        } else {
                            mediaViewHolder2.getSeekBar().setProgress(0);
                        }
                    } else {
                        Animator animatorBuildResetAnimator = buildResetAnimator(iIntValue);
                        animatorBuildResetAnimator.start();
                        setSeekBarResetAnimator(animatorBuildResetAnimator);
                    }
                }
            }
            String duration2 = Util.formatDuration(iIntValue);
            TextView scrubbingElapsedTimeView2 = this.holder.getScrubbingElapsedTimeView();
            if (!z && progress.getSeekAvailable()) {
                string2 = duration2;
            }
            scrubbingElapsedTimeView2.setText(string2);
            this.holder.getSeekBar().setContentDescription(this.holder.getSeekBar().getContext().getString(R.string.controls_media_seekbar_description, duration2, duration));
        }
        OplusMediaLyricData lyricData = progress.getLyricData();
        if (lyricData != null) {
            MediaViewHolder mediaViewHolder3 = this.holder;
            long progress2 = mediaViewHolder3.getSeekBar().getProgress();
            if (lyricData.isEnabled(z ? 4 : 16)) {
                mediaViewHolder3.getTitleText().setText(lyricData.getCurrentLyric(progress2));
                mediaViewHolder3.getArtistText().setText(lyricData.getSongInfo());
            }
        }
    }
}
