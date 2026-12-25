package com.android.systemui.statusbar.policy;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import android.widget.Button;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.SmartReplyController;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.policy.SmartReplyView;
import java.lang.invoke.VarHandle;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class SmartActionInflaterImpl implements SmartActionInflater {
    private final ActivityStarter activityStarter;
    private final SmartReplyConstants constants;
    private final HeadsUpManager headsUpManager;
    private final SmartReplyController smartReplyController;

    public static Unit $r8$lambda$KIpMkFs0kg19HFb0OYTXQRNtANk(SmartActionInflaterImpl smartActionInflaterImpl, NotificationEntry notificationEntry, int i, Notification.Action action, SmartReplyView.SmartActions smartActions) {
        SmartReplyController smartReplyController = smartActionInflaterImpl.smartReplyController;
        boolean z = smartActions.fromAssistant;
        smartReplyController.mClickNotifier.onNotificationActionClick(notificationEntry.getKey(), i, action, smartReplyController.mVisibilityProvider.obtain(notificationEntry, true), z);
        return Unit.INSTANCE;
    }

    public SmartActionInflaterImpl(SmartReplyConstants smartReplyConstants, ActivityStarter activityStarter, SmartReplyController smartReplyController, HeadsUpManager headsUpManager) {
        this.constants = smartReplyConstants;
        this.activityStarter = activityStarter;
        this.smartReplyController = smartReplyController;
        this.headsUpManager = headsUpManager;
    }

    public final SmartReplyConstants getConstants() {
        return this.constants;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.android.systemui.statusbar.policy.DelayedOnClickListener] */
    @Override // com.android.systemui.statusbar.policy.SmartActionInflater
    public Button inflateActionButton(ViewGroup viewGroup, NotificationEntry notificationEntry, SmartReplyView.SmartActions smartActions, int i, Notification.Action action, boolean z, Context context) throws Resources.NotFoundException {
        Button button = (Button) OplusLockIconView$$ExternalSyntheticOutline0.m(viewGroup, R.layout.notification_2025_smart_action_button, viewGroup, false);
        button.setText(action.title);
        int dimensionPixelSize = button.getContext().getResources().getDimensionPixelSize(R.dimen.notification_2025_smart_action_button_icon_size);
        Drawable drawableLoadIconDrawableWithTimeout = SmartReplyStateInflaterKt.loadIconDrawableWithTimeout(action.getIcon(), context, dimensionPixelSize);
        if (drawableLoadIconDrawableWithTimeout == null) {
            drawableLoadIconDrawableWithTimeout = new GradientDrawable();
        }
        drawableLoadIconDrawableWithTimeout.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
        button.setCompoundDrawablesRelative(drawableLoadIconDrawableWithTimeout, null, null, null);
        SmartActionInflaterImpl$inflateActionButton$1$onClickListener$1 smartActionInflaterImpl$inflateActionButton$1$onClickListener$1 = new SmartActionInflaterImpl$inflateActionButton$1$onClickListener$1();
        smartActionInflaterImpl$inflateActionButton$1$onClickListener$1.this$0 = this;
        smartActionInflaterImpl$inflateActionButton$1$onClickListener$1.$entry = notificationEntry;
        smartActionInflaterImpl$inflateActionButton$1$onClickListener$1.$smartActions = smartActions;
        smartActionInflaterImpl$inflateActionButton$1$onClickListener$1.$actionIndex = i;
        smartActionInflaterImpl$inflateActionButton$1$onClickListener$1.$action = action;
        VarHandle.storeStoreFence();
        if (z) {
            smartActionInflaterImpl$inflateActionButton$1$onClickListener$1 = new DelayedOnClickListener(smartActionInflaterImpl$inflateActionButton$1$onClickListener$1, this.constants.getOnClickInitDelay());
        }
        button.setOnClickListener(smartActionInflaterImpl$inflateActionButton$1$onClickListener$1);
        ((SmartReplyView.LayoutParams) button.getLayoutParams()).mButtonType = SmartReplyView.SmartButtonType.ACTION;
        return button;
    }

    public final void onSmartActionClick(NotificationEntry notificationEntry, SmartReplyView.SmartActions smartActions, int i, Notification.Action action) {
        if (smartActions.fromAssistant && 11 == action.getSemanticAction()) {
            notificationEntry.getRow().doSmartActionClick(((int) notificationEntry.getRow().getX()) / 2, ((int) notificationEntry.getRow().getY()) / 2);
            SmartReplyController smartReplyController = this.smartReplyController;
            boolean z = smartActions.fromAssistant;
            smartReplyController.mClickNotifier.onNotificationActionClick(notificationEntry.getKey(), i, action, smartReplyController.mVisibilityProvider.obtain(notificationEntry, true), z);
            return;
        }
        ActivityStarter activityStarter = this.activityStarter;
        PendingIntent pendingIntent = action.actionIntent;
        ExpandableNotificationRow row = notificationEntry.getRow();
        SmartActionInflaterImpl$$ExternalSyntheticLambda0 smartActionInflaterImpl$$ExternalSyntheticLambda0 = new SmartActionInflaterImpl$$ExternalSyntheticLambda0();
        smartActionInflaterImpl$$ExternalSyntheticLambda0.f$0 = this;
        smartActionInflaterImpl$$ExternalSyntheticLambda0.f$1 = notificationEntry;
        smartActionInflaterImpl$$ExternalSyntheticLambda0.f$2 = i;
        smartActionInflaterImpl$$ExternalSyntheticLambda0.f$3 = action;
        smartActionInflaterImpl$$ExternalSyntheticLambda0.f$4 = smartActions;
        VarHandle.storeStoreFence();
        int i2 = SmartReplyStateInflaterKt.$r8$clinit;
        SmartReplyStateInflaterKt$startPendingIntentDismissingKeyguard$1 smartReplyStateInflaterKt$startPendingIntentDismissingKeyguard$1 = new SmartReplyStateInflaterKt$startPendingIntentDismissingKeyguard$1();
        smartReplyStateInflaterKt$startPendingIntentDismissingKeyguard$1.$tmp0 = smartActionInflaterImpl$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        activityStarter.startPendingIntentDismissingKeyguard(pendingIntent, smartReplyStateInflaterKt$startPendingIntentDismissingKeyguard$1, row);
    }
}
