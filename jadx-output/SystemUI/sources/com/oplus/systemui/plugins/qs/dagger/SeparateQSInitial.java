package com.oplus.systemui.plugins.qs.dagger;

import com.android.systemui.plugins.qs.OplusSeparateQSPlugin;
import com.oplus.systemui.plugins.qs.ContextInstance;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SeparateQSInitial {
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new SeparateQSInitial$$ExternalSyntheticLambda0());
    private SeparateQSComponent daggerSeparateQSComponent;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Companion {
        public final SeparateQSInitial getInstance() {
            return (SeparateQSInitial) SeparateQSInitial.instance$delegate.getValue();
        }
    }

    public final SeparateQSComponent getSeparateQSComponent(ContextInstance contextInstance, OplusSeparateQSPlugin.IStub iStub) {
        if (this.daggerSeparateQSComponent == null) {
            DaggerSeparateQSComponent$Builder daggerSeparateQSComponent$Builder = new DaggerSeparateQSComponent$Builder();
            contextInstance.getClass();
            daggerSeparateQSComponent$Builder.contextInstance = contextInstance;
            iStub.getClass();
            daggerSeparateQSComponent$Builder.pluginStub = iStub;
            this.daggerSeparateQSComponent = daggerSeparateQSComponent$Builder.build();
        }
        return this.daggerSeparateQSComponent;
    }
}
