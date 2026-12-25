package com.android.systemui.shared.plugins;

import com.android.systemui.shared.plugins.PluginInstance;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final /* synthetic */ class PluginInstance$Factory$create$4 extends FunctionReferenceImpl implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return PluginInstance.Factory.access$getCacheClassLoader((PluginInstance.Factory) this.receiver, (String) obj);
    }
}
