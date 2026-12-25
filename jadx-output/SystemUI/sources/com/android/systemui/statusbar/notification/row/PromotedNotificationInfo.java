package com.android.systemui.statusbar.notification.row;

import android.app.INotificationManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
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
public class PromotedNotificationInfo extends NotificationInfo {
    public static final /* synthetic */ int $r8$clinit = 0;
    public INotificationManager mNotificationManager;
    public PackageDemotionInteractor mPackageDemotionInteractor;
    public UiEventLogger mUiEventLogger;

    public PromotedNotificationInfo(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationInfo
    public final void bindNotification(PackageManager packageManager, INotificationManager iNotificationManager, AppIconProvider appIconProvider, NotificationIconStyleProvider notificationIconStyleProvider, OnUserInteractionCallback onUserInteractionCallback, ChannelEditorDialogController channelEditorDialogController, PackageDemotionInteractor packageDemotionInteractor, String str, NotificationListenerService.Ranking ranking, StatusBarNotification statusBarNotification, EntryAdapter entryAdapter, NotificationInfo.OnSettingsClickListener onSettingsClickListener, NotificationInfo.OnAppSettingsClickListener onAppSettingsClickListener, NotificationInfo.OnFeedbackClickListener onFeedbackClickListener, UiEventLogger uiEventLogger, boolean z, boolean z2, boolean z3, boolean z4, MetricsLogger metricsLogger, View.OnClickListener onClickListener) throws Resources.NotFoundException {
        super.bindNotification(packageManager, iNotificationManager, appIconProvider, notificationIconStyleProvider, onUserInteractionCallback, channelEditorDialogController, packageDemotionInteractor, str, ranking, statusBarNotification, entryAdapter, onSettingsClickListener, onAppSettingsClickListener, onFeedbackClickListener, uiEventLogger, z, z2, z3, z4, metricsLogger, onClickListener);
        this.mNotificationManager = iNotificationManager;
        this.mPackageDemotionInteractor = packageDemotionInteractor;
        this.mUiEventLogger = uiEventLogger;
        if (UserHandle.isSameApp(statusBarNotification.getUid(), 1000)) {
            findViewById(R.id.live_notifications_group).setVisibility(8);
        } else {
            TextView textView = (TextView) findViewById(R.id.promoted_demote);
            PromotedNotificationInfo$$ExternalSyntheticLambda0 promotedNotificationInfo$$ExternalSyntheticLambda0 = new PromotedNotificationInfo$$ExternalSyntheticLambda0();
            promotedNotificationInfo$$ExternalSyntheticLambda0.f$0 = this;
            promotedNotificationInfo$$ExternalSyntheticLambda0.f$1 = str;
            promotedNotificationInfo$$ExternalSyntheticLambda0.f$2 = statusBarNotification;
            VarHandle.storeStoreFence();
            textView.setOnClickListener(promotedNotificationInfo$$ExternalSyntheticLambda0);
            textView.setVisibility(textView.hasOnClickListeners() ? 0 : 8);
            Resources resources = ((LinearLayout) this).mContext.getResources();
            String string = resources.getString(R.string.notification_inline_disable_promotion);
            Drawable drawable = ((LinearLayout) this).mContext.getDrawable(R.drawable.ic_keep_off);
            drawable.setTint(((LinearLayout) this).mContext.getColor(android.R.color.profile_badge_2));
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.notification_demote_button_icon_size);
            drawable.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            ImageSpan imageSpan = new ImageSpan(drawable, 2);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append("  ", imageSpan, 0);
            spannableStringBuilder.append((CharSequence) "  ");
            spannableStringBuilder.append((CharSequence) string);
            textView.setText(spannableStringBuilder);
        }
        findViewById(R.id.interruptiveness_settings).setVisibility(8);
        findViewById(R.id.turn_off_notifications).setVisibility(8);
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationInfo, com.android.systemui.statusbar.notification.row.NotificationGuts.GutsContent
    public void setGutsParent(NotificationGuts notificationGuts) {
        this.mGutsContainer = notificationGuts;
        super.setGutsParent(notificationGuts);
    }
}
