package com.android.systemui.qs.animator;

import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface IQSAnimator {
    default void dump(PrintWriter printWriter, String[] strArr) {
    }

    void setOnKeyguard(boolean z);

    void setPosition(float f);

    void setShowCollapsedOnKeyguard(boolean z);
}
