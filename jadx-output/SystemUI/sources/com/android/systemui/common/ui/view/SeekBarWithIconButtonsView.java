package com.android.systemui.common.ui.view;

import android.annotation.Nullable;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.R;
import com.android.systemui.res.R$styleable;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class SeekBarWithIconButtonsView extends LinearLayout {
    public final ImageView mIconEnd;
    public final ImageView mIconStart;
    public final int mSeekBarChangeMagnitude;
    public final SeekBarChangeListener mSeekBarListener;
    public final SeekBar mSeekbar;
    public boolean mSetProgressFromButtonFlag;
    public String[] mStateLabels;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnSeekBarWithIconButtonsChangeListener extends SeekBar.OnSeekBarChangeListener {
        void onUserInteractionFinalized(SeekBar seekBar, int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    public class SeekBarChangeListener implements SeekBar.OnSeekBarChangeListener {
        public OnSeekBarWithIconButtonsChangeListener mOnSeekBarChangeListener;
        public boolean mSeekByTouch;
        public /* synthetic */ SeekBarWithIconButtonsView this$0;

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            SeekBarWithIconButtonsView seekBarWithIconButtonsView = this.this$0;
            if (seekBarWithIconButtonsView.mStateLabels != null) {
                SeekBar seekBar2 = seekBarWithIconButtonsView.mSeekbar;
                int progress = seekBar2.getProgress();
                String[] strArr = seekBarWithIconButtonsView.mStateLabels;
                seekBar2.setStateDescription(progress < strArr.length ? strArr[seekBarWithIconButtonsView.mSeekbar.getProgress()] : "");
            }
            OnSeekBarWithIconButtonsChangeListener onSeekBarWithIconButtonsChangeListener = this.mOnSeekBarChangeListener;
            if (onSeekBarWithIconButtonsChangeListener != null) {
                SeekBarWithIconButtonsView seekBarWithIconButtonsView2 = this.this$0;
                if (seekBarWithIconButtonsView2.mSetProgressFromButtonFlag) {
                    seekBarWithIconButtonsView2.mSetProgressFromButtonFlag = false;
                    onSeekBarWithIconButtonsChangeListener.onProgressChanged(seekBar, i, true);
                    this.mOnSeekBarChangeListener.onUserInteractionFinalized(seekBar, 1);
                } else {
                    onSeekBarWithIconButtonsChangeListener.onProgressChanged(seekBar, i, z);
                    if (!this.mSeekByTouch && z) {
                        this.mOnSeekBarChangeListener.onUserInteractionFinalized(seekBar, 0);
                    }
                }
            }
            this.this$0.updateIconViewIfNeeded(i);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(SeekBar seekBar) {
            this.mSeekByTouch = true;
            OnSeekBarWithIconButtonsChangeListener onSeekBarWithIconButtonsChangeListener = this.mOnSeekBarChangeListener;
            if (onSeekBarWithIconButtonsChangeListener != null) {
                onSeekBarWithIconButtonsChangeListener.onStartTrackingTouch(seekBar);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(SeekBar seekBar) {
            this.mSeekByTouch = false;
            OnSeekBarWithIconButtonsChangeListener onSeekBarWithIconButtonsChangeListener = this.mOnSeekBarChangeListener;
            if (onSeekBarWithIconButtonsChangeListener != null) {
                onSeekBarWithIconButtonsChangeListener.onStopTrackingTouch(seekBar);
                this.mOnSeekBarChangeListener.onUserInteractionFinalized(seekBar, 0);
            }
        }

        public void setOnSeekBarWithIconButtonsChangeListener(OnSeekBarWithIconButtonsChangeListener onSeekBarWithIconButtonsChangeListener) {
            this.mOnSeekBarChangeListener = onSeekBarWithIconButtonsChangeListener;
        }
    }

    public static void $r8$lambda$PbkXsSUOGOYzY89BReju79OWX3E(SeekBarWithIconButtonsView seekBarWithIconButtonsView) {
        int progress = seekBarWithIconButtonsView.mSeekbar.getProgress();
        if (progress < seekBarWithIconButtonsView.mSeekbar.getMax()) {
            seekBarWithIconButtonsView.setProgressFromButton(progress + seekBarWithIconButtonsView.mSeekBarChangeMagnitude);
        }
    }

    public static void $r8$lambda$nN85Ad37NDoluTV5rvlSUJCon4w(SeekBarWithIconButtonsView seekBarWithIconButtonsView) {
        int progress = seekBarWithIconButtonsView.mSeekbar.getProgress();
        if (progress > 0) {
            seekBarWithIconButtonsView.setProgressFromButton(progress - seekBarWithIconButtonsView.mSeekBarChangeMagnitude);
        }
    }

    public SeekBarWithIconButtonsView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        int i3 = 1;
        this.mSeekBarChangeMagnitude = 1;
        int i4 = 0;
        this.mSetProgressFromButtonFlag = false;
        SeekBarChangeListener seekBarChangeListener = new SeekBarChangeListener();
        seekBarChangeListener.this$0 = this;
        seekBarChangeListener.mOnSeekBarChangeListener = null;
        seekBarChangeListener.mSeekByTouch = false;
        VarHandle.storeStoreFence();
        this.mSeekBarListener = seekBarChangeListener;
        this.mStateLabels = null;
        LayoutInflater.from(context).inflate(R.layout.seekbar_with_icon_buttons, (ViewGroup) this, true);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.icon_start_frame);
        ViewGroup viewGroup2 = (ViewGroup) findViewById(R.id.icon_end_frame);
        this.mIconStart = (ImageView) findViewById(R.id.icon_start);
        this.mIconEnd = (ImageView) findViewById(R.id.icon_end);
        SeekBar seekBar = (SeekBar) findViewById(R.id.seekbar);
        this.mSeekbar = seekBar;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SeekBarWithIconButtonsView_Layout, i, i2);
            int i5 = typedArrayObtainStyledAttributes.getInt(2, 6);
            int i6 = typedArrayObtainStyledAttributes.getInt(3, 0);
            seekBar.setMax(i5);
            setProgress(i6);
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, 0);
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            if (resourceId != 0) {
                viewGroup.setContentDescription(context.getString(resourceId));
            }
            if (resourceId2 != 0) {
                viewGroup2.setContentDescription(context.getString(resourceId2));
            }
            int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(5, 0);
            if (resourceId3 != 0) {
                seekBar.setTickMark(getResources().getDrawable(resourceId3));
            }
            this.mSeekBarChangeMagnitude = typedArrayObtainStyledAttributes.getInt(4, 1);
            typedArrayObtainStyledAttributes.recycle();
        } else {
            seekBar.setMax(6);
            setProgress(0);
        }
        seekBar.setOnSeekBarChangeListener(seekBarChangeListener);
        SeekBarWithIconButtonsView$$ExternalSyntheticLambda0 seekBarWithIconButtonsView$$ExternalSyntheticLambda0 = new SeekBarWithIconButtonsView$$ExternalSyntheticLambda0(i4);
        seekBarWithIconButtonsView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        viewGroup.setOnClickListener(seekBarWithIconButtonsView$$ExternalSyntheticLambda0);
        SeekBarWithIconButtonsView$$ExternalSyntheticLambda0 seekBarWithIconButtonsView$$ExternalSyntheticLambda02 = new SeekBarWithIconButtonsView$$ExternalSyntheticLambda0(i3);
        seekBarWithIconButtonsView$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        viewGroup2.setOnClickListener(seekBarWithIconButtonsView$$ExternalSyntheticLambda02);
    }

    private void setProgressFromButton(int i) {
        this.mSetProgressFromButtonFlag = true;
        this.mSeekbar.setProgress(i);
        updateIconViewIfNeeded(this.mSeekbar.getProgress());
    }

    public int getChangeMagnitude() {
        return this.mSeekBarChangeMagnitude;
    }

    public int getMax() {
        return this.mSeekbar.getMax();
    }

    @VisibleForTesting
    public OnSeekBarWithIconButtonsChangeListener getOnSeekBarWithIconButtonsChangeListener() {
        return this.mSeekBarListener.mOnSeekBarChangeListener;
    }

    @VisibleForTesting
    public int getProgress() {
        return this.mSeekbar.getProgress();
    }

    @VisibleForTesting
    public SeekBarChangeListener getSeekBarChangeListener() {
        return this.mSeekBarListener;
    }

    @VisibleForTesting
    public SeekBar getSeekbar() {
        return this.mSeekbar;
    }

    public void setMax(int i) {
        this.mSeekbar.setMax(i);
    }

    public void setOnSeekBarWithIconButtonsChangeListener(@Nullable OnSeekBarWithIconButtonsChangeListener onSeekBarWithIconButtonsChangeListener) {
        this.mSeekBarListener.setOnSeekBarWithIconButtonsChangeListener(onSeekBarWithIconButtonsChangeListener);
    }

    public void setProgress(int i) {
        this.mSeekbar.setProgress(i);
        updateIconViewIfNeeded(this.mSeekbar.getProgress());
    }

    public void setProgressStateLabels(String[] strArr) {
        this.mStateLabels = strArr;
        if (strArr != null) {
            SeekBar seekBar = this.mSeekbar;
            int progress = seekBar.getProgress();
            String[] strArr2 = this.mStateLabels;
            seekBar.setStateDescription(progress < strArr2.length ? strArr2[this.mSeekbar.getProgress()] : "");
        }
    }

    public final void updateIconViewIfNeeded(int i) {
        ImageView imageView = this.mIconStart;
        boolean z = i > 0;
        imageView.setEnabled(z);
        ((ViewGroup) imageView.getParent()).setEnabled(z);
        ImageView imageView2 = this.mIconEnd;
        boolean z2 = i < this.mSeekbar.getMax();
        imageView2.setEnabled(z2);
        ((ViewGroup) imageView2.getParent()).setEnabled(z2);
    }

    public SeekBarWithIconButtonsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SeekBarWithIconButtonsView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public SeekBarWithIconButtonsView(Context context) {
        this(context, null);
    }
}
