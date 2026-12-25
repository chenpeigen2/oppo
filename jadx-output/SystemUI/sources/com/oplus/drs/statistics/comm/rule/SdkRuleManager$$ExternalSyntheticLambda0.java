package com.oplus.drs.statistics.comm.rule;

import android.content.Context;
import com.oplus.drs.statistics.comm.provider.ProviderIpcClient;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class SdkRuleManager$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ String[] f$0;
    public /* synthetic */ Context f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ String f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ String f$7;
    public /* synthetic */ String f$8;

    @Override // java.lang.Runnable
    public final void run() {
        String[] strArr = this.f$0;
        Context context = this.f$1;
        try {
            strArr[0] = ProviderIpcClient.getInstance(context).getEventRulesSync(this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8);
        } catch (Throwable unused) {
        }
    }
}
