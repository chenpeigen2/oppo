package com.android.systemui.appfunctions.trampoline;

import android.os.Bundle;
import androidx.activity.ComponentActivity;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AppFunctionExecutorProxy extends ComponentActivity {
    private final AppFunctionExecutorProxyController controller;

    public AppFunctionExecutorProxy(AppFunctionExecutorProxyController appFunctionExecutorProxyController) {
        this.controller = appFunctionExecutorProxyController;
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.controller.parseAppFuncAndExecute(getIntent());
        finish();
    }
}
