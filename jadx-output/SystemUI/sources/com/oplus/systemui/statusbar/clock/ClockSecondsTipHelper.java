package com.oplus.systemui.statusbar.clock;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.util.Log;
import android.view.Window;
import androidx.appcompat.app.AlertDialog;
import com.android.systemui.R;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.systemui.common.receiver.SystemDialogReceiver;
import com.oplus.systemui.statusbar.clock.data.ClockSecondsRepository;
import com.oplus.systemui.utils.OplusThemeApplyUtil;
import com.oplusos.systemui.common.receiver.IReceiverListener;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ClockSecondsTipHelper {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ClockSecondsTipHelper";
    private final ClockSecondsTipHelper$configListener$1 configListener;
    private final ConfigurationController configurationController;
    private final Context context;
    private AlertDialog dialog;
    private final Handler mainHandler;
    private final ClockSecondsRepository repository;
    private final IReceiverListener systemDialogListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.clock.ClockSecondsTipHelper$maybeShowFirstTimeDialog$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ ClockSecondsTipHelper this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (ClockSecondsRepository.isLongPressTipDone$default(this.this$0.repository)) {
                return;
            }
            AlertDialog alertDialog = this.this$0.dialog;
            if (alertDialog == null || !alertDialog.isShowing()) {
                ClockSecondsRepository clockSecondsRepository = this.this$0.repository;
                clockSecondsRepository.setLongPressTipDone(clockSecondsRepository.selectedUserInteractor.getSelectedUserId());
                ClockSecondsTipHelper.access$showDialog(this.this$0);
            }
        }
    }

    public ClockSecondsTipHelper(Context context, Handler handler, ClockSecondsRepository clockSecondsRepository, ConfigurationController configurationController) {
        this.context = context;
        this.mainHandler = handler;
        this.repository = clockSecondsRepository;
        this.configurationController = configurationController;
        ClockSecondsTipHelper$configListener$1 clockSecondsTipHelper$configListener$1 = new ClockSecondsTipHelper$configListener$1();
        clockSecondsTipHelper$configListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configListener = clockSecondsTipHelper$configListener$1;
        ClockSecondsTipHelper$systemDialogListener$1 clockSecondsTipHelper$systemDialogListener$1 = new ClockSecondsTipHelper$systemDialogListener$1();
        clockSecondsTipHelper$systemDialogListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.systemDialogListener = clockSecondsTipHelper$systemDialogListener$1;
        configurationController.addCallback(clockSecondsTipHelper$configListener$1);
        SystemDialogReceiver.Companion.getInstance().addListener(clockSecondsTipHelper$systemDialogListener$1);
    }

    public static final void access$dismissShowingDialog(ClockSecondsTipHelper clockSecondsTipHelper, String str) {
        Handler handler = clockSecondsTipHelper.mainHandler;
        ClockSecondsTipHelper$dismissShowingDialog$1 clockSecondsTipHelper$dismissShowingDialog$1 = new ClockSecondsTipHelper$dismissShowingDialog$1(0);
        clockSecondsTipHelper$dismissShowingDialog$1.this$0 = clockSecondsTipHelper;
        clockSecondsTipHelper$dismissShowingDialog$1.$reason = str;
        VarHandle.storeStoreFence();
        handler.post(clockSecondsTipHelper$dismissShowingDialog$1);
    }

    public static final void access$rebuildShowingDialog(ClockSecondsTipHelper clockSecondsTipHelper, String str) {
        AlertDialog alertDialog = clockSecondsTipHelper.dialog;
        if (alertDialog != null) {
            int i = 1;
            if (alertDialog.isShowing()) {
                Handler handler = clockSecondsTipHelper.mainHandler;
                ClockSecondsTipHelper$dismissShowingDialog$1 clockSecondsTipHelper$dismissShowingDialog$1 = new ClockSecondsTipHelper$dismissShowingDialog$1(i);
                clockSecondsTipHelper$dismissShowingDialog$1.this$0 = clockSecondsTipHelper;
                clockSecondsTipHelper$dismissShowingDialog$1.$reason = str;
                VarHandle.storeStoreFence();
                handler.post(clockSecondsTipHelper$dismissShowingDialog$1);
            }
        }
    }

    public static final void access$showDialog(ClockSecondsTipHelper clockSecondsTipHelper) {
        COUIAlertDialogBuilder message = new COUIAlertDialogBuilder(OplusThemeApplyUtil.toAppContextTheme(clockSecondsTipHelper.context), R.style.COUIAlertDialog_Bottom).setTitle(R.string.status_bar_clock_seconds_tip_title).setMessage(R.string.status_bar_clock_seconds_tip_content);
        message.m8901setPositiveButton(R.string.qs_audio_share_action_got_it, (DialogInterface.OnClickListener) null);
        COUIAlertDialogBuilder blurBackgroundDrawable = message.setBlurBackgroundDrawable(true);
        AlertDialog alertDialogCreate = blurBackgroundDrawable.create();
        clockSecondsTipHelper.dialog = alertDialogCreate;
        SystemUIDialog.applyFlags(alertDialogCreate, true);
        Window window = alertDialogCreate.getWindow();
        if (window != null) {
            window.setType(2008);
        }
        ClockSecondsTipHelper$showDialog$1 clockSecondsTipHelper$showDialog$1 = new ClockSecondsTipHelper$showDialog$1();
        clockSecondsTipHelper$showDialog$1.this$0 = clockSecondsTipHelper;
        clockSecondsTipHelper$showDialog$1.$newDialog = alertDialogCreate;
        VarHandle.storeStoreFence();
        alertDialogCreate.setOnDismissListener(clockSecondsTipHelper$showDialog$1);
        alertDialogCreate.show();
        blurBackgroundDrawable.updateViewAfterShown();
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, TAG, "show first time tip dialog", null, 8);
    }

    public final void maybeShowFirstTimeDialog(String str) {
        if (Intrinsics.areEqual(str, ClockSecondsStatisticsUtil.SOURCE_NOTIFICATION_CENTER)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                Log.d("SystemUi--Statusbar", "ClockSecondsTipHelper-->skip first tip: qs clock long press");
                return;
            }
            return;
        }
        Handler handler = this.mainHandler;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass2);
    }
}
