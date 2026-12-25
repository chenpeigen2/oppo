package com.oplus.base.ocrscanner.oseesdk;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import com.oplus.base.ocrscanner.oseesdk.utils.LogHelper;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class OseeSdkHandler$showInstallDialog$1$1$1$1$1$1 extends Lambda implements Function1 {
    final /* synthetic */ String $appName;
    final /* synthetic */ AlertDialog $installingDialog;
    final /* synthetic */ Activity $it;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OseeSdkHandler$showInstallDialog$1$1$1$1$1$1(AlertDialog alertDialog, Activity activity, String str) {
        super(1);
        this.$installingDialog = alertDialog;
        this.$it = activity;
        this.$appName = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(AlertDialog alertDialog, boolean z, Activity activity, String str) {
        LogHelper.d$default(LogHelper.INSTANCE, "OseeSdkHandler_", "installingDialog dismiss", null, 4, null);
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        if (z) {
            Toast.makeText(activity, activity.getString(R.string.osee_basic_install_success, str), 0).show();
        }
    }

    public final void invoke(boolean z) {
        Handler handler = new Handler(Looper.getMainLooper());
        AlertDialog alertDialog = this.$installingDialog;
        Activity activity = this.$it;
        String str = this.$appName;
        OseeSdkHandler$showInstallDialog$1$1$1$1$1$1$$ExternalSyntheticLambda0 oseeSdkHandler$showInstallDialog$1$1$1$1$1$1$$ExternalSyntheticLambda0 = new OseeSdkHandler$showInstallDialog$1$1$1$1$1$1$$ExternalSyntheticLambda0();
        oseeSdkHandler$showInstallDialog$1$1$1$1$1$1$$ExternalSyntheticLambda0.f$0 = alertDialog;
        oseeSdkHandler$showInstallDialog$1$1$1$1$1$1$$ExternalSyntheticLambda0.f$1 = z;
        oseeSdkHandler$showInstallDialog$1$1$1$1$1$1$$ExternalSyntheticLambda0.f$2 = activity;
        oseeSdkHandler$showInstallDialog$1$1$1$1$1$1$$ExternalSyntheticLambda0.f$3 = str;
        VarHandle.storeStoreFence();
        handler.post(oseeSdkHandler$showInstallDialog$1$1$1$1$1$1$$ExternalSyntheticLambda0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Boolean) obj).booleanValue());
        return Unit.INSTANCE;
    }
}
