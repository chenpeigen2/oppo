package com.android.systemui.statusbar.notification.stack.domain.interactor;

import android.app.INotificationManager;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.UserHandle;
import android.util.Log;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.statusbar.notification.data.repository.ActiveNotificationListRepository;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SummarizationOnboardingInteractor {
    private final CoroutineDispatcher bgDispatcher;
    private final INotificationManager notificationManager;
    private final Flow notifsPresent;
    private final Flow onboardingNeeded;
    private final Flow onboardingUnseen;
    private final NotificationsSharedPreferencesInteractor sharedPreferencesInteractor;
    private final Flow summarizationAvailable;
    private final Flow summarizationDisabled;

    public SummarizationOnboardingInteractor(ActiveNotificationListRepository activeNotificationListRepository, NotificationsSharedPreferencesInteractor notificationsSharedPreferencesInteractor, INotificationManager iNotificationManager, SelectedUserInteractor selectedUserInteractor, BroadcastDispatcher broadcastDispatcher, CoroutineDispatcher coroutineDispatcher) {
        this.sharedPreferencesInteractor = notificationsSharedPreferencesInteractor;
        this.notificationManager = iNotificationManager;
        this.bgDispatcher = coroutineDispatcher;
        MutableStateFlow activeNotifications = activeNotificationListRepository.getActiveNotifications();
        SummarizationOnboardingInteractor$special$$inlined$map$1 summarizationOnboardingInteractor$special$$inlined$map$1 = new SummarizationOnboardingInteractor$special$$inlined$map$1();
        summarizationOnboardingInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = activeNotifications;
        VarHandle.storeStoreFence();
        this.notifsPresent = FlowKt.distinctUntilChanged(summarizationOnboardingInteractor$special$$inlined$map$1);
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(LatestConflatedKt.flatMapLatestConflated(notificationsSharedPreferencesInteractor.getSharedPreferences(), new SummarizationOnboardingInteractor$onboardingUnseen$1(2, null)));
        this.onboardingUnseen = flowDistinctUntilChanged;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.app.action.SUPPORTED_NAS_ADJUSTMENT_KEYS_CHANGED");
        Flow flowMapLatestConflated = LatestConflatedKt.mapLatestConflated(FlowKt.onStart(BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, intentFilter, UserHandle.SYSTEM, 4, (String) null, 8), new SummarizationOnboardingInteractor$summarizationAvailable$2(2, null)), new SummarizationOnboardingInteractor$summarizationAvailable$3(this, null));
        this.summarizationAvailable = flowMapLatestConflated;
        Flow flowFlatMapLatestConflated = LatestConflatedKt.flatMapLatestConflated(selectedUserInteractor.getSelectedUser(), new SummarizationOnboardingInteractor$summarizationDisabled$1(broadcastDispatcher, selectedUserInteractor, this, null));
        this.summarizationDisabled = flowFlatMapLatestConflated;
        this.onboardingNeeded = FlowKt.flowOn(FlowKt.distinctUntilChanged(LatestConflatedKt.flatMapLatestConflated(FlowKt.distinctUntilChanged(BooleanFlowOperators.allOf(flowDistinctUntilChanged, flowMapLatestConflated, flowFlatMapLatestConflated)), new SummarizationOnboardingInteractor$onboardingNeeded$1(this, null))), coroutineDispatcher);
    }

    public final Flow getOnboardingNeeded() {
        return this.onboardingNeeded;
    }

    public final void markOnboardingDismissed() {
        Log.i("NotifSummaries", "dismissing onboarding");
        SharedPreferences sharedPreferences = (SharedPreferences) this.sharedPreferencesInteractor.getSharedPreferences().getValue();
        if (sharedPreferences == null) {
            Log.e("NotifSummaries", "Could not write to shared preferences");
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean("show_summarization_onboarding", false);
        editorEdit.apply();
    }

    public final void resurrectOnboarding() {
        Log.i("NotifSummaries", "reviving onboarding");
        SharedPreferences sharedPreferences = (SharedPreferences) this.sharedPreferencesInteractor.getSharedPreferences().getValue();
        if (sharedPreferences == null) {
            Log.e("NotifSummaries", "Could not write to shared preferences");
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean("show_summarization_onboarding", true);
        editorEdit.apply();
    }
}
