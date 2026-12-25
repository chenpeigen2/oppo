package com.android.wm.shell.sysui;

import android.os.Build;
import android.os.SystemClock;
import android.util.Pair;
import android.view.SurfaceControl;
import android.view.ViewRootImpl;
import com.android.internal.protolog.ProtoLog;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.util.ArrayList;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class ShellInit {
    private static final String TAG = "ShellInit";
    private boolean mHasInitialized;
    private final ArrayList<Pair<String, Runnable>> mInitCallbacks = new ArrayList<>();
    private final ShellExecutor mMainExecutor;

    public ShellInit(ShellExecutor shellExecutor) {
        this.mMainExecutor = shellExecutor;
        ProtoLog.init(ShellProtoLogGroup.values());
    }

    public <T> void addInitCallback(Runnable runnable, T t) {
        if (this.mHasInitialized) {
            if (Build.isDebuggable()) {
                Path$$ExternalSyntheticBUOutline0.m("Can not add callback after init");
            }
        } else {
            String simpleName = t.getClass().getSimpleName();
            this.mInitCallbacks.add(new Pair<>(simpleName, runnable));
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_INIT_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_INIT, -776239364395549896L, 0L, simpleName);
            }
        }
    }

    public void init() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_INIT_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_INIT, 6164850266728838211L, 1L, Long.valueOf(this.mInitCallbacks.size()));
        }
        SurfaceControl.setDebugUsageAfterRelease(true);
        ViewRootImpl.setDebugWrongThreadInit(true);
        int i = 0;
        while (true) {
            int size = this.mInitCallbacks.size();
            ArrayList<Pair<String, Runnable>> arrayList = this.mInitCallbacks;
            if (i >= size) {
                arrayList.clear();
                this.mHasInitialized = true;
                return;
            }
            Pair<String, Runnable> pair = arrayList.get(i);
            long jUptimeMillis = SystemClock.uptimeMillis();
            ((Runnable) pair.second).run();
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_INIT_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_INIT, -8211191618626308882L, 4L, String.valueOf(pair.first), Long.valueOf(jUptimeMillis2 - jUptimeMillis));
            }
            i++;
        }
    }
}
