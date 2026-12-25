package com.oplus.keyguard.plugin;

import android.os.Bundle;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final /* synthetic */ class KeyguardPlugin$styleDescriptor$1 extends FunctionReferenceImpl implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Bundle invoke(String str, Bundle bundle) {
        return ((KeyguardPlugin) this.receiver).sendCommand(str, bundle);
    }
}
