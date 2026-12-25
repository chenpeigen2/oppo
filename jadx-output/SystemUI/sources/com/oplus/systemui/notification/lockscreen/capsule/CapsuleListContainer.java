package com.oplus.systemui.notification.lockscreen.capsule;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface CapsuleListContainer {
    void addContainerView(View view);

    void addContainerViewAt(View view, int i);

    void changeViewPosition(View view, int i);

    View getContainerChildAt(int i);

    int getContainerChildCount();

    void reTopContainerView(View view, boolean z);

    void removeContainerView(View view);
}
