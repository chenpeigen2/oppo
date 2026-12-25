package com.android.systemui.bouncer.domain.interactor;

import com.android.internal.logging.UiEventLogger;
import com.android.systemui.bouncer.data.repository.KeyguardBouncerRepository;
import com.android.systemui.bouncer.shared.logging.BouncerUiEvent;
import com.android.systemui.display.domain.interactor.DisplayTypeInteractor;
import com.android.systemui.log.SessionTracker;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AlternateBouncerInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG = "AlternateBouncerInteractor";
    private final Lazy alternateBouncerSupported$delegate;
    private final KeyguardBouncerRepository bouncerRepository;
    private final Lazy canShowAlternateBouncer$delegate;
    private final Lazy currentDisplaySupported$delegate;
    private final dagger.Lazy deviceEntryBiometricsAllowedInteractor;
    private final DisplayTypeInteractor displayTypeInteractor;
    private final Lazy isDozingOrAod$delegate;
    private final StateFlow isVisible;
    private final dagger.Lazy keyguardInteractor;
    private final dagger.Lazy keyguardUpdateMonitor;
    private final SessionTracker sessionTracker;
    private final UiEventLogger uiEventLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public AlternateBouncerInteractor(KeyguardBouncerRepository keyguardBouncerRepository, dagger.Lazy lazy, dagger.Lazy lazy2, DisplayTypeInteractor displayTypeInteractor, dagger.Lazy lazy3, dagger.Lazy lazy4, dagger.Lazy lazy5, dagger.Lazy lazy6, dagger.Lazy lazy7, dagger.Lazy lazy8, CoroutineScope coroutineScope, UiEventLogger uiEventLogger, SessionTracker sessionTracker) {
        this.bouncerRepository = keyguardBouncerRepository;
        this.keyguardUpdateMonitor = lazy;
        this.displayTypeInteractor = displayTypeInteractor;
        this.deviceEntryBiometricsAllowedInteractor = lazy3;
        this.keyguardInteractor = lazy4;
        this.uiEventLogger = uiEventLogger;
        this.sessionTracker = sessionTracker;
        this.isVisible = keyguardBouncerRepository.getAlternateBouncerVisible();
        AlternateBouncerInteractor$$ExternalSyntheticLambda0 alternateBouncerInteractor$$ExternalSyntheticLambda0 = new AlternateBouncerInteractor$$ExternalSyntheticLambda0(0);
        alternateBouncerInteractor$$ExternalSyntheticLambda0.f$0 = lazy2;
        alternateBouncerInteractor$$ExternalSyntheticLambda0.f$1 = coroutineScope;
        alternateBouncerInteractor$$ExternalSyntheticLambda0.f$2 = this;
        VarHandle.storeStoreFence();
        this.alternateBouncerSupported$delegate = LazyKt__LazyJVMKt.lazy(alternateBouncerInteractor$$ExternalSyntheticLambda0);
        AlternateBouncerInteractor$$ExternalSyntheticLambda1 alternateBouncerInteractor$$ExternalSyntheticLambda1 = new AlternateBouncerInteractor$$ExternalSyntheticLambda1();
        alternateBouncerInteractor$$ExternalSyntheticLambda1.f$0 = lazy5;
        VarHandle.storeStoreFence();
        this.isDozingOrAod$delegate = LazyKt__LazyJVMKt.lazy(alternateBouncerInteractor$$ExternalSyntheticLambda1);
        AlternateBouncerInteractor$$ExternalSyntheticLambda0 alternateBouncerInteractor$$ExternalSyntheticLambda02 = new AlternateBouncerInteractor$$ExternalSyntheticLambda0(1);
        alternateBouncerInteractor$$ExternalSyntheticLambda02.f$2 = this;
        alternateBouncerInteractor$$ExternalSyntheticLambda02.f$0 = lazy2;
        alternateBouncerInteractor$$ExternalSyntheticLambda02.f$1 = lazy6;
        VarHandle.storeStoreFence();
        this.currentDisplaySupported$delegate = LazyKt__LazyJVMKt.lazy(alternateBouncerInteractor$$ExternalSyntheticLambda02);
        AlternateBouncerInteractor$$ExternalSyntheticLambda3 alternateBouncerInteractor$$ExternalSyntheticLambda3 = new AlternateBouncerInteractor$$ExternalSyntheticLambda3();
        alternateBouncerInteractor$$ExternalSyntheticLambda3.f$0 = this;
        alternateBouncerInteractor$$ExternalSyntheticLambda3.f$1 = coroutineScope;
        alternateBouncerInteractor$$ExternalSyntheticLambda3.f$2 = lazy5;
        alternateBouncerInteractor$$ExternalSyntheticLambda3.f$3 = lazy7;
        alternateBouncerInteractor$$ExternalSyntheticLambda3.f$4 = lazy8;
        VarHandle.storeStoreFence();
        this.canShowAlternateBouncer$delegate = LazyKt__LazyJVMKt.lazy(alternateBouncerInteractor$$ExternalSyntheticLambda3);
    }

    public static final Flow access$isDozingOrAod(AlternateBouncerInteractor alternateBouncerInteractor) {
        return (Flow) alternateBouncerInteractor.isDozingOrAod$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow getCurrentDisplaySupported() {
        return (Flow) this.currentDisplaySupported$delegate.getValue();
    }

    public final void forceShow() {
        this.uiEventLogger.logWithInstanceId(BouncerUiEvent.ALTERNATE_BOUNCER_SHOWN, 0, (String) null, this.sessionTracker.getSessionId(1));
        this.bouncerRepository.setAlternateVisible(true);
    }

    public final StateFlow getAlternateBouncerSupported() {
        return (StateFlow) this.alternateBouncerSupported$delegate.getValue();
    }

    public final StateFlow getCanShowAlternateBouncer() {
        return (StateFlow) this.canShowAlternateBouncer$delegate.getValue();
    }

    public final boolean hide() {
        boolean zIsVisibleState = isVisibleState();
        this.bouncerRepository.setAlternateVisible(false);
        return zIsVisibleState && !isVisibleState();
    }

    public final StateFlow isVisible() {
        return this.isVisible;
    }

    public final boolean isVisibleState() {
        return ((Boolean) this.bouncerRepository.getAlternateBouncerVisible().getValue()).booleanValue();
    }
}
