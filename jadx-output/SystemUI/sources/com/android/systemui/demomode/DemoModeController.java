package com.android.systemui.demomode;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.UserHandle;
import android.util.Log;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.statusbar.policy.CallbackController;
import com.android.systemui.util.Assert;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DemoModeController implements CallbackController, Dumpable {
    public static final Companion Companion = new Companion();
    public static final String DEMO_MODE_ALLOWED = "sysui_demo_allowed";
    public static final String DEMO_MODE_ON = "sysui_tuner_demo_on";
    private final BroadcastDispatcher broadcastDispatcher;
    private final DemoModeController$broadcastReceiver$1 broadcastReceiver;
    private final Context context;
    private final DumpManager dumpManager;
    private final GlobalSettings globalSettings;
    public boolean initialized;
    public boolean isInDemoMode;
    private final Map<String, List<DemoMode>> receiverMap;
    private final List<DemoMode> receivers = new ArrayList();
    private final DemoModeController$tracker$1 tracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.demomode.DemoModeController$demoFlowForCommand$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $command;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation continuation) {
            super(2, continuation);
            this.$command = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = DemoModeController.this.new AnonymousClass1(this.$command, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str = this.$command;
                DemoModeController$demoFlowForCommand$1$callback$1 demoModeController$demoFlowForCommand$1$callback$1 = new DemoModeController$demoFlowForCommand$1$callback$1();
                demoModeController$demoFlowForCommand$1$callback$1.$command = str;
                demoModeController$demoFlowForCommand$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
                VarHandle.storeStoreFence();
                DemoModeController.this.addCallback((DemoMode) demoModeController$demoFlowForCommand$1$callback$1);
                DemoModeController demoModeController = DemoModeController.this;
                DemoModeController$demoFlowForCommand$1$$ExternalSyntheticLambda0 demoModeController$demoFlowForCommand$1$$ExternalSyntheticLambda0 = new DemoModeController$demoFlowForCommand$1$$ExternalSyntheticLambda0();
                demoModeController$demoFlowForCommand$1$$ExternalSyntheticLambda0.f$0 = demoModeController;
                demoModeController$demoFlowForCommand$1$$ExternalSyntheticLambda0.f$1 = demoModeController$demoFlowForCommand$1$callback$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(demoModeController$demoFlowForCommand$1$callback$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, demoModeController$demoFlowForCommand$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [com.android.systemui.demomode.DemoModeController$broadcastReceiver$1] */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.android.systemui.demomode.DemoModeController$tracker$1] */
    public DemoModeController(Context context, DumpManager dumpManager, GlobalSettings globalSettings, BroadcastDispatcher broadcastDispatcher) {
        this.context = context;
        this.dumpManager = dumpManager;
        this.globalSettings = globalSettings;
        this.broadcastDispatcher = broadcastDispatcher;
        setGlobal(0, DEMO_MODE_ON);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<String> list = DemoMode.COMMANDS;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (String str : list) {
            str.getClass();
            arrayList.add((List) linkedHashMap.put(str, new ArrayList()));
        }
        this.receiverMap = linkedHashMap;
        final Context context2 = this.context;
        final GlobalSettings globalSettings2 = this.globalSettings;
        this.tracker = new DemoModeAvailabilityTracker(context2, globalSettings2) { // from class: com.android.systemui.demomode.DemoModeController$tracker$1
            @Override // com.android.systemui.demomode.DemoModeAvailabilityTracker
            public final void onDemoModeAvailabilityChanged() {
                this.this$0.setIsDemoModeAllowed(this.isDemoModeAvailable);
            }

            @Override // com.android.systemui.demomode.DemoModeAvailabilityTracker
            public final void onDemoModeFinished() {
                DemoModeController demoModeController = this.this$0;
                if (demoModeController.isInDemoMode != this.isInDemoMode) {
                    demoModeController.exitDemoMode$1();
                }
            }

            @Override // com.android.systemui.demomode.DemoModeAvailabilityTracker
            public final void onDemoModeStarted() {
                DemoModeController demoModeController = this.this$0;
                if (demoModeController.isInDemoMode != this.isInDemoMode) {
                    demoModeController.enterDemoMode();
                }
            }
        };
        this.broadcastReceiver = new BroadcastReceiver() { // from class: com.android.systemui.demomode.DemoModeController$broadcastReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context3, Intent intent) {
                Bundle extras;
                if ("com.android.systemui.demo".equals(intent.getAction()) && (extras = intent.getExtras()) != null) {
                    String lowerCase = StringsKt__StringsKt.trim(extras.getString("command", "")).toString().toLowerCase(Locale.ROOT);
                    if (lowerCase.length() == 0) {
                        return;
                    }
                    try {
                        this.this$0.dispatchDemoCommand(lowerCase, extras);
                    } catch (Throwable th) {
                        Log.w("DemoModeController", "Error running demo command, intent=" + intent + " " + th);
                    }
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setIsDemoModeAllowed(boolean z) {
        if (!this.isInDemoMode || z) {
            return;
        }
        setGlobal(0, DEMO_MODE_ON);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public void addCallback(DemoMode demoMode) {
        List<String> listDemoCommands = demoMode.demoCommands();
        listDemoCommands.getClass();
        for (String str : listDemoCommands) {
            if (!this.receiverMap.containsKey(str)) {
                Path$$ExternalSyntheticBUOutline0.m$1(Bundler$$ExternalSyntheticOutline0.m("Command (", str, ") not recognized. See DemoMode.java for valid commands"));
                return;
            } else {
                List<DemoMode> list = this.receiverMap.get(str);
                list.getClass();
                list.add(demoMode);
            }
        }
        synchronized (this) {
            this.receivers.add(demoMode);
        }
        if (this.isInDemoMode) {
            demoMode.onDemoModeStarted();
        }
    }

    public final Flow demoFlowForCommand(String str) {
        return FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(str, null));
    }

    public final void dispatchDemoCommand(String str, Bundle bundle) {
        Assert.isMainThread();
        if (this.tracker.isDemoModeAvailable) {
            if (Intrinsics.areEqual(str, "enter")) {
                enterDemoMode();
            } else if (Intrinsics.areEqual(str, "exit")) {
                exitDemoMode$1();
            } else if (!this.isInDemoMode) {
                enterDemoMode();
            }
            List<DemoMode> list = this.receiverMap.get(str);
            list.getClass();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((DemoMode) it.next()).dispatchDemoCommand(str, bundle);
            }
        }
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        List list;
        printWriter.println("DemoModeController state -");
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "  isInDemoMode=", this.isInDemoMode);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "  isDemoModeAllowed=", this.tracker.isDemoModeAvailable);
        synchronized (this) {
            list = CollectionsKt___CollectionsKt.toList(this.receivers);
        }
        List list2 = list;
        final int i = 0;
        printWriter.println("  receivers=[" + CollectionsKt___CollectionsKt.joinToString$default(list2, ", ", null, null, new Function1() { // from class: com.android.systemui.demomode.DemoModeController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                DemoMode demoMode = (DemoMode) obj;
                switch (i) {
                    case 0:
                        if (!demoMode.getClass().isAnonymousClass()) {
                            break;
                        } else {
                            break;
                        }
                    default:
                        if (!demoMode.getClass().isAnonymousClass()) {
                            break;
                        } else {
                            break;
                        }
                }
                return demoMode.getClass().getSimpleName();
            }
        }, 30) + "]");
        printWriter.println("  receiverMap= [");
        Iterator<T> it = this.receiverMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            List list3 = (List) entry.getValue();
            final int i2 = 1;
            printWriter.println(CarZone$$ExternalSyntheticOutline0.m("    ", str, " : [", CollectionsKt___CollectionsKt.joinToString$default(list3, ", ", null, null, new Function1() { // from class: com.android.systemui.demomode.DemoModeController$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    DemoMode demoMode = (DemoMode) obj;
                    switch (i2) {
                        case 0:
                            if (!demoMode.getClass().isAnonymousClass()) {
                                break;
                            } else {
                                break;
                            }
                        default:
                            if (!demoMode.getClass().isAnonymousClass()) {
                                break;
                            } else {
                                break;
                            }
                    }
                    return demoMode.getClass().getSimpleName();
                }
            }, 30), "]"));
        }
        printWriter.println(" ]");
    }

    public final void enterDemoMode() {
        List list;
        this.isInDemoMode = true;
        Assert.isMainThread();
        synchronized (this) {
            list = CollectionsKt___CollectionsKt.toList(this.receivers);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((DemoModeCommandReceiver) it.next()).onDemoModeStarted();
        }
    }

    public final void exitDemoMode$1() {
        List list;
        this.isInDemoMode = false;
        Assert.isMainThread();
        synchronized (this) {
            list = CollectionsKt___CollectionsKt.toList(this.receivers);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((DemoModeCommandReceiver) it.next()).onDemoModeFinished();
        }
    }

    public final void initialize$1() {
        if (this.initialized) {
            Path$$ExternalSyntheticBUOutline0.m$1("Already initialized");
            return;
        }
        this.initialized = true;
        this.dumpManager.registerNormalDumpable("DemoModeController", this);
        startTracking();
        this.isInDemoMode = this.tracker.isInDemoMode;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.android.systemui.demo");
        BroadcastDispatcher.registerReceiver$default(this.broadcastDispatcher, this.broadcastReceiver, intentFilter, null, UserHandle.ALL, 0, 20);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public void removeCallback(DemoMode demoMode) {
        synchronized (this) {
            try {
                Iterator it = demoMode.demoCommands().iterator();
                while (it.hasNext()) {
                    List<DemoMode> list = this.receiverMap.get((String) it.next());
                    list.getClass();
                    list.remove(demoMode);
                }
                this.receivers.remove(demoMode);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void setAvailable(boolean z) {
    }

    public final void setGlobal(int i, String str) {
        this.globalSettings.putInt(str, i);
    }

    public final void setInDemoMode(boolean z) {
        this.isInDemoMode = z;
    }
}
