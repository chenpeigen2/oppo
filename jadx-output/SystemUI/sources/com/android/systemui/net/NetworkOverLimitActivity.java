package com.android.systemui.net;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.net.INetworkPolicyManager;
import android.net.NetworkTemplate;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Log;
import com.android.settingslib.oplus.IntentUtils;
import com.android.systemui.R;
import com.oplus.flexibletask.utils.FlexibleUtils;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class NetworkOverLimitActivity extends Activity {
    public static final /* synthetic */ int $r8$clinit = 0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.net.NetworkOverLimitActivity$1, reason: invalid class name */
    public final class AnonymousClass1 implements DialogInterface.OnClickListener {
        public /* synthetic */ NetworkOverLimitActivity this$0;
        public /* synthetic */ NetworkTemplate val$template;

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            NetworkTemplate networkTemplate = this.val$template;
            int i2 = NetworkOverLimitActivity.$r8$clinit;
            try {
                INetworkPolicyManager.Stub.asInterface(ServiceManager.getService("netpolicy")).snoozeLimit(networkTemplate);
            } catch (RemoteException e) {
                Log.w("NetworkOverLimitActivity", "problem snoozing network policy", e);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.net.NetworkOverLimitActivity$2, reason: invalid class name */
    public final class AnonymousClass2 implements DialogInterface.OnDismissListener {
        public /* synthetic */ NetworkOverLimitActivity this$0;

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            this.this$0.finish();
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        NetworkTemplate parcelableExtra = IntentUtils.getParcelableExtra(getIntent(), "android.net.NETWORK_TEMPLATE");
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(parcelableExtra.getMatchRule() != 1 ? R.string.data_usage_disabled_dialog_title : R.string.data_usage_disabled_dialog_mobile_title);
        builder.setMessage(R.string.data_usage_disabled_dialog);
        builder.setPositiveButton(android.R.string.ok, (DialogInterface.OnClickListener) null);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.val$template = parcelableExtra;
        VarHandle.storeStoreFence();
        builder.setNegativeButton(R.string.data_usage_disabled_dialog_enable, anonymousClass1);
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.getWindow().setType(FlexibleUtils.FLEXIBLE_TASK_CLOSE_EVENT);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        alertDialogCreate.setOnDismissListener(anonymousClass2);
        alertDialogCreate.show();
    }
}
