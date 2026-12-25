package androidx.compose.foundation;

import androidx.compose.foundation.MarqueeAnimationMode;
import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class BasicMarqueeKt {
    /* renamed from: MarqueeSpacing-0680j_4, reason: not valid java name */
    public static final MarqueeSpacing m142MarqueeSpacing0680j_4(float f) {
        BasicMarqueeKt$$ExternalSyntheticLambda0 basicMarqueeKt$$ExternalSyntheticLambda0 = new BasicMarqueeKt$$ExternalSyntheticLambda0();
        basicMarqueeKt$$ExternalSyntheticLambda0.f$0 = f;
        VarHandle.storeStoreFence();
        return basicMarqueeKt$$ExternalSyntheticLambda0;
    }

    /* renamed from: basicMarquee-1Mj1MLw, reason: not valid java name */
    public static final Modifier m143basicMarquee1Mj1MLw(Modifier modifier, int i, int i2, int i3, int i4, MarqueeSpacing marqueeSpacing, float f) {
        return modifier.then(new MarqueeModifierElement(i, i2, i3, i4, marqueeSpacing, f));
    }

    /* renamed from: basicMarquee-1Mj1MLw$default, reason: not valid java name */
    public static Modifier m144basicMarquee1Mj1MLw$default(Modifier modifier, int i, int i2, int i3) {
        if ((i3 & 1) != 0) {
            i = MarqueeDefaults.INSTANCE.getIterations();
        }
        int i4 = i;
        MarqueeAnimationMode.Companion companion = MarqueeAnimationMode.Companion;
        int iM185getImmediatelyZbEOnfQ = companion.m185getImmediatelyZbEOnfQ();
        MarqueeDefaults marqueeDefaults = MarqueeDefaults.INSTANCE;
        int repeatDelayMillis = marqueeDefaults.getRepeatDelayMillis();
        if ((i3 & 8) != 0) {
            i2 = iM185getImmediatelyZbEOnfQ == companion.m185getImmediatelyZbEOnfQ() ? repeatDelayMillis : 0;
        }
        return m143basicMarquee1Mj1MLw(modifier, i4, iM185getImmediatelyZbEOnfQ, repeatDelayMillis, i2, marqueeDefaults.getSpacing(), marqueeDefaults.m187getVelocityD9Ej5fM());
    }
}
