package com.oplus.systemui.statusbar.clock.data;

import com.android.systemui.clock.domain.interactor.ClockInteractor;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.settings.SecureSettings;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ClockSecondsRepository {
    private final Flow legacyClockSeconds;
    private final Flow modeAndDeadline;
    private final SecureSettings secureSettings;
    private final SelectedUserInteractor selectedUserInteractor;
    private final Flow userAndModeAndDeadline;

    public ClockSecondsRepository(SecureSettings secureSettings, SelectedUserInteractor selectedUserInteractor) {
        this.secureSettings = secureSettings;
        this.selectedUserInteractor = selectedUserInteractor;
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.transformLatest(selectedUserInteractor.getSelectedUser(), new ClockSecondsRepository$special$$inlined$flatMapLatest$1(null, this)));
        this.userAndModeAndDeadline = flowDistinctUntilChanged;
        ClockSecondsRepository$special$$inlined$map$1 clockSecondsRepository$special$$inlined$map$1 = new ClockSecondsRepository$special$$inlined$map$1();
        clockSecondsRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        VarHandle.storeStoreFence();
        this.modeAndDeadline = FlowKt.distinctUntilChanged(clockSecondsRepository$special$$inlined$map$1);
        this.legacyClockSeconds = FlowKt.distinctUntilChanged(FlowKt.transformLatest(selectedUserInteractor.getSelectedUser(), new ClockSecondsRepository$special$$inlined$flatMapLatest$2(null, this)));
    }

    public static boolean isLongPressTipDone$default(ClockSecondsRepository clockSecondsRepository) {
        return clockSecondsRepository.secureSettings.getIntForUser("oplus_status_bar_clock_seconds_longpress_tip_done", 0, clockSecondsRepository.selectedUserInteractor.getSelectedUserId()) == 1;
    }

    public static void setModeAndDeadline$default(ClockSecondsRepository clockSecondsRepository, int i, long j, int i2, int i3) {
        if ((i3 & 2) != 0) {
            j = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = clockSecondsRepository.selectedUserInteractor.getSelectedUserId();
        }
        clockSecondsRepository.secureSettings.putLongForUser("oplus_status_bar_clock_seconds_deadline", j, i2);
        clockSecondsRepository.secureSettings.putIntForUser("oplus_status_bar_clock_seconds_mode", i, i2);
    }

    public final int currentUserId() {
        return this.selectedUserInteractor.getSelectedUserId();
    }

    public final long getDeadline(int i) {
        return this.secureSettings.getLongForUser("oplus_status_bar_clock_seconds_deadline", 0L, i);
    }

    public final boolean getLegacyClockSeconds(int i) {
        return this.secureSettings.getIntForUser(ClockInteractor.CLOCK_SECONDS_TUNER_KEY, 0, i) != 0;
    }

    public final int getMode(int i) {
        return this.secureSettings.getIntForUser("oplus_status_bar_clock_seconds_mode", 0, i);
    }

    public final Flow getModeAndDeadline() {
        return this.modeAndDeadline;
    }

    public final Flow getUserAndModeAndDeadline() {
        return this.userAndModeAndDeadline;
    }

    public final void setLongPressTipDone(int i) {
        this.secureSettings.putIntForUser("oplus_status_bar_clock_seconds_longpress_tip_done", 1, i);
    }

    public final void syncLegacyClockSeconds(int i, boolean z) {
        this.secureSettings.putIntForUser(ClockInteractor.CLOCK_SECONDS_TUNER_KEY, z ? 1 : 0, i);
    }

    public final Flow getLegacyClockSeconds() {
        return this.legacyClockSeconds;
    }
}
