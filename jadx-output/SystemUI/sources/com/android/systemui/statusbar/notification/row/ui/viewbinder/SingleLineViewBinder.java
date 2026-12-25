package com.android.systemui.statusbar.notification.row.ui.viewbinder;

import android.text.TextUtils;
import android.util.Log;
import android.widget.TextView;
import com.android.systemui.statusbar.notification.row.HybridConversationNotificationView;
import com.android.systemui.statusbar.notification.row.HybridMetricNotificationView;
import com.android.systemui.statusbar.notification.row.HybridNotificationView;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.ConversationAvatar;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.SingleLineViewModel;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.SingleLineViewPayload;
import com.android.systemui.statusbar.notification.shared.Metric;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SingleLineViewBinder {
    public static final SingleLineViewBinder INSTANCE = new SingleLineViewBinder();
    private static final String TAG = "SingleLineViewBinder";

    public static final void bind(SingleLineViewModel singleLineViewModel, HybridNotificationView hybridNotificationView) {
        ConversationAvatar avatar;
        if (singleLineViewModel == null) {
            Log.wtf(TAG, "viewModel value is null.");
        }
        if (hybridNotificationView == null) {
            Log.wtf(TAG, "view value is null.");
        }
        if (hybridNotificationView instanceof HybridMetricNotificationView) {
            SingleLineViewPayload payload = singleLineViewModel != null ? singleLineViewModel.getPayload() : null;
            SingleLineViewPayload.MetricPayload metricPayload = payload instanceof SingleLineViewPayload.MetricPayload ? (SingleLineViewPayload.MetricPayload) payload : null;
            Metric data = metricPayload != null ? metricPayload.getData() : null;
            if (singleLineViewModel != null && data == null) {
                Log.wtf(TAG, "Payload is not for Notification.MetricStyle. It's ".concat(singleLineViewModel.getPayload().getClass().getSimpleName()));
            }
            ((HybridMetricNotificationView) hybridNotificationView).bind(singleLineViewModel != null ? singleLineViewModel.getTitleText() : null, data);
            return;
        }
        if (!(hybridNotificationView instanceof HybridConversationNotificationView)) {
            if (hybridNotificationView != null) {
                hybridNotificationView.bind(singleLineViewModel != null ? singleLineViewModel.getTitleText() : null, singleLineViewModel != null ? singleLineViewModel.getContentText() : null, singleLineViewModel != null ? singleLineViewModel.getSummarization() : null);
                return;
            }
            return;
        }
        SingleLineViewPayload payload2 = singleLineViewModel != null ? singleLineViewModel.getPayload() : null;
        SingleLineViewPayload.ConversationData conversationData = payload2 instanceof SingleLineViewPayload.ConversationData ? (SingleLineViewPayload.ConversationData) payload2 : null;
        if (conversationData != null && (avatar = conversationData.getAvatar()) != null) {
            ((HybridConversationNotificationView) hybridNotificationView).setAvatar(avatar);
        }
        HybridConversationNotificationView hybridConversationNotificationView = (HybridConversationNotificationView) hybridNotificationView;
        CharSequence titleText = singleLineViewModel != null ? singleLineViewModel.getTitleText() : null;
        CharSequence contentText = singleLineViewModel != null ? singleLineViewModel.getContentText() : null;
        CharSequence conversationSenderName = conversationData != null ? conversationData.getConversationSenderName() : null;
        CharSequence summarization = conversationData != null ? conversationData.getSummarization() : null;
        if (TextUtils.isEmpty(summarization)) {
            hybridConversationNotificationView.mTextView.setSingleLine(true);
            TextView textView = hybridConversationNotificationView.mConversationSenderName;
            if (conversationSenderName == null) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                hybridConversationNotificationView.mConversationSenderName.setText(conversationSenderName);
            }
        } else {
            hybridConversationNotificationView.mConversationSenderName.setVisibility(8);
            contentText = summarization;
        }
        hybridConversationNotificationView.bind(titleText, contentText, summarization);
    }
}
