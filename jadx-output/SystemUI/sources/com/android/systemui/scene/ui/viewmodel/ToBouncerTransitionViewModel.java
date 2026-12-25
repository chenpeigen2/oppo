package com.android.systemui.scene.ui.viewmodel;

import com.android.systemui.bouncer.domain.interactor.BouncerInteractor;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ToBouncerTransitionViewModel {
    private final BouncerInteractor bouncerInteractor;
    public final long delayForPassiveAuth;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        ToBouncerTransitionViewModel create();
    }

    public ToBouncerTransitionViewModel(BouncerInteractor bouncerInteractor) {
        this.bouncerInteractor = bouncerInteractor;
        Duration.Companion companion = Duration.Companion;
        this.delayForPassiveAuth = DurationKt.toDuration(500, DurationUnit.MILLISECONDS);
    }

    /* renamed from: getDelayForPassiveAuth-UwyO8pc, reason: not valid java name */
    public final long m6575getDelayForPassiveAuthUwyO8pc() {
        return this.delayForPassiveAuth;
    }

    public final boolean shouldDelayBouncerContent() {
        return this.bouncerInteractor.passiveAuthMaySucceedBeforeFullyShowingBouncer();
    }
}
