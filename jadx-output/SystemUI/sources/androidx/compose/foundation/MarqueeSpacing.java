package androidx.compose.foundation;

import androidx.compose.ui.unit.Density;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface MarqueeSpacing {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final MarqueeSpacing fractionOfContainer(float f) {
            MarqueeSpacing$Companion$$ExternalSyntheticLambda0 marqueeSpacing$Companion$$ExternalSyntheticLambda0 = new MarqueeSpacing$Companion$$ExternalSyntheticLambda0();
            marqueeSpacing$Companion$$ExternalSyntheticLambda0.f$0 = f;
            VarHandle.storeStoreFence();
            return marqueeSpacing$Companion$$ExternalSyntheticLambda0;
        }
    }

    int calculateSpacing(Density density, int i, int i2);
}
