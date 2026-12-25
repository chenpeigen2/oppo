package com.oplus.systemui.qs.utils;

import android.content.DialogInterface;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class QsOperatorUtils$showMhsProgressDialog$1 implements DialogInterface.OnDismissListener {
    public static final QsOperatorUtils$showMhsProgressDialog$1 INSTANCE = new QsOperatorUtils$showMhsProgressDialog$1();

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        QsOperatorUtils.mMhsAuthProgressDialog = null;
    }
}
