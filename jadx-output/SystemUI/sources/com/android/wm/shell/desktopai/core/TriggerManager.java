package com.android.wm.shell.desktopai.core;

import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.desktopai.api.ITriggerManager;
import com.android.wm.shell.desktopai.api.ITriggerSource;
import com.android.wm.shell.desktopai.api.TriggerEvent;
import com.android.wm.shell.desktopai.api.TriggerEventType;
import com.android.wm.shell.desktopai.api.config.TriggerStrategy;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.sysui.ShellInit;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TriggerManager implements ITriggerManager {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "TriggerManager";
    private final Map<TriggerEventType, List<Registration>> registry = new LinkedHashMap();
    private final List<ITriggerSource> sources;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class Registration {
        private final Function1 callback;
        private final TriggerStrategy strategy;

        public Registration(TriggerStrategy triggerStrategy, Function1 function1) {
            this.strategy = triggerStrategy;
            this.callback = function1;
        }

        public static /* synthetic */ Registration copy$default(Registration registration, TriggerStrategy triggerStrategy, Function1 function1, int i, Object obj) {
            if ((i & 1) != 0) {
                triggerStrategy = registration.strategy;
            }
            if ((i & 2) != 0) {
                function1 = registration.callback;
            }
            return registration.copy(triggerStrategy, function1);
        }

        public final TriggerStrategy component1() {
            return this.strategy;
        }

        public final Function1 component2() {
            return this.callback;
        }

        public final Registration copy(TriggerStrategy triggerStrategy, Function1 function1) {
            return new Registration(triggerStrategy, function1);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Registration)) {
                return false;
            }
            Registration registration = (Registration) obj;
            return Intrinsics.areEqual(this.strategy, registration.strategy) && Intrinsics.areEqual(this.callback, registration.callback);
        }

        public final Function1 getCallback() {
            return this.callback;
        }

        public final TriggerStrategy getStrategy() {
            return this.strategy;
        }

        public int hashCode() {
            return this.callback.hashCode() + (this.strategy.hashCode() * 31);
        }

        public String toString() {
            return "Registration(strategy=" + this.strategy + ", callback=" + this.callback + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TriggerManager(ShellInit shellInit, List<? extends ITriggerSource> list) {
        this.sources = list;
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.desktopai.core.TriggerManager.1
            private static final Unit run$lambda$1$lambda$0(TriggerManager triggerManager, TriggerEvent triggerEvent) {
                triggerManager.fireEvent(triggerEvent);
                return Unit.INSTANCE;
            }

            @Override // java.lang.Runnable
            public final void run() {
            }
        }, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fireEvent(TriggerEvent triggerEvent) {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_AI, "TriggerManager: Processing event: %s", new Object[]{triggerEvent});
        List<Registration> list = this.registry.get(triggerEvent.getType());
        if (list == null) {
            return;
        }
        for (Registration registration : list) {
            if (registration.getStrategy().matches(triggerEvent)) {
                registration.getCallback().invoke(triggerEvent);
            }
        }
    }

    private final TriggerEventType getEventTypeForStrategy(TriggerStrategy triggerStrategy) {
        if (triggerStrategy instanceof TriggerStrategy.SystemEvent) {
            return TriggerEventType.SYSTEM;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    @Override // com.android.wm.shell.desktopai.api.ITriggerManager
    public void registerTrigger(TriggerStrategy triggerStrategy, Function1 function1) {
        TriggerEventType eventTypeForStrategy = getEventTypeForStrategy(triggerStrategy);
        Map<TriggerEventType, List<Registration>> map = this.registry;
        List<Registration> arrayList = map.get(eventTypeForStrategy);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            map.put(eventTypeForStrategy, arrayList);
        }
        arrayList.add(new Registration(triggerStrategy, function1));
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_AI, "TriggerManager: Registered strategy: %s", new Object[]{triggerStrategy});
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
