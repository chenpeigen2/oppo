package com.android.systemui.statusbar.policy.profile.data.repository.impl;

import android.app.IActivityTaskManager;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.UserHandle;
import android.os.UserManager;
import androidx.window.area.WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.policy.profile.data.repository.ManagedProfileRepository;
import com.android.systemui.statusbar.policy.profile.shared.model.ProfileInfo;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ManagedProfileRepositoryImpl implements ManagedProfileRepository {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ManagedProfileRepository";
    private final Flow appTransitionTrigger;
    private final StateFlow currentProfileInfo;
    private final Flow profileChangeTrigger;
    private final UserManager userManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ManagedProfileRepositoryImpl(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, BroadcastDispatcher broadcastDispatcher, UserManager userManager, CommandQueue commandQueue, IActivityTaskManager iActivityTaskManager, UserRepository userRepository) {
        this.userManager = userManager;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.MANAGED_PROFILE_AVAILABLE");
        intentFilter.addAction("android.intent.action.MANAGED_PROFILE_UNAVAILABLE");
        intentFilter.addAction("android.intent.action.PROFILE_REMOVED");
        intentFilter.addAction("android.intent.action.PROFILE_ACCESSIBLE");
        intentFilter.addAction("android.intent.action.PROFILE_INACCESSIBLE");
        Flow flowOnStart = FlowKt.onStart(BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, intentFilter, (UserHandle) null, 0, (String) null, 14), new ManagedProfileRepositoryImpl$profileChangeTrigger$2(2, null));
        this.profileChangeTrigger = flowOnStart;
        Flow flowOnStart2 = FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new ManagedProfileRepositoryImpl$appTransitionTrigger$1(commandQueue, null)), new ManagedProfileRepositoryImpl$appTransitionTrigger$2(2, null));
        this.appTransitionTrigger = flowOnStart2;
        this.currentProfileInfo = FlowKt.stateIn(FlowKt.flowOn(FlowKt.combine(flowOnStart2, flowOnStart, userRepository.getUserInfos(), new ManagedProfileRepositoryImpl$currentProfileInfo$1(this, iActivityTaskManager, null)), coroutineDispatcher), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), null);
    }

    public static final ProfileInfo access$getProfileInfo(ManagedProfileRepositoryImpl managedProfileRepositoryImpl, int i) {
        int userStatusBarIconResId = managedProfileRepositoryImpl.userManager.getUserStatusBarIconResId(i);
        String profileAccessibilityString = null;
        if (!managedProfileRepositoryImpl.userManager.isProfile(i) || userStatusBarIconResId == 0) {
            return null;
        }
        try {
            profileAccessibilityString = managedProfileRepositoryImpl.userManager.getProfileAccessibilityString(i);
        } catch (Resources.NotFoundException unused) {
            WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(i, "Accessibility string not found for userId: ", TAG);
        }
        return new ProfileInfo(i, userStatusBarIconResId, profileAccessibilityString);
    }

    @Override // com.android.systemui.statusbar.policy.profile.data.repository.ManagedProfileRepository
    public StateFlow getCurrentProfileInfo() {
        return this.currentProfileInfo;
    }
}
