package com.android.wm.shell;

import android.annotation.SuppressLint;
import android.util.Pair;
import android.util.SparseArray;
import android.view.SurfaceControl;
import android.window.DisplayAreaAppearedInfo;
import android.window.DisplayAreaInfo;
import android.window.DisplayAreaOrganizer;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.sysui.ShellInit;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class RootDisplayAreaOrganizer extends DisplayAreaOrganizer {
    private static final String TAG = "RootDisplayAreaOrganizer";
    private final SparseArray<DisplayAreaInfo> mDisplayAreasInfo;
    private final SparseArray<SurfaceControl> mLeashes;

    public RootDisplayAreaOrganizer(Executor executor, ShellInit shellInit) {
        super(executor);
        this.mDisplayAreasInfo = new SparseArray<>();
        this.mLeashes = new SparseArray<>();
        RootDisplayAreaOrganizer$$ExternalSyntheticLambda1 rootDisplayAreaOrganizer$$ExternalSyntheticLambda1 = new RootDisplayAreaOrganizer$$ExternalSyntheticLambda1();
        rootDisplayAreaOrganizer$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(rootDisplayAreaOrganizer$$ExternalSyntheticLambda1, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public void onInit() {
        List listRegisterOrganizer = registerOrganizer(0);
        for (int size = listRegisterOrganizer.size() - 1; size >= 0; size--) {
            onDisplayAreaAppeared(((DisplayAreaAppearedInfo) listRegisterOrganizer.get(size)).getDisplayAreaInfo(), ((DisplayAreaAppearedInfo) listRegisterOrganizer.get(size)).getLeash());
        }
    }

    public void attachToDisplayArea(int i, SurfaceControl.Builder builder) {
        SurfaceControl surfaceControl = this.mLeashes.get(i);
        if (surfaceControl != null) {
            builder.setParent(surfaceControl);
        }
    }

    public void dump(PrintWriter printWriter, String str) {
        String strM = Bundler$$ExternalSyntheticOutline0.m(str, "  ");
        printWriter.println(str + this);
        for (int i = 0; i < this.mDisplayAreasInfo.size(); i++) {
            int iKeyAt = this.mDisplayAreasInfo.keyAt(i);
            printWriter.println(strM + "# displayId=" + iKeyAt + " wmMode=" + this.mDisplayAreasInfo.get(iKeyAt).configuration.windowConfiguration.getWindowingMode());
        }
    }

    public WindowContainerToken getDisplayTokenForDisplay(int i) {
        return this.mDisplayAreasInfo.get(i).token;
    }

    public List<Pair<DisplayAreaInfo, SurfaceControl>> getInitialRootDisplayAreas() {
        ArrayList arrayList = new ArrayList();
        for (int size = this.mDisplayAreasInfo.size() - 1; size >= 0; size--) {
            arrayList.add(new Pair(this.mDisplayAreasInfo.valueAt(size), this.mLeashes.valueAt(size)));
        }
        return arrayList;
    }

    public void onDisplayAreaAppeared(DisplayAreaInfo displayAreaInfo, SurfaceControl surfaceControl) {
        if (displayAreaInfo.featureId != 0) {
            throw new IllegalArgumentException("Unknown feature: " + displayAreaInfo.featureId + "displayAreaInfo:" + displayAreaInfo);
        }
        int i = displayAreaInfo.displayId;
        if (this.mDisplayAreasInfo.get(i) == null) {
            surfaceControl.setUnreleasedWarningCallSite("RootDisplayAreaOrganizer.onDisplayAreaAppeared");
            this.mDisplayAreasInfo.put(i, displayAreaInfo);
            this.mLeashes.put(i, surfaceControl);
        } else {
            StringBuilder sb = new StringBuilder("Duplicate DA for displayId: ");
            sb.append(i);
            sb.append(" displayAreaInfo:");
            sb.append(displayAreaInfo);
            RootDisplayAreaOrganizer$$ExternalSyntheticBUOutline0.m(sb, " mDisplayAreasInfo.get():", this.mDisplayAreasInfo.get(i));
        }
    }

    public void onDisplayAreaInfoChanged(DisplayAreaInfo displayAreaInfo) {
        int i = displayAreaInfo.displayId;
        if (this.mDisplayAreasInfo.get(i) != null) {
            this.mDisplayAreasInfo.put(i, displayAreaInfo);
            return;
        }
        StringBuilder sb = new StringBuilder("onDisplayAreaInfoChanged() Unknown DA displayId: ");
        sb.append(i);
        sb.append(" displayAreaInfo:");
        sb.append(displayAreaInfo);
        RootDisplayAreaOrganizer$$ExternalSyntheticBUOutline0.m(sb, " mDisplayAreasInfo.get():", this.mDisplayAreasInfo.get(i));
    }

    public void onDisplayAreaVanished(DisplayAreaInfo displayAreaInfo) {
        int i = displayAreaInfo.displayId;
        if (this.mDisplayAreasInfo.get(i) != null) {
            this.mDisplayAreasInfo.remove(i);
            this.mLeashes.get(i).release();
            this.mLeashes.remove(i);
        } else {
            StringBuilder sb = new StringBuilder("onDisplayAreaVanished() Unknown DA displayId: ");
            sb.append(i);
            sb.append(" displayAreaInfo:");
            sb.append(displayAreaInfo);
            RootDisplayAreaOrganizer$$ExternalSyntheticBUOutline0.m(sb, " mDisplayAreasInfo.get():", this.mDisplayAreasInfo.get(i));
        }
    }

    public WindowContainerTransaction prepareWindowingModeChange(int i, int i2) {
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        DisplayAreaInfo displayAreaInfo = this.mDisplayAreasInfo.get(i);
        if (displayAreaInfo == null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_DESKTOP_MODE_enabled[4]) {
                ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, 6924537961316301726L, 1L, Long.valueOf(i));
            }
            return windowContainerTransaction;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_DESKTOP_MODE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, 5082613908728134791L, 21L, Long.valueOf(i), Long.valueOf(displayAreaInfo.configuration.windowConfiguration.getWindowingMode()), Long.valueOf(i2));
        }
        windowContainerTransaction.setWindowingMode(displayAreaInfo.token, i2);
        return windowContainerTransaction;
    }

    public String toString() {
        return TAG + "#" + this.mDisplayAreasInfo.size();
    }
}
