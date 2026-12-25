package com.android.systemui.touchpad.tutorial.ui.viewmodel;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TutorialAnimationProperties {
    private final String progressEndMarker;
    private final String progressStartMarker;
    public final int successAnimation;

    public TutorialAnimationProperties(String str, String str2, int i) {
        this.progressStartMarker = str;
        this.progressEndMarker = str2;
        this.successAnimation = i;
    }

    public final String component1() {
        return this.progressStartMarker;
    }

    public final String component2() {
        return this.progressEndMarker;
    }

    public final TutorialAnimationProperties copy(String str, String str2, int i) {
        return new TutorialAnimationProperties(str, str2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TutorialAnimationProperties)) {
            return false;
        }
        TutorialAnimationProperties tutorialAnimationProperties = (TutorialAnimationProperties) obj;
        return Intrinsics.areEqual(this.progressStartMarker, tutorialAnimationProperties.progressStartMarker) && Intrinsics.areEqual(this.progressEndMarker, tutorialAnimationProperties.progressEndMarker) && this.successAnimation == tutorialAnimationProperties.successAnimation;
    }

    public final String getProgressEndMarker() {
        return this.progressEndMarker;
    }

    public final String getProgressStartMarker() {
        return this.progressStartMarker;
    }

    public final int getSuccessAnimation() {
        return this.successAnimation;
    }

    public final int hashCode() {
        return Integer.hashCode(this.successAnimation) + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.progressStartMarker.hashCode() * 31, 31, this.progressEndMarker);
    }

    public String toString() {
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.successAnimation, ")", ExifInterface$$ExternalSyntheticOutline1.m("TutorialAnimationProperties(progressStartMarker=", this.progressStartMarker, ", progressEndMarker=", this.progressEndMarker, ", successAnimation="));
    }
}
