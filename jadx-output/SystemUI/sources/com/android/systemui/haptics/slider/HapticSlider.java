package com.android.systemui.haptics.slider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface HapticSlider {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SeekBar implements HapticSlider {
        private final android.widget.SeekBar seekBar;

        public SeekBar(android.widget.SeekBar seekBar) {
            this.seekBar = seekBar;
        }

        @Override // com.android.systemui.haptics.slider.HapticSlider
        public float getMax() {
            return this.seekBar.getMax();
        }

        @Override // com.android.systemui.haptics.slider.HapticSlider
        public float getMin() {
            return this.seekBar.getMin();
        }

        public final android.widget.SeekBar getSeekBar() {
            return this.seekBar;
        }
    }

    float getMax();

    float getMin();
}
