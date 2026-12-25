package com.android.systemui.statusbar.connectivity;

import android.content.Context;
import android.util.Log;
import com.android.settingslib.SignalIcon$IconGroup;
import com.android.systemui.R;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class SignalController {
    public final CallbackHandler mCallbackHandler;
    public final Context mContext;
    public int mHistoryIndex;
    public final NetworkControllerImpl mNetworkController;
    public final String mTag;
    public final int mTransportType;
    public static final boolean DEBUG = NetworkControllerImpl.DEBUG;
    public static final boolean CHATTY = NetworkControllerImpl.CHATTY;
    public final ConnectivityState mCurrentState = cleanState();
    public final ConnectivityState mLastState = cleanState();
    public final ConnectivityState[] mHistory = new ConnectivityState[64];

    public SignalController(String str, Context context, int i, CallbackHandler callbackHandler, NetworkControllerImpl networkControllerImpl) {
        this.mTag = "NetworkController.".concat(str);
        this.mNetworkController = networkControllerImpl;
        this.mTransportType = i;
        this.mContext = context;
        this.mCallbackHandler = callbackHandler;
        for (int i2 = 0; i2 < 64; i2++) {
            this.mHistory[i2] = cleanState();
        }
    }

    public abstract ConnectivityState cleanState();

    public void dump(PrintWriter printWriter) {
        printWriter.println("  - " + this.mTag + " -----");
        StringBuilder sb = new StringBuilder("  Current State: ");
        sb.append(this.mCurrentState);
        printWriter.println(sb.toString());
        List<ConnectivityState> orderedHistoryExcludingCurrentState = getOrderedHistoryExcludingCurrentState();
        int i = 0;
        while (i < orderedHistoryExcludingCurrentState.size()) {
            StringBuilder sb2 = new StringBuilder("  Previous State(");
            int i2 = i + 1;
            sb2.append(i2);
            sb2.append("): ");
            sb2.append(this.mHistory[i]);
            printWriter.println(sb2.toString());
            i = i2;
        }
    }

    public int getContentDescription() {
        if (getIcons() == null) {
            return R.string.accessibility_no_wifi;
        }
        ConnectivityState connectivityState = this.mCurrentState;
        return (!connectivityState.connected || connectivityState.level >= getIcons().contentDesc.length) ? getIcons().discContentDesc : getIcons().contentDesc[connectivityState.level];
    }

    public int getCurrentIconId() {
        ConnectivityState connectivityState = this.mCurrentState;
        return connectivityState.connected ? getIcons().sbIcons[connectivityState.inetCondition][connectivityState.level] : connectivityState.enabled ? getIcons().sbDiscState : getIcons().sbNullState;
    }

    public SignalIcon$IconGroup getIcons() {
        return this.mCurrentState.iconGroup;
    }

    public List<ConnectivityState> getOrderedHistory() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.mCurrentState);
        arrayList.addAll(getOrderedHistoryExcludingCurrentState());
        return arrayList;
    }

    public List<ConnectivityState> getOrderedHistoryExcludingCurrentState() {
        ConnectivityState[] connectivityStateArr;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        while (true) {
            connectivityStateArr = this.mHistory;
            if (i >= 64) {
                break;
            }
            if (connectivityStateArr[i].time != 0) {
                i2++;
            }
            i++;
        }
        for (int i3 = this.mHistoryIndex + 63; i3 >= (this.mHistoryIndex + 64) - i2; i3--) {
            arrayList.add(connectivityStateArr[i3 & 63]);
        }
        return arrayList;
    }

    public int getQsCurrentIconId() {
        ConnectivityState connectivityState = this.mCurrentState;
        return connectivityState.connected ? getIcons().qsIcons[connectivityState.inetCondition][connectivityState.level] : connectivityState.enabled ? getIcons().qsDiscState : getIcons().qsNullState;
    }

    public ConnectivityState getState() {
        return this.mCurrentState;
    }

    public final CharSequence getTextIfExists(int i) {
        return i != 0 ? this.mContext.getText(i) : "";
    }

    public final boolean isDirty() {
        ConnectivityState connectivityState = this.mLastState;
        ConnectivityState connectivityState2 = this.mCurrentState;
        if (connectivityState.equals(connectivityState2)) {
            return false;
        }
        if (!DEBUG) {
            return true;
        }
        Log.d(this.mTag, "Change in state from: " + connectivityState + "\n\tto: " + connectivityState2);
        return true;
    }

    public final void notifyListeners() {
        notifyListeners(this.mCallbackHandler);
    }

    public abstract void notifyListeners(SignalCallback signalCallback);

    public final void notifyListenersIfNecessary() {
        if (isDirty()) {
            ConnectivityState connectivityState = this.mHistory[this.mHistoryIndex];
            ConnectivityState connectivityState2 = this.mLastState;
            connectivityState.copyFrom(connectivityState2);
            this.mHistoryIndex = (this.mHistoryIndex + 1) % 64;
            long jCurrentTimeMillis = System.currentTimeMillis();
            ConnectivityState connectivityState3 = this.mCurrentState;
            connectivityState3.time = jCurrentTimeMillis;
            connectivityState2.copyFrom(connectivityState3);
            notifyListeners();
        }
    }
}
