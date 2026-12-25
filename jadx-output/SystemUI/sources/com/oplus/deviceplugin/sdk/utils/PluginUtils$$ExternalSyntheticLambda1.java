package com.oplus.deviceplugin.sdk.utils;

import android.content.Context;
import android.content.Intent;
import android.os.UserHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PluginUtils$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ Context f$0;
    public /* synthetic */ Intent f$1;

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f$0;
        Intent intent = this.f$1;
        if (Intrinsics.areEqual(context.getPackageName(), "com.android.systemui")) {
            context.startActivityAsUser(intent, UserHandle.CURRENT);
        } else {
            context.startActivity(intent);
        }
    }
}
