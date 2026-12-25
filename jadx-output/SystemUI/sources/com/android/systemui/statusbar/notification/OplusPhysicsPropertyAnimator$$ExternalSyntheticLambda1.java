package com.android.systemui.statusbar.notification;

import android.os.Build;
import android.os.SystemProperties;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class OplusPhysicsPropertyAnimator$$ExternalSyntheticLambda1 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z = false;
        if (Build.IS_DEBUGGABLE && SystemProperties.getBoolean("debug.animator.merge.log", false)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
