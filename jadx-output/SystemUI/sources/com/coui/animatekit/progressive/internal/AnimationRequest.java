package com.coui.animatekit.progressive.internal;

import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AnimationRequest {
    public final float desiredTranslationX;
    public final long generation;
    public final boolean isRelease;
    public final int parentOffset;
    private final AnimationPhase phase;
    public final int progressFromOffset;
    public final float releaseVelocity;

    public /* synthetic */ AnimationRequest(AnimationPhase animationPhase, int i, float f, int i2, long j, int i3) {
        this(animationPhase, i, f, false, 0.0f, (i3 & 32) != 0 ? i : i2, j);
    }

    public final AnimationPhase component1() {
        return this.phase;
    }

    public final AnimationRequest copy(AnimationPhase animationPhase, int i, float f, boolean z, float f2, int i2, long j) {
        return new AnimationRequest(animationPhase, i, f, z, f2, i2, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnimationRequest)) {
            return false;
        }
        AnimationRequest animationRequest = (AnimationRequest) obj;
        return this.phase == animationRequest.phase && this.parentOffset == animationRequest.parentOffset && Float.compare(this.desiredTranslationX, animationRequest.desiredTranslationX) == 0 && this.isRelease == animationRequest.isRelease && Float.compare(this.releaseVelocity, animationRequest.releaseVelocity) == 0 && this.progressFromOffset == animationRequest.progressFromOffset && this.generation == animationRequest.generation;
    }

    public final float getDesiredTranslationX() {
        return this.desiredTranslationX;
    }

    public final long getGeneration() {
        return this.generation;
    }

    public final int getParentOffset() {
        return this.parentOffset;
    }

    public final AnimationPhase getPhase() {
        return this.phase;
    }

    public final int getProgressFromOffset() {
        return this.progressFromOffset;
    }

    public final float getReleaseVelocity() {
        return this.releaseVelocity;
    }

    public final float getSpringFinalValue() {
        return this.desiredTranslationX - this.parentOffset;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(this.desiredTranslationX, MonoSpline$$ExternalSyntheticOutline0.m(this.parentOffset, this.phase.hashCode() * 31, 31), 31);
        boolean z = this.isRelease;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return Long.hashCode(this.generation) + MonoSpline$$ExternalSyntheticOutline0.m(this.progressFromOffset, ChangeSize$$ExternalSyntheticOutline0.m(this.releaseVelocity, (iM + i) * 31, 31), 31);
    }

    public String toString() {
        AnimationPhase animationPhase = this.phase;
        StringBuilder sb = new StringBuilder("AnimationRequest(phase=");
        sb.append(animationPhase);
        sb.append(", parentOffset=");
        sb.append(this.parentOffset);
        sb.append(", desiredTranslationX=");
        sb.append(this.desiredTranslationX);
        sb.append(", isRelease=");
        sb.append(this.isRelease);
        sb.append(", releaseVelocity=");
        ChildHelper$$ExternalSyntheticOutline0.m(this.releaseVelocity, this.progressFromOffset, ", progressFromOffset=", ", generation=", sb);
        return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(this.generation, ")", sb);
    }

    public AnimationRequest(AnimationPhase animationPhase, int i, float f, boolean z, float f2, int i2, long j) {
        this.phase = animationPhase;
        this.parentOffset = i;
        this.desiredTranslationX = f;
        this.isRelease = z;
        this.releaseVelocity = f2;
        this.progressFromOffset = i2;
        this.generation = j;
    }
}
