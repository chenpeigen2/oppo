package com.android.systemui.statusbar.policy;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.ArraySet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import com.android.systemui.R;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.SmartReplyController;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.RemoteInputCoordinator;
import com.android.systemui.statusbar.notification.stack.shared.NotificationLocationHelperKt;
import com.android.systemui.statusbar.phone.KeyguardDismissUtil;
import com.android.systemui.statusbar.policy.SmartReplyView;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class SmartReplyInflaterImpl implements SmartReplyInflater {
    private final SmartReplyConstants constants;
    private final Context context;
    private final KeyguardDismissUtil keyguardDismissUtil;
    private final NotificationRemoteInputManager remoteInputManager;
    private final SmartReplyController smartReplyController;

    public static void $r8$lambda$gvwbFGX49d2DEuLz2zFJKXDrXJA(SmartReplyInflaterImpl smartReplyInflaterImpl, SmartReplyView.SmartReplies smartReplies, Button button, CharSequence charSequence, int i, NotificationEntry notificationEntry, SmartReplyView smartReplyView) throws PendingIntent.CanceledException {
        SmartReplyConstants smartReplyConstants = smartReplyInflaterImpl.constants;
        int editChoicesBeforeSending = smartReplies.remoteInput.getEditChoicesBeforeSending();
        smartReplyConstants.getClass();
        if (editChoicesBeforeSending != 1 ? editChoicesBeforeSending != 2 ? smartReplyConstants.mEditChoicesBeforeSending : true : false) {
            NotificationRemoteInputManager notificationRemoteInputManager = smartReplyInflaterImpl.remoteInputManager;
            RemoteInput remoteInput = smartReplies.remoteInput;
            PendingIntent pendingIntent = smartReplies.pendingIntent;
            NotificationEntry.EditedSuggestionInfo editedSuggestionInfo = new NotificationEntry.EditedSuggestionInfo();
            editedSuggestionInfo.originalText = charSequence;
            editedSuggestionInfo.index = i;
            VarHandle.storeStoreFence();
            notificationRemoteInputManager.activateRemoteInput(button, new RemoteInput[]{remoteInput}, remoteInput, pendingIntent, editedSuggestionInfo);
            return;
        }
        SmartReplyController smartReplyController = smartReplyInflaterImpl.smartReplyController;
        int metricsEventEnum = NotificationLocationHelperKt.getNotificationLocation(notificationEntry).toMetricsEventEnum();
        RemoteInputCoordinator.access$onSmartReplySent(((RemoteInputCoordinator.AnonymousClass1) smartReplyController.mCallback).$tmp0, notificationEntry, charSequence);
        ((ArraySet) smartReplyController.mSendingKeys).add(notificationEntry.getKey());
        try {
            smartReplyController.mBarService.onNotificationSmartReplySent(notificationEntry.getSbn().getKey(), i, charSequence, metricsEventEnum, false);
        } catch (RemoteException unused) {
        }
        notificationEntry.hasSentReply = true;
        try {
            Intent intentCreateRemoteInputIntent$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = smartReplyInflaterImpl.createRemoteInputIntent$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(smartReplies, charSequence);
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(1);
            smartReplies.pendingIntent.send(smartReplyInflaterImpl.context, 0, intentCreateRemoteInputIntent$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core, null, null, null, activityOptionsMakeBasic.toBundle());
        } catch (PendingIntent.CanceledException e) {
            Log.w("SmartReplyViewInflater", "Unable to send smart reply", e);
        }
        View view = smartReplyView.mSmartReplyContainer;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public SmartReplyInflaterImpl(SmartReplyConstants smartReplyConstants, KeyguardDismissUtil keyguardDismissUtil, NotificationRemoteInputManager notificationRemoteInputManager, SmartReplyController smartReplyController, Context context) {
        this.constants = smartReplyConstants;
        this.keyguardDismissUtil = keyguardDismissUtil;
        this.remoteInputManager = notificationRemoteInputManager;
        this.smartReplyController = smartReplyController;
        this.context = context;
    }

    public final Intent createRemoteInputIntent$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(SmartReplyView.SmartReplies smartReplies, CharSequence charSequence) {
        Bundle bundle = new Bundle();
        bundle.putString(smartReplies.remoteInput.getResultKey(), charSequence.toString());
        Intent intentAddFlags = new Intent().addFlags(268435456);
        RemoteInput.addResultsToIntent(new RemoteInput[]{smartReplies.remoteInput}, intentAddFlags, bundle);
        RemoteInput.setResultsSource(intentAddFlags, 1);
        return intentAddFlags;
    }

    public final SmartReplyConstants getConstants() {
        return this.constants;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.android.systemui.statusbar.policy.DelayedOnClickListener] */
    @Override // com.android.systemui.statusbar.policy.SmartReplyInflater
    public Button inflateReplyButton(final SmartReplyView smartReplyView, NotificationEntry notificationEntry, SmartReplyView.SmartReplies smartReplies, int i, CharSequence charSequence, boolean z) {
        Button button = (Button) LayoutInflater.from(smartReplyView.getContext()).inflate(R.layout.notification_2025_smart_reply_button, (ViewGroup) smartReplyView, false);
        button.setText(charSequence);
        SmartReplyInflaterImpl$inflateReplyButton$1$onClickListener$1 smartReplyInflaterImpl$inflateReplyButton$1$onClickListener$1 = new SmartReplyInflaterImpl$inflateReplyButton$1$onClickListener$1();
        smartReplyInflaterImpl$inflateReplyButton$1$onClickListener$1.this$0 = this;
        smartReplyInflaterImpl$inflateReplyButton$1$onClickListener$1.$entry = notificationEntry;
        smartReplyInflaterImpl$inflateReplyButton$1$onClickListener$1.$smartReplies = smartReplies;
        smartReplyInflaterImpl$inflateReplyButton$1$onClickListener$1.$replyIndex = i;
        smartReplyInflaterImpl$inflateReplyButton$1$onClickListener$1.$parent = smartReplyView;
        smartReplyInflaterImpl$inflateReplyButton$1$onClickListener$1.$this_apply = button;
        smartReplyInflaterImpl$inflateReplyButton$1$onClickListener$1.$choice = charSequence;
        VarHandle.storeStoreFence();
        if (z) {
            smartReplyInflaterImpl$inflateReplyButton$1$onClickListener$1 = new DelayedOnClickListener(smartReplyInflaterImpl$inflateReplyButton$1$onClickListener$1, this.constants.getOnClickInitDelay());
        }
        button.setOnClickListener(smartReplyInflaterImpl$inflateReplyButton$1$onClickListener$1);
        button.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.systemui.statusbar.policy.SmartReplyInflaterImpl$inflateReplyButton$1$1
            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, smartReplyView.getResources().getString(R.string.accessibility_send_smart_reply)));
            }
        });
        ((SmartReplyView.LayoutParams) button.getLayoutParams()).mButtonType = SmartReplyView.SmartButtonType.REPLY;
        return button;
    }

    public final void onSmartReplyClick(NotificationEntry notificationEntry, SmartReplyView.SmartReplies smartReplies, int i, SmartReplyView smartReplyView, Button button, CharSequence charSequence) {
        KeyguardDismissUtil keyguardDismissUtil = this.keyguardDismissUtil;
        boolean z = !notificationEntry.isRowPinned();
        SmartReplyInflaterImpl$$ExternalSyntheticLambda0 smartReplyInflaterImpl$$ExternalSyntheticLambda0 = new SmartReplyInflaterImpl$$ExternalSyntheticLambda0();
        smartReplyInflaterImpl$$ExternalSyntheticLambda0.f$0 = this;
        smartReplyInflaterImpl$$ExternalSyntheticLambda0.f$1 = smartReplies;
        smartReplyInflaterImpl$$ExternalSyntheticLambda0.f$2 = button;
        smartReplyInflaterImpl$$ExternalSyntheticLambda0.f$3 = charSequence;
        smartReplyInflaterImpl$$ExternalSyntheticLambda0.f$4 = i;
        smartReplyInflaterImpl$$ExternalSyntheticLambda0.f$5 = notificationEntry;
        smartReplyInflaterImpl$$ExternalSyntheticLambda0.f$6 = smartReplyView;
        VarHandle.storeStoreFence();
        int i2 = SmartReplyStateInflaterKt.$r8$clinit;
        SmartReplyStateInflaterKt$sam$com_android_systemui_plugins_ActivityStarter_OnDismissAction$0 smartReplyStateInflaterKt$sam$com_android_systemui_plugins_ActivityStarter_OnDismissAction$0 = new SmartReplyStateInflaterKt$sam$com_android_systemui_plugins_ActivityStarter_OnDismissAction$0();
        smartReplyStateInflaterKt$sam$com_android_systemui_plugins_ActivityStarter_OnDismissAction$0.function = smartReplyInflaterImpl$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        keyguardDismissUtil.executeWhenUnlocked(smartReplyStateInflaterKt$sam$com_android_systemui_plugins_ActivityStarter_OnDismissAction$0, z, true);
    }
}
