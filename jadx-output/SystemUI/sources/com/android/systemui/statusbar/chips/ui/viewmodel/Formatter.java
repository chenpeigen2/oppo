package com.android.systemui.statusbar.chips.ui.viewmodel;

import android.text.format.DateUtils;
import android.widget.ChronometerAdaptiveFormat;
import java.time.Duration;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface Formatter {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Adaptive implements Formatter {
        public static final Adaptive INSTANCE = new Adaptive();

        @Override // com.android.systemui.statusbar.chips.ui.viewmodel.Formatter
        public String format(Duration duration) {
            return ChronometerAdaptiveFormat.format(duration);
        }

        @Override // com.android.systemui.statusbar.chips.ui.viewmodel.Formatter
        public Duration updatePeriod(Duration duration) {
            return ChronometerAdaptiveFormat.getTickPeriod(duration);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Chronometer implements Formatter {
        public static final Chronometer INSTANCE = new Chronometer();

        @Override // com.android.systemui.statusbar.chips.ui.viewmodel.Formatter
        public String format(Duration duration) {
            return DateUtils.formatElapsedTime(duration.getSeconds());
        }

        @Override // com.android.systemui.statusbar.chips.ui.viewmodel.Formatter
        public Duration updatePeriod(Duration duration) {
            return Duration.ofSeconds(1L);
        }
    }

    String format(Duration duration);

    Duration updatePeriod(Duration duration);
}
