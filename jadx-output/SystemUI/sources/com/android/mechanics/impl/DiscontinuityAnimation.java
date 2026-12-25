package com.android.mechanics.impl;

import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.mechanics.spring.SpringParameters;
import com.android.mechanics.spring.SpringState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DiscontinuityAnimation {
    public static final Companion Companion = new Companion();
    private static final DiscontinuityAnimation None = new DiscontinuityAnimation(SpringState.Companion.m5288getAtRestcKNkDq8(), SpringParameters.Companion.m5283getSnapXm82nJY(), 0);
    public final long springParameters;
    public final long springStartState;
    public final long springStartTimeNanos;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final DiscontinuityAnimation getNone() {
            return DiscontinuityAnimation.None;
        }
    }

    public DiscontinuityAnimation(long j, long j2, long j3) {
        this.springStartState = j;
        this.springParameters = j2;
        this.springStartTimeNanos = j3;
    }

    /* renamed from: copy-v8ACHYc, reason: not valid java name */
    public final DiscontinuityAnimation m5200copyv8ACHYc(long j, long j2, long j3) {
        return new DiscontinuityAnimation(j, j2, j3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DiscontinuityAnimation)) {
            return false;
        }
        DiscontinuityAnimation discontinuityAnimation = (DiscontinuityAnimation) obj;
        return SpringState.m5284equalsimpl0(this.springStartState, discontinuityAnimation.springStartState) && SpringParameters.m5279equalsimpl0(this.springParameters, discontinuityAnimation.springParameters) && this.springStartTimeNanos == discontinuityAnimation.springStartTimeNanos;
    }

    /* renamed from: getSpringParameters-Xm82nJY, reason: not valid java name */
    public final long m5201getSpringParametersXm82nJY() {
        return this.springParameters;
    }

    /* renamed from: getSpringStartState-cKNkDq8, reason: not valid java name */
    public final long m5202getSpringStartStatecKNkDq8() {
        return this.springStartState;
    }

    public final long getSpringStartTimeNanos() {
        return this.springStartTimeNanos;
    }

    public final int hashCode() {
        return Long.hashCode(this.springStartTimeNanos) + ChangeSize$$ExternalSyntheticOutline0.m(Long.hashCode(this.springStartState) * 31, 31, this.springParameters);
    }

    public String toString() {
        return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(this.springStartTimeNanos, ")", ExifInterface$$ExternalSyntheticOutline1.m("DiscontinuityAnimation(springStartState=", SpringState.m5287toStringimpl(this.springStartState), ", springParameters=", SpringParameters.m5282toStringimpl(this.springParameters), ", springStartTimeNanos="));
    }
}
