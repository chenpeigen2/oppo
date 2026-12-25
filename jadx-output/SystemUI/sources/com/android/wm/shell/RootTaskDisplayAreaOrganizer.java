package com.android.wm.shell;

import android.annotation.SuppressLint;
import android.app.ResourcesManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.hardware.display.DisplayManager;
import android.os.Binder;
import android.os.IBinder;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Display;
import android.view.SurfaceControl;
import android.window.DisplayAreaAppearedInfo;
import android.window.DisplayAreaInfo;
import android.window.DisplayAreaOrganizer;
import android.window.SystemPerformanceHinter;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.sysui.ShellInit;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class RootTaskDisplayAreaOrganizer extends DisplayAreaOrganizer {
    private static final String TAG = "RootTaskDisplayAreaOrganizer";
    private final Context mContext;
    private final SparseArray<DisplayAreaContext> mDisplayAreaContexts;
    private final SparseArray<DisplayAreaInfo> mDisplayAreasInfo;
    private final SparseArray<SurfaceControl> mLeashes;
    private final SparseArray<ArrayList<RootTaskDisplayAreaListener>> mListeners;
    private final SystemPerformanceHinter.DisplayRootProvider mPerfRootProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class DisplayAreaContext extends ContextWrapper {
        private final ResourcesManager mResourcesManager;
        private final IBinder mToken;

        public DisplayAreaContext(Context context, Display display) {
            super(null);
            Binder binder = new Binder();
            this.mToken = binder;
            this.mResourcesManager = ResourcesManager.getInstance();
            attachBaseContext(context.createTokenContext(binder, display));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void updateConfigurationChanges(Configuration configuration) {
            if (getResources().getConfiguration().diff(configuration) != 0) {
                this.mResourcesManager.updateResourcesForActivity(this.mToken, configuration, getDisplayId());
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface RootTaskDisplayAreaListener {
        default void dump(PrintWriter printWriter, String str) {
        }

        default void onDisplayAreaAppeared(DisplayAreaInfo displayAreaInfo) {
        }

        default void onDisplayAreaInfoChanged(DisplayAreaInfo displayAreaInfo) {
        }

        default void onDisplayAreaVanished(DisplayAreaInfo displayAreaInfo) {
        }
    }

    public RootTaskDisplayAreaOrganizer(Executor executor, Context context, ShellInit shellInit) {
        super(executor);
        this.mDisplayAreasInfo = new SparseArray<>();
        this.mLeashes = new SparseArray<>();
        this.mListeners = new SparseArray<>();
        this.mDisplayAreaContexts = new SparseArray<>();
        this.mPerfRootProvider = new SystemPerformanceHinter.DisplayRootProvider() { // from class: com.android.wm.shell.RootTaskDisplayAreaOrganizer.1
            public SurfaceControl getRootForDisplay(int i) {
                return (SurfaceControl) RootTaskDisplayAreaOrganizer.this.mLeashes.get(i);
            }
        };
        this.mContext = context;
        RootTaskDisplayAreaOrganizer$$ExternalSyntheticLambda0 rootTaskDisplayAreaOrganizer$$ExternalSyntheticLambda0 = new RootTaskDisplayAreaOrganizer$$ExternalSyntheticLambda0();
        rootTaskDisplayAreaOrganizer$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(rootTaskDisplayAreaOrganizer$$ExternalSyntheticLambda0, this);
    }

    private void applyConfigChangesToContext(DisplayAreaInfo displayAreaInfo) {
        int i = displayAreaInfo.displayId;
        Display display = ((DisplayManager) this.mContext.getSystemService(DisplayManager.class)).getDisplay(i);
        if (display == null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_enabled[3]) {
                ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_TASK_ORG, -2444964539964575288L, 1L, Long.valueOf(i));
                return;
            }
            return;
        }
        DisplayAreaContext displayAreaContext = this.mDisplayAreaContexts.get(i);
        if (displayAreaContext == null) {
            displayAreaContext = new DisplayAreaContext(this.mContext, display);
            this.mDisplayAreaContexts.put(i, displayAreaContext);
        }
        displayAreaContext.updateConfigurationChanges(displayAreaInfo.configuration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public void onInit() {
        List listRegisterOrganizer = registerOrganizer(1);
        for (int size = listRegisterOrganizer.size() - 1; size >= 0; size--) {
            onDisplayAreaAppeared(((DisplayAreaAppearedInfo) listRegisterOrganizer.get(size)).getDisplayAreaInfo(), ((DisplayAreaAppearedInfo) listRegisterOrganizer.get(size)).getLeash());
        }
    }

    public void attachToDisplayArea(int i, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction) {
        SurfaceControl surfaceControl2 = this.mLeashes.get(i);
        if (surfaceControl == null || !surfaceControl.isValid() || surfaceControl2 == null) {
            return;
        }
        transaction.reparent(surfaceControl, surfaceControl2);
    }

    public void dump(PrintWriter printWriter, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("  ");
        printWriter.println(str + this);
    }

    public Context getContext(int i) {
        return this.mDisplayAreaContexts.get(i);
    }

    public DisplayAreaInfo getDefaultDisplayArea() {
        for (int i = 0; i < this.mDisplayAreasInfo.size(); i++) {
            DisplayAreaInfo displayAreaInfoValueAt = this.mDisplayAreasInfo.valueAt(i);
            if (displayAreaInfoValueAt.featureId == 1) {
                return displayAreaInfoValueAt;
            }
        }
        return null;
    }

    public DisplayAreaInfo getDisplayAreaInfo(int i) {
        return this.mDisplayAreasInfo.get(i);
    }

    public SurfaceControl getDisplayAreaLeash(int i) {
        return this.mLeashes.get(i);
    }

    public int[] getDisplayIds() {
        int[] iArr = new int[this.mDisplayAreasInfo.size()];
        for (int i = 0; i < this.mDisplayAreasInfo.size(); i++) {
            iArr[i] = this.mDisplayAreasInfo.keyAt(i);
        }
        return iArr;
    }

    public List<Pair<DisplayAreaInfo, SurfaceControl>> getInitialTaskDisplayAreas() {
        ArrayList arrayList = new ArrayList();
        for (int size = this.mDisplayAreasInfo.size() - 1; size >= 0; size--) {
            arrayList.add(new Pair(this.mDisplayAreasInfo.valueAt(size), this.mLeashes.valueAt(size)));
        }
        return arrayList;
    }

    public SystemPerformanceHinter.DisplayRootProvider getPerformanceRootProvider() {
        return this.mPerfRootProvider;
    }

    public void onDisplayAreaAppeared(DisplayAreaInfo displayAreaInfo, SurfaceControl surfaceControl) {
        if (displayAreaInfo.featureId != 1) {
            throw new IllegalArgumentException("Unknown feature: " + displayAreaInfo.featureId + "displayAreaInfo:" + displayAreaInfo);
        }
        int i = displayAreaInfo.displayId;
        if (this.mDisplayAreasInfo.get(i) != null) {
            StringBuilder sb = new StringBuilder("Duplicate DA for displayId: ");
            sb.append(i);
            sb.append(" displayAreaInfo:");
            sb.append(displayAreaInfo);
            RootDisplayAreaOrganizer$$ExternalSyntheticBUOutline0.m(sb, " mDisplayAreasInfo.get():", this.mDisplayAreasInfo.get(i));
            return;
        }
        surfaceControl.setUnreleasedWarningCallSite("RootTaskDisplayAreaOrganizer.onDisplayAreaAppeared");
        this.mDisplayAreasInfo.put(i, displayAreaInfo);
        this.mLeashes.put(i, surfaceControl);
        ArrayList<RootTaskDisplayAreaListener> arrayList = this.mListeners.get(i);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).onDisplayAreaAppeared(displayAreaInfo);
            }
        }
        applyConfigChangesToContext(displayAreaInfo);
    }

    public void onDisplayAreaInfoChanged(DisplayAreaInfo displayAreaInfo) {
        int i = displayAreaInfo.displayId;
        if (this.mDisplayAreasInfo.get(i) == null) {
            StringBuilder sb = new StringBuilder("onDisplayAreaInfoChanged() Unknown DA displayId: ");
            sb.append(i);
            sb.append(" displayAreaInfo:");
            sb.append(displayAreaInfo);
            RootDisplayAreaOrganizer$$ExternalSyntheticBUOutline0.m(sb, " mDisplayAreasInfo.get():", this.mDisplayAreasInfo.get(i));
            return;
        }
        this.mDisplayAreasInfo.put(i, displayAreaInfo);
        ArrayList<RootTaskDisplayAreaListener> arrayList = this.mListeners.get(i);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).onDisplayAreaInfoChanged(displayAreaInfo);
            }
        }
        applyConfigChangesToContext(displayAreaInfo);
    }

    public void onDisplayAreaVanished(DisplayAreaInfo displayAreaInfo) {
        int i = displayAreaInfo.displayId;
        if (this.mDisplayAreasInfo.get(i) == null) {
            StringBuilder sb = new StringBuilder("onDisplayAreaVanished() Unknown DA displayId: ");
            sb.append(i);
            sb.append(" displayAreaInfo:");
            sb.append(displayAreaInfo);
            RootDisplayAreaOrganizer$$ExternalSyntheticBUOutline0.m(sb, " mDisplayAreasInfo.get():", this.mDisplayAreasInfo.get(i));
            return;
        }
        this.mDisplayAreasInfo.remove(i);
        this.mLeashes.get(i).release();
        this.mLeashes.remove(i);
        ArrayList<RootTaskDisplayAreaListener> arrayList = this.mListeners.get(i);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).onDisplayAreaVanished(displayAreaInfo);
            }
        }
        this.mDisplayAreaContexts.remove(i);
    }

    public void registerListener(int i, RootTaskDisplayAreaListener rootTaskDisplayAreaListener) {
        ArrayList<RootTaskDisplayAreaListener> arrayList = this.mListeners.get(i);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.mListeners.put(i, arrayList);
        }
        arrayList.add(rootTaskDisplayAreaListener);
        DisplayAreaInfo displayAreaInfo = this.mDisplayAreasInfo.get(i);
        if (displayAreaInfo != null) {
            rootTaskDisplayAreaListener.onDisplayAreaAppeared(displayAreaInfo);
        }
    }

    public void relZToDisplayArea(int i, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, int i2) {
        SurfaceControl surfaceControl2 = this.mLeashes.get(i);
        if (surfaceControl2 != null) {
            transaction.setRelativeLayer(surfaceControl, surfaceControl2, i2);
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m(ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Display ", " is not registered"));
        }
    }

    public void reparentToDisplayArea(int i, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction) {
        transaction.reparent(surfaceControl, this.mLeashes.get(i));
    }

    public void setPosition(SurfaceControl.Transaction transaction, int i, int i2, int i3) {
        SurfaceControl surfaceControl = this.mLeashes.get(i);
        if (surfaceControl != null) {
            transaction.setPosition(surfaceControl, i2, i3);
        } else {
            Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "can't find display"));
        }
    }

    public String toString() {
        return TAG + "#" + this.mDisplayAreasInfo.size();
    }

    public void unregisterListener(RootTaskDisplayAreaListener rootTaskDisplayAreaListener) {
        for (int size = this.mListeners.size() - 1; size >= 0; size--) {
            ArrayList<RootTaskDisplayAreaListener> arrayListValueAt = this.mListeners.valueAt(size);
            if (arrayListValueAt != null) {
                arrayListValueAt.remove(rootTaskDisplayAreaListener);
            }
        }
    }

    public void attachToDisplayArea(int i, SurfaceControl.Builder builder) {
        builder.setParent(this.mLeashes.get(i));
    }

    public void unregisterListener(int i, RootTaskDisplayAreaListener rootTaskDisplayAreaListener) {
        ArrayList<RootTaskDisplayAreaListener> arrayList = this.mListeners.get(i);
        if (arrayList != null) {
            arrayList.remove(rootTaskDisplayAreaListener);
        }
    }
}
