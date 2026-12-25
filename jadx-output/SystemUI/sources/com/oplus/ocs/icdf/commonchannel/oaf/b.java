package com.oplus.ocs.icdf.commonchannel.oaf;

import android.util.Log;
import com.oplus.ocs.icdf.commonchannel.oaf.i;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
class b implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ i b;
    final /* synthetic */ com.oplus.ocs.icdf.model.a c;
    final /* synthetic */ a d;

    public b(a aVar, String str, i iVar, com.oplus.ocs.icdf.model.a aVar2) {
        this.d = aVar;
        this.a = str;
        this.b = iVar;
        this.c = aVar2;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.d.i.remove(this.a) == null) {
            return;
        }
        Log.println(5, "ICDF.OafCommonChannelClientAdapter", "wait createNettyChannel response timeout, peerAgent " + this.a);
        this.b.a((i.d) null);
        this.d.a(this.c, 2, this.b);
    }
}
