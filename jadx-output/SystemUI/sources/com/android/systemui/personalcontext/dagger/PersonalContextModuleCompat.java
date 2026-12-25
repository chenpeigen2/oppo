package com.android.systemui.personalcontext.dagger;

import com.android.personalcontext.ace.visualizer.compat.CardInsightCompat;
import com.android.personalcontext.ace.visualizer.compat.ClientSignalCompat;
import com.android.personalcontext.ace.visualizer.compat.EmbeddedScrollCompat;
import com.android.personalcontext.ace.visualizer.compat.EmptyRenderCompat;
import com.android.personalcontext.ace.visualizer.compat.FlexFontCompat;
import com.android.personalcontext.ace.visualizer.compat.InsightEventReporterCompat;
import com.android.personalcontext.ace.visualizer.compat.PrototypeTransformCompat;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface PersonalContextModuleCompat {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final CardInsightCompat provideCardInsightCompat() {
            return new PersonalContextModuleCompat$Companion$provideCardInsightCompat$1();
        }

        public final ClientSignalCompat provideClientSignalCompat() {
            return new PersonalContextModuleCompat$Companion$provideClientSignalCompat$1();
        }

        public final EmbeddedScrollCompat provideEmbeddedScrollCompat() {
            return new PersonalContextModuleCompat$Companion$provideEmbeddedScrollCompat$1();
        }

        public final EmptyRenderCompat provideEmptyRenderCompat() {
            return new PersonalContextModuleCompat$Companion$provideEmptyRenderCompat$1();
        }

        public final FlexFontCompat provideFlexFontCompat() {
            return new PersonalContextModuleCompat$Companion$provideFlexFontCompat$1();
        }

        public final InsightEventReporterCompat provideInsightEventReporterCompat() {
            return new PersonalContextModuleCompat$Companion$provideInsightEventReporterCompat$1();
        }

        public final PrototypeTransformCompat providePrototypeTransformCompat() {
            return new PersonalContextModuleCompat$Companion$providePrototypeTransformCompat$1();
        }
    }
}
