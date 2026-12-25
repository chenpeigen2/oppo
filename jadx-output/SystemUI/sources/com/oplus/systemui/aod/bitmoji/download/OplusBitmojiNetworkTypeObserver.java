package com.oplus.systemui.aod.bitmoji.download;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Handler;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusBitmojiNetworkTypeObserver extends ConnectivityManager.NetworkCallback {
    public static final Companion Companion = new Companion();
    public static final NetworkRequest REQUEST = new NetworkRequest.Builder().addTransportType(0).addTransportType(1).build();
    public static final String TAG = "OplusBitmojiNetworkTypeObserver";
    private ConnectivityManager mConnectivityManager;
    private Context mContext;
    private OnNetworkTypeChangeListener mListener;
    public int mNetworkType = -1;
    private Handler mHandler = new Handler();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final NetworkRequest getREQUEST() {
            return OplusBitmojiNetworkTypeObserver.REQUEST;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnNetworkTypeChangeListener {
    }

    public OplusBitmojiNetworkTypeObserver(Context context, OnNetworkTypeChangeListener onNetworkTypeChangeListener) {
        this.mContext = context;
        this.mListener = onNetworkTypeChangeListener;
        this.mConnectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
    }

    public final int getNetworkType() {
        return this.mNetworkType;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        OplusBitmojiNetworkTypeObserver$updateCurrentNetworkType$1 oplusBitmojiNetworkTypeObserver$updateCurrentNetworkType$1 = new OplusBitmojiNetworkTypeObserver$updateCurrentNetworkType$1();
        oplusBitmojiNetworkTypeObserver$updateCurrentNetworkType$1.this$0 = this;
        VarHandle.storeStoreFence();
        companion.runOnIOThread(oplusBitmojiNetworkTypeObserver$updateCurrentNetworkType$1);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        OplusBitmojiNetworkTypeObserver$updateCurrentNetworkType$1 oplusBitmojiNetworkTypeObserver$updateCurrentNetworkType$1 = new OplusBitmojiNetworkTypeObserver$updateCurrentNetworkType$1();
        oplusBitmojiNetworkTypeObserver$updateCurrentNetworkType$1.this$0 = this;
        VarHandle.storeStoreFence();
        companion.runOnIOThread(oplusBitmojiNetworkTypeObserver$updateCurrentNetworkType$1);
    }

    public final void prepare() {
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        OplusBitmojiNetworkTypeObserver$updateCurrentNetworkType$1 oplusBitmojiNetworkTypeObserver$updateCurrentNetworkType$1 = new OplusBitmojiNetworkTypeObserver$updateCurrentNetworkType$1();
        oplusBitmojiNetworkTypeObserver$updateCurrentNetworkType$1.this$0 = this;
        VarHandle.storeStoreFence();
        companion.runOnIOThread(oplusBitmojiNetworkTypeObserver$updateCurrentNetworkType$1);
        ConnectivityManager connectivityManager = this.mConnectivityManager;
        if (connectivityManager != null) {
            connectivityManager.registerNetworkCallback(REQUEST, this);
        }
    }
}
