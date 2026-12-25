package com.oplus.ocs.icdf.commonchannel.oaf;

import android.util.Log;
import com.oplus.ndsf.pocsecuritylib.PocSecurity;
import com.oplus.ocs.icdf.a;
import com.oplus.ocs.icdf.commonchannel.CommonChannel;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
class h implements a.b {
    final /* synthetic */ String a;
    final /* synthetic */ PocSecurity b;
    final /* synthetic */ byte[] c;
    final /* synthetic */ f d;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class a implements CommonChannel.ChannelListener {
        public a() {
        }

        @Override // com.oplus.ocs.icdf.commonchannel.CommonChannel.ChannelListener
        public void onClosed(int i) {
            h.this.d.j.remove(h.this.a);
        }
    }

    public h(f fVar, String str, PocSecurity pocSecurity, byte[] bArr) {
        this.d = fVar;
        this.a = str;
        this.b = pocSecurity;
        this.c = bArr;
    }

    @Override // com.oplus.ocs.icdf.a.b
    public void a(int i, CommonChannel commonChannel) throws IllegalStateException, InvalidKeySpecException, NoSuchAlgorithmException, InvalidKeyException {
        String str = this.a;
        if (commonChannel == null) {
            Log.println(4, "ICDF.OafCommonChannelServer", "create extra nettyChannel failed " + str);
            ((a.b) this.d.h.get(this.a)).a(1, null);
            return;
        }
        Log.println(4, "ICDF.OafCommonChannelServer", "create extra nettyChannel succeed " + str);
        this.d.j.put(this.a, commonChannel);
        com.oplus.ocs.icdf.commonchannel.netty.a aVar = (com.oplus.ocs.icdf.commonchannel.netty.a) commonChannel;
        aVar.setChannelListener(new a());
        this.b.deriveKey(this.c);
        aVar.a(this.b);
        ((a.b) this.d.h.get(this.a)).a(0, aVar);
    }
}
