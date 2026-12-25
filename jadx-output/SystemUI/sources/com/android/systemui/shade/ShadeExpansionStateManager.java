package com.android.systemui.shade;

import android.os.Trace;
import com.android.app.tracing.TraceStateLogger;
import com.android.app.tracing.TrackGroupUtils;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ShadeExpansionStateManager {
    public static final Companion Companion = new Companion();
    private static final String TRACK_NAME = "ShadeExpansionState";
    public boolean expanded;
    public float fraction;
    private final Function1 notifyNotificationPanelStateChange;
    private final Function1 notifyPanelExpansionChange;
    private final Function1 notifyPanelStateChange;
    private final Lazy shadeExpansionStateManagerEx;
    public int state;
    public boolean tracking;
    private final CopyOnWriteArrayList<ShadeExpansionListener> expansionListeners = new CopyOnWriteArrayList<>();
    private final CopyOnWriteArrayList<ShadeStateListener> stateListeners = new CopyOnWriteArrayList<>();
    private final TraceStateLogger stateLogger = new TraceStateLogger(TrackGroupUtils.trackGroup(ShadeStateTraceLogger.TRACK_GROUP_NAME, TRACK_NAME), false, false, false, 14);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public static Unit $r8$lambda$7Uk5NsNSIThrXfwNZTmIDyZcwmk(ShadeExpansionStateManager shadeExpansionStateManager, int i) {
        Iterator<T> it = shadeExpansionStateManager.stateListeners.iterator();
        while (it.hasNext()) {
            ((ShadeStateListener) it.next()).onNotificationPanelStateChanged(i);
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$VMnVNRG3lFg8nojaeYJJD3kf9uw(ShadeExpansionStateManager shadeExpansionStateManager, ShadeExpansionChangeEvent shadeExpansionChangeEvent) {
        Iterator<T> it = shadeExpansionStateManager.expansionListeners.iterator();
        while (it.hasNext()) {
            ((ShadeExpansionListener) it.next()).onPanelExpansionChanged(shadeExpansionChangeEvent);
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$ZEAaqRwg86WATJQyEwhayq88Abc(ShadeExpansionStateManager shadeExpansionStateManager, int i) {
        Iterator<T> it = shadeExpansionStateManager.stateListeners.iterator();
        while (it.hasNext()) {
            ((ShadeStateListener) it.next()).onPanelStateChanged(i);
        }
        return Unit.INSTANCE;
    }

    public ShadeExpansionStateManager(Lazy lazy) {
        this.shadeExpansionStateManagerEx = lazy;
        ShadeExpansionStateManager$$ExternalSyntheticLambda0 shadeExpansionStateManager$$ExternalSyntheticLambda0 = new ShadeExpansionStateManager$$ExternalSyntheticLambda0(0);
        shadeExpansionStateManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.notifyPanelStateChange = shadeExpansionStateManager$$ExternalSyntheticLambda0;
        ShadeExpansionStateManager$$ExternalSyntheticLambda0 shadeExpansionStateManager$$ExternalSyntheticLambda02 = new ShadeExpansionStateManager$$ExternalSyntheticLambda0(1);
        shadeExpansionStateManager$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.notifyNotificationPanelStateChange = shadeExpansionStateManager$$ExternalSyntheticLambda02;
        ShadeExpansionStateManager$$ExternalSyntheticLambda0 shadeExpansionStateManager$$ExternalSyntheticLambda03 = new ShadeExpansionStateManager$$ExternalSyntheticLambda0(2);
        shadeExpansionStateManager$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.notifyPanelExpansionChange = shadeExpansionStateManager$$ExternalSyntheticLambda03;
    }

    private static /* synthetic */ void getState$annotations() {
    }

    @Deprecated
    public final ShadeExpansionChangeEvent addExpansionListener(ShadeExpansionListener shadeExpansionListener) {
        this.expansionListeners.add(shadeExpansionListener);
        ShadeExpansionChangeEvent shadeExpansionChangeEvent = ((OplusShadeExpansionStateManagerEx) this.shadeExpansionStateManagerEx.get()).getShadeExpansionChangeEvent();
        return shadeExpansionChangeEvent == null ? new ShadeExpansionChangeEvent(this.fraction, this.expanded, this.tracking) : shadeExpansionChangeEvent;
    }

    @Deprecated
    public final void addStateListener(ShadeStateListener shadeStateListener) {
        this.stateListeners.add(shadeStateListener);
    }

    public final boolean isClosed(PanelType panelType) {
        return ((OplusShadeExpansionStateManagerEx) this.shadeExpansionStateManagerEx.get()).isShadeClosed(panelType, this.state);
    }

    public final void onPanelExpansionChanged(float f, boolean z, boolean z2, String str, PanelType panelType) {
        boolean z3;
        boolean z4;
        if (Float.isNaN(f)) {
            int i = ShadeExpansionStateManagerKt.$r8$clinit;
            return;
        }
        if (((OplusShadeExpansionStateManagerEx) this.shadeExpansionStateManagerEx.get()).onPanelExpansionChanged(f, z, this.state, z2, str, panelType, this.notifyPanelStateChange, this.notifyNotificationPanelStateChange, this.notifyPanelExpansionChange)) {
            return;
        }
        int i2 = this.state;
        this.fraction = f;
        this.expanded = z;
        this.tracking = z2;
        if (z) {
            if (i2 == 0) {
                updateStateInternal(1);
            }
            z4 = f >= 1.0f;
            z3 = false;
        } else {
            z3 = true;
            z4 = false;
        }
        if (z4 && !z2) {
            updateStateInternal(2);
        } else if (z3 && !z2 && this.state != 0) {
            updateStateInternal(0);
        }
        ShadeExpansionStateManagerKt.panelStateToString(i2);
        ShadeExpansionStateManagerKt.panelStateToString(this.state);
        if (Trace.isTagEnabled(4096L)) {
            this.stateLogger.log(ShadeExpansionStateManagerKt.panelStateToString(this.state));
        }
        ShadeExpansionChangeEvent shadeExpansionChangeEvent = new ShadeExpansionChangeEvent(f, z, z2);
        Iterator<T> it = this.expansionListeners.iterator();
        while (it.hasNext()) {
            ((ShadeExpansionListener) it.next()).onPanelExpansionChanged(shadeExpansionChangeEvent);
        }
    }

    public final void removeExpansionListener(ShadeExpansionListener shadeExpansionListener) {
        this.expansionListeners.remove(shadeExpansionListener);
    }

    public final void updateState(PanelType panelType, int i) {
        if (((OplusShadeExpansionStateManagerEx) this.shadeExpansionStateManagerEx.get()).updateState(panelType, i, this.notifyPanelStateChange, this.notifyNotificationPanelStateChange)) {
            return;
        }
        ShadeExpansionStateManagerKt.panelStateToString(this.state);
        ShadeExpansionStateManagerKt.panelStateToString(i);
        if (this.state != i) {
            updateStateInternal(i);
        }
    }

    public final void updateStateInternal(int i) {
        ShadeExpansionStateManagerKt.panelStateToString(this.state);
        ShadeExpansionStateManagerKt.panelStateToString(i);
        this.state = i;
        Iterator<T> it = this.stateListeners.iterator();
        while (it.hasNext()) {
            ((ShadeStateListener) it.next()).onPanelStateChanged(i);
        }
    }
}
