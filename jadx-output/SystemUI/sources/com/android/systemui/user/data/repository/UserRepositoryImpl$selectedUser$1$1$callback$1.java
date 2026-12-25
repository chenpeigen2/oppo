package com.android.systemui.user.data.repository;

import android.content.Context;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.user.data.model.SelectionStatus;
import java.util.List;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class UserRepositoryImpl$selectedUser$1$1$callback$1 implements UserTracker.Callback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ Ref$ObjectRef $currentSelectionStatus;
    public /* synthetic */ UserRepositoryImpl $this_run;

    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onBeforeUserSwitching(int i) {
        UserRepositoryImpl$selectedUser$1$1.invokeSuspend$send(this.$currentSelectionStatus, this.$$this$conflatedCallbackFlow, this.$this_run, SelectionStatus.SELECTION_IN_PROGRESS);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onProfilesChanged(List list) {
        Ref$ObjectRef ref$ObjectRef = this.$currentSelectionStatus;
        UserRepositoryImpl$selectedUser$1$1.invokeSuspend$send(ref$ObjectRef, this.$$this$conflatedCallbackFlow, this.$this_run, (SelectionStatus) ref$ObjectRef.element);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onUserChanged(int i, Context context) {
        UserRepositoryImpl$selectedUser$1$1.invokeSuspend$send(this.$currentSelectionStatus, this.$$this$conflatedCallbackFlow, this.$this_run, SelectionStatus.SELECTION_COMPLETE);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
        super.onUserChanging(i, context);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
        super.onUserChanging(i, context, runnable);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
        super.onBeforeUserSwitching(i, runnable);
    }
}
