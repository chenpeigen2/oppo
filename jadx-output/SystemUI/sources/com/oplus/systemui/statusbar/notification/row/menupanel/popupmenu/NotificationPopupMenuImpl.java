package com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu;

import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.systemui.notification.dialog.SingleChoiceDialogBuilder;
import com.oplus.systemui.notification.row.menupanel.snoozepanel.SettingsPanelHelper;
import com.oplus.systemui.statusbar.clock.ClockSecondsStatisticsUtil;
import com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenu;
import com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenuOperation;
import com.oplus.systemui.statusbar.util.NotificationStatisticUtil;
import com.oplus.systemui.util.NotificationUtil;
import com.oplus.systemui.utils.OplusThemeApplyUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationPopupMenuImpl implements NotificationPopupMenu {
    public static final Companion Companion = new Companion();
    private static final String TAG = "NotificationPopupMenu";
    private final Context context;
    private AlertDialog dialog;
    private final NotificationPopupMenuOperation notificationPopupMenuOperation;
    private final SettingsPanelHelper settingsPanelHelper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public static Unit $r8$lambda$11dmRdX_rE8AdGcQLOtN3yA5cMs(NotificationPopupMenuImpl notificationPopupMenuImpl, int i) {
        notificationPopupMenuImpl.notificationPopupMenuOperation.setCloseChannel(i == 0);
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$2StZBttk8bx-EgpbN6I83t4qnOM, reason: not valid java name */
    public static Unit m10586$r8$lambda$2StZBttk8bxEgpbN6I83t4qnOM(Ref$BooleanRef ref$BooleanRef, NotificationPopupMenuImpl$$ExternalSyntheticLambda1 notificationPopupMenuImpl$$ExternalSyntheticLambda1, NotificationPopupMenuImpl notificationPopupMenuImpl, ExpandableNotificationRow expandableNotificationRow) {
        ref$BooleanRef.element = true;
        notificationPopupMenuImpl$$ExternalSyntheticLambda1.invoke();
        notificationPopupMenuImpl.recordPopupMenuOperation(expandableNotificationRow, notificationPopupMenuImpl.notificationPopupMenuOperation.isCloseChannel() ? "close_channel" : "close_all");
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$6Yet1ZubsKR_1N4Ol23Xyzi21bg(NotificationPopupMenuImpl notificationPopupMenuImpl) {
        AlertDialog alertDialog = notificationPopupMenuImpl.dialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$6oyHyPwGuSCLnHLGgUBLyc8wqew(Ref$BooleanRef ref$BooleanRef, NotificationPopupMenuImpl notificationPopupMenuImpl, ExpandableNotificationRow expandableNotificationRow) {
        ref$BooleanRef.element = true;
        AlertDialog alertDialog = notificationPopupMenuImpl.dialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        notificationPopupMenuImpl.recordPopupMenuOperation(expandableNotificationRow, "close_undo");
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$N3WIF5_vQQYIkrzMmdaaI7XyL8A(NotificationPopupMenuImpl notificationPopupMenuImpl) {
        AlertDialog alertDialog = notificationPopupMenuImpl.dialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$aShxquUxcKWXjx6-4kjZktVtxwc, reason: not valid java name */
    public static Unit m10587$r8$lambda$aShxquUxcKWXjx64kjZktVtxwc(NotificationPopupMenuImpl notificationPopupMenuImpl) {
        AlertDialog alertDialog = notificationPopupMenuImpl.dialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$dXHO1wmFTQM07CeVA-SJziXAo2M, reason: not valid java name */
    public static Unit m10588$r8$lambda$dXHO1wmFTQM07CeVASJziXAo2M(Ref$BooleanRef ref$BooleanRef, NotificationPopupMenuImpl notificationPopupMenuImpl, ExpandableNotificationRow expandableNotificationRow) {
        ref$BooleanRef.element = true;
        AlertDialog alertDialog = notificationPopupMenuImpl.dialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        notificationPopupMenuImpl.recordPopupMenuOperation(expandableNotificationRow, "close_undo");
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$fpHzpmFQYbQMxQd6bNeO9Efwvnk(NotificationPopupMenuImpl notificationPopupMenuImpl, ExpandableNotificationRow expandableNotificationRow) {
        notificationPopupMenuImpl.notificationPopupMenuOperation.doOperation(NotificationPopupMenuOperation.Operation.NOTIFICATION_SETTING, expandableNotificationRow);
        AlertDialog alertDialog = notificationPopupMenuImpl.dialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        notificationPopupMenuImpl.recordPopupMenuOperation(expandableNotificationRow, "close_click_category");
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$lk4y6wH7j5iMj5WhO3EeHpOA464(NotificationPopupMenuImpl notificationPopupMenuImpl) {
        notificationPopupMenuImpl.dialog = null;
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$qR-Ow36DaGQRLlIUevHwys_0MnI, reason: not valid java name */
    public static Unit m10589$r8$lambda$qROw36DaGQRLlIUevHwys_0MnI(NotificationPopupMenuImpl notificationPopupMenuImpl, NotificationPopupMenu.MenuItem menuItem, ExpandableNotificationRow expandableNotificationRow) {
        notificationPopupMenuImpl.notificationPopupMenuOperation.doOperation(menuItem.getMenuOperation(), expandableNotificationRow);
        return Unit.INSTANCE;
    }

    public NotificationPopupMenuImpl(Context context, NotificationPopupMenuOperation notificationPopupMenuOperation, SettingsPanelHelper settingsPanelHelper) {
        this.context = context;
        this.notificationPopupMenuOperation = notificationPopupMenuOperation;
        this.settingsPanelHelper = settingsPanelHelper;
    }

    @Override // com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenu
    public void dismissDialog(String str) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("dismissDialog: reason=", str, "NotificationPopupMenu-->", "SystemUi--Notification");
        }
        AlertDialog alertDialog = this.dialog;
        if (alertDialog != null) {
            alertDialog.cancel();
        }
    }

    @Override // com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenu
    public void performItemAction(ExpandableNotificationRow expandableNotificationRow, NotificationPopupMenu.MenuItem menuItem) throws Resources.NotFoundException {
        Object objM10817constructorimpl;
        AlertDialog alertDialogShowDialog;
        ApplicationInfo applicationInfo;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "NotificationPopupMenu-->".concat("onClick: " + menuItem.getMenuOperation()));
        }
        int i = 0;
        NotificationPopupMenuImpl$$ExternalSyntheticLambda0 notificationPopupMenuImpl$$ExternalSyntheticLambda0 = new NotificationPopupMenuImpl$$ExternalSyntheticLambda0(i);
        notificationPopupMenuImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        int i2 = 2;
        NotificationPopupMenuImpl$$ExternalSyntheticLambda1 notificationPopupMenuImpl$$ExternalSyntheticLambda1 = new NotificationPopupMenuImpl$$ExternalSyntheticLambda1(i2);
        notificationPopupMenuImpl$$ExternalSyntheticLambda1.f$1 = this;
        notificationPopupMenuImpl$$ExternalSyntheticLambda1.f$0 = menuItem;
        notificationPopupMenuImpl$$ExternalSyntheticLambda1.f$2 = expandableNotificationRow;
        VarHandle.storeStoreFence();
        StatusBarNotification sbn = expandableNotificationRow.getEntry().getSbn();
        AlertDialog alertDialogCreate = null;
        try {
            PackageManager packageManagerForUser = sbn.getPackageManagerForUser(this.context);
            objM10817constructorimpl = Result.m10817constructorimpl((packageManagerForUser == null || (applicationInfo = packageManagerForUser.getApplicationInfo(sbn.getPackageName(), 795136)) == null) ? null : NotificationUtil.loadHeaderAppName(sbn, packageManagerForUser, applicationInfo));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m10818exceptionOrNullimpl(objM10817constructorimpl) != null) {
            objM10817constructorimpl = "";
        }
        String packageName = (String) objM10817constructorimpl;
        if (packageName == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("getAppName: get app name fail, use package name: ", sbn.getPackageName(), "NotificationPopupMenu-->", "SystemUi--Notification");
            }
            packageName = sbn.getPackageName();
        }
        int i3 = 1;
        switch (menuItem.getMenuOperation().ordinal()) {
            case 0:
            case 1:
                notificationPopupMenuImpl$$ExternalSyntheticLambda1.invoke();
                recordPopupMenuOperation(expandableNotificationRow, menuItem.getMenuOperation() == NotificationPopupMenuOperation.Operation.NOTIFICATION_TOP ? "conversation_favorite" : "conversateion_unfavorite");
                break;
            case 2:
                FeatureOption.INSTANCE.getClass();
                int i4 = FeatureOption.isExpRegion() ? R.string.notification_popup_menu_tips_silent_desc : R.string.notification_popup_menu_tips_silent;
                String string = this.context.getResources().getString(R.string.notification_popup_menu_tips_silent_title);
                String string2 = this.context.getResources().getString(i4, packageName);
                String string3 = this.context.getResources().getString(R.string.notification_popup_menu_ensure_silent);
                NotificationPopupMenuImpl$$ExternalSyntheticLambda3 notificationPopupMenuImpl$$ExternalSyntheticLambda3 = new NotificationPopupMenuImpl$$ExternalSyntheticLambda3(0);
                notificationPopupMenuImpl$$ExternalSyntheticLambda3.f$0 = notificationPopupMenuImpl$$ExternalSyntheticLambda1;
                notificationPopupMenuImpl$$ExternalSyntheticLambda3.f$1 = this;
                notificationPopupMenuImpl$$ExternalSyntheticLambda3.f$2 = expandableNotificationRow;
                VarHandle.storeStoreFence();
                NotificationPopupMenuImpl$$ExternalSyntheticLambda0 notificationPopupMenuImpl$$ExternalSyntheticLambda02 = new NotificationPopupMenuImpl$$ExternalSyntheticLambda0(i3);
                notificationPopupMenuImpl$$ExternalSyntheticLambda02.f$0 = this;
                VarHandle.storeStoreFence();
                this.dialog = showDialog(string, string2, string3, notificationPopupMenuImpl$$ExternalSyntheticLambda3, notificationPopupMenuImpl$$ExternalSyntheticLambda0, notificationPopupMenuImpl$$ExternalSyntheticLambda02);
                break;
            case 3:
                notificationPopupMenuImpl$$ExternalSyntheticLambda1.invoke();
                break;
            case 4:
                notificationPopupMenuImpl$$ExternalSyntheticLambda1.invoke();
                recordPopupMenuOperation(expandableNotificationRow, "zoom_open");
                break;
            case 5:
                NotificationPopupMenuImpl$$ExternalSyntheticLambda3 notificationPopupMenuImpl$$ExternalSyntheticLambda32 = new NotificationPopupMenuImpl$$ExternalSyntheticLambda3(i2);
                notificationPopupMenuImpl$$ExternalSyntheticLambda32.f$0 = notificationPopupMenuImpl$$ExternalSyntheticLambda1;
                notificationPopupMenuImpl$$ExternalSyntheticLambda32.f$1 = this;
                notificationPopupMenuImpl$$ExternalSyntheticLambda32.f$2 = expandableNotificationRow;
                VarHandle.storeStoreFence();
                NotificationPopupMenuImpl$$ExternalSyntheticLambda0 notificationPopupMenuImpl$$ExternalSyntheticLambda03 = new NotificationPopupMenuImpl$$ExternalSyntheticLambda0(3);
                notificationPopupMenuImpl$$ExternalSyntheticLambda03.f$0 = this;
                VarHandle.storeStoreFence();
                COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(OplusThemeApplyUtil.toAppContextTheme(this.context), R.style.COUIAlertDialog_Bottom);
                cOUIAlertDialogBuilder.setTitle((CharSequence) cOUIAlertDialogBuilder.getContext().getResources().getString(R.string.notification_snooze_later));
                View viewCreateSettingPanel = this.settingsPanelHelper.createSettingPanel(expandableNotificationRow, notificationPopupMenuImpl$$ExternalSyntheticLambda0);
                if (viewCreateSettingPanel != null) {
                    NotificationPopupMenuImpl$showSingleChoiceDialog$1$1 notificationPopupMenuImpl$showSingleChoiceDialog$1$1 = new NotificationPopupMenuImpl$showSingleChoiceDialog$1$1(i3);
                    notificationPopupMenuImpl$showSingleChoiceDialog$1$1.$onOperationClick = notificationPopupMenuImpl$$ExternalSyntheticLambda32;
                    VarHandle.storeStoreFence();
                    cOUIAlertDialogBuilder.m8901setPositiveButton(R.string.ok, (DialogInterface.OnClickListener) notificationPopupMenuImpl$showSingleChoiceDialog$1$1);
                    NotificationPopupMenuImpl$showSingleChoiceDialog$1$1 notificationPopupMenuImpl$showSingleChoiceDialog$1$12 = new NotificationPopupMenuImpl$showSingleChoiceDialog$1$1(2);
                    notificationPopupMenuImpl$showSingleChoiceDialog$1$12.$onOperationClick = notificationPopupMenuImpl$$ExternalSyntheticLambda03;
                    VarHandle.storeStoreFence();
                    cOUIAlertDialogBuilder.m8897setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) notificationPopupMenuImpl$showSingleChoiceDialog$1$12);
                    cOUIAlertDialogBuilder.setView(viewCreateSettingPanel);
                    cOUIAlertDialogBuilder.setBlurBackgroundDrawable(true);
                    NotificationPopupMenuImpl$showDialog$1$3 notificationPopupMenuImpl$showDialog$1$3 = new NotificationPopupMenuImpl$showDialog$1$3(i3);
                    notificationPopupMenuImpl$showDialog$1$3.$onDismiss = notificationPopupMenuImpl$$ExternalSyntheticLambda0;
                    VarHandle.storeStoreFence();
                    cOUIAlertDialogBuilder.setOnDismissListener(notificationPopupMenuImpl$showDialog$1$3);
                    cOUIAlertDialogBuilder.setWindowType(FlexibleUtils.FLEXIBLE_TASK_EXIT_ALL_FOR_THERMAL_EVENT);
                    alertDialogCreate = cOUIAlertDialogBuilder.create();
                    alertDialogCreate.show();
                    cOUIAlertDialogBuilder.updateViewAfterShown();
                }
                this.dialog = alertDialogCreate;
                break;
            case 6:
                String string4 = this.context.getResources().getString(R.string.notification_popup_menu_tips_cancel_silent_title);
                String string5 = this.context.getResources().getString(R.string.notification_popup_menu_tips_cancel_silent, packageName);
                String string6 = this.context.getResources().getString(R.string.notification_popup_menu_cancel_silent);
                NotificationPopupMenuImpl$$ExternalSyntheticLambda3 notificationPopupMenuImpl$$ExternalSyntheticLambda33 = new NotificationPopupMenuImpl$$ExternalSyntheticLambda3(i3);
                notificationPopupMenuImpl$$ExternalSyntheticLambda33.f$0 = notificationPopupMenuImpl$$ExternalSyntheticLambda1;
                notificationPopupMenuImpl$$ExternalSyntheticLambda33.f$1 = this;
                notificationPopupMenuImpl$$ExternalSyntheticLambda33.f$2 = expandableNotificationRow;
                VarHandle.storeStoreFence();
                NotificationPopupMenuImpl$$ExternalSyntheticLambda0 notificationPopupMenuImpl$$ExternalSyntheticLambda04 = new NotificationPopupMenuImpl$$ExternalSyntheticLambda0(2);
                notificationPopupMenuImpl$$ExternalSyntheticLambda04.f$0 = this;
                VarHandle.storeStoreFence();
                this.dialog = showDialog(string4, string5, string6, notificationPopupMenuImpl$$ExternalSyntheticLambda33, notificationPopupMenuImpl$$ExternalSyntheticLambda0, notificationPopupMenuImpl$$ExternalSyntheticLambda04);
                break;
            case 7:
                notificationPopupMenuImpl$$ExternalSyntheticLambda1.invoke();
                recordPopupMenuOperation(expandableNotificationRow, ClockSecondsStatisticsUtil.SOURCE_SETTINGS);
                break;
            case 8:
                Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                boolean z = expandableNotificationRow.mIsSummaryWithChildren;
                this.notificationPopupMenuOperation.setCloseChannel(!z);
                if (z) {
                    String string7 = this.context.getResources().getString(R.string.notification_popup_menu_tips_close_notification_title);
                    String string8 = this.context.getResources().getString(R.string.notification_popup_menu_tips_close_notification, packageName);
                    String string9 = this.context.getResources().getString(R.string.notification_popup_menu_close_text);
                    int i5 = 0;
                    NotificationPopupMenuImpl$$ExternalSyntheticLambda9 notificationPopupMenuImpl$$ExternalSyntheticLambda9 = new NotificationPopupMenuImpl$$ExternalSyntheticLambda9(i5);
                    notificationPopupMenuImpl$$ExternalSyntheticLambda9.f$0 = ref$BooleanRef;
                    notificationPopupMenuImpl$$ExternalSyntheticLambda9.f$1 = notificationPopupMenuImpl$$ExternalSyntheticLambda1;
                    notificationPopupMenuImpl$$ExternalSyntheticLambda9.f$2 = this;
                    notificationPopupMenuImpl$$ExternalSyntheticLambda9.f$3 = expandableNotificationRow;
                    VarHandle.storeStoreFence();
                    NotificationPopupMenuImpl$$ExternalSyntheticLambda10 notificationPopupMenuImpl$$ExternalSyntheticLambda10 = new NotificationPopupMenuImpl$$ExternalSyntheticLambda10(i5);
                    notificationPopupMenuImpl$$ExternalSyntheticLambda10.f$0 = notificationPopupMenuImpl$$ExternalSyntheticLambda0;
                    notificationPopupMenuImpl$$ExternalSyntheticLambda10.f$1 = ref$BooleanRef;
                    notificationPopupMenuImpl$$ExternalSyntheticLambda10.f$2 = this;
                    notificationPopupMenuImpl$$ExternalSyntheticLambda10.f$3 = expandableNotificationRow;
                    VarHandle.storeStoreFence();
                    NotificationPopupMenuImpl$$ExternalSyntheticLambda1 notificationPopupMenuImpl$$ExternalSyntheticLambda12 = new NotificationPopupMenuImpl$$ExternalSyntheticLambda1(i5);
                    notificationPopupMenuImpl$$ExternalSyntheticLambda12.f$0 = ref$BooleanRef;
                    notificationPopupMenuImpl$$ExternalSyntheticLambda12.f$1 = this;
                    notificationPopupMenuImpl$$ExternalSyntheticLambda12.f$2 = expandableNotificationRow;
                    VarHandle.storeStoreFence();
                    alertDialogShowDialog = showDialog(string7, string8, string9, notificationPopupMenuImpl$$ExternalSyntheticLambda9, notificationPopupMenuImpl$$ExternalSyntheticLambda10, notificationPopupMenuImpl$$ExternalSyntheticLambda12);
                } else {
                    Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
                    String string10 = this.context.getResources().getString(R.string.notification_popup_menu_tips_close_notification_title);
                    String string11 = this.context.getResources().getString(R.string.notification_popup_menu_close_text);
                    CharSequence[] textArray = this.context.getResources().getTextArray(R.array.popup_menu_close_channel_dialog_title);
                    CharSequence[] textArray2 = this.context.getResources().getTextArray(R.array.popup_menu_close_channel_dialog_summaries);
                    NotificationPopupMenuImpl$$ExternalSyntheticLambda11 notificationPopupMenuImpl$$ExternalSyntheticLambda11 = new NotificationPopupMenuImpl$$ExternalSyntheticLambda11();
                    notificationPopupMenuImpl$$ExternalSyntheticLambda11.f$0 = this;
                    VarHandle.storeStoreFence();
                    NotificationPopupMenuImpl$$ExternalSyntheticLambda12 notificationPopupMenuImpl$$ExternalSyntheticLambda122 = new NotificationPopupMenuImpl$$ExternalSyntheticLambda12(i);
                    notificationPopupMenuImpl$$ExternalSyntheticLambda122.f$0 = this;
                    notificationPopupMenuImpl$$ExternalSyntheticLambda122.f$1 = expandableNotificationRow;
                    VarHandle.storeStoreFence();
                    NotificationPopupMenuImpl$$ExternalSyntheticLambda9 notificationPopupMenuImpl$$ExternalSyntheticLambda92 = new NotificationPopupMenuImpl$$ExternalSyntheticLambda9(i3);
                    notificationPopupMenuImpl$$ExternalSyntheticLambda92.f$0 = ref$BooleanRef2;
                    notificationPopupMenuImpl$$ExternalSyntheticLambda92.f$1 = notificationPopupMenuImpl$$ExternalSyntheticLambda1;
                    notificationPopupMenuImpl$$ExternalSyntheticLambda92.f$2 = this;
                    notificationPopupMenuImpl$$ExternalSyntheticLambda92.f$3 = expandableNotificationRow;
                    VarHandle.storeStoreFence();
                    NotificationPopupMenuImpl$$ExternalSyntheticLambda10 notificationPopupMenuImpl$$ExternalSyntheticLambda102 = new NotificationPopupMenuImpl$$ExternalSyntheticLambda10(i3);
                    notificationPopupMenuImpl$$ExternalSyntheticLambda102.f$0 = notificationPopupMenuImpl$$ExternalSyntheticLambda0;
                    notificationPopupMenuImpl$$ExternalSyntheticLambda102.f$1 = ref$BooleanRef2;
                    notificationPopupMenuImpl$$ExternalSyntheticLambda102.f$2 = this;
                    notificationPopupMenuImpl$$ExternalSyntheticLambda102.f$3 = expandableNotificationRow;
                    VarHandle.storeStoreFence();
                    NotificationPopupMenuImpl$$ExternalSyntheticLambda1 notificationPopupMenuImpl$$ExternalSyntheticLambda13 = new NotificationPopupMenuImpl$$ExternalSyntheticLambda1(i3);
                    notificationPopupMenuImpl$$ExternalSyntheticLambda13.f$0 = ref$BooleanRef2;
                    notificationPopupMenuImpl$$ExternalSyntheticLambda13.f$1 = this;
                    notificationPopupMenuImpl$$ExternalSyntheticLambda13.f$2 = expandableNotificationRow;
                    VarHandle.storeStoreFence();
                    NotificationPopupMenuImpl$$ExternalSyntheticLambda12 notificationPopupMenuImpl$$ExternalSyntheticLambda123 = new NotificationPopupMenuImpl$$ExternalSyntheticLambda12(i3);
                    notificationPopupMenuImpl$$ExternalSyntheticLambda123.f$0 = this;
                    notificationPopupMenuImpl$$ExternalSyntheticLambda123.f$1 = expandableNotificationRow;
                    VarHandle.storeStoreFence();
                    SingleChoiceDialogBuilder singleChoiceDialogBuilder = new SingleChoiceDialogBuilder(OplusThemeApplyUtil.toAppContextTheme(this.context), R.style.COUIAlertDialog_Bottom);
                    singleChoiceDialogBuilder.setAppName(packageName);
                    singleChoiceDialogBuilder.setTitle((CharSequence) string10);
                    singleChoiceDialogBuilder.setBlurBackgroundDrawable(true);
                    singleChoiceDialogBuilder.setSingleChoiceItemsWithLink(textArray, textArray2, notificationPopupMenuImpl$$ExternalSyntheticLambda11, notificationPopupMenuImpl$$ExternalSyntheticLambda122);
                    NotificationPopupMenuImpl$showSingleChoiceDialog$1$1 notificationPopupMenuImpl$showSingleChoiceDialog$1$13 = new NotificationPopupMenuImpl$showSingleChoiceDialog$1$1(0);
                    notificationPopupMenuImpl$showSingleChoiceDialog$1$13.$onOperationClick = notificationPopupMenuImpl$$ExternalSyntheticLambda92;
                    VarHandle.storeStoreFence();
                    singleChoiceDialogBuilder.m8902setPositiveButton((CharSequence) string11, (DialogInterface.OnClickListener) notificationPopupMenuImpl$showSingleChoiceDialog$1$13);
                    NotificationPopupMenuImpl$showSingleChoiceDialog$1$1 notificationPopupMenuImpl$showSingleChoiceDialog$1$14 = new NotificationPopupMenuImpl$showSingleChoiceDialog$1$1(3);
                    notificationPopupMenuImpl$showSingleChoiceDialog$1$14.$onOperationClick = notificationPopupMenuImpl$$ExternalSyntheticLambda13;
                    VarHandle.storeStoreFence();
                    singleChoiceDialogBuilder.m8897setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) notificationPopupMenuImpl$showSingleChoiceDialog$1$14);
                    NotificationPopupMenuImpl$showDialog$1$3 notificationPopupMenuImpl$showDialog$1$32 = new NotificationPopupMenuImpl$showDialog$1$3(2);
                    notificationPopupMenuImpl$showDialog$1$32.$onDismiss = notificationPopupMenuImpl$$ExternalSyntheticLambda102;
                    VarHandle.storeStoreFence();
                    singleChoiceDialogBuilder.setOnDismissListener(notificationPopupMenuImpl$showDialog$1$32);
                    singleChoiceDialogBuilder.setWindowType(FlexibleUtils.FLEXIBLE_TASK_EXIT_ALL_FOR_THERMAL_EVENT);
                    alertDialogShowDialog = singleChoiceDialogBuilder.create();
                    NotificationPopupMenuImpl$showSingleChoiceDialog$2$1$1 notificationPopupMenuImpl$showSingleChoiceDialog$2$1$1 = new NotificationPopupMenuImpl$showSingleChoiceDialog$2$1$1();
                    notificationPopupMenuImpl$showSingleChoiceDialog$2$1$1.$onShow = notificationPopupMenuImpl$$ExternalSyntheticLambda123;
                    VarHandle.storeStoreFence();
                    alertDialogShowDialog.setOnShowListener(notificationPopupMenuImpl$showSingleChoiceDialog$2$1$1);
                    alertDialogShowDialog.show();
                    singleChoiceDialogBuilder.updateViewAfterShown();
                }
                this.dialog = alertDialogShowDialog;
                break;
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                break;
        }
    }

    public final void recordPopupMenuOperation(ExpandableNotificationRow expandableNotificationRow, String str) {
        if (expandableNotificationRow.mIsHeadsUp) {
            NotificationStatisticUtil.collectNotificationMenuEvent(this.context, expandableNotificationRow.getEntry(), str, "", 1000);
        } else {
            NotificationStatisticUtil.collectNotificationMenuEvent(this.context, expandableNotificationRow.getEntry(), str, "", ((StatusBarStateController) Dependency.sDependency.getDependencyInner(StatusBarStateController.class)).getState());
        }
    }

    public final AlertDialog showDialog(String str, String str2, String str3, Function0 function0, Function0 function02, Function0 function03) {
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(OplusThemeApplyUtil.toAppContextTheme(this.context), R.style.COUIAlertDialog_Bottom);
        cOUIAlertDialogBuilder.setTitle((CharSequence) str);
        cOUIAlertDialogBuilder.setMessage((CharSequence) str2);
        cOUIAlertDialogBuilder.setBlurBackgroundDrawable(true);
        NotificationPopupMenuImpl$showDialog$1$1 notificationPopupMenuImpl$showDialog$1$1 = new NotificationPopupMenuImpl$showDialog$1$1(0);
        notificationPopupMenuImpl$showDialog$1$1.$onOperationClick = function0;
        VarHandle.storeStoreFence();
        cOUIAlertDialogBuilder.m8902setPositiveButton((CharSequence) str3, (DialogInterface.OnClickListener) notificationPopupMenuImpl$showDialog$1$1);
        NotificationPopupMenuImpl$showDialog$1$1 notificationPopupMenuImpl$showDialog$1$12 = new NotificationPopupMenuImpl$showDialog$1$1(1);
        notificationPopupMenuImpl$showDialog$1$12.$onOperationClick = function03;
        VarHandle.storeStoreFence();
        cOUIAlertDialogBuilder.m8897setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) notificationPopupMenuImpl$showDialog$1$12);
        NotificationPopupMenuImpl$showDialog$1$3 notificationPopupMenuImpl$showDialog$1$3 = new NotificationPopupMenuImpl$showDialog$1$3(0);
        notificationPopupMenuImpl$showDialog$1$3.$onDismiss = function02;
        VarHandle.storeStoreFence();
        cOUIAlertDialogBuilder.setOnDismissListener(notificationPopupMenuImpl$showDialog$1$3);
        cOUIAlertDialogBuilder.setWindowType(FlexibleUtils.FLEXIBLE_TASK_EXIT_ALL_FOR_THERMAL_EVENT);
        return cOUIAlertDialogBuilder.show();
    }
}
