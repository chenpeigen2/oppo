package com.airbnb.lottie;

import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.Utils;
import com.oplus.tingle.ipc.SlaveBinder$$ExternalSyntheticBUOutline0;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import javax.net.ssl.SSLException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class LottieAnimationView$$ExternalSyntheticLambda1 implements LottieListener {
    @Override // com.airbnb.lottie.LottieListener
    public final void onResult(Object obj) {
        Throwable th = (Throwable) obj;
        LottieAnimationView$$ExternalSyntheticLambda1 lottieAnimationView$$ExternalSyntheticLambda1 = LottieAnimationView.DEFAULT_FAILURE_LISTENER;
        Utils.AnonymousClass1 anonymousClass1 = Utils.threadLocalPathMeasure;
        if ((th instanceof SocketException) || (th instanceof ClosedChannelException) || (th instanceof InterruptedIOException) || (th instanceof ProtocolException) || (th instanceof SSLException) || (th instanceof UnknownHostException) || (th instanceof UnknownServiceException)) {
            Logger.warning("Unable to load composition.", th);
        } else {
            SlaveBinder$$ExternalSyntheticBUOutline0.m("Unable to parse composition", th);
        }
    }
}
