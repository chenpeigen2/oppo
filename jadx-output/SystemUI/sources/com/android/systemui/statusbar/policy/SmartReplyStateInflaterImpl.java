package com.android.systemui.statusbar.policy;

import android.app.Notification;
import android.view.ContextThemeWrapper;
import android.view.ViewGroup;
import android.widget.Button;
import com.android.systemui.shared.system.ActivityManagerWrapper;
import com.android.systemui.shared.system.DevicePolicyManagerWrapper;
import com.android.systemui.shared.system.PackageManagerWrapper;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.policy.SmartReplyView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SmartReplyStateInflaterImpl implements SmartReplyStateInflater {
    private final ActivityManagerWrapper activityManagerWrapper;
    private final SmartReplyConstants constants;
    private final DevicePolicyManagerWrapper devicePolicyManagerWrapper;
    private final PackageManagerWrapper packageManagerWrapper;
    private final SmartActionInflater smartActionsInflater;
    private final SmartReplyInflater smartRepliesInflater;

    /* renamed from: $r8$lambda$0b37Q6SVpKkldRhwCLWmE68p-Zg, reason: not valid java name */
    public static Button m6856$r8$lambda$0b37Q6SVpKkldRhwCLWmE68pZg(SmartReplyStateInflaterImpl smartReplyStateInflaterImpl, SmartReplyView smartReplyView, NotificationEntry notificationEntry, SmartReplyView.SmartActions smartActions, boolean z, ContextThemeWrapper contextThemeWrapper, int i, Notification.Action action) {
        SmartActionInflater smartActionInflater = smartReplyStateInflaterImpl.smartActionsInflater;
        action.getClass();
        return smartActionInflater.inflateActionButton(smartReplyView, notificationEntry, smartActions, i, action, z, contextThemeWrapper);
    }

    public static Button $r8$lambda$0jHK1cM5y2OtQuF4C3F3oP5xtLs(SmartReplyStateInflaterImpl smartReplyStateInflaterImpl, SmartReplyView smartReplyView, NotificationEntry notificationEntry, SmartReplyView.SmartReplies smartReplies, boolean z, int i, CharSequence charSequence) {
        SmartReplyInflater smartReplyInflater = smartReplyStateInflaterImpl.smartRepliesInflater;
        charSequence.getClass();
        return smartReplyInflater.inflateReplyButton(smartReplyView, notificationEntry, smartReplies, i, charSequence, z);
    }

    public SmartReplyStateInflaterImpl(SmartReplyConstants smartReplyConstants, ActivityManagerWrapper activityManagerWrapper, PackageManagerWrapper packageManagerWrapper, DevicePolicyManagerWrapper devicePolicyManagerWrapper, SmartReplyInflater smartReplyInflater, SmartActionInflater smartActionInflater) {
        this.constants = smartReplyConstants;
        this.activityManagerWrapper = activityManagerWrapper;
        this.packageManagerWrapper = packageManagerWrapper;
        this.devicePolicyManagerWrapper = devicePolicyManagerWrapper;
        this.smartRepliesInflater = smartReplyInflater;
        this.smartActionsInflater = smartActionInflater;
    }

    public static SmartReplyView.SmartButtonType getButtonType(Button button) {
        ViewGroup.LayoutParams layoutParams = button.getLayoutParams();
        SmartReplyView.LayoutParams layoutParams2 = layoutParams instanceof SmartReplyView.LayoutParams ? (SmartReplyView.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            return layoutParams2.mButtonType;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x017f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.android.systemui.statusbar.policy.InflatedSmartReplyState chooseSmartRepliesAndActions(com.android.systemui.statusbar.notification.collection.NotificationEntry r17) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.policy.SmartReplyStateInflaterImpl.chooseSmartRepliesAndActions(com.android.systemui.statusbar.notification.collection.NotificationEntry):com.android.systemui.statusbar.policy.InflatedSmartReplyState");
    }

    @Override // com.android.systemui.statusbar.policy.SmartReplyStateInflater
    public InflatedSmartReplyState inflateSmartReplyState(NotificationEntry notificationEntry) {
        return chooseSmartRepliesAndActions(notificationEntry);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00be  */
    @Override // com.android.systemui.statusbar.policy.SmartReplyStateInflater
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.android.systemui.statusbar.policy.InflatedSmartReplyViewHolder inflateSmartReplyViewHolder(android.content.Context r5, android.content.Context r6, com.android.systemui.statusbar.notification.collection.NotificationEntry r7, com.android.systemui.statusbar.policy.InflatedSmartReplyState r8, com.android.systemui.statusbar.policy.InflatedSmartReplyState r9) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.policy.SmartReplyStateInflaterImpl.inflateSmartReplyViewHolder(android.content.Context, android.content.Context, com.android.systemui.statusbar.notification.collection.NotificationEntry, com.android.systemui.statusbar.policy.InflatedSmartReplyState, com.android.systemui.statusbar.policy.InflatedSmartReplyState):com.android.systemui.statusbar.policy.InflatedSmartReplyViewHolder");
    }
}
