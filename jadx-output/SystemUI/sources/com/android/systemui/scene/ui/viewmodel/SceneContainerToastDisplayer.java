package com.android.systemui.scene.ui.viewmodel;

import android.content.Context;
import android.widget.Toast;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SceneContainerToastDisplayer {
    private final Context context;

    public SceneContainerToastDisplayer(Context context) {
        this.context = context;
    }

    public final void displayToast(String str) {
        Toast.makeText(this.context, str, 0).show();
    }
}
