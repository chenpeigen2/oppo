package com.android.systemui.communal.widgets;

import android.appwidget.AppWidgetHost;
import android.content.Context;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelper;
import com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelperImpl;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalAppWidgetHost extends AppWidgetHost {
    public static final Companion Companion = new Companion();
    private static final String TAG = "CommunalAppWidgetHost";
    private final MutableSharedFlow _appWidgetIdToRemove;
    private final SharedFlow appWidgetIdToRemove;
    private final CoroutineScope backgroundScope;
    private final Logger logger;
    private final Set<Observer> observers;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Observer {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.widgets.CommunalAppWidgetHost$deleteAppWidgetId$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $appWidgetId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, Continuation continuation) {
            super(2, continuation);
            this.$appWidgetId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalAppWidgetHost.this.new AnonymousClass1(this.$appWidgetId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Set set = CommunalAppWidgetHost.this.observers;
            CommunalAppWidgetHost communalAppWidgetHost = CommunalAppWidgetHost.this;
            int i = this.$appWidgetId;
            synchronized (set) {
                Iterator it = communalAppWidgetHost.observers.iterator();
                while (it.hasNext()) {
                    ((CommunalWidgetHost) ((Observer) it.next())).onDeleteAppWidgetId(i);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.widgets.CommunalAppWidgetHost$onAppWidgetRemoved$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C12911 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $appWidgetId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12911(int i, Continuation continuation) {
            super(2, continuation);
            this.$appWidgetId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalAppWidgetHost.this.new C12911(this.$appWidgetId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12911) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Logger logger = CommunalAppWidgetHost.this.logger;
                CommunalAppWidgetHost$onAppWidgetRemoved$1$$ExternalSyntheticLambda0 communalAppWidgetHost$onAppWidgetRemoved$1$$ExternalSyntheticLambda0 = new CommunalAppWidgetHost$onAppWidgetRemoved$1$$ExternalSyntheticLambda0();
                int i2 = this.$appWidgetId;
                LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, communalAppWidgetHost$onAppWidgetRemoved$1$$ExternalSyntheticLambda0, null);
                logMessageObtain.setInt1(i2);
                logger.getBuffer().commit(logMessageObtain);
                MutableSharedFlow mutableSharedFlow = CommunalAppWidgetHost.this._appWidgetIdToRemove;
                Integer numBoxInt = Boxing.boxInt(this.$appWidgetId);
                this.label = 1;
                if (mutableSharedFlow.emit(numBoxInt, this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.widgets.CommunalAppWidgetHost$startListening$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C12921 extends SuspendLambda implements Function2 {
        int label;

        public C12921(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalAppWidgetHost.this.new C12921(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12921) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Set set = CommunalAppWidgetHost.this.observers;
            CommunalAppWidgetHost communalAppWidgetHost = CommunalAppWidgetHost.this;
            synchronized (set) {
                Iterator it = communalAppWidgetHost.observers.iterator();
                while (it.hasNext()) {
                    ((CommunalWidgetHost) ((Observer) it.next())).refreshProviders();
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.widgets.CommunalAppWidgetHost$stopListening$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C12931 extends SuspendLambda implements Function2 {
        int label;

        public C12931(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalAppWidgetHost.this.new C12931(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12931) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            CommunalAppWidgetHost.super.stopListening();
            Set set = CommunalAppWidgetHost.this.observers;
            CommunalAppWidgetHost communalAppWidgetHost = CommunalAppWidgetHost.this;
            synchronized (set) {
                Iterator it = communalAppWidgetHost.observers.iterator();
                while (it.hasNext()) {
                    ((CommunalWidgetHost) ((Observer) it.next())).onHostStopListening();
                }
            }
            return Unit.INSTANCE;
        }
    }

    public CommunalAppWidgetHost(Context context, CoroutineScope coroutineScope, int i, LogBuffer logBuffer, GlanceableHubMultiUserHelper glanceableHubMultiUserHelper) {
        super(context, i);
        this.backgroundScope = coroutineScope;
        ((GlanceableHubMultiUserHelperImpl) glanceableHubMultiUserHelper).assertNotInHeadlessSystemUser();
        this.logger = new Logger(logBuffer, TAG);
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        this._appWidgetIdToRemove = mutableSharedFlowMutableSharedFlow$default;
        this.appWidgetIdToRemove = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
        this.observers = new LinkedHashSet();
    }

    public final void addObserver(Observer observer) {
        synchronized (this.observers) {
            this.observers.add(observer);
        }
    }

    @Override // android.appwidget.AppWidgetHost
    public final int allocateAppWidgetId() {
        int iAllocateAppWidgetId = super.allocateAppWidgetId();
        CoroutineTracingKt.launchTraced$default(this.backgroundScope, null, null, null, new CommunalAppWidgetHost$allocateAppWidgetId$1$1(this, iAllocateAppWidgetId, null), 7);
        return iAllocateAppWidgetId;
    }

    @Override // android.appwidget.AppWidgetHost
    public final void deleteAppWidgetId(int i) {
        super.deleteAppWidgetId(i);
        CoroutineTracingKt.launchTraced$default(this.backgroundScope, null, null, null, new AnonymousClass1(i, null), 7);
    }

    public final SharedFlow getAppWidgetIdToRemove() {
        return this.appWidgetIdToRemove;
    }

    @Override // android.appwidget.AppWidgetHost
    public final void onAppWidgetRemoved(int i) {
        CoroutineTracingKt.launchTraced$default(this.backgroundScope, null, null, null, new C12911(i, null), 7);
    }

    public final void removeObserver(Observer observer) {
        synchronized (this.observers) {
            this.observers.remove(observer);
        }
    }

    @Override // android.appwidget.AppWidgetHost
    public final void startListening() {
        try {
            super.startListening();
        } catch (Exception e) {
            if (!ExceptionExtKt.isBinderSizeError(e)) {
                Status$$ExternalSyntheticBUOutline0.m(e);
                return;
            }
        }
        CoroutineTracingKt.launchTraced$default(this.backgroundScope, null, null, null, new C12921(null), 7);
    }

    @Override // android.appwidget.AppWidgetHost
    public final void stopListening() {
        CoroutineTracingKt.launchTraced$default(this.backgroundScope, null, null, null, new C12931(null), 7);
    }
}
