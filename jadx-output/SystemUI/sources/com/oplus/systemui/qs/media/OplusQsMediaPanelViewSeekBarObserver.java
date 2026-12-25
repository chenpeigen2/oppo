package com.oplus.systemui.qs.media;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.format.DateUtils;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.android.systemui.R;
import com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplusos.systemui.common.model.MediaPanelData;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsMediaPanelViewSeekBarObserver implements Observer {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQsMediaPanelViewSeekBarObserver";
    private final Context context;
    private final SepQsLargeMediaPanelView oplusQsMediaPanelView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusQsMediaPanelViewSeekBarObserver(Context context, SepQsLargeMediaPanelView sepQsLargeMediaPanelView) {
        this.context = context;
        this.oplusQsMediaPanelView = sepQsLargeMediaPanelView;
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(SeekBarViewModel.Progress progress) {
        Drawable thumb;
        Drawable thumb2;
        boolean enabled = progress.getEnabled();
        SepQsLargeMediaPanelView sepQsLargeMediaPanelView = this.oplusQsMediaPanelView;
        if (!enabled) {
            COUISeekBar seekBar = sepQsLargeMediaPanelView.getSeekBar();
            if (seekBar != null) {
                seekBar.setEnabled(false);
            }
            COUISeekBar seekBar2 = this.oplusQsMediaPanelView.getSeekBar();
            if (seekBar2 != null && (thumb2 = seekBar2.getThumb()) != null) {
                thumb2.setAlpha(0);
            }
            COUISeekBar seekBar3 = this.oplusQsMediaPanelView.getSeekBar();
            if (seekBar3 != null) {
                seekBar3.setProgress(0);
            }
            TextView currentTime = this.oplusQsMediaPanelView.getCurrentTime();
            if (currentTime != null) {
                currentTime.setText(this.context.getString(R.string.qs_media_time_string_none));
            }
            TextView totalTime = this.oplusQsMediaPanelView.getTotalTime();
            if (totalTime != null) {
                totalTime.setText(this.context.getString(R.string.qs_media_time_string_none));
            }
            COUISeekBar seekBar4 = this.oplusQsMediaPanelView.getSeekBar();
            if (seekBar4 != null) {
                seekBar4.setContentDescription("");
                return;
            }
            return;
        }
        COUISeekBar seekBar5 = sepQsLargeMediaPanelView.getSeekBar();
        if (seekBar5 != null && (thumb = seekBar5.getThumb()) != null) {
            thumb.setAlpha(progress.isShowThumb ? 255 : 0);
        }
        COUISeekBar seekBar6 = this.oplusQsMediaPanelView.getSeekBar();
        if (seekBar6 != null) {
            seekBar6.setEnabled(progress.getSeekAvailable());
        }
        COUISeekBar seekBar7 = this.oplusQsMediaPanelView.getSeekBar();
        if (seekBar7 != null) {
            seekBar7.setMax(progress.getDuration());
        }
        String elapsedTime = DateUtils.formatElapsedTime(progress.getDuration() / 1000);
        TextView totalTime2 = this.oplusQsMediaPanelView.getTotalTime();
        if (totalTime2 != null) {
            totalTime2.setText(elapsedTime);
        }
        MediaPanelData mediaPanelData = this.oplusQsMediaPanelView.getMediaPanelData();
        if (mediaPanelData != null) {
            mediaPanelData.setTotalTime(elapsedTime);
        }
        MediaPanelData mediaPanelData2 = this.oplusQsMediaPanelView.getMediaPanelData();
        if (mediaPanelData2 != null) {
            mediaPanelData2.setLen(Integer.valueOf(progress.getDuration()));
        }
        Integer elapsedTime2 = progress.getElapsedTime();
        if (elapsedTime2 != null) {
            int iIntValue = elapsedTime2.intValue();
            COUISeekBar seekBar8 = this.oplusQsMediaPanelView.getSeekBar();
            if (seekBar8 != null) {
                seekBar8.setProgress(iIntValue);
            }
            String elapsedTime3 = DateUtils.formatElapsedTime(iIntValue / 1000);
            TextView currentTime2 = this.oplusQsMediaPanelView.getCurrentTime();
            if (currentTime2 != null) {
                currentTime2.setText(elapsedTime3);
            }
            MediaPanelData mediaPanelData3 = this.oplusQsMediaPanelView.getMediaPanelData();
            if (mediaPanelData3 != null) {
                mediaPanelData3.setCurrentTime(elapsedTime3);
            }
            MediaPanelData mediaPanelData4 = this.oplusQsMediaPanelView.getMediaPanelData();
            if (mediaPanelData4 != null) {
                mediaPanelData4.setPosition(Integer.valueOf(iIntValue));
            }
        }
    }
}
