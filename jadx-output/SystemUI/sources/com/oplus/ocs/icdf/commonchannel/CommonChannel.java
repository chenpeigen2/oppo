package com.oplus.ocs.icdf.commonchannel;

import com.heytap.accessory.bean.UnSupportException;
import com.oplus.ocs.icdf.e;
import com.oplus.ocs.icdf.model.PeerAgent;
import java.io.FileDescriptor;
import java.io.InputStream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class CommonChannel {
    private PeerAgent peerAgent;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface BytesListener {
        void onBytesReceived(byte[] bArr);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ChannelListener {
        void onClosed(int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface StreamListener {
        void onRequest(PeerAgent peerAgent, int i);

        void onStreamReceived(InputStream inputStream);

        void onTransportCanceled(int i, int i2);

        void onTransportCompleted(int i, int i2);
    }

    public CommonChannel(PeerAgent peerAgent) {
        this.peerAgent = peerAgent;
    }

    public void cancelAllStreamTransport() {
    }

    public void cancelStreamTransport(int i) {
    }

    public abstract void close();

    public PeerAgent getPeerAgent() {
        return this.peerAgent;
    }

    public int getProtocol() {
        return 0;
    }

    public abstract boolean isClosed();

    public void receiveStream(int i) {
    }

    public void rejectStream(int i) {
    }

    public void sendBytes(int i, byte[] bArr, boolean z) throws UnSupportException {
        throw new UnSupportException("");
    }

    public abstract void sendBytes(byte[] bArr, boolean z);

    public int sendStream(InputStream inputStream) throws UnSupportException {
        throw new UnSupportException("");
    }

    public void setBytesListener(BytesListener bytesListener) {
    }

    public void setChannelListener(ChannelListener channelListener) {
    }

    public void setP2pPowerSave(boolean z) {
    }

    public void setStreamListener(StreamListener streamListener) {
    }

    public void setTcpIpTos(e eVar) {
    }

    public void setTcpNoDelay(boolean z) {
    }

    public void sendBytes(byte[] bArr) {
        sendBytes(bArr, false);
    }

    public int sendStream(FileDescriptor fileDescriptor) throws UnSupportException {
        throw new UnSupportException("");
    }
}
