package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.strategy;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface IAnimateStrategy {
    void animateAfterChosen(View view);

    void animateAfterOtherChosen(View view);

    void animateChosen(View view);

    void animateFadeIn(View view);

    void animateFadeOut(View view);

    void animateNormal(View view);

    void animateOtherChosen(View view);
}
