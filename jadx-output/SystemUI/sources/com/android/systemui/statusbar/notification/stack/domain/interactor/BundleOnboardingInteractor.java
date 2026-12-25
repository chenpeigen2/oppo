package com.android.systemui.statusbar.notification.stack.domain.interactor;

import android.content.SharedPreferences;
import android.util.Log;
import com.android.systemui.statusbar.notification.data.repository.ActiveNotificationListRepository;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BundleOnboardingInteractor {
    private final Flow bundlesPresent;
    private final Flow onboardingNeeded;
    private final Flow onboardingUnseen;
    private final NotificationsSharedPreferencesInteractor sharedPreferencesInteractor;

    public BundleOnboardingInteractor(ActiveNotificationListRepository activeNotificationListRepository, NotificationsSharedPreferencesInteractor notificationsSharedPreferencesInteractor, CoroutineDispatcher coroutineDispatcher) {
        this.sharedPreferencesInteractor = notificationsSharedPreferencesInteractor;
        MutableStateFlow activeNotifications = activeNotificationListRepository.getActiveNotifications();
        BundleOnboardingInteractor$special$$inlined$map$1 bundleOnboardingInteractor$special$$inlined$map$1 = new BundleOnboardingInteractor$special$$inlined$map$1();
        bundleOnboardingInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = activeNotifications;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(bundleOnboardingInteractor$special$$inlined$map$1);
        this.bundlesPresent = flowDistinctUntilChanged;
        Flow flowDistinctUntilChanged2 = FlowKt.distinctUntilChanged(LatestConflatedKt.flatMapLatestConflated(notificationsSharedPreferencesInteractor.getSharedPreferences(), new BundleOnboardingInteractor$onboardingUnseen$1(2, null)));
        this.onboardingUnseen = flowDistinctUntilChanged2;
        this.onboardingNeeded = FlowKt.flowOn(FlowKt.distinctUntilChanged(BooleanFlowOperators.allOf(flowDistinctUntilChanged2, flowDistinctUntilChanged)), coroutineDispatcher);
    }

    public final Flow getOnboardingNeeded() {
        return this.onboardingNeeded;
    }

    public final void markOnboardingDismissed() {
        Log.i("NotifBundles", "dismissing onboarding");
        SharedPreferences sharedPreferences = (SharedPreferences) this.sharedPreferencesInteractor.getSharedPreferences().getValue();
        if (sharedPreferences == null) {
            Log.e("NotifBundles", "Could not write to shared preferences");
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean("show_bundle_onboarding", false);
        editorEdit.apply();
    }

    public final void resurrectOnboarding() {
        Log.i("NotifBundles", "reviving onboarding");
        SharedPreferences sharedPreferences = (SharedPreferences) this.sharedPreferencesInteractor.getSharedPreferences().getValue();
        if (sharedPreferences == null) {
            Log.e("NotifBundles", "Could not write to shared preferences");
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean("show_bundle_onboarding", true);
        editorEdit.apply();
    }
}
