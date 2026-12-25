package com.android.wm.shell.compatui.api.events;

import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.dagger.WMSingleton;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.annotations.ShellBackgroundThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes7.dex */
public final class CompatUIEventService {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "CompatUIEventService";
    private final ShellExecutor backgroundExecutor;
    private final Map<Class<?>, Object> consumerMap = new ConcurrentHashMap();
    private final ShellExecutor mainExecutor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CompatUIExecutionContext.values().length];
            try {
                iArr[CompatUIExecutionContext.MAIN_THREAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CompatUIExecutionContext.BACKGROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public CompatUIEventService(@ShellMainThread ShellExecutor shellExecutor, @ShellBackgroundThread ShellExecutor shellExecutor2) {
        this.mainExecutor = shellExecutor;
        this.backgroundExecutor = shellExecutor2;
    }

    private final ShellExecutor getExecutor(CompatUIExecutionContext compatUIExecutionContext) {
        int i = WhenMappings.$EnumSwitchMapping$0[compatUIExecutionContext.ordinal()];
        if (i == 1) {
            return this.mainExecutor;
        }
        if (i == 2) {
            return this.backgroundExecutor;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public final <E extends CompatUIBaseEvent, R> void postEvent(final E e, final Function1 function1) {
        final Object obj = this.consumerMap.get(e.getClass());
        if (obj == null) {
            ProtoLog.v(ShellProtoLogGroup.WM_SHELL_COMPAT_UI, "CompatUIEventService: No consumer for event: %s", new Object[]{e.getClass().getSimpleName()});
        } else if (!(obj instanceof CompatUICallbackEventConsumer)) {
            ProtoLog.v(ShellProtoLogGroup.WM_SHELL_COMPAT_UI, "CompatUIEventService: Registered consumer for %s does not support callbacks.", new Object[]{e.getClass().getSimpleName()});
        } else {
            getExecutor(((CompatUICallbackEventConsumer) obj).getCompatUIExecutionContext()).execute(new Runnable() { // from class: com.android.wm.shell.compatui.api.events.CompatUIEventService$postEvent$runnable$2
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        final Object objProcess = ((CompatUICallbackEventConsumer) obj).process(e);
                        ShellExecutor shellExecutor = this.mainExecutor;
                        final Function1 function12 = function1;
                        shellExecutor.execute(new Runnable() { // from class: com.android.wm.shell.compatui.api.events.CompatUIEventService$postEvent$runnable$2.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                function12.invoke(objProcess);
                            }
                        });
                    } catch (Exception e2) {
                        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_COMPAT_UI, "CompatUIEventService: Error processing callback event: %s %s", new Object[]{e.getClass().getSimpleName(), e2});
                    }
                }
            });
        }
    }

    public final <E extends CompatUIBaseEvent> void subscribe(Class<E> cls, CompatUIEventConsumer<E> compatUIEventConsumer) {
        this.consumerMap.put(cls, compatUIEventConsumer);
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_COMPAT_UI, "CompatUIEventService: Subscribed void consumer for event: %s", new Object[]{cls.getSimpleName()});
    }

    public final void unsubscribe(Class<? extends CompatUIBaseEvent> cls) {
        if (this.consumerMap.remove(cls) != null) {
            ProtoLog.v(ShellProtoLogGroup.WM_SHELL_COMPAT_UI, "CompatUIEventService: Unsubscribed consumer for event: %s", new Object[]{cls.getSimpleName()});
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final <E extends CompatUIBaseEvent, R> void subscribe(Class<E> cls, CompatUICallbackEventConsumer<E, R> compatUICallbackEventConsumer) {
        this.consumerMap.put(cls, compatUICallbackEventConsumer);
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_COMPAT_UI, "CompatUIEventService: Subscribed callback consumer for event: %s", new Object[]{cls.getSimpleName()});
    }

    public final <E extends CompatUIBaseEvent> void postEvent(final E e) {
        Object obj = this.consumerMap.get(e.getClass());
        final ExecutionContextOwner executionContextOwner = obj instanceof ExecutionContextOwner ? (ExecutionContextOwner) obj : null;
        if (executionContextOwner == null) {
            ProtoLog.v(ShellProtoLogGroup.WM_SHELL_COMPAT_UI, "CompatUIEventService: No consumer for event: %s", new Object[]{e.getClass().getSimpleName()});
        } else {
            getExecutor(executionContextOwner.getCompatUIExecutionContext()).execute(new Runnable() { // from class: com.android.wm.shell.compatui.api.events.CompatUIEventService$postEvent$runnable$1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        ExecutionContextOwner executionContextOwner2 = executionContextOwner;
                        if (executionContextOwner2 instanceof CompatUIEventConsumer) {
                            ((CompatUIEventConsumer) executionContextOwner2).process(e);
                        } else if (executionContextOwner2 instanceof CompatUICallbackEventConsumer) {
                            ((CompatUICallbackEventConsumer) executionContextOwner2).process(e);
                        }
                    } catch (Exception e2) {
                        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_COMPAT_UI, "CompatUIEventService: Error processing event: %s %s", new Object[]{e.getClass().getSimpleName(), e2});
                    }
                }
            });
        }
    }
}
