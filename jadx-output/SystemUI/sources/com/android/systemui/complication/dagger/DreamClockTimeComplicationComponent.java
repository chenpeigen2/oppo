package com.android.systemui.complication.dagger;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextClock;
import com.android.internal.util.Preconditions;
import com.android.systemui.R;
import com.android.systemui.complication.DreamClockTimeComplication;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface DreamClockTimeComplicationComponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface DreamClockTimeComplicationModule {
        public static final Companion Companion = Companion.$$INSTANCE;
        public static final String DREAM_CLOCK_TIME_COMPLICATION_VIEW = "clock_time_complication_view";

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final String DREAM_CLOCK_TIME_COMPLICATION_VIEW = "clock_time_complication_view";

            public final TextClock provideComplicationView(LayoutInflater layoutInflater) {
                return (TextClock) Preconditions.checkNotNull((TextClock) layoutInflater.inflate(R.layout.dream_overlay_complication_clock_time, (ViewGroup) null, false), "R.layout.dream_overlay_complication_clock_time did not properly inflate", new Object[0]);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        DreamClockTimeComplicationComponent create();
    }

    DreamClockTimeComplication.DreamClockTimeViewHolder getViewHolder();
}
