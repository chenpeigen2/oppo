package com.android.systemui.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.os.Looper;
import android.os.Message;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.IndentingPrintWriter;
import android.util.PrintWriterPrinter;
import android.util.SparseArray;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.Dumpable;
import com.android.systemui.broadcast.logging.BroadcastDispatcherLogger;
import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.Deprecated;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class BroadcastDispatcher implements Dumpable {
    private final Executor broadcastExecutor;
    private final Looper broadcastLooper;
    private final Context context;
    private final DumpManager dumpManager;
    private final BroadcastDispatcher$handler$1 handler;
    private final BroadcastDispatcherLogger logger;
    private final Executor mainExecutor;
    private final SparseArray<UserBroadcastDispatcher> receiversByUser = new SparseArray<>(20);
    private final PendingRemovalStore removalPendingStore;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.broadcast.BroadcastDispatcher$broadcastFlow$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ IntentFilter $filter;
        final /* synthetic */ int $flags;
        final /* synthetic */ Function2 $map;
        final /* synthetic */ String $permission;
        final /* synthetic */ UserHandle $user;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(IntentFilter intentFilter, UserHandle userHandle, int i, String str, Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$filter = intentFilter;
            this.$user = userHandle;
            this.$flags = i;
            this.$permission = str;
            this.$map = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = BroadcastDispatcher.this.new AnonymousClass1(this.$filter, this.$user, this.$flags, this.$permission, this.$map, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v0, types: [android.content.BroadcastReceiver, com.android.systemui.broadcast.BroadcastDispatcher$broadcastFlow$1$receiver$1, java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final Function2 function2 = this.$map;
                ?? r5 = new BroadcastReceiver() { // from class: com.android.systemui.broadcast.BroadcastDispatcher$broadcastFlow$1$receiver$1
                    @Override // android.content.BroadcastReceiver
                    public final void onReceive(Context context, Intent intent) {
                        ChannelExt.INSTANCE.trySendWithFailureLogging(producerScope, function2.invoke(intent, this), "BroadcastDispatcher", "updated state");
                    }
                };
                BroadcastDispatcher broadcastDispatcher = BroadcastDispatcher.this;
                broadcastDispatcher.registerReceiver(r5, this.$filter, broadcastDispatcher.broadcastExecutor, this.$user, this.$flags, this.$permission);
                BroadcastDispatcher broadcastDispatcher2 = BroadcastDispatcher.this;
                BroadcastDispatcher$broadcastFlow$1$$ExternalSyntheticLambda0 broadcastDispatcher$broadcastFlow$1$$ExternalSyntheticLambda0 = new BroadcastDispatcher$broadcastFlow$1$$ExternalSyntheticLambda0();
                broadcastDispatcher$broadcastFlow$1$$ExternalSyntheticLambda0.f$0 = broadcastDispatcher2;
                broadcastDispatcher$broadcastFlow$1$$ExternalSyntheticLambda0.f$1 = r5;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(r5);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, broadcastDispatcher$broadcastFlow$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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

    /* JADX WARN: Type inference failed for: r1v2, types: [com.android.systemui.broadcast.BroadcastDispatcher$handler$1] */
    public BroadcastDispatcher(Context context, Executor executor, final Looper looper, Executor executor2, DumpManager dumpManager, BroadcastDispatcherLogger broadcastDispatcherLogger, UserTracker userTracker, PendingRemovalStore pendingRemovalStore) {
        this.context = context;
        this.mainExecutor = executor;
        this.broadcastLooper = looper;
        this.broadcastExecutor = executor2;
        this.dumpManager = dumpManager;
        this.logger = broadcastDispatcherLogger;
        this.userTracker = userTracker;
        this.removalPendingStore = pendingRemovalStore;
        this.handler = new Handler(looper) { // from class: com.android.systemui.broadcast.BroadcastDispatcher$handler$1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                int i = message.what;
                BroadcastDispatcher broadcastDispatcher = this.this$0;
                if (i == 0) {
                    ReceiverData receiverData = (ReceiverData) message.obj;
                    int i2 = message.arg1;
                    int userId = receiverData.getUser().getIdentifier() == -2 ? broadcastDispatcher.userTracker.getUserId() : receiverData.getUser().getIdentifier();
                    if (userId < -1) {
                        Path$$ExternalSyntheticBUOutline0.m$1(ActionsConstraints$$ExternalSyntheticOutline0.m(userId, "Attempting to register receiver for invalid user {", "}"));
                        return;
                    }
                    UserBroadcastDispatcher userBroadcastDispatcher = (UserBroadcastDispatcher) broadcastDispatcher.receiversByUser.get(userId, broadcastDispatcher.createUBRForUser(userId));
                    broadcastDispatcher.receiversByUser.put(userId, userBroadcastDispatcher);
                    userBroadcastDispatcher.registerReceiver(receiverData, i2);
                    return;
                }
                if (i == 1) {
                    int size = broadcastDispatcher.receiversByUser.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        ((UserBroadcastDispatcher) broadcastDispatcher.receiversByUser.valueAt(i3)).unregisterReceiver((BroadcastReceiver) message.obj);
                    }
                    broadcastDispatcher.removalPendingStore.clearPendingRemoval((BroadcastReceiver) message.obj, -1);
                    return;
                }
                if (i != 2) {
                    super.handleMessage(message);
                    return;
                }
                int userId2 = message.arg1;
                if (userId2 == -2) {
                    userId2 = broadcastDispatcher.userTracker.getUserId();
                }
                UserBroadcastDispatcher userBroadcastDispatcher2 = (UserBroadcastDispatcher) broadcastDispatcher.receiversByUser.get(userId2);
                if (userBroadcastDispatcher2 != null) {
                    userBroadcastDispatcher2.unregisterReceiver((BroadcastReceiver) message.obj);
                }
                broadcastDispatcher.removalPendingStore.clearPendingRemoval((BroadcastReceiver) message.obj, userId2);
            }
        };
    }

    public static /* synthetic */ Flow broadcastFlow$default(BroadcastDispatcher broadcastDispatcher, IntentFilter intentFilter, UserHandle userHandle, int i, Function2 function2, int i2) {
        if ((i2 & 2) != 0) {
            userHandle = null;
        }
        UserHandle userHandle2 = userHandle;
        if ((i2 & 4) != 0) {
            i = 2;
        }
        return broadcastDispatcher.broadcastFlow(intentFilter, userHandle2, i, null, function2);
    }

    public static /* synthetic */ void registerReceiver$default(BroadcastDispatcher broadcastDispatcher, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, Executor executor, UserHandle userHandle, int i, int i2) {
        if ((i2 & 4) != 0) {
            executor = null;
        }
        if ((i2 & 8) != 0) {
            userHandle = null;
        }
        if ((i2 & 16) != 0) {
            i = 2;
        }
        broadcastDispatcher.registerReceiver(broadcastReceiver, intentFilter, executor, userHandle, i, (i2 & 32) == 0 ? "android.permission.DUMP" : null);
    }

    public static /* synthetic */ void registerReceiverWithHandler$default(BroadcastDispatcher broadcastDispatcher, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, Handler handler, UserHandle userHandle, int i, int i2) {
        if ((i2 & 8) != 0) {
            userHandle = broadcastDispatcher.context.getUser();
        }
        UserHandle userHandle2 = userHandle;
        if ((i2 & 16) != 0) {
            i = 2;
        }
        broadcastDispatcher.registerReceiverWithHandler(broadcastReceiver, intentFilter, handler, userHandle2, i, (i2 & 32) != 0 ? null : "oplus.permission.OPLUS_COMPONENT_SAFE");
    }

    public final <T> Flow broadcastFlow(IntentFilter intentFilter, UserHandle userHandle, int i, String str, Function2 function2) {
        return FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(intentFilter, userHandle, i, str, function2, null));
    }

    @VisibleForTesting
    public UserBroadcastDispatcher createUBRForUser(int i) {
        return new UserBroadcastDispatcher(this.context, i, this.broadcastLooper, this.broadcastExecutor, this.logger, this.removalPendingStore);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("Broadcast dispatcher:");
        PrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter, "  ");
        indentingPrintWriter.increaseIndent();
        int size = this.receiversByUser.size();
        for (int i = 0; i < size; i++) {
            indentingPrintWriter.println("User " + this.receiversByUser.keyAt(i));
            this.receiversByUser.valueAt(i).dump(indentingPrintWriter, strArr);
        }
        indentingPrintWriter.println("Pending removal:");
        this.removalPendingStore.dump(indentingPrintWriter, strArr);
        indentingPrintWriter.decreaseIndent();
        printWriter.println("BroadcastDispatcher looper: @ " + System.currentTimeMillis());
        this.broadcastLooper.dump(new PrintWriterPrinter(printWriter), "  ");
    }

    public final void initialize$1() {
        this.dumpManager.registerDumpable(this);
    }

    public void registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, Executor executor, UserHandle userHandle, int i, String str) {
        StringBuilder sb = new StringBuilder();
        if (intentFilter.countActions() == 0) {
            sb.append("Filter must contain at least one action. ");
        }
        if (intentFilter.countDataPaths() != 0) {
            sb.append("Filter cannot contain DataPaths. ");
        }
        if (intentFilter.countDataTypes() != 0) {
            sb.append("Filter cannot contain DataTypes. ");
        }
        if (!TextUtils.isEmpty(sb)) {
            throw new IllegalArgumentException(sb.toString());
        }
        if (executor == null) {
            executor = this.mainExecutor;
        }
        Executor executor2 = executor;
        if (userHandle == null) {
            userHandle = this.context.getUser();
        }
        obtainMessage(0, i, 0, new ReceiverData(broadcastReceiver, intentFilter, executor2, userHandle, str)).sendToTarget();
    }

    @Deprecated
    public final void registerReceiverWithHandler(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, Handler handler) {
        registerReceiverWithHandler$default(this, broadcastReceiver, intentFilter, handler, null, 0, 56);
    }

    public void unregisterReceiver(BroadcastReceiver broadcastReceiver) {
        this.removalPendingStore.tagForRemoval(broadcastReceiver, -1);
        obtainMessage(1, broadcastReceiver).sendToTarget();
    }

    public void unregisterReceiverForUser(BroadcastReceiver broadcastReceiver, UserHandle userHandle) {
        this.removalPendingStore.tagForRemoval(broadcastReceiver, userHandle.getIdentifier());
        obtainMessage(2, userHandle.getIdentifier(), 0, broadcastReceiver).sendToTarget();
    }

    @Deprecated
    public final void registerReceiverWithHandler(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, Handler handler, UserHandle userHandle) {
        registerReceiverWithHandler$default(this, broadcastReceiver, intentFilter, handler, userHandle, 0, 48);
    }

    @Deprecated
    public final void registerReceiverWithHandler(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, Handler handler, UserHandle userHandle, int i) {
        registerReceiverWithHandler$default(this, broadcastReceiver, intentFilter, handler, userHandle, i, 32);
    }

    @Deprecated
    public void registerReceiverWithHandler(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, Handler handler, UserHandle userHandle, int i, String str) {
        registerReceiver(broadcastReceiver, intentFilter, new HandlerExecutor(handler), userHandle, i, str);
    }

    public final Flow broadcastFlow(IntentFilter intentFilter, UserHandle userHandle) {
        return broadcastFlow$default(this, intentFilter, userHandle, 0, (String) null, 12);
    }

    public final Flow broadcastFlow(IntentFilter intentFilter, UserHandle userHandle, int i) {
        return broadcastFlow$default(this, intentFilter, userHandle, i, (String) null, 8);
    }

    public final <T> Flow broadcastFlow(IntentFilter intentFilter, UserHandle userHandle, int i, Function2 function2) {
        return broadcastFlow$default(this, intentFilter, userHandle, i, function2, 8);
    }

    public final <T> Flow broadcastFlow(IntentFilter intentFilter, UserHandle userHandle, Function2 function2) {
        return broadcastFlow$default(this, intentFilter, userHandle, 0, function2, 12);
    }

    public static /* synthetic */ Flow broadcastFlow$default(BroadcastDispatcher broadcastDispatcher, IntentFilter intentFilter, UserHandle userHandle, int i, String str, int i2) {
        if ((i2 & 2) != 0) {
            userHandle = null;
        }
        if ((i2 & 4) != 0) {
            i = 2;
        }
        if ((i2 & 8) != 0) {
            str = null;
        }
        return broadcastDispatcher.broadcastFlow(intentFilter, userHandle, i, str);
    }

    public final <T> Flow broadcastFlow(IntentFilter intentFilter, Function2 function2) {
        return broadcastFlow$default(this, intentFilter, (UserHandle) null, 0, function2, 14);
    }

    public final Flow broadcastFlow(IntentFilter intentFilter) {
        return broadcastFlow$default(this, intentFilter, (UserHandle) null, 0, (String) null, 14);
    }

    public final Flow broadcastFlow(IntentFilter intentFilter, UserHandle userHandle, int i, String str) {
        return broadcastFlow(intentFilter, userHandle, i, str, new BroadcastDispatcher$$ExternalSyntheticLambda0());
    }

    public final void registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, Executor executor) {
        registerReceiver$default(this, broadcastReceiver, intentFilter, executor, null, 0, 56);
    }

    public final void registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, Executor executor, UserHandle userHandle) {
        registerReceiver$default(this, broadcastReceiver, intentFilter, executor, userHandle, 0, 48);
    }

    public final void registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, Executor executor, UserHandle userHandle, int i) {
        registerReceiver$default(this, broadcastReceiver, intentFilter, executor, userHandle, i, 32);
    }

    public final void registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        registerReceiver$default(this, broadcastReceiver, intentFilter, null, null, 0, 60);
    }
}
