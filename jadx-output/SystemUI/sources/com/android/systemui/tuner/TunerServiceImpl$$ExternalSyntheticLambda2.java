package com.android.systemui.tuner;

import android.content.DialogInterface;
import android.content.Intent;
import android.provider.Settings;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TunerServiceImpl$$ExternalSyntheticLambda2 implements DialogInterface.OnClickListener {
    public /* synthetic */ TunerServiceImpl f$0;
    public /* synthetic */ TunerFragment$$ExternalSyntheticLambda0 f$1;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        TunerServiceImpl tunerServiceImpl = this.f$0;
        TunerFragment$$ExternalSyntheticLambda0 tunerFragment$$ExternalSyntheticLambda0 = this.f$1;
        tunerServiceImpl.mContext.sendBroadcast(new Intent("com.android.systemui.action.CLEAR_TUNER"));
        tunerServiceImpl.setTunerEnabled(false);
        Settings.Secure.putInt(tunerServiceImpl.mContext.getContentResolver(), "seen_tuner_warning", 0);
        tunerFragment$$ExternalSyntheticLambda0.run();
    }
}
