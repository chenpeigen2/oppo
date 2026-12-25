package com.android.systemui.util.animation;

import kotlin.math.MathKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class AnimationUtil {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class Companion {
        public static long getFrames(int i) {
            if (i >= 0) {
                return MathKt.roundToLong((i * 1000.0f) / 60.0f);
            }
            Path$$ExternalSyntheticBUOutline0.m("numFrames must be >= 0");
            return 0L;
        }
    }
}
