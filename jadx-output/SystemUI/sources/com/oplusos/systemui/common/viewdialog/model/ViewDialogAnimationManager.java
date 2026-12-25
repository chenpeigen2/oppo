package com.oplusos.systemui.common.viewdialog.model;

import android.view.View;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface ViewDialogAnimationManager {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public interface AnimationCallBack {
        default void onAnimationEnd(boolean z, boolean z2) {
        }

        default void onAnimationStart(boolean z) {
        }

        default void onAnimationUpdate(float f) {
        }
    }

    void hideDetailToView(View view, String str, int i);

    void showDetailFromView(View view, int i, Function0 function0, AnimationCallBack animationCallBack);
}
