package com.heytap.accessory;

import android.os.Bundle;
import android.os.Message;
import com.heytap.accessory.api.IPeerAgentCallback;
import com.heytap.accessory.bean.PeerAgent;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.logging.SdkLog;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class NativeAgent extends BaseAgent {
    public static final /* synthetic */ int $r8$clinit = 0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class PeerAgentCallback extends IPeerAgentCallback.Stub {
        private PeerAgentCallback() {
        }

        @Override // com.heytap.accessory.api.IPeerAgentCallback
        public void onPeerAgentUpdated(Bundle bundle) {
        }

        @Override // com.heytap.accessory.api.IPeerAgentCallback
        public void onPeerAgentsFound(Bundle bundle) {
            int i = NativeAgent.$r8$clinit;
            bundle.setClassLoader(PeerAgent.class.getClassLoader());
            if (bundle.containsKey(AFConstants.EXTRA_ERROR_CODE)) {
                int i2 = bundle.getInt(AFConstants.EXTRA_ERROR_CODE);
                SdkLog.e("NativeAgent", "Peer Not Found:Error - " + i2);
                Message messageObtainMessage = NativeAgent.this.mBackgroundWorker.obtainMessage();
                messageObtainMessage.what = 3;
                messageObtainMessage.arg1 = i2;
                NativeAgent.this.mBackgroundWorker.sendMessage(messageObtainMessage);
                return;
            }
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(AFConstants.EXTRA_PEER_AGENTS);
            if (parcelableArrayList == null) {
                SdkLog.e("NativeAgent", "Find Peer - invalid response from Accessory Framework");
                return;
            }
            SdkLog.i("NativeAgent", parcelableArrayList.size() + " Peer agent(s) found");
            Message messageObtainMessage2 = NativeAgent.this.mBackgroundWorker.obtainMessage();
            messageObtainMessage2.what = 3;
            messageObtainMessage2.arg1 = 0;
            messageObtainMessage2.obj = parcelableArrayList.toArray(new PeerAgent[parcelableArrayList.size()]);
            NativeAgent.this.mBackgroundWorker.sendMessage(messageObtainMessage2);
        }
    }
}
