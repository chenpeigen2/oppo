package com.oplus.systemui.statusbar.notification.stack;

import android.os.Build;
import android.os.SystemProperties;
import com.oplus.systemui.statusbar.notification.stack.OplusStackStateAnimatorExImpl;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusStackStateAnimatorExImpl$$ExternalSyntheticLambda0 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusStackStateAnimatorExImpl.Companion companion = OplusStackStateAnimatorExImpl.Companion;
        boolean z = true;
        if (Build.IS_DEBUGGABLE && !SystemProperties.getBoolean("debug.animator.merge", true)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
