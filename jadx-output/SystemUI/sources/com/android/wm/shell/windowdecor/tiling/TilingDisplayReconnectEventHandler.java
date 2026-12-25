package com.android.wm.shell.windowdecor.tiling;

import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.transition.Transitions;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TilingDisplayReconnectEventHandler implements Transitions.TransitionObserver {
    private IBinder activationBinder;
    private final DesktopRepository desktopRepository;
    private final int displayId;
    private final SnapEventHandler snapEventHandler;
    private final ArrayList<TilingDisplayReconnectSession> tilingSessions;
    private final Transitions transitions;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TilingDisplayReconnectSession {
        private final int deskId;
        private final boolean isDeskActive;
        private final Integer leftTiledTask;
        private final Integer rightTiledTask;

        public TilingDisplayReconnectSession(Integer num, Integer num2, int i, boolean z) {
            this.leftTiledTask = num;
            this.rightTiledTask = num2;
            this.deskId = i;
            this.isDeskActive = z;
        }

        public static /* synthetic */ TilingDisplayReconnectSession copy$default(TilingDisplayReconnectSession tilingDisplayReconnectSession, Integer num, Integer num2, int i, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                num = tilingDisplayReconnectSession.leftTiledTask;
            }
            if ((i2 & 2) != 0) {
                num2 = tilingDisplayReconnectSession.rightTiledTask;
            }
            if ((i2 & 4) != 0) {
                i = tilingDisplayReconnectSession.deskId;
            }
            if ((i2 & 8) != 0) {
                z = tilingDisplayReconnectSession.isDeskActive;
            }
            return tilingDisplayReconnectSession.copy(num, num2, i, z);
        }

        public final Integer component1() {
            return this.leftTiledTask;
        }

        public final Integer component2() {
            return this.rightTiledTask;
        }

        public final int component3() {
            return this.deskId;
        }

        public final boolean component4() {
            return this.isDeskActive;
        }

        public final TilingDisplayReconnectSession copy(Integer num, Integer num2, int i, boolean z) {
            return new TilingDisplayReconnectSession(num, num2, i, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TilingDisplayReconnectSession)) {
                return false;
            }
            TilingDisplayReconnectSession tilingDisplayReconnectSession = (TilingDisplayReconnectSession) obj;
            return Intrinsics.areEqual(this.leftTiledTask, tilingDisplayReconnectSession.leftTiledTask) && Intrinsics.areEqual(this.rightTiledTask, tilingDisplayReconnectSession.rightTiledTask) && this.deskId == tilingDisplayReconnectSession.deskId && this.isDeskActive == tilingDisplayReconnectSession.isDeskActive;
        }

        public final int getDeskId() {
            return this.deskId;
        }

        public final Integer getLeftTiledTask() {
            return this.leftTiledTask;
        }

        public final Integer getRightTiledTask() {
            return this.rightTiledTask;
        }

        public int hashCode() {
            Integer num = this.leftTiledTask;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Integer num2 = this.rightTiledTask;
            return Boolean.hashCode(this.isDeskActive) + MonoSpline$$ExternalSyntheticOutline0.m(this.deskId, (iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31, 31);
        }

        public final boolean isDeskActive() {
            return this.isDeskActive;
        }

        public String toString() {
            return "TilingDisplayReconnectSession(leftTiledTask=" + this.leftTiledTask + ", rightTiledTask=" + this.rightTiledTask + ", deskId=" + this.deskId + ", isDeskActive=" + this.isDeskActive + ")";
        }
    }

    public TilingDisplayReconnectEventHandler(DesktopRepository desktopRepository, SnapEventHandler snapEventHandler, Transitions transitions, int i) {
        this.desktopRepository = desktopRepository;
        this.snapEventHandler = snapEventHandler;
        this.transitions = transitions;
        this.displayId = i;
        transitions.registerObserver(this);
        this.tilingSessions = new ArrayList<>();
    }

    private final void initRepositoryForTilingSession(TilingDisplayReconnectSession tilingDisplayReconnectSession) {
        if (tilingDisplayReconnectSession.getLeftTiledTask() != null) {
            this.desktopRepository.addLeftTiledTaskToDesk(this.displayId, tilingDisplayReconnectSession.getLeftTiledTask().intValue(), tilingDisplayReconnectSession.getDeskId());
        }
        if (tilingDisplayReconnectSession.getRightTiledTask() != null) {
            this.desktopRepository.addRightTiledTaskToDesk(this.displayId, tilingDisplayReconnectSession.getRightTiledTask().intValue(), tilingDisplayReconnectSession.getDeskId());
        }
    }

    public final void addTilingDisplayReconnectSession(TilingDisplayReconnectSession tilingDisplayReconnectSession) {
        this.tilingSessions.add(tilingDisplayReconnectSession);
    }

    public final IBinder getActivationBinder() {
        return this.activationBinder;
    }

    public final ArrayList<TilingDisplayReconnectSession> getTilingSessions() {
        return this.tilingSessions;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        if (Intrinsics.areEqual(iBinder, this.activationBinder)) {
            Iterator<TilingDisplayReconnectSession> it = this.tilingSessions.iterator();
            while (it.hasNext()) {
                TilingDisplayReconnectSession next = it.next();
                initRepositoryForTilingSession(next);
                if (next.isDeskActive()) {
                    this.snapEventHandler.onDeskActivated(next.getDeskId(), this.displayId);
                }
            }
            this.transitions.unregisterObserver(this);
        }
    }

    public final void setActivationBinder(IBinder iBinder) {
        this.activationBinder = iBinder;
    }
}
