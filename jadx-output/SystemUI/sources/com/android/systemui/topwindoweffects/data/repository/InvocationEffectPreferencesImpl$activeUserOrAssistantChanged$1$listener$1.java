package com.android.systemui.topwindoweffects.data.repository;

import android.app.role.OnRoleHoldersChangedListener;
import android.app.role.RoleManager;
import android.os.UserHandle;
import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.user.data.model.SelectedUserModel;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class InvocationEffectPreferencesImpl$activeUserOrAssistantChanged$1$listener$1 implements OnRoleHoldersChangedListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ RoleManager $roleManager;
    public /* synthetic */ InvocationEffectPreferencesImpl this$0;

    public final void onRoleHoldersChanged(String str, UserHandle userHandle) {
        if (str.hashCode() == 1634943122 && str.equals("android.app.role.ASSISTANT")) {
            ChannelExt channelExt = ChannelExt.INSTANCE;
            ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
            String str2 = (String) CollectionsKt___CollectionsKt.firstOrNull(this.$roleManager.getRoleHoldersAsUser("android.app.role.ASSISTANT", ((SelectedUserModel) this.this$0.userRepository.getSelectedUser().getValue()).getUserInfo().getUserHandle()));
            if (str2 == null) {
                str2 = "";
            }
            channelExt.trySendWithFailureLogging(producerScope, str2, "InvocationEffectPreferences", "updated currentlyActiveAssistantName due to role change");
        }
    }
}
