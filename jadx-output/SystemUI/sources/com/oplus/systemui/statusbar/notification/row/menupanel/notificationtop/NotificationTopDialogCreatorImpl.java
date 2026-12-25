package com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop;

import android.content.Context;
import android.content.DialogInterface;
import android.database.DataSetObserver;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.android.systemui.R;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.systemui.utils.OplusThemeApplyUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationTopDialogCreatorImpl implements NotificationTopDialogCreator {
    public static final Companion Companion = new Companion();
    private static final String TAG = "NotificationTopDialogCreatorImpl";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DialogButtonObserver extends DataSetObserver {
        private final Button dialogButton;

        public DialogButtonObserver(NotificationTopDialogCreatorImpl notificationTopDialogCreatorImpl, Button button) {
            this.dialogButton = button;
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            Button button = this.dialogButton;
            if (button == null || button.isEnabled()) {
                return;
            }
            button.setAlpha(1.0f);
            button.setEnabled(true);
        }
    }

    @Override // com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopDialogCreator
    public AlertDialog createAlertDialog(Context context, NotificationTopItemAdapter notificationTopItemAdapter, Function0 function0, Function0 function02, Function0 function03) {
        Button button = null;
        if (notificationTopItemAdapter == null) {
            return null;
        }
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(OplusThemeApplyUtil.toAppContextTheme(context), R.style.COUIAlertDialog_BottomAssignment);
        cOUIAlertDialogBuilder.setTitle(R.string.notification_popup_menu_title_top_notification);
        cOUIAlertDialogBuilder.setMessage(R.string.notification_popup_menu_tips_top_notification);
        cOUIAlertDialogBuilder.m8896setAdapter((ListAdapter) notificationTopItemAdapter, (DialogInterface.OnClickListener) null);
        NotificationTopDialogCreatorImpl$createAlertDialog$bottomAlertDialog$1$1 notificationTopDialogCreatorImpl$createAlertDialog$bottomAlertDialog$1$1 = new NotificationTopDialogCreatorImpl$createAlertDialog$bottomAlertDialog$1$1(0);
        notificationTopDialogCreatorImpl$createAlertDialog$bottomAlertDialog$1$1.$onPositiveOperation = function0;
        VarHandle.storeStoreFence();
        cOUIAlertDialogBuilder.m8901setPositiveButton(R.string.aod_confirm, (DialogInterface.OnClickListener) notificationTopDialogCreatorImpl$createAlertDialog$bottomAlertDialog$1$1);
        NotificationTopDialogCreatorImpl$createAlertDialog$bottomAlertDialog$1$1 notificationTopDialogCreatorImpl$createAlertDialog$bottomAlertDialog$1$12 = new NotificationTopDialogCreatorImpl$createAlertDialog$bottomAlertDialog$1$1(1);
        notificationTopDialogCreatorImpl$createAlertDialog$bottomAlertDialog$1$12.$onPositiveOperation = function02;
        VarHandle.storeStoreFence();
        cOUIAlertDialogBuilder.m8897setNegativeButton(R.string.notification_guts_cancel, (DialogInterface.OnClickListener) notificationTopDialogCreatorImpl$createAlertDialog$bottomAlertDialog$1$12);
        NotificationTopDialogCreatorImpl$createAlertDialog$bottomAlertDialog$1$3 notificationTopDialogCreatorImpl$createAlertDialog$bottomAlertDialog$1$3 = new NotificationTopDialogCreatorImpl$createAlertDialog$bottomAlertDialog$1$3();
        notificationTopDialogCreatorImpl$createAlertDialog$bottomAlertDialog$1$3.$onCancel = function03;
        VarHandle.storeStoreFence();
        cOUIAlertDialogBuilder.setOnDismissListener(notificationTopDialogCreatorImpl$createAlertDialog$bottomAlertDialog$1$3);
        cOUIAlertDialogBuilder.setBlurBackgroundDrawable(true);
        cOUIAlertDialogBuilder.setWindowType(FlexibleUtils.FLEXIBLE_TASK_EXIT_ALL_FOR_THERMAL_EVENT);
        AlertDialog alertDialogShow = cOUIAlertDialogBuilder.show();
        Button button2 = (Button) alertDialogShow.findViewById(android.R.id.button1);
        if (button2 != null) {
            button2.setAlpha(0.3f);
            button2.setEnabled(false);
            button = button2;
        }
        TextView textView = (TextView) alertDialogShow.findViewById(android.R.id.message);
        if (textView != null) {
            textView.setTextSize(0, textView.getResources().getDimension(R.dimen.notification_top_dialog_text_size));
            textView.setTextColor(textView.getResources().getColor(R.color.notification_popup_menu_app_name_color));
        }
        notificationTopItemAdapter.registerDataSetObserver(new DialogButtonObserver(this, button));
        return alertDialogShow;
    }
}
