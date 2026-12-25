package com.android.systemui.statusbar.notification.row;

import android.app.INotificationManager;
import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.UserHandle;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.R;
import com.android.systemui.notifications.content.icon.AppIconProvider;
import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.promoted.domain.interactor.PackageDemotionInteractor;
import com.android.systemui.statusbar.notification.row.NotificationInfo;
import com.android.systemui.statusbar.notification.row.icon.NotificationIconStyleProvider;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BridgedNotificationInfo extends NotificationInfo {
    public static final Companion Companion = new Companion();
    private static final String TAG = "BridgedNotificationInfo";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.BridgedNotificationInfo$bindInlineControls$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ TextView $done;
        public /* synthetic */ BridgedNotificationInfo this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.this$0.mOnDismissSettings.onClick(this.$done);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.BridgedNotificationInfo$bindInlineControls$2, reason: invalid class name */
    public final class AnonymousClass2 implements View.OnClickListener {
        public /* synthetic */ BridgedNotificationInfo this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Intent intent = new Intent("android.app.action.BRIDGED_NOTIFICATION_PREFERENCES");
            intent.setPackage(this.this$0.mSbn.getPackageName());
            this.this$0.getContext().sendBroadcastAsUser(intent, UserHandle.CURRENT);
        }
    }

    public BridgedNotificationInfo(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationInfo
    public final void bindInlineControls() {
        TextView textView = (TextView) findViewById(R.id.done);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$done = textView;
        VarHandle.storeStoreFence();
        textView.setOnClickListener(anonymousClass1);
        ((TextView) findViewById(R.id.inline_dismiss)).setOnClickListener(this.mOnCloseClickListener);
        TextView textView2 = (TextView) findViewById(R.id.bridged_open_associated_device_settings);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        textView2.setOnClickListener(anonymousClass2);
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationInfo
    public void bindNotification(PackageManager packageManager, INotificationManager iNotificationManager, AppIconProvider appIconProvider, NotificationIconStyleProvider notificationIconStyleProvider, OnUserInteractionCallback onUserInteractionCallback, ChannelEditorDialogController channelEditorDialogController, PackageDemotionInteractor packageDemotionInteractor, String str, NotificationListenerService.Ranking ranking, StatusBarNotification statusBarNotification, EntryAdapter entryAdapter, NotificationInfo.OnSettingsClickListener onSettingsClickListener, NotificationInfo.OnAppSettingsClickListener onAppSettingsClickListener, NotificationInfo.OnFeedbackClickListener onFeedbackClickListener, UiEventLogger uiEventLogger, boolean z, boolean z2, boolean z3, boolean z4, MetricsLogger metricsLogger, View.OnClickListener onClickListener) {
        Notification.BridgedNotificationMetadata bridgedNotificationMetadata;
        String originDeviceName;
        super.bindNotification(packageManager, iNotificationManager, appIconProvider, notificationIconStyleProvider, onUserInteractionCallback, channelEditorDialogController, packageDemotionInteractor, str, ranking, statusBarNotification, entryAdapter, onSettingsClickListener, onAppSettingsClickListener, onFeedbackClickListener, uiEventLogger, z, z2, z3, z4, metricsLogger, onClickListener);
        TextView textView = (TextView) findViewById(R.id.bridged_open_associated_device_settings);
        Notification notification = statusBarNotification.getNotification();
        if ((notification != null ? notification.getBridgedNotificationMetadata() : null) == null) {
            Log.wtf(TAG, "BridgedNotificationMetadata is null in BridgedNotificationInfo");
            return;
        }
        String string = getContext().getString(R.string.bridged_source_device);
        textView.setText(((LinearLayout) this).mContext.getString(R.string.inline_bridged_open_associated_device_settings, string));
        if (notification != null && (bridgedNotificationMetadata = notification.getBridgedNotificationMetadata()) != null && (originDeviceName = bridgedNotificationMetadata.getOriginDeviceName()) != null) {
            string = originDeviceName;
        }
        ((TextView) findViewById(R.id.bridged_label)).setText(((LinearLayout) this).mContext.getString(R.string.notification_bridged_title, string));
        ((TextView) findViewById(R.id.bridged_summary)).setText(((LinearLayout) this).mContext.getString(R.string.notification_channel_summary_bridged, string));
    }
}
