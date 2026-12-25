package com.android.wm.shell.windowdecor.viewholder;

import android.util.Log;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.CaptionState;
import com.android.wm.shell.desktopmode.WindowDecorCaptionRepository;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.annotations.ExternalThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AppHandleNotifier {
    private final CoroutineScope mainScope;
    private final ShellExecutor shellExecutor;
    private final WindowDecorCaptionRepository windowDecorCaptionRepository;
    private final String TAG = ShellProtoLogGroup.WM_SHELL_APP_HANDLES.getTag();
    private final Map<AppHandlePositionCallback, Executor> listeners = new LinkedHashMap();
    private Map<Integer, AppHandleIdentifier> currentHandles = new LinkedHashMap();
    private final AppHandlesImpl appHandleImpl = new AppHandlesImpl();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.windowdecor.viewholder.AppHandleNotifier$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AppHandleNotifier.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow captionStateFlow = AppHandleNotifier.this.windowDecorCaptionRepository.getCaptionStateFlow();
                final AppHandleNotifier appHandleNotifier = AppHandleNotifier.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.android.wm.shell.windowdecor.viewholder.AppHandleNotifier.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(CaptionState captionState, Continuation continuation) {
                        if (captionState instanceof CaptionState.NoCaption) {
                            appHandleNotifier.removeHandle(((CaptionState.NoCaption) captionState).getTaskId());
                        } else if (captionState instanceof CaptionState.AppHeader) {
                            appHandleNotifier.removeHandle(((CaptionState.AppHeader) captionState).getRunningTaskInfo().taskId);
                        } else if (captionState instanceof CaptionState.AppHandle) {
                            appHandleNotifier.addHandle(((CaptionState.AppHandle) captionState).getAppHandleIdentifier());
                        } else {
                            if (!(captionState instanceof CaptionState.FullscreenHeader)) {
                                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                                return null;
                            }
                            appHandleNotifier.removeHandle(((CaptionState.FullscreenHeader) captionState).getRunningTaskInfo().taskId);
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (captionStateFlow.collect(flowCollector, this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @ExternalThread
    final class AppHandlesImpl implements AppHandles {
        public AppHandlesImpl() {
        }

        @Override // com.android.wm.shell.windowdecor.viewholder.AppHandles
        public void addListener(final Executor executor, final AppHandlePositionCallback appHandlePositionCallback) {
            ShellExecutor shellExecutor = AppHandleNotifier.this.shellExecutor;
            final AppHandleNotifier appHandleNotifier = AppHandleNotifier.this;
            shellExecutor.execute(new Runnable() { // from class: com.android.wm.shell.windowdecor.viewholder.AppHandleNotifier$AppHandlesImpl$addListener$1
                @Override // java.lang.Runnable
                public final void run() {
                    appHandleNotifier.addListener(executor, appHandlePositionCallback);
                }
            });
        }

        @Override // com.android.wm.shell.windowdecor.viewholder.AppHandles
        public void removeListener(final AppHandlePositionCallback appHandlePositionCallback) {
            ShellExecutor shellExecutor = AppHandleNotifier.this.shellExecutor;
            final AppHandleNotifier appHandleNotifier = AppHandleNotifier.this;
            shellExecutor.execute(new Runnable() { // from class: com.android.wm.shell.windowdecor.viewholder.AppHandleNotifier$AppHandlesImpl$removeListener$1
                @Override // java.lang.Runnable
                public final void run() {
                    appHandleNotifier.removeListener(appHandlePositionCallback);
                }
            });
        }
    }

    public AppHandleNotifier(ShellExecutor shellExecutor, WindowDecorCaptionRepository windowDecorCaptionRepository, @ShellMainThread CoroutineScope coroutineScope) {
        this.shellExecutor = shellExecutor;
        this.windowDecorCaptionRepository = windowDecorCaptionRepository;
        this.mainScope = coroutineScope;
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addHandle(AppHandleIdentifier appHandleIdentifier) {
        int taskId = appHandleIdentifier.getTaskId();
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_APP_HANDLES, "Requesting add/update handle for taskId:%d", new Object[]{Integer.valueOf(taskId)});
        AppHandleIdentifier appHandleIdentifier2 = this.currentHandles.get(Integer.valueOf(taskId));
        if (appHandleIdentifier2 == null || !appHandleIdentifier2.equals(appHandleIdentifier)) {
            this.currentHandles.put(Integer.valueOf(taskId), appHandleIdentifier);
            notifyListeners();
        }
    }

    private final void notifyListeners() {
        final Map map = MapsKt__MapsKt.toMap(this.currentHandles);
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_APP_HANDLES, "Notifying listeners of handle update", new Object[0]);
        for (Map.Entry<AppHandlePositionCallback, Executor> entry : this.listeners.entrySet()) {
            final AppHandlePositionCallback key = entry.getKey();
            Executor value = entry.getValue();
            try {
                value.execute(new Runnable() { // from class: com.android.wm.shell.windowdecor.viewholder.AppHandleNotifier$notifyListeners$1$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        key.onAppHandlesUpdated(map);
                    }
                });
            } catch (Exception e) {
                Log.e("AppHandleManagerImpl", "Failed to dispatch notification to callback on " + value, e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeHandle(int i) {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_APP_HANDLES, "Requesting remove handle for taskId:%d", new Object[]{Integer.valueOf(i)});
        if (this.currentHandles.remove(Integer.valueOf(i)) == null) {
            return;
        }
        notifyListeners();
    }

    public final void addListener(Executor executor, final AppHandlePositionCallback appHandlePositionCallback) {
        this.listeners.put(appHandlePositionCallback, executor);
        final Map map = MapsKt__MapsKt.toMap(this.currentHandles);
        try {
            executor.execute(new Runnable() { // from class: com.android.wm.shell.windowdecor.viewholder.AppHandleNotifier.addListener.1
                @Override // java.lang.Runnable
                public final void run() {
                    appHandlePositionCallback.onAppHandlesUpdated(map);
                }
            });
        } catch (Exception e) {
            Log.e(this.TAG, "Failed to execute initial notification for listener on " + executor, e);
        }
    }

    public final AppHandles asAppHandleImpl() {
        return this.appHandleImpl;
    }

    public final void removeListener(AppHandlePositionCallback appHandlePositionCallback) {
        this.listeners.remove(appHandlePositionCallback);
    }
}
