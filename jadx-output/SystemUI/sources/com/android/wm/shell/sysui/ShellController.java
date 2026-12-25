package com.android.wm.shell.sysui;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.UserInfo;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.UserHandle;
import android.os.UserManager;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.ArrayMap;
import android.util.SparseBooleanArray;
import android.view.InsetsSource;
import android.view.InsetsState;
import android.view.SurfaceControlRegistry;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.runtime.composer.gapbuffer.changelist.ChangeList$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.ExternalInterfaceBinder;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm$$ExternalSyntheticOutline0;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.annotations.ExternalThread;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.oplus.util.OplusTrackProxyUtil;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.function.Supplier;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class ShellController {
    private static final String TAG = "ShellController";
    private final Context mContext;
    private final DisplayInsetsController mDisplayInsetsController;
    private final ShellInterfaceImpl mImpl;
    private Configuration mLastConfiguration;
    private final ShellExecutor mMainExecutor;
    private List<UserInfo> mProfiles;
    private final ShellCommandHandler mShellCommandHandler;
    private final ShellInit mShellInit;
    private Context mUserContext;
    private int mUserId;
    private final UserManager mUserManager;
    private final CopyOnWriteArrayList<ConfigurationChangeListener> mConfigChangeListeners = new CopyOnWriteArrayList<>();
    private final CopyOnWriteArrayList<KeyguardChangeListener> mKeyguardChangeListeners = new CopyOnWriteArrayList<>();
    private final CopyOnWriteArrayList<UserChangeListener> mUserChangeListeners = new CopyOnWriteArrayList<>();
    private final ConcurrentHashMap<DisplayImeChangeListener, Executor> mDisplayImeChangeListeners = new ConcurrentHashMap<>();
    private final CopyOnWriteArrayList<OverviewVisibilityChangeListener> mOverviewVisibilityChangeListeners = new CopyOnWriteArrayList<>();
    private ArrayMap<String, Supplier<ExternalInterfaceBinder>> mExternalInterfaceSuppliers = new ArrayMap<>();
    private ArrayMap<String, ExternalInterfaceBinder> mExternalInterfaces = new ArrayMap<>();
    private SparseBooleanArray mDisplayToOverviewVisibleMap = new SparseBooleanArray();
    private DisplayInsetsController.OnInsetsChangedListener mInsetsChangeListener = new DisplayInsetsController.OnInsetsChangedListener() { // from class: com.android.wm.shell.sysui.ShellController.1
        private InsetsState mInsetsState = new InsetsState();

        @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
        public void insetsChanged(InsetsState insetsState) {
            InsetsState insetsState2 = this.mInsetsState;
            if (insetsState2 == insetsState) {
                return;
            }
            int i = InsetsSource.ID_IME;
            InsetsSource insetsSourcePeekSource = insetsState2.peekSource(i);
            boolean z = false;
            boolean z2 = insetsSourcePeekSource != null && insetsSourcePeekSource.isVisible();
            Rect frame = z2 ? insetsSourcePeekSource.getFrame() : null;
            InsetsSource insetsSourcePeekSource2 = insetsState.peekSource(i);
            if (insetsSourcePeekSource2 != null && insetsSourcePeekSource2.isVisible()) {
                z = true;
            }
            Rect frame2 = z ? insetsSourcePeekSource2.getFrame() : null;
            if (z2 != z) {
                ShellController.this.onImeVisibilityChanged(z);
            }
            if (frame2 != null && !frame2.equals(frame)) {
                ShellController.this.onImeBoundsChanged(frame2);
            }
            this.mInsetsState = insetsState;
        }
    };
    private ShellCommandHandler.ShellCommandActionHandler mDumpCommandHandler = new ShellCommandHandler.ShellCommandActionHandler() { // from class: com.android.wm.shell.sysui.ShellController.2
        @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
        public boolean onShellCommand(String[] strArr, PrintWriter printWriter) {
            ShellController.this.handleDump(printWriter);
            return true;
        }

        @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
        public void printShellCommandHelp(PrintWriter printWriter, String str) {
            printWriter.println(str + "Dump all Window Manager Shell internal state");
        }
    };

    public ShellController(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, DisplayInsetsController displayInsetsController, UserManager userManager, ShellExecutor shellExecutor) {
        int i = 0;
        this.mImpl = new ShellInterfaceImpl(this, i);
        this.mContext = context;
        this.mShellInit = shellInit;
        this.mShellCommandHandler = shellCommandHandler;
        this.mDisplayInsetsController = displayInsetsController;
        this.mUserManager = userManager;
        this.mMainExecutor = shellExecutor;
        ShellController$$ExternalSyntheticLambda5 shellController$$ExternalSyntheticLambda5 = new ShellController$$ExternalSyntheticLambda5(i);
        shellController$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(shellController$$ExternalSyntheticLambda5, this);
        int currentUser = ActivityManager.getCurrentUser();
        updateCurrentUser(currentUser, getOrCreateUserContext(currentUser));
        updateProfiles(getUserProfiles(currentUser));
    }

    private Context getOrCreateUserContext(int i) {
        Context context = this.mUserContext;
        return (context == null || context.getUserId() != i) ? this.mContext.createContextAsUser(UserHandle.of(i), 0) : this.mUserContext;
    }

    private List<UserInfo> getUserProfiles(int i) {
        return this.mUserManager.getProfiles(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleDump(PrintWriter printWriter) {
        this.mShellCommandHandler.dump(printWriter);
        SurfaceControlRegistry.dump(100, false, printWriter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleInit() {
        SurfaceControlRegistry.createProcessInstance(this.mContext);
        this.mShellInit.init();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onImeBoundsChanged$0(DisplayImeChangeListener displayImeChangeListener, Rect rect) {
        displayImeChangeListener.onImeBoundsChanged(this.mContext.getDisplayId(), rect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onImeBoundsChanged$1(Rect rect, DisplayImeChangeListener displayImeChangeListener, Executor executor) {
        ShellController$$ExternalSyntheticLambda0 shellController$$ExternalSyntheticLambda0 = new ShellController$$ExternalSyntheticLambda0();
        shellController$$ExternalSyntheticLambda0.f$0 = this;
        shellController$$ExternalSyntheticLambda0.f$1 = displayImeChangeListener;
        shellController$$ExternalSyntheticLambda0.f$2 = rect;
        VarHandle.storeStoreFence();
        executor.execute(shellController$$ExternalSyntheticLambda0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onImeVisibilityChanged$2(DisplayImeChangeListener displayImeChangeListener, boolean z) {
        displayImeChangeListener.onImeVisibilityChanged(this.mContext.getDisplayId(), z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onImeVisibilityChanged$3(boolean z, DisplayImeChangeListener displayImeChangeListener, Executor executor) {
        ShellController$$ExternalSyntheticLambda4 shellController$$ExternalSyntheticLambda4 = new ShellController$$ExternalSyntheticLambda4();
        shellController$$ExternalSyntheticLambda4.f$0 = this;
        shellController$$ExternalSyntheticLambda4.f$1 = displayImeChangeListener;
        shellController$$ExternalSyntheticLambda4.f$2 = z;
        VarHandle.storeStoreFence();
        executor.execute(shellController$$ExternalSyntheticLambda4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onInit() {
        Context context = this.mContext;
        OplusTrackProxyUtil.getTrackWindowManager().init(context, true);
        OplusTrackProxyUtil.getTrackSplitScreen().init(context, true);
        this.mShellCommandHandler.addCommandCallback("dump", this.mDumpCommandHandler, this);
        ShellCommandHandler shellCommandHandler = this.mShellCommandHandler;
        ShellController$$ExternalSyntheticLambda1 shellController$$ExternalSyntheticLambda1 = new ShellController$$ExternalSyntheticLambda1();
        shellController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        shellCommandHandler.addDumpCallback(shellController$$ExternalSyntheticLambda1, this);
        this.mDisplayInsetsController.addInsetsChangedListener(this.mContext.getDisplayId(), this.mInsetsChangeListener);
        int currentUser = ActivityManager.getCurrentUser();
        updateCurrentUser(currentUser, getOrCreateUserContext(currentUser));
        updateProfiles(getUserProfiles(currentUser));
    }

    private boolean updateCurrentUser(int i, Context context) {
        Context context2;
        if (this.mUserId == i && (context2 = this.mUserContext) != null && context2.getUserId() == context.getUserId()) {
            return false;
        }
        this.mUserId = i;
        this.mUserContext = context;
        return true;
    }

    private boolean updateOverviewVisibility(int i, boolean z) {
        if (this.mDisplayToOverviewVisibleMap.get(i) == z) {
            return false;
        }
        this.mDisplayToOverviewVisibleMap.put(i, z);
        return true;
    }

    private boolean updateProfiles(List<UserInfo> list) {
        if (Objects.equals(this.mProfiles, list)) {
            return false;
        }
        this.mProfiles = list;
        return true;
    }

    @Deprecated
    public void addConfigurationChangeListener(ConfigurationChangeListener configurationChangeListener) {
        this.mConfigChangeListeners.remove(configurationChangeListener);
        this.mConfigChangeListeners.add(configurationChangeListener);
    }

    public void addExternalInterface(String str, Supplier<ExternalInterfaceBinder> supplier, Object obj) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_INIT_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_INIT, 1169202424525373405L, 0L, obj.getClass().getSimpleName(), String.valueOf(str));
        }
        if (this.mExternalInterfaceSuppliers.containsKey(str)) {
            Path$$ExternalSyntheticBUOutline0.m(FileProvider$$ExternalSyntheticOutline0.m("Supplier with same key already exists: ", str));
        } else {
            this.mExternalInterfaceSuppliers.put(str, supplier);
        }
    }

    public void addKeyguardChangeListener(KeyguardChangeListener keyguardChangeListener) {
        this.mKeyguardChangeListeners.remove(keyguardChangeListener);
        this.mKeyguardChangeListeners.add(keyguardChangeListener);
    }

    public void addOverviewVisibilityChangeListener(OverviewVisibilityChangeListener overviewVisibilityChangeListener) {
        this.mOverviewVisibilityChangeListeners.remove(overviewVisibilityChangeListener);
        this.mOverviewVisibilityChangeListeners.add(overviewVisibilityChangeListener);
    }

    public void addUserChangeListener(UserChangeListener userChangeListener) {
        this.mUserChangeListeners.remove(userChangeListener);
        this.mUserChangeListeners.add(userChangeListener);
        userChangeListener.onUserChanged(this.mUserId, this.mUserContext);
        userChangeListener.onUserProfilesChanged(this.mProfiles);
    }

    public ShellInterface asShell() {
        return this.mImpl;
    }

    public void createExternalInterfaces(Bundle bundle) {
        ArrayMap<String, ExternalInterfaceBinder> arrayMap;
        int i = 0;
        while (true) {
            int size = this.mExternalInterfaces.size();
            arrayMap = this.mExternalInterfaces;
            if (i >= size) {
                break;
            }
            ExternalInterfaceBinder externalInterfaceBinderValueAt = arrayMap.valueAt(i);
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SYSUI_EVENTS_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_SYSUI_EVENTS, 2855754703378921675L, 0L, externalInterfaceBinderValueAt.getClass().getSimpleName());
            }
            externalInterfaceBinderValueAt.invalidate();
            i++;
        }
        arrayMap.clear();
        for (int i2 = 0; i2 < this.mExternalInterfaceSuppliers.size(); i2++) {
            String strKeyAt = this.mExternalInterfaceSuppliers.keyAt(i2);
            ExternalInterfaceBinder externalInterfaceBinder = this.mExternalInterfaceSuppliers.valueAt(i2).get();
            this.mExternalInterfaces.put(strKeyAt, externalInterfaceBinder);
            bundle.putBinder(strKeyAt, externalInterfaceBinder.asBinder());
        }
    }

    public void dump(PrintWriter printWriter, String str) {
        String strM = Bundler$$ExternalSyntheticOutline0.m(str, "  ");
        StringBuilder sbM = ChangeList$$ExternalSyntheticOutline0.m(str);
        sbM.append(TAG);
        printWriter.println(sbM.toString());
        StringBuilder sb = new StringBuilder();
        sb.append(strM);
        sb.append("mUserId=");
        StringBuilder sbM2 = PipBoundsAlgorithm$$ExternalSyntheticOutline0.m(sb, this.mUserId, printWriter, strM, "mProfiles=");
        sbM2.append(this.mProfiles);
        printWriter.println(sbM2.toString());
        printWriter.println(strM + "mDisplayToOverviewVisibleMap=" + this.mDisplayToOverviewVisibleMap);
        printWriter.println(strM + "mConfigChangeListeners=" + this.mConfigChangeListeners.size());
        printWriter.println(strM + "mLastConfiguration=" + this.mLastConfiguration);
        printWriter.println(strM + "mKeyguardChangeListeners=" + this.mKeyguardChangeListeners.size());
        printWriter.println(strM + "mUserChangeListeners=" + this.mUserChangeListeners.size());
        printWriter.println(strM + "mOverviewVisibilityChangeListeners=" + this.mOverviewVisibilityChangeListeners.size());
        if (this.mExternalInterfaces.isEmpty()) {
            return;
        }
        printWriter.println(strM.concat("mExternalInterfaces={"));
        for (String str2 : this.mExternalInterfaces.keySet()) {
            printWriter.println(strM + "\t" + str2 + IssueRecordingState.TAG_TITLE_DELIMITER + this.mExternalInterfaces.get(str2));
        }
        printWriter.println(strM.concat("}"));
    }

    public int getCurrentUserId() {
        return this.mUserId;
    }

    public List<UserInfo> getCurrentUserProfiles() {
        return this.mProfiles;
    }

    public Configuration getLastConfiguration() {
        return this.mLastConfiguration;
    }

    public boolean isOverviewVisible(int i) {
        return this.mDisplayToOverviewVisibleMap.get(i);
    }

    public void onConfigurationChanged(Configuration configuration) {
        Configuration configuration2 = this.mLastConfiguration;
        if (configuration2 == null) {
            this.mLastConfiguration = new Configuration(configuration);
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SYSUI_EVENTS_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_SYSUI_EVENTS, -3140463631940501752L, 0L, String.valueOf(configuration));
                return;
            }
            return;
        }
        int iDiff = configuration.diff(configuration2);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SYSUI_EVENTS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_SYSUI_EVENTS, 5422673531719793357L, 0L, String.valueOf(configuration));
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SYSUI_EVENTS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_SYSUI_EVENTS, -308891106308048671L, 0L, String.valueOf(Configuration.configurationDiffToString(iDiff)));
        }
        boolean z = ((1073741824 & iDiff) == 0 && (iDiff & 4096) == 0) ? false : true;
        boolean z2 = (iDiff & 2048) != 0;
        boolean z3 = ((Integer.MIN_VALUE & iDiff) == 0 && (iDiff & 512) == 0) ? false : true;
        boolean z4 = ((iDiff & 4) == 0 && (iDiff & 8192) == 0) ? false : true;
        this.mLastConfiguration.updateFrom(configuration);
        Iterator<ConfigurationChangeListener> it = this.mConfigChangeListeners.iterator();
        while (it.hasNext()) {
            ConfigurationChangeListener next = it.next();
            next.onConfigurationChanged(configuration);
            if (z) {
                next.onDensityOrFontScaleChanged();
            }
            if (z2) {
                next.onSmallestScreenWidthChanged();
            }
            if (z3) {
                next.onThemeChanged();
            }
            if (z4) {
                next.onLocaleOrLayoutDirectionChanged();
            }
        }
    }

    public void onImeBoundsChanged(Rect rect) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SYSUI_EVENTS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_SYSUI_EVENTS, 6711228585917822804L, 0L, null);
        }
        ConcurrentHashMap<DisplayImeChangeListener, Executor> concurrentHashMap = this.mDisplayImeChangeListeners;
        ShellController$$ExternalSyntheticLambda3 shellController$$ExternalSyntheticLambda3 = new ShellController$$ExternalSyntheticLambda3();
        shellController$$ExternalSyntheticLambda3.f$0 = this;
        shellController$$ExternalSyntheticLambda3.f$1 = rect;
        VarHandle.storeStoreFence();
        concurrentHashMap.forEach(shellController$$ExternalSyntheticLambda3);
    }

    public void onImeVisibilityChanged(boolean z) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SYSUI_EVENTS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_SYSUI_EVENTS, -4536758676284752066L, 3L, Boolean.valueOf(z));
        }
        ConcurrentHashMap<DisplayImeChangeListener, Executor> concurrentHashMap = this.mDisplayImeChangeListeners;
        ShellController$$ExternalSyntheticLambda2 shellController$$ExternalSyntheticLambda2 = new ShellController$$ExternalSyntheticLambda2();
        shellController$$ExternalSyntheticLambda2.f$0 = this;
        shellController$$ExternalSyntheticLambda2.f$1 = z;
        VarHandle.storeStoreFence();
        concurrentHashMap.forEach(shellController$$ExternalSyntheticLambda2);
    }

    public void onKeyguardDismissAnimationFinished() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SYSUI_EVENTS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_SYSUI_EVENTS, 5111757128463758136L, 0L, null);
        }
        Iterator<KeyguardChangeListener> it = this.mKeyguardChangeListeners.iterator();
        while (it.hasNext()) {
            it.next().onKeyguardDismissAnimationFinished();
        }
    }

    public void onKeyguardVisibilityChanged(boolean z, boolean z2, boolean z3) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SYSUI_EVENTS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_SYSUI_EVENTS, -1112500327174164343L, 63L, Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3));
        }
        Iterator<KeyguardChangeListener> it = this.mKeyguardChangeListeners.iterator();
        while (it.hasNext()) {
            it.next().onKeyguardVisibilityChanged(z, z2, z3);
        }
    }

    public void onOverviewHidden(int i) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SYSUI_EVENTS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_SYSUI_EVENTS, -143354467567978324L, 1L, Long.valueOf(i));
        }
        if (updateOverviewVisibility(i, false)) {
            Iterator<OverviewVisibilityChangeListener> it = this.mOverviewVisibilityChangeListeners.iterator();
            while (it.hasNext()) {
                it.next().onOverviewHidden(i);
            }
        }
    }

    public void onOverviewShown(int i) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SYSUI_EVENTS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_SYSUI_EVENTS, -7350919179860429143L, 1L, Long.valueOf(i));
        }
        if (updateOverviewVisibility(i, true)) {
            Iterator<OverviewVisibilityChangeListener> it = this.mOverviewVisibilityChangeListeners.iterator();
            while (it.hasNext()) {
                it.next().onOverviewShown(i);
            }
        }
    }

    public void onUserChanged(int i, Context context) {
        if (updateCurrentUser(i, context)) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SYSUI_EVENTS_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_SYSUI_EVENTS, 8165881968506254140L, 1L, Long.valueOf(i));
            }
            Iterator<UserChangeListener> it = this.mUserChangeListeners.iterator();
            while (it.hasNext()) {
                it.next().onUserChanged(i, context);
            }
        }
    }

    public void onUserProfilesChanged(List<UserInfo> list) {
        if (updateProfiles(list)) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SYSUI_EVENTS_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_SYSUI_EVENTS, -4504001331358256160L, 0L, null);
            }
            Iterator<UserChangeListener> it = this.mUserChangeListeners.iterator();
            while (it.hasNext()) {
                it.next().onUserProfilesChanged(list);
            }
        }
    }

    @Deprecated
    public void removeConfigurationChangeListener(ConfigurationChangeListener configurationChangeListener) {
        this.mConfigChangeListeners.remove(configurationChangeListener);
    }

    public void removeKeyguardChangeListener(KeyguardChangeListener keyguardChangeListener) {
        this.mKeyguardChangeListeners.remove(keyguardChangeListener);
    }

    public void removeUserChangeListener(UserChangeListener userChangeListener) {
        this.mUserChangeListeners.remove(userChangeListener);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @ExternalThread
    /* loaded from: classes2.dex */
    class ShellInterfaceImpl implements ShellInterface {
        private ShellInterfaceImpl() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$createExternalInterfaces$8(Bundle bundle) {
            ShellController.this.createExternalInterfaces(bundle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$dump$9(PrintWriter printWriter) {
            ShellController.this.handleDump(printWriter);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$handleCommand$7(boolean[] zArr, String[] strArr, PrintWriter printWriter) {
            zArr[0] = ShellController.this.mShellCommandHandler.handleCommand(strArr, printWriter);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onConfigurationChanged$0(Configuration configuration) {
            ShellController.this.onConfigurationChanged(configuration);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onKeyguardDismissAnimationFinished$2() {
            ShellController.this.onKeyguardDismissAnimationFinished();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onKeyguardVisibilityChanged$1(boolean z, boolean z2, boolean z3) {
            ShellController.this.onKeyguardVisibilityChanged(z, z2, z3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onOverviewHidden$6(int i) {
            ShellController.this.onOverviewHidden(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onOverviewShown$5(int i) {
            ShellController.this.onOverviewShown(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onUserChanged$3(int i, Context context) {
            ShellController.this.onUserChanged(i, context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onUserProfilesChanged$4(List list) {
            ShellController.this.onUserProfilesChanged(list);
        }

        @Override // com.android.wm.shell.sysui.ShellInterface
        public void addDisplayImeChangeListener(DisplayImeChangeListener displayImeChangeListener, Executor executor) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SYSUI_EVENTS_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_SYSUI_EVENTS, 7916821057362804003L, 0L, null);
            }
            ShellController.this.mDisplayImeChangeListeners.put(displayImeChangeListener, executor);
        }

        @Override // com.android.wm.shell.sysui.ShellInterface
        public void createExternalInterfaces(Bundle bundle) {
            try {
                ShellExecutor shellExecutor = ShellController.this.mMainExecutor;
                ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda2 shellController$ShellInterfaceImpl$$ExternalSyntheticLambda2 = new ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda2(2);
                shellController$ShellInterfaceImpl$$ExternalSyntheticLambda2.f$0 = this;
                shellController$ShellInterfaceImpl$$ExternalSyntheticLambda2.f$1 = bundle;
                VarHandle.storeStoreFence();
                shellExecutor.executeBlocking(shellController$ShellInterfaceImpl$$ExternalSyntheticLambda2);
            } catch (InterruptedException e) {
                Status$$ExternalSyntheticBUOutline0.m("Failed to get Shell command in 2s", e);
            }
        }

        @Override // com.android.wm.shell.sysui.ShellInterface
        public void dump(PrintWriter printWriter) {
            try {
                ShellExecutor shellExecutor = ShellController.this.mMainExecutor;
                ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda2 shellController$ShellInterfaceImpl$$ExternalSyntheticLambda2 = new ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda2(0);
                shellController$ShellInterfaceImpl$$ExternalSyntheticLambda2.f$0 = this;
                shellController$ShellInterfaceImpl$$ExternalSyntheticLambda2.f$1 = printWriter;
                VarHandle.storeStoreFence();
                shellExecutor.executeBlocking(shellController$ShellInterfaceImpl$$ExternalSyntheticLambda2);
            } catch (InterruptedException e) {
                Status$$ExternalSyntheticBUOutline0.m("Failed to dump the Shell in 2s", e);
            }
        }

        @Override // com.android.wm.shell.sysui.ShellInterface
        public boolean handleCommand(String[] strArr, PrintWriter printWriter) {
            try {
                boolean[] zArr = new boolean[1];
                ShellExecutor shellExecutor = ShellController.this.mMainExecutor;
                ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda1 shellController$ShellInterfaceImpl$$ExternalSyntheticLambda1 = new ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda1();
                shellController$ShellInterfaceImpl$$ExternalSyntheticLambda1.f$0 = this;
                shellController$ShellInterfaceImpl$$ExternalSyntheticLambda1.f$1 = zArr;
                shellController$ShellInterfaceImpl$$ExternalSyntheticLambda1.f$2 = strArr;
                shellController$ShellInterfaceImpl$$ExternalSyntheticLambda1.f$3 = printWriter;
                VarHandle.storeStoreFence();
                shellExecutor.executeBlocking(shellController$ShellInterfaceImpl$$ExternalSyntheticLambda1);
                return zArr[0];
            } catch (InterruptedException e) {
                Status$$ExternalSyntheticBUOutline0.m("Failed to handle Shell command in 2s", e);
                return false;
            }
        }

        @Override // com.android.wm.shell.sysui.ShellInterface
        public void onConfigurationChanged(Configuration configuration) {
            ShellExecutor shellExecutor = ShellController.this.mMainExecutor;
            ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda2 shellController$ShellInterfaceImpl$$ExternalSyntheticLambda2 = new ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda2(3);
            shellController$ShellInterfaceImpl$$ExternalSyntheticLambda2.f$0 = this;
            shellController$ShellInterfaceImpl$$ExternalSyntheticLambda2.f$1 = configuration;
            VarHandle.storeStoreFence();
            shellExecutor.execute(shellController$ShellInterfaceImpl$$ExternalSyntheticLambda2);
        }

        @Override // com.android.wm.shell.sysui.ShellInterface
        public void onInit() {
            ShellExecutor shellExecutor = ShellController.this.mMainExecutor;
            ShellController shellController = ShellController.this;
            ShellController$$ExternalSyntheticLambda5 shellController$$ExternalSyntheticLambda5 = new ShellController$$ExternalSyntheticLambda5(1);
            shellController$$ExternalSyntheticLambda5.f$0 = shellController;
            VarHandle.storeStoreFence();
            shellExecutor.execute(shellController$$ExternalSyntheticLambda5);
        }

        @Override // com.android.wm.shell.sysui.ShellInterface
        public void onKeyguardDismissAnimationFinished() {
            ShellExecutor shellExecutor = ShellController.this.mMainExecutor;
            ShellController$$ExternalSyntheticLambda5 shellController$$ExternalSyntheticLambda5 = new ShellController$$ExternalSyntheticLambda5(2);
            shellController$$ExternalSyntheticLambda5.f$0 = this;
            VarHandle.storeStoreFence();
            shellExecutor.execute(shellController$$ExternalSyntheticLambda5);
        }

        @Override // com.android.wm.shell.sysui.ShellInterface
        public void onKeyguardVisibilityChanged(boolean z, boolean z2, boolean z3) {
            ShellExecutor shellExecutor = ShellController.this.mMainExecutor;
            ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda4 shellController$ShellInterfaceImpl$$ExternalSyntheticLambda4 = new ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda4();
            shellController$ShellInterfaceImpl$$ExternalSyntheticLambda4.f$0 = this;
            shellController$ShellInterfaceImpl$$ExternalSyntheticLambda4.f$1 = z;
            shellController$ShellInterfaceImpl$$ExternalSyntheticLambda4.f$2 = z2;
            shellController$ShellInterfaceImpl$$ExternalSyntheticLambda4.f$3 = z3;
            VarHandle.storeStoreFence();
            shellExecutor.execute(shellController$ShellInterfaceImpl$$ExternalSyntheticLambda4);
        }

        @Override // com.android.wm.shell.sysui.ShellInterface
        public void onOverviewHidden(int i) {
            int i2 = 0;
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SYSUI_EVENTS_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_SYSUI_EVENTS, 1129193598286115058L, 1L, Long.valueOf(i));
            }
            ShellExecutor shellExecutor = ShellController.this.mMainExecutor;
            ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda3 shellController$ShellInterfaceImpl$$ExternalSyntheticLambda3 = new ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda3(i2);
            shellController$ShellInterfaceImpl$$ExternalSyntheticLambda3.f$0 = this;
            shellController$ShellInterfaceImpl$$ExternalSyntheticLambda3.f$1 = i;
            VarHandle.storeStoreFence();
            shellExecutor.execute(shellController$ShellInterfaceImpl$$ExternalSyntheticLambda3);
        }

        @Override // com.android.wm.shell.sysui.ShellInterface
        public void onOverviewShown(int i) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SYSUI_EVENTS_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_SYSUI_EVENTS, 6520620483838361030L, 1L, Long.valueOf(i));
            }
            ShellExecutor shellExecutor = ShellController.this.mMainExecutor;
            ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda3 shellController$ShellInterfaceImpl$$ExternalSyntheticLambda3 = new ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda3(1);
            shellController$ShellInterfaceImpl$$ExternalSyntheticLambda3.f$0 = this;
            shellController$ShellInterfaceImpl$$ExternalSyntheticLambda3.f$1 = i;
            VarHandle.storeStoreFence();
            shellExecutor.execute(shellController$ShellInterfaceImpl$$ExternalSyntheticLambda3);
        }

        @Override // com.android.wm.shell.sysui.ShellInterface
        public void onUserChanged(int i, Context context) {
            ShellExecutor shellExecutor = ShellController.this.mMainExecutor;
            ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda6 shellController$ShellInterfaceImpl$$ExternalSyntheticLambda6 = new ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda6();
            shellController$ShellInterfaceImpl$$ExternalSyntheticLambda6.f$0 = this;
            shellController$ShellInterfaceImpl$$ExternalSyntheticLambda6.f$1 = i;
            shellController$ShellInterfaceImpl$$ExternalSyntheticLambda6.f$2 = context;
            VarHandle.storeStoreFence();
            shellExecutor.execute(shellController$ShellInterfaceImpl$$ExternalSyntheticLambda6);
        }

        @Override // com.android.wm.shell.sysui.ShellInterface
        public void onUserProfilesChanged(List<UserInfo> list) {
            ShellExecutor shellExecutor = ShellController.this.mMainExecutor;
            ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda2 shellController$ShellInterfaceImpl$$ExternalSyntheticLambda2 = new ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda2(1);
            shellController$ShellInterfaceImpl$$ExternalSyntheticLambda2.f$0 = this;
            shellController$ShellInterfaceImpl$$ExternalSyntheticLambda2.f$1 = list;
            VarHandle.storeStoreFence();
            shellExecutor.execute(shellController$ShellInterfaceImpl$$ExternalSyntheticLambda2);
        }

        @Override // com.android.wm.shell.sysui.ShellInterface
        public void removeDisplayImeChangeListener(DisplayImeChangeListener displayImeChangeListener) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SYSUI_EVENTS_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_SYSUI_EVENTS, -2668668723248677927L, 0L, null);
            }
            ShellController.this.mDisplayImeChangeListeners.remove(displayImeChangeListener);
        }

        public /* synthetic */ ShellInterfaceImpl(ShellController shellController, int i) {
            this();
        }
    }
}
