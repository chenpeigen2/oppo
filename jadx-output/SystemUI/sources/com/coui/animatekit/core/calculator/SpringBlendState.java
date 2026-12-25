package com.coui.animatekit.core.calculator;

import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SpringBlendState {
    public final float currentResponse;
    public final float finalResponse;
    public final long remainingBlendNanos;

    public SpringBlendState(float f, float f2, long j) {
        this.currentResponse = f;
        this.finalResponse = f2;
        this.remainingBlendNanos = j;
    }

    public final SpringBlendState copy(float f, float f2, long j) {
        return new SpringBlendState(f, f2, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpringBlendState)) {
            return false;
        }
        SpringBlendState springBlendState = (SpringBlendState) obj;
        return Float.compare(this.currentResponse, springBlendState.currentResponse) == 0 && Float.compare(this.finalResponse, springBlendState.finalResponse) == 0 && this.remainingBlendNanos == springBlendState.remainingBlendNanos;
    }

    public final float getCurrentResponse() {
        return this.currentResponse;
    }

    public final float getFinalResponse() {
        return this.finalResponse;
    }

    public final long getRemainingBlendNanos() {
        return this.remainingBlendNanos;
    }

    public final int hashCode() {
        return Long.hashCode(this.remainingBlendNanos) + ChangeSize$$ExternalSyntheticOutline0.m(this.finalResponse, Float.hashCode(this.currentResponse) * 31, 31);
    }

    public String toString() {
        return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(this.remainingBlendNanos, ")", MonoSpline$$ExternalSyntheticOutline0.m("SpringBlendState(currentResponse=", this.currentResponse, ", finalResponse=", this.finalResponse, ", remainingBlendNanos="));
    }
}
