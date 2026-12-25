package com.oplus.systemui.qs.utils;

import android.content.DialogInterface;
import android.util.Log;
import com.oplusos.systemui.common.util.LogUtil;
import com.verizon.loginenginesvc.clientsdk.MhsAuthorizedClient;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class QsOperatorUtils$dialogClickListener$1 implements DialogInterface.OnClickListener {
    public static final QsOperatorUtils$dialogClickListener$1 INSTANCE = new QsOperatorUtils$dialogClickListener$1();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        if (i == -2) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "QsOperatorUtils-->MHS cancelRequest");
            }
            MhsAuthorizedClient mhsAuthorizedClient = QsOperatorUtils.mMhsAuthorizedClient;
            if (mhsAuthorizedClient != null) {
                synchronized (mhsAuthorizedClient) {
                    mhsAuthorizedClient.cleanup();
                }
            }
            QsOperatorUtils.dismissMhsProgressDialog();
        }
    }
}
