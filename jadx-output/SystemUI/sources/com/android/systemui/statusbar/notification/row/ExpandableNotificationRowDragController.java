package com.android.systemui.statusbar.notification.row;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Parcelable;
import android.os.Process;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;
import com.android.internal.logging.InstanceIdSequence;
import com.android.systemui.R;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.shared.system.SysUiStatsLog;
import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.logging.NotificationPanelLogger;
import com.android.systemui.statusbar.notification.logging.NotificationPanelLoggerImpl;
import com.android.systemui.statusbar.notification.logging.nano.Notifications$Notification;
import com.android.systemui.statusbar.notification.logging.nano.Notifications$NotificationList;
import com.android.wm.shell.shared.draganddrop.DragAndDropConstants;
import com.google.protobuf.nano.MessageNano;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class ExpandableNotificationRowDragController {
    public final Context mContext;
    public final HeadsUpManager mHeadsUpManager;
    public final int mIconSize;
    public final NotificationPanelLogger mNotificationPanelLogger;
    public final ShadeController mShadeController;

    public ExpandableNotificationRowDragController(Context context, HeadsUpManager headsUpManager, ShadeController shadeController, NotificationPanelLogger notificationPanelLogger) {
        this.mContext = context;
        this.mHeadsUpManager = headsUpManager;
        this.mShadeController = shadeController;
        this.mNotificationPanelLogger = notificationPanelLogger;
        this.mIconSize = context.getResources().getDimensionPixelSize(R.dimen.drag_and_drop_icon_size);
    }

    private View.OnDragListener getDraggedViewDragListener() {
        ExpandableNotificationRowDragController$$ExternalSyntheticLambda0 expandableNotificationRowDragController$$ExternalSyntheticLambda0 = new ExpandableNotificationRowDragController$$ExternalSyntheticLambda0();
        expandableNotificationRowDragController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        return expandableNotificationRowDragController$$ExternalSyntheticLambda0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v7, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r3v8, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r9v1, types: [android.content.pm.PackageManager] */
    public void startDragAndDrop(View view) {
        ExpandableNotificationRow expandableNotificationRow = view instanceof ExpandableNotificationRow ? (ExpandableNotificationRow) view : null;
        if (expandableNotificationRow != null && expandableNotificationRow.getEntryAdapter().canDragAndDrop()) {
            StatusBarNotification sbn = expandableNotificationRow.getEntryAdapter().getSbn();
            Notification notification = sbn.getNotification();
            PendingIntent pendingIntent = notification.contentIntent;
            if (pendingIntent == null) {
                pendingIntent = notification.fullScreenIntent;
            }
            ShadeController shadeController = this.mShadeController;
            if (pendingIntent == null) {
                if (!expandableNotificationRow.mPinnedStatus.isPinned()) {
                    shadeController.animateCollapseShade(1.1f, 0, true, false);
                }
                Toast.makeText(this.mContext, R.string.drag_split_not_supported, 0).show();
                return;
            }
            ?? packageName = sbn.getPackageName();
            ?? packageManager = this.mContext.getPackageManager();
            try {
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(packageName, 795136);
                if (applicationInfo != null) {
                    packageName = packageManager.getApplicationIcon(applicationInfo);
                } else {
                    Log.d("ExpandableNotificationRowDragController", " application info is null ");
                    packageName = packageManager.getDefaultActivityIcon();
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("ExpandableNotificationRowDragController", "can not find package with : " + packageName);
                packageName = packageManager.getDefaultActivityIcon();
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(packageName.getIntrinsicWidth(), packageName.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            packageName.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            packageName.draw(canvas);
            ImageView imageView = new ImageView(this.mContext);
            imageView.setImageBitmap(bitmapCreateBitmap);
            int i = this.mIconSize;
            imageView.layout(0, 0, i, i);
            ClipDescription clipDescription = new ClipDescription("Drag And Drop", new String[]{"application/vnd.android.activity"});
            Intent intent = new Intent();
            intent.putExtra("android.intent.extra.PENDING_INTENT", pendingIntent);
            intent.putExtra("android.intent.extra.USER", Process.myUserHandle());
            ClipData.Item item = new ClipData.Item(intent);
            item.getIntent().putExtra("android.intent.extra.LOGGING_INSTANCE_ID", (Parcelable) new InstanceIdSequence(Integer.MAX_VALUE).newInstanceId());
            item.getIntent().putExtra(DragAndDropConstants.IS_FROM_NOTIFICATION, true);
            ClipData clipData = new ClipData(clipDescription, item);
            View.DragShadowBuilder dragShadowBuilder = new View.DragShadowBuilder(imageView);
            view.setOnDragListener(getDraggedViewDragListener());
            if (!view.startDragAndDrop(clipData, dragShadowBuilder, null, 2304)) {
                Log.w("ExpandableNotificationRowDragController", "Failed to starting drag from notification view=" + view);
                view.setOnDragListener(null);
                return;
            }
            Log.d("ExpandableNotificationRowDragController", "Starting drag from notification view=" + view);
            EntryAdapter entryAdapter = expandableNotificationRow.getEntryAdapter();
            ((NotificationPanelLoggerImpl) this.mNotificationPanelLogger).getClass();
            List<EntryAdapter> listSingletonList = Collections.singletonList(entryAdapter);
            Notifications$NotificationList notifications$NotificationList = new Notifications$NotificationList();
            if (listSingletonList != null) {
                Notifications$Notification[] notifications$NotificationArr = new Notifications$Notification[listSingletonList.size()];
                int i2 = 0;
                for (EntryAdapter entryAdapter2 : listSingletonList) {
                    StatusBarNotification sbn2 = entryAdapter2.getSbn();
                    if (sbn2 != null) {
                        Notifications$Notification notifications$Notification = new Notifications$Notification();
                        notifications$Notification.uid = sbn2.getUid();
                        notifications$Notification.packageName = sbn2.getPackageName();
                        if (sbn2.getInstanceId() != null) {
                            notifications$Notification.instanceId = sbn2.getInstanceId().getId();
                        }
                        if (sbn2.getNotification() != null) {
                            notifications$Notification.isGroupSummary = sbn2.getNotification().isGroupSummary();
                        }
                        notifications$Notification.section = NotificationPanelLogger.toNotificationSection(entryAdapter2.getSectionBucket());
                        notifications$NotificationArr[i2] = notifications$Notification;
                    }
                    i2++;
                }
                notifications$NotificationList.notifications = notifications$NotificationArr;
            }
            SysUiStatsLog.write(NotificationPanelLogger.NotificationPanelEvent.NOTIFICATION_DRAG.getId(), notifications$NotificationList.notifications.length, MessageNano.toByteArray(notifications$NotificationList));
            view.performHapticFeedback(0);
            if (expandableNotificationRow.mPinnedStatus.isPinned()) {
                this.mHeadsUpManager.releaseAllImmediately("ExpandableNotificationRowDragController");
            } else {
                shadeController.animateCollapseShade(1.1f, 0, true, false);
            }
        }
    }
}
