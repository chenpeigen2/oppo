package com.oplus.systemui.qs.base.widget.recyclerview;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class AbsOplusItemAnimator {
    public abstract OplusItemSpringAnimationHolder createAddAnimationHolder(View view);

    public abstract OplusItemSpringAnimationHolder createChangeAnimationHolder(View view);

    public abstract OplusItemSpringAnimationHolder createMoveAnimationHolder(View view, boolean z, boolean z2, int i, int i2);

    public abstract OplusItemSpringAnimationHolder createRemoveAnimationHolder(View view);
}
