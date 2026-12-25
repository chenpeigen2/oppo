package com.android.systemui.unfold;

import android.content.Context;
import android.hardware.devicestate.DeviceStateManager;
import com.android.internal.foldables.FoldLockSettingAvailabilityProvider;
import com.android.systemui.keyguard.LifecycleScreenStatusProvider;
import com.android.systemui.unfold.config.ResourceUnfoldTransitionConfig;
import com.android.systemui.unfold.config.UnfoldTransitionConfig;
import com.android.systemui.unfold.updates.FoldProvider;
import com.android.systemui.unfold.updates.FoldStateProvider;
import com.android.systemui.unfold.updates.RotationChangeProvider;
import com.android.systemui.unfold.updates.screen.ScreenStatusProvider;
import com.android.systemui.unfold.util.NaturalRotationUnfoldProgressProvider;
import com.android.systemui.unfold.util.ScopedUnfoldTransitionProgressProvider;
import com.android.systemui.unfold.util.UnfoldOnlyProgressProvider;
import com.android.systemui.util.time.SystemClock;
import com.android.wm.shell.unfold.ShellUnfoldProgressProvider;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.concurrent.Executor;
import java.util.function.Function;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class UnfoldTransitionModule {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.unfold.UnfoldTransitionModule$provideStatusBarScopedTransitionProvider$1, reason: invalid class name */
    public final class AnonymousClass1 implements Function {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return new ScopedUnfoldTransitionProgressProvider((NaturalRotationUnfoldProgressProvider) obj);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.unfold.UnfoldTransitionModule$provideUnfoldOnlyProvider$1, reason: invalid class name and case insensitive filesystem */
    public final class C16931 implements Function {
        public /* synthetic */ Object $executor;
        public /* synthetic */ Object $foldProvider;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ C16931(int i) {
            this.$r8$classId = i;
        }

        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    UnfoldTransitionProgressProvider unfoldTransitionProgressProvider = (UnfoldTransitionProgressProvider) obj;
                    FoldProvider foldProvider = (FoldProvider) this.$foldProvider;
                    Executor executor = (Executor) this.$executor;
                    unfoldTransitionProgressProvider.getClass();
                    return new UnfoldOnlyProgressProvider(foldProvider, executor, unfoldTransitionProgressProvider, new ScopedUnfoldTransitionProgressProvider(unfoldTransitionProgressProvider));
                default:
                    UnfoldTransitionProgressProvider unfoldTransitionProgressProvider2 = (UnfoldTransitionProgressProvider) obj;
                    Context context = (Context) this.$foldProvider;
                    RotationChangeProvider rotationChangeProvider = (RotationChangeProvider) this.$executor;
                    unfoldTransitionProgressProvider2.getClass();
                    return new NaturalRotationUnfoldProgressProvider(context, rotationChangeProvider, unfoldTransitionProgressProvider2);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.unfold.UnfoldTransitionModule$providesFoldStateLogger$1, reason: invalid class name and case insensitive filesystem */
    public final class C16941 implements Function {
        public static final C16941 INSTANCE = new C16941();

        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            FoldStateLoggingProvider foldStateLoggingProvider = (FoldStateLoggingProvider) obj;
            foldStateLoggingProvider.getClass();
            return new FoldStateLogger(foldStateLoggingProvider);
        }
    }

    public final DisplaySwitchLatencyLogger provideDisplaySwitchLatencyLogger() {
        return new DisplaySwitchLatencyLogger();
    }

    public final FoldLockSettingAvailabilityProvider provideFoldLockSettingAvailabilityProvider(Context context) {
        return new FoldLockSettingAvailabilityProvider(context.getResources());
    }

    public final Optional<NaturalRotationUnfoldProgressProvider> provideNaturalRotationProgressProvider(Context context, RotationChangeProvider rotationChangeProvider, Optional<UnfoldTransitionProgressProvider> optional) {
        C16931 c16931 = new C16931(1);
        c16931.$foldProvider = context;
        c16931.$executor = rotationChangeProvider;
        VarHandle.storeStoreFence();
        return optional.map(c16931);
    }

    public final ShellUnfoldProgressProvider provideShellProgressProvider(UnfoldTransitionConfig unfoldTransitionConfig, FoldProvider foldProvider, Provider provider) {
        Optional optional;
        UnfoldTransitionProgressProvider unfoldTransitionProgressProvider;
        if (!((ResourceUnfoldTransitionConfig) unfoldTransitionConfig).isEnabled()) {
            provider = null;
        }
        return (provider == null || (optional = (Optional) provider.get()) == null || (unfoldTransitionProgressProvider = (UnfoldTransitionProgressProvider) optional.orElse(null)) == null) ? ShellUnfoldProgressProvider.NO_PROVIDER : new UnfoldProgressProvider(unfoldTransitionProgressProvider, foldProvider);
    }

    public final Optional<ScopedUnfoldTransitionProgressProvider> provideStatusBarScopedTransitionProvider(Optional<NaturalRotationUnfoldProgressProvider> optional) {
        return optional.map(AnonymousClass1.INSTANCE);
    }

    public final Optional<UnfoldTransitionProgressProvider> provideUnfoldOnlyProvider(FoldProvider foldProvider, Executor executor, Optional<UnfoldTransitionProgressProvider> optional) {
        C16931 c16931 = new C16931(0);
        c16931.$foldProvider = foldProvider;
        c16931.$executor = executor;
        VarHandle.storeStoreFence();
        return optional.map(c16931);
    }

    public final DeviceStateManager.FoldStateListener providesFoldStateListener(DeviceStateManager deviceStateManager, Context context, Executor executor) {
        DeviceStateManager.FoldStateListener foldStateListener = new DeviceStateManager.FoldStateListener(context);
        deviceStateManager.registerCallback(executor, foldStateListener);
        return foldStateListener;
    }

    public final Optional<FoldStateLogger> providesFoldStateLogger(Optional<FoldStateLoggingProvider> optional) {
        return optional.map(C16941.INSTANCE);
    }

    public final Optional<FoldStateLoggingProvider> providesFoldStateLoggingProvider(UnfoldTransitionConfig unfoldTransitionConfig, Lazy lazy, SystemClock systemClock) {
        if (((ResourceUnfoldTransitionConfig) unfoldTransitionConfig).isHingeAngleEnabled()) {
            Optional<FoldStateLoggingProvider> optionalOf = Optional.of(new FoldStateLoggingProviderImpl((FoldStateProvider) lazy.get(), systemClock));
            optionalOf.getClass();
            return optionalOf;
        }
        Optional<FoldStateLoggingProvider> optionalEmpty = Optional.empty();
        optionalEmpty.getClass();
        return optionalEmpty;
    }

    public final ScreenStatusProvider screenStatusProvider(LifecycleScreenStatusProvider lifecycleScreenStatusProvider) {
        return lifecycleScreenStatusProvider;
    }

    public final String tracingTagPrefix() {
        return "systemui";
    }
}
