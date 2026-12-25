package com.oplus.systemui.aod.display;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class RamlessAODDisplayUtil extends BaseDisplayUtil {
    public final AnonymousClass1 mAODOnDrawListener;
    public final ArrayList mClients;
    public final boolean mIsRamlessAOD;
    public final String mRamlessCommand;
    public View mRootLayout;
    public final ArrayList mStaticAreaClient;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.display.RamlessAODDisplayUtil$1, reason: invalid class name */
    public final class AnonymousClass1 implements ViewTreeObserver.OnDrawListener {
        public /* synthetic */ RamlessAODDisplayUtil this$0;

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public final void onDraw() {
            this.this$0.updateViewLocation();
        }
    }

    public RamlessAODDisplayUtil(Context context) {
        super(context);
        this.mClients = new ArrayList();
        this.mStaticAreaClient = new ArrayList();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mAODOnDrawListener = anonymousClass1;
        this.mRamlessCommand = "UnInit";
        AodFeatureOption.INSTANCE.getClass();
        this.mIsRamlessAOD = AodFeatureOption.isSupportRamLessAod();
    }

    private long getBlockDuration() {
        return Math.max(120 - (SystemClock.elapsedRealtime() - this.mStateChangedTimeStamp), 16L);
    }

    private String getRamlessCommand() {
        synchronized (this.mClients) {
            Iterator it = this.mClients.iterator();
            if (it.hasNext()) {
                if (it.next() == null) {
                    throw null;
                }
                throw new ClassCastException();
            }
        }
        return "";
    }

    @Override // com.oplus.systemui.aod.display.BaseDisplayUtil
    public void dump(PrintWriter printWriter) {
        try {
            super.dump(printWriter);
            synchronized (this.mClients) {
                try {
                    printWriter.println("RamlessAODDisplayUtil:");
                    printWriter.println("\tisRamlessAOD=" + this.mIsRamlessAOD);
                    printWriter.println("\tToDozeSuspendForRamless=false");
                    printWriter.println("\tRamlessAODClient:");
                    Iterator it = this.mClients.iterator();
                    if (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
                    printWriter.println("\tRamlessAODStaticAreaClient:");
                    Iterator it2 = this.mStaticAreaClient.iterator();
                    if (it2.hasNext()) {
                        if (it2.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
                    printWriter.println("\tCommand=" + this.mRamlessCommand);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void needWrite() {
        synchronized (this.mClients) {
            Iterator it = this.mClients.iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                throw null;
            }
        }
        LogUtil.i(LogUtil.TAG_AOD, "AODDisplayUtil", "do not needWrite.");
    }

    @Override // com.oplus.systemui.aod.display.BaseDisplayUtil
    public void onScreenStateChanged(int i) {
        super.onScreenStateChanged(i);
        if (this.mIsRamlessAOD) {
            if (i == 4) {
                needWrite();
            } else if (i == 3) {
                needWrite();
            }
        }
    }

    public final void removeAODOnDrawableListener() {
        if (this.mIsRamlessAOD) {
            synchronized (this.mAODOnDrawListener) {
                try {
                    View view = this.mRootLayout;
                    if (view != null) {
                        view.getViewTreeObserver().removeOnDrawListener(this.mAODOnDrawListener);
                        this.mRootLayout = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void updateViewLocation() {
        synchronized (this.mClients) {
            try {
                Iterator it = this.mClients.iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
