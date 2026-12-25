package com.oplus.ocs.icdf.commonchannel.oaf;

import android.util.Log;
import com.oplus.ndsf.pocsecuritylib.PocSecurity;
import com.oplus.ocs.icdf.a;
import com.oplus.ocs.icdf.commonchannel.CommonChannel;
import com.oplus.ocs.icdf.commonchannel.oaf.inner.OAFConnectionSocket;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
class g implements a.b {
    final /* synthetic */ String a;
    final /* synthetic */ PocSecurity b;
    final /* synthetic */ byte[] c;
    final /* synthetic */ i d;
    final /* synthetic */ OAFConnectionSocket e;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class a implements CommonChannel.ChannelListener {
        public a() {
        }

        @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel.ChannelListener
        public void onClosed(int i) {
            g.this.d.a((com.oplus.ocs.icdf.commonchannel.c) null);
            g.this.e.a(2000);
        }
    }

    public g(f fVar, String str, PocSecurity pocSecurity, byte[] bArr, i iVar, OAFConnectionSocket oAFConnectionSocket) {
        this.a = str;
        this.b = pocSecurity;
        this.c = bArr;
        this.d = iVar;
        this.e = oAFConnectionSocket;
    }

    @Override // com.oplus.ocs.icdf.a.b
    public void a(int i, CommonChannel commonChannel) throws IllegalStateException, InvalidKeySpecException, NoSuchAlgorithmException, InvalidKeyException {
        String str = this.a;
        if (commonChannel == null) {
            Log.println(4, "ICDF.OafCommonChannelServer", "create nettyChannel failed " + str);
            return;
        }
        Log.println(4, "ICDF.OafCommonChannelServer", "create nettyChannel succeed " + str);
        com.oplus.ocs.icdf.commonchannel.netty.a aVar = (com.oplus.ocs.icdf.commonchannel.netty.a) commonChannel;
        this.b.deriveKey(this.c);
        aVar.a(this.b);
        this.d.a(aVar);
        aVar.setChannelListener(new a());
    }
}
