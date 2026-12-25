package com.oplus.systemui.media.qsdetail;

import android.annotation.Nullable;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusExpMediaOutputSeekbar extends SeekBar {
    public static final /* synthetic */ int $r8$clinit = 0;
    public SeekBar.OnSeekBarChangeListener mOnSeekBarChangeListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.qsdetail.OplusExpMediaOutputSeekbar$1, reason: invalid class name */
    public final class AnonymousClass1 implements SeekBar.OnSeekBarChangeListener {
        public /* synthetic */ OplusExpMediaOutputSeekbar this$0;
        public /* synthetic */ Context val$context;

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(SeekBar seekBar, int i, boolean z) throws Resources.NotFoundException {
            this.this$0.setStateDescription(this.val$context.getResources().getString(R.string.media_output_dialog_volume_percentage, Integer.valueOf(this.this$0.getPercentage())));
            SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.this$0.mOnSeekBarChangeListener;
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.onProgressChanged(seekBar, i, z);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(SeekBar seekBar) {
            SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.this$0.mOnSeekBarChangeListener;
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.onStartTrackingTouch(seekBar);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(SeekBar seekBar) {
            SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.this$0.mOnSeekBarChangeListener;
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.onStopTrackingTouch(seekBar);
            }
        }
    }

    public OplusExpMediaOutputSeekbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mOnSeekBarChangeListener = null;
        setMin(0);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.val$context = context;
        VarHandle.storeStoreFence();
        super.setOnSeekBarChangeListener(anonymousClass1);
    }

    public int getPercentage() {
        return (int) ((((getProgress() / 1000) * 1000) * 100.0d) / getMax());
    }

    public int getVolume() {
        return getProgress() / 1000;
    }

    public void setMaxVolume(int i) {
        setMax(i * 1000);
    }

    @Override // android.widget.SeekBar
    public void setOnSeekBarChangeListener(@Nullable SeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
        this.mOnSeekBarChangeListener = onSeekBarChangeListener;
    }

    public void setVolume(int i) {
        setProgress(i * 1000, getLayoutDirection() != 1);
    }
}
