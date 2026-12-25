package com.android.systemui.statusbar;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface LightRevealEffect {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public static float getPercentPastThreshold(float f, float f2) {
            float f3 = f - f2;
            if (f3 < 0.0f) {
                f3 = 0.0f;
            }
            return (1.0f / (1.0f - f2)) * f3;
        }
    }

    void setRevealAmountOnScrim(float f, LightRevealScrim lightRevealScrim);
}
