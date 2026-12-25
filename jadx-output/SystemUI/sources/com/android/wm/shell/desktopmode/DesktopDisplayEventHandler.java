package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.IBinder;
import android.os.Trace;
import android.os.UserManager;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.view.Display;
import android.view.SurfaceControl;
import android.window.DesktopExperienceFlags;
import android.window.DisplayAreaInfo;
import android.window.TransitionInfo;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.app.tracing.TraceUtilsKt;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.data.DesktopDisplay;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializer;
import com.android.wm.shell.desktopmode.desktopfirst.DesktopDisplayModeController;
import com.android.wm.shell.desktopmode.desktopfirst.DesktopFirstUtilsKt;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.desktopmode.multidesks.DesksTransitionObserver;
import com.android.wm.shell.desktopmode.multidesks.OnDeskRemovedListener;
import com.android.wm.shell.desktopmode.multidesks.PreserveDisplayRequestHandler;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.KeyguardChangeListener;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.sysui.UserChangeListener;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopDisplayEventHandler implements DisplayController.OnDisplaysChangedListener, OnDeskRemovedListener, PreserveDisplayRequestHandler, Transitions.TransitionObserver, KeyguardChangeListener {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "DesktopDisplayEventHandler";
    private final Set<Integer> boundsChangedByDisplayId;
    private final DesksOrganizer desksOrganizer;
    private final DesksTransitionObserver desksTransitionObserver;
    private final DesktopDisplayModeController desktopDisplayModeController;
    private final DesktopRepositoryInitializer desktopRepositoryInitializer;
    private final DesktopState desktopState;
    private final DesktopTasksController desktopTasksController;
    private final DesktopUserRepositories desktopUserRepositories;
    private final Map<Integer, Configuration> displayConfigById;
    private final DisplayController displayController;
    private final KeyguardManager keyguardManager;
    private final CoroutineScope mainScope;
    private final Map<Integer, DisplayLayout> oldDpiLayoutByDisplayId;
    private final OnDisplayAreaChangeListener onDisplayAreaChangeListener;
    private final RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer;
    private final ShellController shellController;
    private final Set<Integer> stableBoundsChangedByDisplayId;
    private final Transitions transitions;
    private final Map<Integer, String> uniqueIdByDisplayId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class OnDisplayAreaChangeListener implements RootTaskDisplayAreaOrganizer.RootTaskDisplayAreaListener {
        private final Function1 onDisplayAreaChanged;

        public OnDisplayAreaChangeListener(Function1 function1) {
            this.onDisplayAreaChanged = function1;
        }

        @Override // com.android.wm.shell.RootTaskDisplayAreaOrganizer.RootTaskDisplayAreaListener
        public void onDisplayAreaAppeared(DisplayAreaInfo displayAreaInfo) {
            this.onDisplayAreaChanged.invoke(Integer.valueOf(displayAreaInfo.displayId));
        }

        @Override // com.android.wm.shell.RootTaskDisplayAreaOrganizer.RootTaskDisplayAreaListener
        public void onDisplayAreaInfoChanged(DisplayAreaInfo displayAreaInfo) {
            this.onDisplayAreaChanged.invoke(Integer.valueOf(displayAreaInfo.displayId));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.DesktopDisplayEventHandler$createDefaultDesksIfNeeded$1, reason: invalid class name and case insensitive filesystem */
    final class C18001 extends SuspendLambda implements Function2 {
        final /* synthetic */ Collection<Integer> $displayIds;
        final /* synthetic */ Integer $userId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18001(Integer num, Collection<Integer> collection, Continuation continuation) {
            super(2, continuation);
            this.$userId = num;
            this.$displayIds = collection;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C18001 c18001 = DesktopDisplayEventHandler.this.new C18001(this.$userId, this.$displayIds, continuation);
            c18001.L$0 = obj;
            return c18001;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C18001) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow stateFlowIsInitialized = DesktopDisplayEventHandler.this.desktopRepositoryInitializer.isInitialized();
                final Integer num = this.$userId;
                final DesktopDisplayEventHandler desktopDisplayEventHandler = DesktopDisplayEventHandler.this;
                final Collection<Integer> collection = this.$displayIds;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.android.wm.shell.desktopmode.DesktopDisplayEventHandler.createDefaultDesksIfNeeded.1.1
                    public final Object emit(boolean z, Continuation continuation) {
                        DesktopRepository current;
                        if (!z) {
                            return Unit.INSTANCE;
                        }
                        Integer num2 = num;
                        if (num2 == null || (current = desktopDisplayEventHandler.desktopUserRepositories.getProfile(num2.intValue())) == null) {
                            current = desktopDisplayEventHandler.desktopUserRepositories.getCurrent();
                        }
                        if (!desktopDisplayEventHandler.isUserDesktopEligible(current.getUserId())) {
                            desktopDisplayEventHandler.logW("createDefaultDesksIfNeeded ignoring attempt for ineligible user", new Object[0]);
                            CoroutineScopeKt.cancel(coroutineScope, null);
                            return Unit.INSTANCE;
                        }
                        Iterator<Integer> it = collection.iterator();
                        while (it.hasNext()) {
                            int iIntValue = it.next().intValue();
                            if (desktopDisplayEventHandler.shouldCreateOrWarmUpDesk(iIntValue, current)) {
                                boolean zIsDisplayDesktopFirst = DesktopFirstUtilsKt.isDisplayDesktopFirst(desktopDisplayEventHandler.rootTaskDisplayAreaOrganizer, iIntValue);
                                DesktopDisplayEventHandler desktopDisplayEventHandler2 = desktopDisplayEventHandler;
                                if (zIsDisplayDesktopFirst) {
                                    desktopDisplayEventHandler2.logV("Display %d is desktop-first and needs a default desk", Boxing.boxInt(iIntValue));
                                    DesktopTasksController.createDesk$default(desktopDisplayEventHandler.desktopTasksController, iIntValue, current.getUserId(), false, DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_ACTIVATION_IN_DESKTOP_FIRST_DISPLAYS.isTrue(), DesktopModeEventLogger.Companion.EnterReason.DISPLAY_CONNECT, null, 32, null);
                                } else {
                                    desktopDisplayEventHandler2.logV("Display %d is touch-first and needs to warm up a desk", Boxing.boxInt(iIntValue));
                                    desktopDisplayEventHandler.desksOrganizer.warmUpDefaultDesk(iIntValue, current.getUserId());
                                }
                            }
                        }
                        CoroutineScopeKt.cancel(coroutineScope, null);
                        return Unit.INSTANCE;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), continuation);
                    }
                };
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.label = 1;
                if (stateFlowIsInitialized.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    public DesktopDisplayEventHandler(ShellInit shellInit, CoroutineScope coroutineScope, ShellController shellController, DisplayController displayController, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DesksOrganizer desksOrganizer, DesktopRepositoryInitializer desktopRepositoryInitializer, DesktopUserRepositories desktopUserRepositories, DesktopTasksController desktopTasksController, DesktopDisplayModeController desktopDisplayModeController, DesksTransitionObserver desksTransitionObserver, DesktopState desktopState, Transitions transitions, KeyguardManager keyguardManager) {
        this.mainScope = coroutineScope;
        this.shellController = shellController;
        this.displayController = displayController;
        this.rootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
        this.desksOrganizer = desksOrganizer;
        this.desktopRepositoryInitializer = desktopRepositoryInitializer;
        this.desktopUserRepositories = desktopUserRepositories;
        this.desktopTasksController = desktopTasksController;
        this.desktopDisplayModeController = desktopDisplayModeController;
        this.desksTransitionObserver = desksTransitionObserver;
        this.desktopState = desktopState;
        this.transitions = transitions;
        this.keyguardManager = keyguardManager;
        DesktopDisplayEventHandler$$ExternalSyntheticLambda0 desktopDisplayEventHandler$$ExternalSyntheticLambda0 = new DesktopDisplayEventHandler$$ExternalSyntheticLambda0(0);
        desktopDisplayEventHandler$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.onDisplayAreaChangeListener = new OnDisplayAreaChangeListener(desktopDisplayEventHandler$$ExternalSyntheticLambda0);
        this.uniqueIdByDisplayId = new LinkedHashMap();
        this.oldDpiLayoutByDisplayId = new LinkedHashMap();
        this.boundsChangedByDisplayId = new LinkedHashSet();
        this.stableBoundsChangedByDisplayId = new LinkedHashSet();
        this.displayConfigById = new LinkedHashMap();
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.desktopmode.DesktopDisplayEventHandler.1
            @Override // java.lang.Runnable
            public final void run() {
                DesktopDisplayEventHandler.this.onInit();
            }
        }, this);
    }

    private final void createDefaultDesksIfNeeded(Collection<Integer> collection, Integer num) {
        logV("createDefaultDesksIfNeeded displays=%s userId=%d", collection, num);
        if (num != null && !isUserDesktopEligible(num.intValue())) {
            logW("createDefaultDesksIfNeeded ignoring attempt for ineligible user", new Object[0]);
        } else if (collection.isEmpty()) {
            logW("createDefaultDesksIfNeeded ignoring attempt with empty displayIds", new Object[0]);
        } else {
            BuildersKt.launch$default(this.mainScope, null, null, new C18001(num, collection, null), 3);
        }
    }

    private final boolean displayResolutionChanged(DisplayLayout displayLayout, DisplayLayout displayLayout2) {
        return (displayLayout.width() == displayLayout2.width() && displayLayout.height() == displayLayout2.height()) ? false : true;
    }

    private final boolean dpiChangedAndInsetsReadyForDisplay(int i) {
        return this.oldDpiLayoutByDisplayId.containsKey(Integer.valueOf(i)) && this.stableBoundsChangedByDisplayId.contains(Integer.valueOf(i));
    }

    private final void handlePotentialDeskDisplayChange(int i) {
        if (this.desktopState.isDesktopModeSupportedOnDisplay(i)) {
            logV("handlePotentialDeskDisplayChange: displayId=%d has become desktop eligible", Integer.valueOf(i));
            reconnectOrCreateDefaultDesk$default(this, i, null, 2, null);
        }
    }

    private final boolean handlePotentialReconnect(int i, Integer num) {
        String uniqueId;
        if (this.keyguardManager.isKeyguardLocked()) {
            logV("handlePotentialReconnect: Keyguard locked; aborting.", new Object[0]);
            return false;
        }
        if (i == 0) {
            logV("handlePotentialReconnect: default display; aborting.", new Object[0]);
            return false;
        }
        Display display = this.displayController.getDisplay(i);
        if (display == null || (uniqueId = display.getUniqueId()) == null) {
            logV("handlePotentialReconnect: display(%d) uniqueId not found; aborting.", Integer.valueOf(i));
            return false;
        }
        this.uniqueIdByDisplayId.put(Integer.valueOf(i), uniqueId);
        DesktopUserRepositories desktopUserRepositories = this.desktopUserRepositories;
        DesktopRepository profile = num != null ? desktopUserRepositories.getProfile(num.intValue()) : desktopUserRepositories.getCurrent();
        if (!DesktopExperienceFlags.ENABLE_DISPLAY_RECONNECT_INTERACTION.isTrue()) {
            logV("handlePotentialReconnect: Reconnect not supported; aborting.", new Object[0]);
            return false;
        }
        DesktopDisplay desktopDisplayRemovePreservedDisplay = profile.removePreservedDisplay(uniqueId);
        if (desktopDisplayRemovePreservedDisplay == null) {
            logV("handlePotentialReconnect: No preserved display found for uniqueDisplayId=%s; aborting.", uniqueId);
            return false;
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) profile.getPreservedTasks(desktopDisplayRemovePreservedDisplay));
        int i2 = 1;
        if (!this.desktopState.isDesktopModeSupportedOnDisplay(0)) {
            List<ActivityManager.RunningTaskInfo> excludedFromProjectedRestoreTasks = this.desktopTasksController.getExcludedFromProjectedRestoreTasks(0, profile.getUserId());
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(excludedFromProjectedRestoreTasks, 10));
            Iterator<T> it = excludedFromProjectedRestoreTasks.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((ActivityManager.RunningTaskInfo) it.next()).taskId));
            }
            DesktopDisplayEventHandler$$ExternalSyntheticLambda0 desktopDisplayEventHandler$$ExternalSyntheticLambda0 = new DesktopDisplayEventHandler$$ExternalSyntheticLambda0(i2);
            desktopDisplayEventHandler$$ExternalSyntheticLambda0.f$0 = arrayList;
            VarHandle.storeStoreFence();
            CollectionsKt__MutableCollectionsKt.removeAll(mutableList, (Function1) desktopDisplayEventHandler$$ExternalSyntheticLambda0);
        }
        if (mutableList.isEmpty()) {
            return false;
        }
        this.desktopDisplayModeController.updateExternalDisplayWindowingMode(i);
        this.desktopTasksController.restoreDisplay(i, desktopDisplayRemovePreservedDisplay, profile.getUserId());
        return true;
    }

    public static /* synthetic */ boolean handlePotentialReconnect$default(DesktopDisplayEventHandler desktopDisplayEventHandler, int i, Integer num, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            num = null;
        }
        return desktopDisplayEventHandler.handlePotentialReconnect(i, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean handlePotentialReconnect$lambda$9(List list, int i) {
        return list.contains(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isUserDesktopEligible(int i) {
        return (UserManager.isHeadlessSystemUserMode() && i == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logV(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.v(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logW(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.w(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDisplayAreaChangeListener$lambda$0(DesktopDisplayEventHandler desktopDisplayEventHandler, int i) {
        desktopDisplayEventHandler.logV("displayAreaChanged in displayId=%d", Integer.valueOf(i));
        reconnectOrCreateDefaultDesk$default(desktopDisplayEventHandler, i, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInit() {
        this.displayController.addDisplayWindowListener(this);
        this.desktopTasksController.setOnDeskRemovedListener(this);
        this.shellController.addUserChangeListener(new UserChangeListener() { // from class: com.android.wm.shell.desktopmode.DesktopDisplayEventHandler.onInit.1
            @Override // com.android.wm.shell.sysui.UserChangeListener
            public void onUserChanged(int i, Context context) {
                Set<Integer> set = ArraysKt___ArraysKt.toSet(DesktopDisplayEventHandler.this.rootTaskDisplayAreaOrganizer.getDisplayIds());
                DesktopDisplayEventHandler.this.logV("onUserChanged newUserId=%d displays=%s", Integer.valueOf(i), set);
                Iterator<Integer> it = set.iterator();
                while (it.hasNext()) {
                    DesktopDisplayEventHandler.this.reconnectOrCreateDefaultDesk(it.next().intValue(), Integer.valueOf(i));
                }
            }
        });
        if (DesktopExperienceFlags.ENABLE_DISPLAY_RECONNECT_INTERACTION.isTrue()) {
            this.desktopTasksController.setPreserveDisplayRequestHandler(this);
            this.shellController.addKeyguardChangeListener(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reconnectOrCreateDefaultDesk(int i, Integer num) {
        logV("reconnectOrCreateDefaultDesk displayId=%d, keyguardLocked=%b", Integer.valueOf(i), Boolean.valueOf(this.keyguardManager.isKeyguardLocked()));
        if (handlePotentialReconnect(i, num) || this.keyguardManager.isKeyguardLocked()) {
            return;
        }
        createDefaultDesksIfNeeded(CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(i)), num);
    }

    public static /* synthetic */ void reconnectOrCreateDefaultDesk$default(DesktopDisplayEventHandler desktopDisplayEventHandler, int i, Integer num, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            num = Integer.valueOf(desktopDisplayEventHandler.desktopUserRepositories.getCurrent().getUserId());
        }
        desktopDisplayEventHandler.reconnectOrCreateDefaultDesk(i, num);
    }

    private final void resizeTasksIfPreconditionsSatisfied(int i, Configuration configuration, boolean z) {
        if (configuration != null) {
            if (dpiChangedAndInsetsReadyForDisplay(i)) {
                this.desktopTasksController.onDisplayResolutionOrSizeChanging(i, configuration, this.oldDpiLayoutByDisplayId.get(Integer.valueOf(i)));
                this.oldDpiLayoutByDisplayId.remove(Integer.valueOf(i));
                this.stableBoundsChangedByDisplayId.remove(Integer.valueOf(i));
            } else if (resolutionChangedAndInsetsReadyForDisplay(i, z)) {
                this.desktopTasksController.onDisplayResolutionOrSizeChanging(i, configuration, this.oldDpiLayoutByDisplayId.get(Integer.valueOf(i)));
                this.transitions.unregisterObserver(this);
                this.oldDpiLayoutByDisplayId.remove(Integer.valueOf(i));
                this.boundsChangedByDisplayId.remove(Integer.valueOf(i));
            }
        }
    }

    public static /* synthetic */ void resizeTasksIfPreconditionsSatisfied$default(DesktopDisplayEventHandler desktopDisplayEventHandler, int i, Configuration configuration, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        desktopDisplayEventHandler.resizeTasksIfPreconditionsSatisfied(i, configuration, z);
    }

    private final boolean resolutionChangedAndInsetsReadyForDisplay(int i, boolean z) {
        return this.oldDpiLayoutByDisplayId.containsKey(Integer.valueOf(i)) && this.boundsChangedByDisplayId.contains(Integer.valueOf(i)) && z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldCreateOrWarmUpDesk(int i, DesktopRepository desktopRepository) {
        if (i == -1) {
            logV("shouldCreateOrWarmUpDesk skipping reason: invalid display", new Object[0]);
            return false;
        }
        if (!this.desktopState.isDesktopModeSupportedOnDisplay(i)) {
            logV("shouldCreateOrWarmUpDesk skipping displayId=%d reason: desktop ineligible", Integer.valueOf(i));
            return false;
        }
        if (desktopRepository.getNumberOfDesks(i) <= 0) {
            return true;
        }
        logV("shouldCreateOrWarmUpDesk skipping displayId=%d reason: has desk(s)", Integer.valueOf(i));
        return false;
    }

    private final boolean taskbarInsetsUpdated(Rect rect, Rect rect2) {
        return rect.bottom != rect2.bottom;
    }

    @Override // com.android.wm.shell.desktopmode.multidesks.OnDeskRemovedListener
    public void onDeskRemoved(int i, int i2, int i3, boolean z) {
        logV("onDeskRemoved deskId=%d displayId=%d userId=%d onlyDeskInDisplay=%b", Integer.valueOf(i2), Integer.valueOf(i), Integer.valueOf(i3), Boolean.valueOf(z));
        if (z) {
            createDefaultDesksIfNeeded(CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(i)), Integer.valueOf(i3));
        }
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onDesktopModeEligibleChanged(int i) {
        if (i == 0) {
            return;
        }
        if (DesktopExperienceFlags.ENABLE_DISPLAY_CONTENT_MODE_MANAGEMENT.isTrue()) {
            this.desktopDisplayModeController.updateExternalDisplayWindowingMode(i);
            this.desktopDisplayModeController.updateDefaultDisplayWindowingMode();
        }
        if (DesktopExperienceFlags.ENABLE_DISPLAY_DISCONNECT_INTERACTION.isTrue()) {
            handlePotentialDeskDisplayChange(i);
        }
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onDisplayAdded(int i) {
        Display display;
        String uniqueId;
        String strM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "DesktopDisplayEventHandler#onDisplayAdded: ");
        if (!Trace.isTagEnabled(32L)) {
            strM = null;
        }
        boolean z = strM != null;
        if (z) {
            TraceUtilsKt.beginSlice(32L, strM);
        }
        try {
            this.rootTaskDisplayAreaOrganizer.registerListener(i, this.onDisplayAreaChangeListener);
            if (i != 0) {
                this.desktopDisplayModeController.updateExternalDisplayWindowingMode(i);
            }
            this.desktopDisplayModeController.updateDefaultDisplayWindowingMode();
            if (DesktopExperienceFlags.ENABLE_DISPLAY_RECONNECT_INTERACTION.isTrue() && (display = this.displayController.getDisplay(i)) != null && (uniqueId = display.getUniqueId()) != null) {
                this.uniqueIdByDisplayId.put(Integer.valueOf(i), uniqueId);
            }
            if (z) {
                Trace.traceEnd(32L);
            }
        } catch (Throwable th) {
            if (z) {
                Trace.traceEnd(32L);
            }
            throw th;
        }
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onDisplayConfigurationChanged(int i, Configuration configuration, DisplayLayout displayLayout) {
        DisplayLayout displayLayout2 = this.displayController.getDisplayLayout(i);
        DisplayLayout displayLayout3 = this.oldDpiLayoutByDisplayId.get(Integer.valueOf(i));
        if (displayLayout3 != null) {
            displayLayout = displayLayout3;
        }
        if (displayLayout == null || displayLayout2 == null) {
            return;
        }
        if (configuration != null) {
            this.displayConfigById.put(Integer.valueOf(i), configuration);
        }
        if (displayLayout2.densityDpi() == displayLayout.densityDpi() && displayLayout2.width() == displayLayout.width() && displayLayout2.height() == displayLayout.height()) {
            return;
        }
        this.oldDpiLayoutByDisplayId.put(Integer.valueOf(i), displayLayout);
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        displayLayout.getStableBounds(rect);
        displayLayout2.getStableBounds(rect2);
        if (!rect.equals(rect2)) {
            if (displayResolutionChanged(displayLayout, displayLayout2)) {
                this.transitions.registerObserver(this);
                this.boundsChangedByDisplayId.add(Integer.valueOf(i));
            } else if (taskbarInsetsUpdated(rect, rect2)) {
                this.stableBoundsChangedByDisplayId.add(Integer.valueOf(i));
            }
        }
        resizeTasksIfPreconditionsSatisfied$default(this, i, configuration, false, 4, null);
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onDisplayRemoved(int i) {
        String strM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "DesktopDisplayEventHandler#onDisplayRemoved: ");
        if (!Trace.isTagEnabled(32L)) {
            strM = null;
        }
        boolean z = strM != null;
        if (z) {
            TraceUtilsKt.beginSlice(32L, strM);
        }
        try {
            this.rootTaskDisplayAreaOrganizer.unregisterListener(i, this.onDisplayAreaChangeListener);
            if (i != 0) {
                this.desktopDisplayModeController.updateDefaultDisplayWindowingMode();
            }
            this.uniqueIdByDisplayId.get(Integer.valueOf(i));
            this.uniqueIdByDisplayId.remove(Integer.valueOf(i));
            if (z) {
                Trace.traceEnd(32L);
            }
        } catch (Throwable th) {
            if (z) {
                Trace.traceEnd(32L);
            }
            throw th;
        }
    }

    @Override // com.android.wm.shell.sysui.KeyguardChangeListener
    public void onKeyguardVisibilityChanged(boolean z, boolean z2, boolean z3) {
        Map<String, Integer> allDisplaysByUniqueId;
        if (z || (allDisplaysByUniqueId = this.displayController.getAllDisplaysByUniqueId()) == null) {
            return;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry<String, Integer> entry : allDisplaysByUniqueId.entrySet()) {
            Integer value = entry.getValue();
            value.getClass();
            if (!handlePotentialReconnect$default(this, value.intValue(), null, 2, null)) {
                linkedHashSet.add(entry.getValue());
            }
        }
        logV("onKeyguardVisibilityChanged: defaultDeskDisplayIds=%s", linkedHashSet);
        createDefaultDesksIfNeeded(linkedHashSet, null);
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onStableInsetsChanging(int i, DisplayLayout displayLayout) {
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        DisplayLayout displayLayout2 = this.oldDpiLayoutByDisplayId.get(Integer.valueOf(i));
        if (displayLayout2 != null) {
            displayLayout = displayLayout2;
        }
        DisplayLayout displayLayout3 = this.displayController.getDisplayLayout(i);
        Configuration configuration = this.displayConfigById.get(Integer.valueOf(i));
        if (displayLayout == null || displayLayout3 == null) {
            return;
        }
        displayLayout.getStableBounds(rect);
        displayLayout3.getStableBounds(rect2);
        if (!rect.equals(rect2)) {
            if (displayResolutionChanged(displayLayout, displayLayout3)) {
                this.boundsChangedByDisplayId.add(Integer.valueOf(i));
            } else if (taskbarInsetsUpdated(rect, rect2)) {
                this.stableBoundsChangedByDisplayId.add(Integer.valueOf(i));
            }
        }
        resizeTasksIfPreconditionsSatisfied$default(this, i, configuration, false, 4, null);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        if (transitionInfo.getChanges().isEmpty()) {
            return;
        }
        int endDisplayId = ((TransitionInfo.Change) transitionInfo.getChanges().get(0)).getEndDisplayId();
        if (this.displayConfigById.containsKey(Integer.valueOf(endDisplayId))) {
            Configuration configuration = this.displayConfigById.get(Integer.valueOf(endDisplayId));
            if (transitionInfo.getType() == 6) {
                resizeTasksIfPreconditionsSatisfied(endDisplayId, configuration, true);
            }
        }
    }

    @Override // com.android.wm.shell.desktopmode.multidesks.PreserveDisplayRequestHandler
    public void requestPreserveDisplay(int i) {
        logV("requestPreserveDisplay displayId=%d", Integer.valueOf(i));
        String str = this.uniqueIdByDisplayId.get(Integer.valueOf(i));
        if (str == null) {
            return;
        }
        this.desktopUserRepositories.getCurrent().preserveDisplay(i, str);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
