package com.android.wm.shell.desktopmode;

import android.app.KeyguardManager;
import android.app.TaskInfo;
import android.content.Context;
import android.graphics.Rect;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.ArrayMap;
import android.view.Display;
import android.window.DisplayAreaInfo;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.pip2.phone.PipDisplayTransferHandler;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.sysui.KeyguardChangeListener;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.sysui.UserChangeListener;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PipDisplayReconnectHandler implements KeyguardChangeListener, UserChangeListener, DisplayController.OnDisplaysChangedListener {
    private static final Companion Companion = new Companion(null);
    private static final String TAG = "PipDisplayReconnectHandler";
    private final DisplayController displayController;
    private final KeyguardManager keyguardManager;
    private final PipDisplayTransferHandler pipDisplayTransferHandler;
    private final PipTransitionState pipState;
    private final RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer;
    private final ShellController shellController;
    private final Map<Integer, String> uniqueIdByDisplayId = new LinkedHashMap();
    private final ArrayMap<Integer, PreservedDisplayRepository> preservedDisplaysByUser = new ArrayMap<>();
    private final PipDisplayReconnectHandler$rootTaskDisplayAreaListener$1 rootTaskDisplayAreaListener = new RootTaskDisplayAreaOrganizer.RootTaskDisplayAreaListener() { // from class: com.android.wm.shell.desktopmode.PipDisplayReconnectHandler$rootTaskDisplayAreaListener$1
        @Override // com.android.wm.shell.RootTaskDisplayAreaOrganizer.RootTaskDisplayAreaListener
        public void onDisplayAreaAppeared(DisplayAreaInfo displayAreaInfo) {
            PipDisplayReconnectHandler pipDisplayReconnectHandler = this.this$0;
            pipDisplayReconnectHandler.handlePotentialReconnect(displayAreaInfo.displayId, pipDisplayReconnectHandler.shellController.getCurrentUserId(), "display area changed");
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class PreservedDisplay {
        private Rect pipBounds;
        private final int pipTaskId;
        private final String uniqueDisplayId;

        public PreservedDisplay(String str, int i, Rect rect) {
            this.uniqueDisplayId = str;
            this.pipTaskId = i;
            this.pipBounds = rect;
        }

        public static /* synthetic */ PreservedDisplay copy$default(PreservedDisplay preservedDisplay, String str, int i, Rect rect, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = preservedDisplay.uniqueDisplayId;
            }
            if ((i2 & 2) != 0) {
                i = preservedDisplay.pipTaskId;
            }
            if ((i2 & 4) != 0) {
                rect = preservedDisplay.pipBounds;
            }
            return preservedDisplay.copy(str, i, rect);
        }

        public final String component1() {
            return this.uniqueDisplayId;
        }

        public final int component2() {
            return this.pipTaskId;
        }

        public final Rect component3() {
            return this.pipBounds;
        }

        public final PreservedDisplay copy(String str, int i, Rect rect) {
            return new PreservedDisplay(str, i, rect);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PreservedDisplay)) {
                return false;
            }
            PreservedDisplay preservedDisplay = (PreservedDisplay) obj;
            return Intrinsics.areEqual(this.uniqueDisplayId, preservedDisplay.uniqueDisplayId) && this.pipTaskId == preservedDisplay.pipTaskId && Intrinsics.areEqual(this.pipBounds, preservedDisplay.pipBounds);
        }

        public final Rect getPipBounds() {
            return this.pipBounds;
        }

        public final int getPipTaskId() {
            return this.pipTaskId;
        }

        public final String getUniqueDisplayId() {
            return this.uniqueDisplayId;
        }

        public int hashCode() {
            return this.pipBounds.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.pipTaskId, this.uniqueDisplayId.hashCode() * 31, 31);
        }

        public final void setPipBounds(Rect rect) {
            this.pipBounds = rect;
        }

        public String toString() {
            String str = this.uniqueDisplayId;
            int i = this.pipTaskId;
            Rect rect = this.pipBounds;
            StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "PreservedDisplay(uniqueDisplayId=", str, ", pipTaskId=", ", pipBounds=");
            sbM4621m.append(rect);
            sbM4621m.append(")");
            return sbM4621m.toString();
        }
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.android.wm.shell.desktopmode.PipDisplayReconnectHandler$rootTaskDisplayAreaListener$1] */
    public PipDisplayReconnectHandler(KeyguardManager keyguardManager, DisplayController displayController, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, ShellController shellController, PipTransitionState pipTransitionState, PipDisplayTransferHandler pipDisplayTransferHandler, ShellInit shellInit) {
        this.keyguardManager = keyguardManager;
        this.displayController = displayController;
        this.rootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
        this.shellController = shellController;
        this.pipState = pipTransitionState;
        this.pipDisplayTransferHandler = pipDisplayTransferHandler;
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.desktopmode.PipDisplayReconnectHandler.1
            @Override // java.lang.Runnable
            public final void run() {
                PipDisplayReconnectHandler.this.onInit();
            }
        }, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handlePotentialReconnect(int i, int i2, String str) {
        String uniqueId;
        Map<String, PreservedDisplay> preservedDisplaysByUniqueId;
        logV("handlePotentialReconnect: displayId=%d, userId=%d, reason= %s", Integer.valueOf(i), Integer.valueOf(i2), str);
        if (this.keyguardManager.isKeyguardLocked()) {
            logV("handlePotentialReconnect: Keyguard is locked; aborting.", new Object[0]);
            return;
        }
        Display display = this.displayController.getDisplay(i);
        if (display == null || (uniqueId = display.getUniqueId()) == null) {
            return;
        }
        PreservedDisplayRepository preservedDisplayRepository = this.preservedDisplaysByUser.get(Integer.valueOf(i2));
        PreservedDisplay preservedDisplayRemove = (preservedDisplayRepository == null || (preservedDisplaysByUniqueId = preservedDisplayRepository.getPreservedDisplaysByUniqueId()) == null) ? null : preservedDisplaysByUniqueId.remove(uniqueId);
        if (preservedDisplayRemove == null) {
            logV("handlePotentialReconnect: No preserved display found for uniqueDisplayId=%s; aborting.", uniqueId);
        } else {
            restoreDisplay(i, preservedDisplayRemove);
        }
    }

    private final void logV(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.v(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInit() {
        this.displayController.addDisplayWindowListener(this);
        this.shellController.addKeyguardChangeListener(this);
        this.shellController.addUserChangeListener(this);
    }

    private final void restoreDisplay(int i, PreservedDisplay preservedDisplay) {
        logV("restoreDisplay: displayId=%d", Integer.valueOf(i));
        TaskInfo pipTaskInfo = this.pipState.getPipTaskInfo();
        if (pipTaskInfo != null && pipTaskInfo.taskId == preservedDisplay.getPipTaskId()) {
            this.pipDisplayTransferHandler.scheduleMovePipToDisplay(pipTaskInfo.displayId, i, preservedDisplay.getPipBounds());
        }
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onDisplayAdded(int i) {
        String uniqueId;
        this.rootTaskDisplayAreaOrganizer.registerListener(i, this.rootTaskDisplayAreaListener);
        Display display = this.displayController.getDisplay(i);
        if (display == null || (uniqueId = display.getUniqueId()) == null) {
            return;
        }
        logV("onDisplayAdded: displayId=%d, uniqueId=%s", Integer.valueOf(i), uniqueId);
        this.uniqueIdByDisplayId.put(Integer.valueOf(i), uniqueId);
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onDisplayRemoved(int i) {
        logV("onDisplayRemoved: displayId=%d, uniqueId=%s", Integer.valueOf(i), this.uniqueIdByDisplayId.remove(Integer.valueOf(i)));
    }

    @Override // com.android.wm.shell.sysui.KeyguardChangeListener
    public void onKeyguardVisibilityChanged(boolean z, boolean z2, boolean z3) {
        Map<String, Integer> allDisplaysByUniqueId;
        if (z || (allDisplaysByUniqueId = this.displayController.getAllDisplaysByUniqueId()) == null) {
            return;
        }
        Iterator<Map.Entry<String, Integer>> it = allDisplaysByUniqueId.entrySet().iterator();
        while (it.hasNext()) {
            handlePotentialReconnect(it.next().getValue().intValue(), this.shellController.getCurrentUserId(), "keyguard unlocked.");
        }
    }

    @Override // com.android.wm.shell.sysui.UserChangeListener
    public void onUserChanged(int i, Context context) {
        Collection<Integer> collectionValues;
        Map<String, Integer> allDisplaysByUniqueId = this.displayController.getAllDisplaysByUniqueId();
        if (allDisplaysByUniqueId == null || (collectionValues = allDisplaysByUniqueId.values()) == null) {
            return;
        }
        for (Integer num : collectionValues) {
            num.getClass();
            handlePotentialReconnect(num.intValue(), i, "user changed");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void preserveTask(int i, int i2, int i3, Rect rect) {
        String str = this.uniqueIdByDisplayId.get(Integer.valueOf(i2));
        if (str == null) {
            return;
        }
        logV("preserveTask: taskId=%d, uniqueDisplayId=%s, userId=%d", Integer.valueOf(i), str, Integer.valueOf(i3));
        ArrayMap<Integer, PreservedDisplayRepository> arrayMap = this.preservedDisplaysByUser;
        Integer numValueOf = Integer.valueOf(i3);
        PreservedDisplayRepository preservedDisplayRepository = arrayMap.get(numValueOf);
        if (preservedDisplayRepository == null) {
            preservedDisplayRepository = new PreservedDisplayRepository(null, 1, 0 == true ? 1 : 0);
            arrayMap.put(numValueOf, preservedDisplayRepository);
        }
        Map<String, PreservedDisplay> preservedDisplaysByUniqueId = preservedDisplayRepository.getPreservedDisplaysByUniqueId();
        if (preservedDisplaysByUniqueId.get(str) == null) {
            preservedDisplaysByUniqueId.put(str, new PreservedDisplay(str, i, rect));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    final class PreservedDisplayRepository {
        private final Map<String, PreservedDisplay> preservedDisplaysByUniqueId;

        public /* synthetic */ PreservedDisplayRepository(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new LinkedHashMap() : map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PreservedDisplayRepository copy$default(PreservedDisplayRepository preservedDisplayRepository, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                map = preservedDisplayRepository.preservedDisplaysByUniqueId;
            }
            return preservedDisplayRepository.copy(map);
        }

        public final Map<String, PreservedDisplay> component1() {
            return this.preservedDisplaysByUniqueId;
        }

        public final PreservedDisplayRepository copy(Map<String, PreservedDisplay> map) {
            return new PreservedDisplayRepository(map);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof PreservedDisplayRepository) && Intrinsics.areEqual(this.preservedDisplaysByUniqueId, ((PreservedDisplayRepository) obj).preservedDisplaysByUniqueId);
        }

        public final Map<String, PreservedDisplay> getPreservedDisplaysByUniqueId() {
            return this.preservedDisplaysByUniqueId;
        }

        public int hashCode() {
            return this.preservedDisplaysByUniqueId.hashCode();
        }

        public String toString() {
            return "PreservedDisplayRepository(preservedDisplaysByUniqueId=" + this.preservedDisplaysByUniqueId + ")";
        }

        public PreservedDisplayRepository(Map<String, PreservedDisplay> map) {
            this.preservedDisplaysByUniqueId = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public PreservedDisplayRepository() {
            this(null, 1, 0 == true ? 1 : 0);
        }
    }
}
