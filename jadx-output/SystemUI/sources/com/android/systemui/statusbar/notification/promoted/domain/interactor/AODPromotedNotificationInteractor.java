package com.android.systemui.statusbar.notification.promoted.domain.interactor;

import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.domain.interactor.BiometricUnlockInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.statusbar.notification.promoted.AODLowFrequencyModeDelayMs;
import com.android.systemui.statusbar.notification.promoted.ShowPromotedNotificationsOnAOD;
import com.android.systemui.statusbar.notification.promoted.ShowPromotedNotificationsOnAODImpl;
import com.android.systemui.statusbar.policy.domain.interactor.SensitiveNotificationProtectionInteractor;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.kotlin.FlowDumperImpl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AODPromotedNotificationInteractor extends FlowDumperImpl {
    private final Flow canShowPrivateNotificationContent;
    private final Flow content;
    private final Flow isPresent;
    public final boolean promotedNotifsAODEnabled;
    private final Flow useLowFrequencyMode;

    public AODPromotedNotificationInteractor(PromotedNotificationsInteractor promotedNotificationsInteractor, KeyguardInteractor keyguardInteractor, SensitiveNotificationProtectionInteractor sensitiveNotificationProtectionInteractor, ShowPromotedNotificationsOnAOD showPromotedNotificationsOnAOD, AODLowFrequencyModeDelayMs aODLowFrequencyModeDelayMs, DumpManager dumpManager, BiometricUnlockInteractor biometricUnlockInteractor) {
        super(dumpManager, null);
        boolean z = ((ShowPromotedNotificationsOnAODImpl) showPromotedNotificationsOnAOD).isEnabled;
        this.promotedNotifsAODEnabled = z;
        Flow flowCombine = FlowKt.combine(keyguardInteractor.getHasTrust(), sensitiveNotificationProtectionInteractor.isSensitiveStateActive(), biometricUnlockInteractor.getUnlockState(), new AODPromotedNotificationInteractor$canShowPrivateNotificationContent$1(4, null));
        this.canShowPrivateNotificationContent = flowCombine;
        Flow flowFlowOf = !z ? FlowKt.flowOf((Object) null) : FlowKt.distinctUntilChanged(FlowKt.combine(promotedNotificationsInteractor.getAodPromotedNotification(), flowCombine, new AODPromotedNotificationInteractor$content$1(3, null)), new AODPromotedNotificationInteractor$$ExternalSyntheticLambda0());
        this.content = flowFlowOf;
        this.useLowFrequencyMode = FlowKt.distinctUntilChanged(FlowKt.transformLatest(keyguardInteractor.isDozing(), new AODPromotedNotificationInteractor$special$$inlined$flatMapLatest$1(aODLowFrequencyModeDelayMs, null)));
        AODPromotedNotificationInteractor$special$$inlined$map$1 aODPromotedNotificationInteractor$special$$inlined$map$1 = new AODPromotedNotificationInteractor$special$$inlined$map$1();
        aODPromotedNotificationInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowFlowOf;
        VarHandle.storeStoreFence();
        this.isPresent = dumpWhileCollecting(aODPromotedNotificationInteractor$special$$inlined$map$1, "isPresent");
    }

    @Override // com.android.systemui.util.kotlin.FlowDumper, com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        super.dump(printWriter, strArr);
        DumpUtilsKt.println(DumpUtilsKt.asIndenting(printWriter), "showPromotedNotificationsOnAOD", Boolean.valueOf(this.promotedNotifsAODEnabled));
    }

    public final Flow getContent() {
        return this.content;
    }

    public final Flow getUseLowFrequencyMode() {
        return this.useLowFrequencyMode;
    }

    public final Flow isPresent() {
        return this.isPresent;
    }
}
