package androidx.compose.ui.text.style;

import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BaselineShift {
    public static final Companion Companion = new Companion();
    public float multiplier;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getNone-y9eOQZs$annotations, reason: not valid java name */
        public static /* synthetic */ void m4390getNoney9eOQZs$annotations() {
        }

        /* renamed from: getSubscript-y9eOQZs$annotations, reason: not valid java name */
        public static /* synthetic */ void m4391getSubscripty9eOQZs$annotations() {
        }

        /* renamed from: getSuperscript-y9eOQZs$annotations, reason: not valid java name */
        public static /* synthetic */ void m4392getSuperscripty9eOQZs$annotations() {
        }

        /* renamed from: getUnspecified-y9eOQZs$annotations, reason: not valid java name */
        public static /* synthetic */ void m4393getUnspecifiedy9eOQZs$annotations() {
        }

        /* renamed from: getNone-y9eOQZs, reason: not valid java name */
        public final float m4394getNoney9eOQZs() {
            return 0.0f;
        }

        /* renamed from: getSubscript-y9eOQZs, reason: not valid java name */
        public final float m4395getSubscripty9eOQZs() {
            return -0.5f;
        }

        /* renamed from: getSuperscript-y9eOQZs, reason: not valid java name */
        public final float m4396getSuperscripty9eOQZs() {
            return 0.5f;
        }

        /* renamed from: getUnspecified-y9eOQZs, reason: not valid java name */
        public final float m4397getUnspecifiedy9eOQZs() {
            return Float.NaN;
        }
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ BaselineShift m4389boximpl(float f) {
        BaselineShift baselineShift = new BaselineShift();
        baselineShift.multiplier = f;
        VarHandle.storeStoreFence();
        return baselineShift;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof BaselineShift) && Float.compare(this.multiplier, ((BaselineShift) obj).multiplier) == 0;
    }

    public final float getMultiplier() {
        return this.multiplier;
    }

    public final int hashCode() {
        return Float.hashCode(this.multiplier);
    }

    public final String toString() {
        return "BaselineShift(multiplier=" + this.multiplier + ')';
    }
}
