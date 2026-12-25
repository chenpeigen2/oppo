package com.oplus.putt;

import android.os.RemoteException;
import android.util.Slog;
import com.oplus.putt.IPuttObserver;
import com.oplus.zoom.common.ZoomUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OPlusPuttTaskObserver {
    private static final String TAG = "OPlusPuttTaskObserver";
    private static volatile OPlusPuttTaskObserver sInstance;
    private final IPuttObserver mPuttObserver = new OPlusPuttObserver(this, 0);
    private List<OplusPuttEnterInfo> mPuttEnterInfos = new ArrayList();

    private OPlusPuttTaskObserver() {
        if (ZoomUtil.isFlipDevice()) {
            registerPuttTaskObserver();
        }
    }

    public static OPlusPuttTaskObserver getInstance() {
        if (sInstance == null) {
            synchronized (OPlusPuttTaskObserver.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new OPlusPuttTaskObserver();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    private void registerPuttTaskObserver() {
        try {
            OplusPuttManager.getInstance().registerPuttObserver(this.mPuttObserver);
        } catch (RemoteException e) {
            Slog.d(TAG, "failed to register putt task observer.", e);
        }
        updatePuttEnterInfos();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePuttEnterInfos() {
        synchronized (this) {
            try {
                this.mPuttEnterInfos = OplusPuttManager.getInstance().getEnterPuttAppInfos();
            } catch (RemoteException e) {
                Slog.d(TAG, "failed to get putt app infos", e);
            }
        }
    }

    public List<OplusPuttEnterInfo> getPuttEnterInfos() {
        synchronized (this) {
            try {
                if (ZoomUtil.isFlipDevice()) {
                    return new ArrayList(this.mPuttEnterInfos);
                }
                return this.mPuttEnterInfos;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean isPuttDisplay(int i) {
        if (!ZoomUtil.isFlipDevice()) {
            return false;
        }
        synchronized (this) {
            try {
                List<OplusPuttEnterInfo> list = this.mPuttEnterInfos;
                if (list != null) {
                    Iterator<OplusPuttEnterInfo> it = list.iterator();
                    while (it.hasNext()) {
                        if (it.next().puttDisplayId == i) {
                            return true;
                        }
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class OPlusPuttObserver extends IPuttObserver.Stub {
        private OPlusPuttObserver() {
        }

        @Override // com.oplus.putt.IPuttObserver
        public void onPuttEnter(OplusPuttEnterInfo oplusPuttEnterInfo) {
            OPlusPuttTaskObserver.this.updatePuttEnterInfos();
        }

        @Override // com.oplus.putt.IPuttObserver
        public void onPuttExit(OplusPuttExitInfo oplusPuttExitInfo) {
            OPlusPuttTaskObserver.this.updatePuttEnterInfos();
        }

        @Override // com.oplus.putt.IPuttObserver
        public void onPuttReplace(OplusPuttEnterInfo oplusPuttEnterInfo, int i) {
            OPlusPuttTaskObserver.this.updatePuttEnterInfos();
        }

        public /* synthetic */ OPlusPuttObserver(OPlusPuttTaskObserver oPlusPuttTaskObserver, int i) {
            this();
        }
    }
}
