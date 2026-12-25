package com.android.systemui.biometrics.ui;

import android.graphics.Rect;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.window.embedding.EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.domain.interactor.BiometricPromptView;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BiometricPromptLayoutState {
    private final BiometricPromptView activeView;
    private final Rect guidelineBounds;
    public final boolean hideSensorIcon;
    private final Rect iconPosition;
    private final Pair<Integer, Integer> iconSize;
    private final PromptPosition position;
    private final PromptSize size;

    public BiometricPromptLayoutState(BiometricPromptView biometricPromptView, PromptPosition promptPosition, PromptSize promptSize, boolean z, Rect rect, Rect rect2, Pair<Integer, Integer> pair) {
        this.activeView = biometricPromptView;
        this.position = promptPosition;
        this.size = promptSize;
        this.hideSensorIcon = z;
        this.guidelineBounds = rect;
        this.iconPosition = rect2;
        this.iconSize = pair;
    }

    public final BiometricPromptView component1() {
        return this.activeView;
    }

    public final PromptPosition component2() {
        return this.position;
    }

    public final PromptSize component3() {
        return this.size;
    }

    public final Rect component5() {
        return this.guidelineBounds;
    }

    public final Rect component6() {
        return this.iconPosition;
    }

    public final Pair<Integer, Integer> component7() {
        return this.iconSize;
    }

    public final BiometricPromptLayoutState copy(BiometricPromptView biometricPromptView, PromptPosition promptPosition, PromptSize promptSize, boolean z, Rect rect, Rect rect2, Pair<Integer, Integer> pair) {
        return new BiometricPromptLayoutState(biometricPromptView, promptPosition, promptSize, z, rect, rect2, pair);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BiometricPromptLayoutState)) {
            return false;
        }
        BiometricPromptLayoutState biometricPromptLayoutState = (BiometricPromptLayoutState) obj;
        return this.activeView == biometricPromptLayoutState.activeView && this.position == biometricPromptLayoutState.position && this.size == biometricPromptLayoutState.size && this.hideSensorIcon == biometricPromptLayoutState.hideSensorIcon && Intrinsics.areEqual(this.guidelineBounds, biometricPromptLayoutState.guidelineBounds) && Intrinsics.areEqual(this.iconPosition, biometricPromptLayoutState.iconPosition) && Intrinsics.areEqual(this.iconSize, biometricPromptLayoutState.iconSize);
    }

    public final BiometricPromptView getActiveView() {
        return this.activeView;
    }

    public final Rect getGuidelineBounds() {
        return this.guidelineBounds;
    }

    public final boolean getHideSensorIcon() {
        return this.hideSensorIcon;
    }

    public final Rect getIconPosition() {
        return this.iconPosition;
    }

    public final Pair<Integer, Integer> getIconSize() {
        return this.iconSize;
    }

    public final PromptPosition getPosition() {
        return this.position;
    }

    public final PromptSize getSize() {
        return this.size;
    }

    public final int hashCode() {
        return this.iconSize.hashCode() + EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0.m(this.iconPosition, EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0.m(this.guidelineBounds, ChangeSize$$ExternalSyntheticOutline0.m((this.size.hashCode() + ((this.position.hashCode() + (this.activeView.hashCode() * 31)) * 31)) * 31, 31, this.hideSensorIcon), 31), 31);
    }

    public String toString() {
        return "BiometricPromptLayoutState(activeView=" + this.activeView + ", position=" + this.position + ", size=" + this.size + ", hideSensorIcon=" + this.hideSensorIcon + ", guidelineBounds=" + this.guidelineBounds + ", iconPosition=" + this.iconPosition + ", iconSize=" + this.iconSize + ")";
    }
}
