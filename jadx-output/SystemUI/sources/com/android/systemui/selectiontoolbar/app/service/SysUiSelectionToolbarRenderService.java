package com.android.systemui.selectiontoolbar.app.service;

import android.content.res.Resources;
import android.service.selectiontoolbar.SelectionToolbarRenderService;
import android.util.IndentingPrintWriter;
import android.util.Log;
import android.util.Slog;
import android.view.selectiontoolbar.ShowInfo;
import com.android.systemui.selectiontoolbar.app.ui.RemoteSelectionToolbar;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SysUiSelectionToolbarRenderService extends SelectionToolbarRenderService {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SysUiRemoteToolbarRenderService";
    public static final boolean WARN_LOG = Log.isLoggable(TAG, 5);
    private final Map<Integer, RemoteSelectionToolbar> toolbarCache = new LinkedHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        PrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter);
        indentingPrintWriter.print("number selectionToolbar: ");
        indentingPrintWriter.println(this.toolbarCache.size());
        indentingPrintWriter.increaseIndent();
        for (Map.Entry<Integer, RemoteSelectionToolbar> entry : this.toolbarCache.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            RemoteSelectionToolbar value = entry.getValue();
            indentingPrintWriter.print("uid: ");
            indentingPrintWriter.println(iIntValue);
            value.dump("", indentingPrintWriter);
            indentingPrintWriter.println();
        }
        indentingPrintWriter.decreaseIndent();
    }

    public final void onDismiss(int i) {
        Companion.getClass();
        RemoteSelectionToolbar remoteSelectionToolbar = this.toolbarCache.get(Integer.valueOf(i));
        if (remoteSelectionToolbar != null) {
            remoteSelectionToolbar.dismiss(i);
            this.toolbarCache.remove(Integer.valueOf(i));
        }
    }

    public final void onHide(int i) {
        RemoteSelectionToolbar remoteSelectionToolbar = this.toolbarCache.get(Integer.valueOf(i));
        if (remoteSelectionToolbar != null) {
            Companion.getClass();
            remoteSelectionToolbar.hide(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onShow(int i, ShowInfo showInfo, SelectionToolbarRenderService.RemoteCallbackWrapper remoteCallbackWrapper) throws Resources.NotFoundException {
        RemoteSelectionToolbar remoteSelectionToolbar = this.toolbarCache.get(Integer.valueOf(i));
        if (remoteSelectionToolbar != null) {
            Companion.getClass();
            remoteSelectionToolbar.show(showInfo);
            return;
        }
        Companion.getClass();
        SysUiSelectionToolbarRenderService$onShow$toolbar$1 sysUiSelectionToolbarRenderService$onShow$toolbar$1 = new SysUiSelectionToolbarRenderService$onShow$toolbar$1();
        sysUiSelectionToolbarRenderService$onShow$toolbar$1.$tmp0 = this;
        VarHandle.storeStoreFence();
        SysUiSelectionToolbarRenderService$onShow$toolbar$2 sysUiSelectionToolbarRenderService$onShow$toolbar$2 = new SysUiSelectionToolbarRenderService$onShow$toolbar$2();
        sysUiSelectionToolbarRenderService$onShow$toolbar$2.$tmp0 = this;
        VarHandle.storeStoreFence();
        RemoteSelectionToolbar remoteSelectionToolbar2 = new RemoteSelectionToolbar(i, this, showInfo, remoteCallbackWrapper, sysUiSelectionToolbarRenderService$onShow$toolbar$1, sysUiSelectionToolbarRenderService$onShow$toolbar$2);
        this.toolbarCache.put(Integer.valueOf(i), remoteSelectionToolbar2);
        remoteSelectionToolbar2.show(showInfo);
    }

    public final void onUidDied(int i) {
        String str = "onUidDied for uid: " + i;
        Companion.getClass();
        if (WARN_LOG) {
            Slog.w(TAG, str);
        }
        RemoteSelectionToolbar remoteSelectionToolbar = this.toolbarCache.get(Integer.valueOf(i));
        if (remoteSelectionToolbar != null) {
            remoteSelectionToolbar.dismiss(i);
            this.toolbarCache.remove(Integer.valueOf(i));
        }
    }
}
