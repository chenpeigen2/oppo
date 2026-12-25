package com.oplus.systemui.qs.media;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.android.systemui.R;
import com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel;
import com.coui.appcompat.seekbar.COUIIntentSeekBar;
import com.oplus.systemui.qs.media.OplusMediaViewPagerAdapter;
import com.oplus.systemui.utils.Util;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusQsSeekBarObserver implements Observer {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQsSeekBarObserver";
    private final Context context;
    private final OplusMediaViewPagerAdapter.OplusMediaViewHolder holder;
    public int lastDuration;
    public int lastElapsedTime;
    public long lastUserSeekUptimeMs;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public OplusQsSeekBarObserver(Context context, OplusMediaViewPagerAdapter.OplusMediaViewHolder oplusMediaViewHolder) {
        this.context = context;
        this.holder = oplusMediaViewHolder;
    }

    public final int getLastDuration() {
        return this.lastDuration;
    }

    public final int getLastElapsedTime() {
        return this.lastElapsedTime;
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(SeekBarViewModel.Progress progress) {
        COUIIntentSeekBar mSeekBar;
        Drawable thumb;
        Drawable thumb2;
        boolean enabled = progress.getEnabled();
        OplusMediaViewPagerAdapter.OplusMediaViewHolder oplusMediaViewHolder = this.holder;
        boolean z = false;
        if (!enabled) {
            COUIIntentSeekBar mSeekBar2 = oplusMediaViewHolder.getMSeekBar();
            if (mSeekBar2 != null) {
                mSeekBar2.setEnabled(false);
            }
            COUIIntentSeekBar mSeekBar3 = this.holder.getMSeekBar();
            if (mSeekBar3 != null && (thumb2 = mSeekBar3.getThumb()) != null) {
                thumb2.setAlpha(0);
            }
            COUIIntentSeekBar mSeekBar4 = this.holder.getMSeekBar();
            if (mSeekBar4 != null) {
                mSeekBar4.setProgress(0);
            }
            TextView mCurrentTime = this.holder.getMCurrentTime();
            if (mCurrentTime != null) {
                mCurrentTime.setText(this.context.getString(R.string.qs_media_time_string_none));
            }
            TextView mTotalTime = this.holder.getMTotalTime();
            if (mTotalTime != null) {
                mTotalTime.setText(this.context.getString(R.string.qs_media_time_string_none));
            }
            COUIIntentSeekBar mSeekBar5 = this.holder.getMSeekBar();
            if (mSeekBar5 != null) {
                mSeekBar5.setContentDescription("");
                return;
            }
            return;
        }
        COUIIntentSeekBar mSeekBar6 = oplusMediaViewHolder.getMSeekBar();
        if (mSeekBar6 != null && (thumb = mSeekBar6.getThumb()) != null) {
            thumb.setAlpha(progress.isShowThumb ? 255 : 0);
        }
        COUIIntentSeekBar mSeekBar7 = this.holder.getMSeekBar();
        if (mSeekBar7 != null) {
            mSeekBar7.setEnabled(progress.getSeekAvailable());
        }
        COUIIntentSeekBar mSeekBar8 = this.holder.getMSeekBar();
        if ((mSeekBar8 == null || progress.getDuration() != mSeekBar8.getMax()) && (mSeekBar = this.holder.getMSeekBar()) != null) {
            Integer elapsedTime = progress.getElapsedTime();
            mSeekBar.setProgress(elapsedTime != null ? elapsedTime.intValue() : 0);
        }
        COUIIntentSeekBar mSeekBar9 = this.holder.getMSeekBar();
        if (mSeekBar9 != null) {
            mSeekBar9.setMax(progress.getDuration());
        }
        String duration = Util.formatDuration(progress.getDuration());
        TextView mTotalTime2 = this.holder.getMTotalTime();
        if (mTotalTime2 != null) {
            mTotalTime2.setText(duration);
        }
        Integer elapsedTime2 = progress.getElapsedTime();
        if (elapsedTime2 != null) {
            int iIntValue = elapsedTime2.intValue();
            if (progress.getScrubbing()) {
                return;
            }
            int duration2 = progress.getDuration();
            if (this.lastUserSeekUptimeMs > 0 && SystemClock.uptimeMillis() - this.lastUserSeekUptimeMs < 1000) {
                z = true;
            } else {
                int i = this.lastElapsedTime;
                if (iIntValue > i || duration2 != this.lastDuration) {
                    this.lastElapsedTime = iIntValue;
                    this.lastDuration = duration2;
                } else {
                    int i2 = (int) ((iIntValue / 1000) - (i / 1000));
                    if (-1 <= i2 && i2 < 1) {
                        z = true;
                    }
                    if (!z) {
                        this.lastElapsedTime = iIntValue;
                        this.lastDuration = duration2;
                    }
                }
            }
            if (z) {
                return;
            }
            COUIIntentSeekBar mSeekBar10 = this.holder.getMSeekBar();
            if (mSeekBar10 != null) {
                mSeekBar10.setProgress(iIntValue);
            }
            this.holder.updateTextContent(Integer.valueOf(iIntValue));
            String duration3 = Util.formatDuration(iIntValue);
            TextView mCurrentTime2 = this.holder.getMCurrentTime();
            if (mCurrentTime2 != null) {
                mCurrentTime2.setText(duration3);
            }
        }
    }

    public final void setLastDuration(int i) {
        this.lastDuration = i;
    }

    public final void setLastElapsedTime(int i) {
        this.lastElapsedTime = i;
    }
}
