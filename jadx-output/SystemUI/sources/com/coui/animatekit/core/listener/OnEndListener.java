package com.coui.animatekit.core.listener;

import com.coui.animatekit.core.engine.OplusAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface OnEndListener {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public abstract class DefaultImpls {
        public static void onCancel(OnEndListener onEndListener, OplusAnimator oplusAnimator, int i) {
        }

        public static void onLogicEnd(OnEndListener onEndListener, OplusAnimator oplusAnimator) {
        }
    }

    void onCancel(OplusAnimator oplusAnimator, int i);

    void onEnd(OplusAnimator oplusAnimator, boolean z);

    void onLogicEnd(OplusAnimator oplusAnimator);
}
