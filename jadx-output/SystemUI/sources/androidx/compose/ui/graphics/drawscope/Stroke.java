package androidx.compose.ui.graphics.drawscope;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Stroke extends DrawStyle {
    public static final Companion Companion = new Companion();
    public static final int DefaultCap = StrokeCap.Companion.m3165getButtKaPHkGw();
    public static final int DefaultJoin = StrokeJoin.Companion.m3170getMiterLxFBmk8();
    public final int cap;
    public final int join;
    public final float miter;
    private final PathEffect pathEffect;
    public final float width;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getDefaultCap-KaPHkGw, reason: not valid java name */
        public final int m3262getDefaultCapKaPHkGw() {
            return Stroke.DefaultCap;
        }

        /* renamed from: getDefaultJoin-LxFBmk8, reason: not valid java name */
        public final int m3263getDefaultJoinLxFBmk8() {
            return Stroke.DefaultJoin;
        }
    }

    public Stroke(float f, float f2, int i, int i2, PathEffect pathEffect, int i3) {
        f2 = (i3 & 2) != 0 ? 4.0f : f2;
        i = (i3 & 4) != 0 ? DefaultCap : i;
        i2 = (i3 & 8) != 0 ? DefaultJoin : i2;
        pathEffect = (i3 & 16) != 0 ? null : pathEffect;
        this.width = f;
        this.miter = f2;
        this.cap = i;
        this.join = i2;
        this.pathEffect = pathEffect;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Stroke)) {
            return false;
        }
        Stroke stroke = (Stroke) obj;
        return this.width == stroke.width && this.miter == stroke.miter && this.cap == stroke.cap && this.join == stroke.join && Intrinsics.areEqual(this.pathEffect, stroke.pathEffect);
    }

    /* renamed from: getCap-KaPHkGw, reason: not valid java name */
    public final int m3260getCapKaPHkGw() {
        return this.cap;
    }

    /* renamed from: getJoin-LxFBmk8, reason: not valid java name */
    public final int m3261getJoinLxFBmk8() {
        return this.join;
    }

    public final float getMiter() {
        return this.miter;
    }

    public final PathEffect getPathEffect() {
        return this.pathEffect;
    }

    public final float getWidth() {
        return this.width;
    }

    public final int hashCode() {
        int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.join, MonoSpline$$ExternalSyntheticOutline0.m(this.cap, ChangeSize$$ExternalSyntheticOutline0.m(this.miter, Float.hashCode(this.width) * 31, 31), 31), 31);
        PathEffect pathEffect = this.pathEffect;
        return iM + (pathEffect != null ? pathEffect.hashCode() : 0);
    }

    public String toString() {
        return "Stroke(width=" + this.width + ", miter=" + this.miter + ", cap=" + ((Object) StrokeCap.m3164toStringimpl(this.cap)) + ", join=" + ((Object) StrokeJoin.m3168toStringimpl(this.join)) + ", pathEffect=" + this.pathEffect + ')';
    }
}
