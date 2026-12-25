package com.android.systemui.statusbar.notification.row;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.statusbar.notification.collection.coordinator.BundleCoordinator;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AsyncRowInflater {
    private final String TAG = "AsyncRowInflater";
    private final CoroutineScope applicationScope;
    private final CoroutineDispatcher inflationCoroutineDispatcher;
    private final CoroutineDispatcher mainCoroutineDispatcher;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnInflateFinishedListener {
        void onInflateFinished(View view, int i, ViewGroup viewGroup);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.AsyncRowInflater$inflate$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ BasicRowInflater $inflater;
        final /* synthetic */ OnInflateFinishedListener $listener;
        final /* synthetic */ ViewGroup $parent;
        final /* synthetic */ int $resId;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.notification.row.AsyncRowInflater$inflate$1$1, reason: invalid class name and collision with other inner class name */
        final class C04721 extends SuspendLambda implements Function2 {
            final /* synthetic */ BasicRowInflater $inflater;
            final /* synthetic */ OnInflateFinishedListener $listener;
            final /* synthetic */ ViewGroup $parent;
            final /* synthetic */ int $resId;
            final /* synthetic */ View $view;
            int label;
            final /* synthetic */ AsyncRowInflater this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04721(View view, BasicRowInflater basicRowInflater, int i, ViewGroup viewGroup, AsyncRowInflater asyncRowInflater, OnInflateFinishedListener onInflateFinishedListener, Continuation continuation) {
                super(2, continuation);
                this.$view = view;
                this.$inflater = basicRowInflater;
                this.$resId = i;
                this.$parent = viewGroup;
                this.this$0 = asyncRowInflater;
                this.$listener = onInflateFinishedListener;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C04721(this.$view, this.$inflater, this.$resId, this.$parent, this.this$0, this.$listener, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04721) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                View viewInflate = this.$view;
                if (viewInflate == null) {
                    viewInflate = this.$inflater.inflate(this.$resId, this.$parent, false);
                }
                BundleCoordinator.Companion companion = BundleCoordinator.Companion;
                String tag = this.this$0.getTAG();
                AsyncRowInflater$inflate$1$1$$ExternalSyntheticLambda0 asyncRowInflater$inflate$1$1$$ExternalSyntheticLambda0 = new AsyncRowInflater$inflate$1$1$$ExternalSyntheticLambda0();
                asyncRowInflater$inflate$1$1$$ExternalSyntheticLambda0.f$0 = viewInflate;
                VarHandle.storeStoreFence();
                companion.debugBundleLog(tag, asyncRowInflater$inflate$1$1$$ExternalSyntheticLambda0);
                OnInflateFinishedListener onInflateFinishedListener = this.$listener;
                viewInflate.getClass();
                onInflateFinishedListener.onInflateFinished(viewInflate, this.$resId, this.$parent);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BasicRowInflater basicRowInflater, int i, ViewGroup viewGroup, OnInflateFinishedListener onInflateFinishedListener, Continuation continuation) {
            super(2, continuation);
            this.$inflater = basicRowInflater;
            this.$resId = i;
            this.$parent = viewGroup;
            this.$listener = onInflateFinishedListener;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AsyncRowInflater.this.new AnonymousClass1(this.$inflater, this.$resId, this.$parent, this.$listener, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            View viewInflate = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    BundleCoordinator.Companion companion = BundleCoordinator.Companion;
                    String tag = AsyncRowInflater.this.getTAG();
                    int i2 = this.$resId;
                    ViewGroup viewGroup = this.$parent;
                    AsyncRowInflater$inflate$1$$ExternalSyntheticLambda0 asyncRowInflater$inflate$1$$ExternalSyntheticLambda0 = new AsyncRowInflater$inflate$1$$ExternalSyntheticLambda0();
                    asyncRowInflater$inflate$1$$ExternalSyntheticLambda0.f$0 = i2;
                    asyncRowInflater$inflate$1$$ExternalSyntheticLambda0.f$1 = viewGroup;
                    VarHandle.storeStoreFence();
                    companion.debugBundleLog(tag, asyncRowInflater$inflate$1$$ExternalSyntheticLambda0);
                    viewInflate = this.$inflater.inflate(this.$resId, this.$parent, false);
                } catch (RuntimeException e) {
                    Log.w(AsyncRowInflater.this.getTAG(), "Failed to inflate resource in the background! Retrying on the UI thread", e);
                }
                View view = viewInflate;
                CoroutineDispatcher coroutineDispatcher = AsyncRowInflater.this.mainCoroutineDispatcher;
                C04721 c04721 = new C04721(view, this.$inflater, this.$resId, this.$parent, AsyncRowInflater.this, this.$listener, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(view);
                this.L$1 = SpillingKt.nullOutSpilledVariable("AsyncRowInflater-ui");
                this.L$2 = SpillingKt.nullOutSpilledVariable(coroutineDispatcher);
                this.L$3 = SpillingKt.nullOutSpilledVariable(c04721);
                this.L$4 = SpillingKt.nullOutSpilledVariable(coroutineDispatcher);
                this.L$5 = SpillingKt.nullOutSpilledVariable(c04721);
                this.I$0 = 0;
                this.I$1 = 0;
                this.I$2 = 0;
                this.I$3 = 0;
                this.label = 1;
                if (BuildersKt.withContext(coroutineDispatcher, c04721, this) == coroutine_suspended) {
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

    public AsyncRowInflater(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2) {
        this.applicationScope = coroutineScope;
        this.mainCoroutineDispatcher = coroutineDispatcher;
        this.inflationCoroutineDispatcher = coroutineDispatcher2;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final Job inflate(Context context, LayoutInflater.Factory2 factory2, int i, ViewGroup viewGroup, OnInflateFinishedListener onInflateFinishedListener) {
        BasicRowInflater basicRowInflater = new BasicRowInflater(context);
        basicRowInflater.setFactory2(factory2);
        return CoroutineTracingKt.launchTraced$default(this.applicationScope, "AsyncRowInflater-bg", this.inflationCoroutineDispatcher, null, new AnonymousClass1(basicRowInflater, i, viewGroup, onInflateFinishedListener, null), 4);
    }
}
