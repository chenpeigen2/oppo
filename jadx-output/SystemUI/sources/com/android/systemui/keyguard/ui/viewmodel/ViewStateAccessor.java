package com.android.systemui.keyguard.ui.viewmodel;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ViewStateAccessor {
    private final Function0 alpha;
    private final Function0 translationX;
    private final Function0 translationY;

    public /* synthetic */ ViewStateAccessor(Function0 function0) {
        this(function0, new BurnInParameters$$ExternalSyntheticLambda0(0), new BurnInParameters$$ExternalSyntheticLambda0(0));
    }

    public final Function0 component1() {
        return this.alpha;
    }

    public final Function0 component2() {
        return this.translationY;
    }

    public final Function0 component3() {
        return this.translationX;
    }

    public final ViewStateAccessor copy(Function0 function0, Function0 function02, Function0 function03) {
        return new ViewStateAccessor(function0, function02, function03);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ViewStateAccessor)) {
            return false;
        }
        ViewStateAccessor viewStateAccessor = (ViewStateAccessor) obj;
        return Intrinsics.areEqual(this.alpha, viewStateAccessor.alpha) && Intrinsics.areEqual(this.translationY, viewStateAccessor.translationY) && Intrinsics.areEqual(this.translationX, viewStateAccessor.translationX);
    }

    public final Function0 getAlpha() {
        return this.alpha;
    }

    public final Function0 getTranslationX() {
        return this.translationX;
    }

    public final Function0 getTranslationY() {
        return this.translationY;
    }

    public final int hashCode() {
        return this.translationX.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.alpha.hashCode() * 31, 31, this.translationY);
    }

    public String toString() {
        return "ViewStateAccessor(alpha=" + this.alpha + ", translationY=" + this.translationY + ", translationX=" + this.translationX + ")";
    }

    public ViewStateAccessor(Function0 function0, Function0 function02, Function0 function03) {
        this.alpha = function0;
        this.translationY = function02;
        this.translationX = function03;
    }
}
