package com.android.systemui.surfaceeffects.core.glowboxeffect;

import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class GlowBoxConfig {
    public final float blurAmount;
    public final int color;
    public final long duration;
    public final float endCenterX;
    public final float endCenterY;
    public final long fadeInDuration;
    public final long fadeOutDuration;
    public final float height;
    public final float startCenterX;
    public final float startCenterY;
    public final float width;

    public GlowBoxConfig(float f, float f2, float f3, float f4, float f5, float f6, int i, float f7, long j, long j2, long j3) {
        this.startCenterX = f;
        this.startCenterY = f2;
        this.endCenterX = f3;
        this.endCenterY = f4;
        this.width = f5;
        this.height = f6;
        this.color = i;
        this.blurAmount = f7;
        this.duration = j;
        this.fadeInDuration = j2;
        this.fadeOutDuration = j3;
    }

    public final GlowBoxConfig copy(float f, float f2, float f3, float f4, float f5, float f6, int i, float f7, long j, long j2, long j3) {
        return new GlowBoxConfig(f, f2, f3, f4, f5, f6, i, f7, j, j2, j3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GlowBoxConfig)) {
            return false;
        }
        GlowBoxConfig glowBoxConfig = (GlowBoxConfig) obj;
        return Float.compare(this.startCenterX, glowBoxConfig.startCenterX) == 0 && Float.compare(this.startCenterY, glowBoxConfig.startCenterY) == 0 && Float.compare(this.endCenterX, glowBoxConfig.endCenterX) == 0 && Float.compare(this.endCenterY, glowBoxConfig.endCenterY) == 0 && Float.compare(this.width, glowBoxConfig.width) == 0 && Float.compare(this.height, glowBoxConfig.height) == 0 && this.color == glowBoxConfig.color && Float.compare(this.blurAmount, glowBoxConfig.blurAmount) == 0 && this.duration == glowBoxConfig.duration && this.fadeInDuration == glowBoxConfig.fadeInDuration && this.fadeOutDuration == glowBoxConfig.fadeOutDuration;
    }

    public final float getBlurAmount() {
        return this.blurAmount;
    }

    public final int getColor() {
        return this.color;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final float getEndCenterX() {
        return this.endCenterX;
    }

    public final float getEndCenterY() {
        return this.endCenterY;
    }

    public final long getFadeInDuration() {
        return this.fadeInDuration;
    }

    public final long getFadeOutDuration() {
        return this.fadeOutDuration;
    }

    public final float getHeight() {
        return this.height;
    }

    public final float getStartCenterX() {
        return this.startCenterX;
    }

    public final float getStartCenterY() {
        return this.startCenterY;
    }

    public final float getWidth() {
        return this.width;
    }

    public final int hashCode() {
        return Long.hashCode(this.fadeOutDuration) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(this.blurAmount, MonoSpline$$ExternalSyntheticOutline0.m(this.color, ChangeSize$$ExternalSyntheticOutline0.m(this.height, ChangeSize$$ExternalSyntheticOutline0.m(this.width, ChangeSize$$ExternalSyntheticOutline0.m(this.endCenterY, ChangeSize$$ExternalSyntheticOutline0.m(this.endCenterX, ChangeSize$$ExternalSyntheticOutline0.m(this.startCenterY, Float.hashCode(this.startCenterX) * 31, 31), 31), 31), 31), 31), 31), 31), 31, this.duration), 31, this.fadeInDuration);
    }

    public String toString() {
        StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("GlowBoxConfig(startCenterX=", this.startCenterX, ", startCenterY=", this.startCenterY, ", endCenterX=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, this.endCenterX, ", endCenterY=", this.endCenterY, ", width=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, this.width, ", height=", this.height, ", color=");
        IconProvider$$ExternalSyntheticOutline0.m(this.blurAmount, this.color, ", blurAmount=", ", duration=", sbM);
        sbM.append(this.duration);
        DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sbM, ", fadeInDuration=", this.fadeInDuration, ", fadeOutDuration=");
        return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(this.fadeOutDuration, ")", sbM);
    }
}
