package com.android.systemui.flags;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.flags.FlagDependenciesBase;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FlagDependenciesNotifier implements FlagDependenciesBase.Handler {
    private static final String CHANNEL_ID = "FLAGS";
    private static final String CHANNEL_NAME = "Flags";
    public static final Companion Companion = new Companion();
    private static final String NOTIF_TAG = "FlagDependenciesNotifier";
    private final Context context;
    private final NotificationManager notifManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public FlagDependenciesNotifier(Context context, NotificationManager notificationManager) {
        this.context = context;
        this.notifManager = notificationManager;
    }

    @Override // com.android.systemui.flags.FlagDependenciesBase.Handler
    public /* bridge */ /* synthetic */ boolean getEnableDependencies() {
        return super.getEnableDependencies();
    }

    @Override // com.android.systemui.flags.FlagDependenciesBase.Handler
    public void onCollected(List<FlagDependenciesBase.Dependency> list) {
        this.notifManager.cancel(NOTIF_TAG, 0);
    }

    @Override // com.android.systemui.flags.FlagDependenciesBase.Handler
    public void warnAboutBadFlagConfiguration(List<FlagDependenciesBase.Dependency> list, List<FlagDependenciesBase.Dependency> list2) {
        String strM = ListPopupWindow$$ExternalSyntheticOutline0.m(list2.size(), "Invalid flag dependencies: ");
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list2, OplusKeyguardSimInputViewController.LINE_BREAKS, null, null, new FlagDependenciesNotifier$$ExternalSyntheticLambda0(), 30);
        Log.e("FlagDependencies", strM + ":\n" + strJoinToString$default);
        NotificationChannel notificationChannel = new NotificationChannel(CHANNEL_ID, CHANNEL_NAME, 3);
        Notification notificationBuild = new Notification.Builder(this.context, notificationChannel.getId()).setSmallIcon(R.drawable.text_select_handle_middle_material).setContentTitle(strM).setContentText(strJoinToString$default).setStyle(new Notification.BigTextStyle().bigText(strJoinToString$default)).setVisibility(1).build();
        this.notifManager.createNotificationChannel(notificationChannel);
        this.notifManager.notify(NOTIF_TAG, 0, notificationBuild);
    }
}
