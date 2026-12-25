package com.android.wm.shell.splitscreen;

import android.animation.Animator;
import android.graphics.Rect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface Animatable<T> {
    Animator createBoundsAnimator(T t, Rect rect, Rect rect2);

    Animator createFadeOutAnimator(T t);
}
