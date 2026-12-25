package com.android.systemui.unfold;

import android.os.Handler;
import com.android.systemui.unfold.UnfoldTransitionProgressProvider;
import com.android.systemui.unfold.config.ResourceUnfoldTransitionConfig;
import com.android.systemui.unfold.config.UnfoldTransitionConfig;
import com.android.systemui.unfold.progress.MainThreadUnfoldTransitionProgressProvider;
import com.android.systemui.unfold.progress.PhysicsBasedUnfoldTransitionProgressProvider;
import com.android.systemui.unfold.progress.UnfoldTransitionProgressForwarder;
import com.android.systemui.unfold.updates.FoldStateProvider;
import com.android.systemui.unfold.util.ATraceLoggerTransitionProgressListener;
import com.android.systemui.unfold.util.ScaleAwareTransitionProgressProvider;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.function.Consumer;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class UnfoldSharedInternalModule {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.unfold.UnfoldSharedInternalModule$unfoldTransitionProgressProvider$1, reason: invalid class name */
    public final class AnonymousClass1 implements Consumer {
        public /* synthetic */ ATraceLoggerTransitionProgressListener.Factory $tracingListener;

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            ((UnfoldTransitionProgressProvider) obj).addCallback(this.$tracingListener.create("MainThreadFromBgProgress"));
        }
    }

    public final Optional<UnfoldTransitionProgressForwarder> provideProgressForwarder(UnfoldTransitionConfig unfoldTransitionConfig, Provider provider) {
        return !((ResourceUnfoldTransitionConfig) unfoldTransitionConfig).isEnabled() ? Optional.empty() : Optional.of(provider.get());
    }

    public final Optional<UnfoldTransitionProgressProvider> unfoldBgTransitionProgressProvider(UnfoldTransitionConfig unfoldTransitionConfig, ScaleAwareTransitionProgressProvider.Factory factory, ATraceLoggerTransitionProgressListener.Factory factory2, PhysicsBasedUnfoldTransitionProgressProvider.Factory factory3, Provider provider, FoldStateProvider foldStateProvider, Handler handler) {
        ATraceLoggerTransitionProgressListener aTraceLoggerTransitionProgressListenerCreate = factory2.create("BgThread");
        ResourceUnfoldTransitionConfig resourceUnfoldTransitionConfig = (ResourceUnfoldTransitionConfig) unfoldTransitionConfig;
        if (!resourceUnfoldTransitionConfig.isEnabled()) {
            return Optional.empty();
        }
        ScaleAwareTransitionProgressProvider scaleAwareTransitionProgressProviderWrap = factory.wrap((UnfoldTransitionProgressProvider) (resourceUnfoldTransitionConfig.isHingeAngleEnabled() ? factory3.create(foldStateProvider, handler) : provider.get()));
        scaleAwareTransitionProgressProviderWrap.addCallback((UnfoldTransitionProgressProvider.TransitionProgressListener) aTraceLoggerTransitionProgressListenerCreate);
        return Optional.of(scaleAwareTransitionProgressProviderWrap);
    }

    public final Optional<UnfoldTransitionProgressProvider> unfoldTransitionProgressProvider(ATraceLoggerTransitionProgressListener.Factory factory, MainThreadUnfoldTransitionProgressProvider.Factory factory2, Provider provider) {
        Optional optional = (Optional) provider.get();
        UnfoldSharedInternalModule$unfoldTransitionProgressProvider$mainThreadProvider$1 unfoldSharedInternalModule$unfoldTransitionProgressProvider$mainThreadProvider$1 = new UnfoldSharedInternalModule$unfoldTransitionProgressProvider$mainThreadProvider$1();
        unfoldSharedInternalModule$unfoldTransitionProgressProvider$mainThreadProvider$1.$mainThreadUnfoldTransitionProgressProviderFactory = factory2;
        VarHandle.storeStoreFence();
        Optional<UnfoldTransitionProgressProvider> map = optional.map(unfoldSharedInternalModule$unfoldTransitionProgressProvider$mainThreadProvider$1);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$tracingListener = factory;
        VarHandle.storeStoreFence();
        map.ifPresent(anonymousClass1);
        return map;
    }
}
