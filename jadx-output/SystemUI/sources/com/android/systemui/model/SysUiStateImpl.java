package com.android.systemui.model;

import android.os.Build;
import android.os.Trace;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import com.android.app.tracing.TraceUtilsKt;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.log.table.TableLogBufferFactory;
import com.android.systemui.model.SysUiState;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class SysUiStateImpl implements SysUiState {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SysUiState";
    public long _flags;
    public final int displayId;
    private final DumpManager dumpManager;
    private final SceneContainerPlugin sceneContainerPlugin;
    private final SysUIStateDispatcher stateDispatcher;
    private final TableLogBuffer tableLogBuffer;
    private final SysUiStateParams logParams = new SysUiStateParams();
    private final SysUiStateParams logPrevParams = new SysUiStateParams();
    private final StateChange stateChange = new StateChange();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        SysUiStateImpl create(int i);
    }

    public SysUiStateImpl(int i, SceneContainerPlugin sceneContainerPlugin, DumpManager dumpManager, SysUIStateDispatcher sysUIStateDispatcher, TableLogBufferFactory tableLogBufferFactory) {
        this.displayId = i;
        this.sceneContainerPlugin = sceneContainerPlugin;
        this.dumpManager = dumpManager;
        this.stateDispatcher = sysUIStateDispatcher;
        this.tableLogBuffer = tableLogBufferFactory.getOrCreate("SysUiState-" + getDisplayId(), 1000);
    }

    private final String getDebugName() {
        return ListPopupWindow$$ExternalSyntheticOutline0.m(getDisplayId(), "SysUiStateImpl-ForDisplay=");
    }

    public static /* synthetic */ void getFlags$annotations() {
    }

    @Override // com.android.systemui.model.SysUiState
    public void addCallback(SysUiState.SysUiStateCallback sysUiStateCallback) {
        this.stateDispatcher.registerListener(sysUiStateCallback);
        sysUiStateCallback.onSystemUiStateChanged(getFlags(), getDisplayId());
    }

    @Override // com.android.systemui.model.SysUiState
    public void commitUpdate() {
        StateChange stateChange = this.stateChange;
        long flags = (getFlags() | stateChange.flagsToSet) & (~stateChange.flagsToClear);
        long flags2 = getFlags();
        if (flags != flags2) {
            if (Build.IS_DEBUGGABLE) {
                String str = Trace.isTagEnabled(4096L) ? "SysUIState#logging-diffs" : null;
                boolean z = str != null;
                if (z) {
                    TraceUtilsKt.beginSlice(4096L, str);
                }
                try {
                    this.logParams.setFlags(flags);
                    this.logPrevParams.setFlags(flags2);
                    this.tableLogBuffer.logDiffs("state", this.logPrevParams, this.logParams);
                } finally {
                    if (z) {
                        Trace.traceEnd(4096L);
                    }
                }
            }
            this._flags = flags;
            this.stateDispatcher.dispatchSysUIStateChange(getDisplayId(), flags);
        }
        StateChange stateChange2 = this.stateChange;
        stateChange2.flagsToSet = 0L;
        stateChange2.flagsToClear = 0L;
    }

    @Override // com.android.systemui.model.SysUiState
    public void destroy() {
        this.dumpManager.unregisterDumpable(getDebugName());
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0067  */
    @Override // com.android.systemui.Dumpable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void dump(java.io.PrintWriter r13, java.lang.String[] r14) {
        /*
            r12 = this;
            java.lang.String r14 = "SysUiState state:"
            r13.println(r14)
            java.lang.String r14 = "  mSysUiStateFlags="
            r13.print(r14)
            long r0 = r12.getFlags()
            r13.println(r0)
            long r0 = r12.getFlags()
            java.lang.String r14 = com.android.systemui.shared.system.QuickStepContract.getSystemUiStateString(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "    "
            r0.<init>(r1)
            r0.append(r14)
            java.lang.String r14 = r0.toString()
            r13.println(r14)
            java.lang.String r14 = "    backGestureDisabled="
            r13.print(r14)
            long r0 = r12.getFlags()
            r2 = 8
            long r2 = r2 & r0
            r4 = 0
            int r14 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r2 = -3
            r6 = 131072(0x20000, double:6.4758E-319)
            r8 = 1
            r9 = 0
            if (r14 != 0) goto L67
            r10 = 32768(0x8000, double:1.61895E-319)
            long r10 = r10 & r0
            int r14 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r14 != 0) goto L67
            r10 = 33554432(0x2000000, double:1.6578092E-316)
            long r10 = r10 & r0
            int r14 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r14 == 0) goto L54
            goto L67
        L54:
            r10 = 34359738368(0x800000000, double:1.69759663277E-313)
            long r10 = r10 & r0
            int r14 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r14 == 0) goto L69
            r10 = 2048(0x800, double:1.012E-320)
            long r0 = r0 & r10
            int r14 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r14 != 0) goto L67
        L65:
            r14 = r8
            goto L78
        L67:
            r14 = r9
            goto L78
        L69:
            long r10 = r0 & r6
            int r14 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r14 == 0) goto L70
            long r0 = r0 & r2
        L70:
            r10 = 70
            long r0 = r0 & r10
            int r14 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r14 == 0) goto L67
            goto L65
        L78:
            r13.println(r14)
            java.lang.String r14 = "    assistantGestureDisabled="
            r13.print(r14)
            long r0 = r12.getFlags()
            long r6 = r6 & r0
            int r14 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r14 == 0) goto L8a
            long r0 = r0 & r2
        L8a:
            r2 = 3083(0xc0b, double:1.523E-320)
            long r2 = r2 & r0
            int r14 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r14 == 0) goto L92
            goto La2
        L92:
            r2 = 4
            long r2 = r2 & r0
            int r14 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r14 == 0) goto La1
            r2 = 64
            long r0 = r0 & r2
            int r14 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r14 != 0) goto La1
            goto La2
        La1:
            r8 = r9
        La2:
            r13.println(r8)
            java.lang.String r14 = "    pendingStateChanges="
            r13.print(r14)
            com.android.systemui.model.StateChange r12 = r12.stateChange
            java.lang.String r12 = r12.toString()
            r13.println(r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.model.SysUiStateImpl.dump(java.io.PrintWriter, java.lang.String[]):void");
    }

    @Override // com.android.systemui.model.SysUiState
    public int getDisplayId() {
        return this.displayId;
    }

    @Override // com.android.systemui.model.SysUiState
    public long getFlags() {
        return this._flags;
    }

    @Override // com.android.systemui.model.SysUiState
    public void removeCallback(SysUiState.SysUiStateCallback sysUiStateCallback) {
        this.stateDispatcher.unregisterListener(sysUiStateCallback);
    }

    @Override // com.android.systemui.model.SysUiState
    public SysUiState setFlag(long j, boolean z) {
        if (Long.bitCount(j) > 1) {
            Path$$ExternalSyntheticBUOutline0.m$1("Flags should be a single bit.");
            return null;
        }
        this.stateChange.setFlag(j, SysUiStateKt.flagWithOptionalOverrides(j, z, getDisplayId(), this.sceneContainerPlugin));
        return this;
    }

    public void start() {
        this.dumpManager.registerNormalDumpable(getDebugName(), this);
    }

    public final void commitUpdate(int i) {
        if (i != 0) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "Ignoring flag update for display: ", TAG);
        } else {
            commitUpdate();
        }
    }
}
