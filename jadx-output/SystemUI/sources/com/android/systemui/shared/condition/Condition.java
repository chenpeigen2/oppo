package com.android.systemui.shared.condition;

import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SpreadBuilder;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class Condition {
    public static final Companion Companion = new Companion();
    private Boolean _isConditionMet;
    private final CoroutineScope _scope;
    private final List<WeakReference<Callback>> callbacks;
    private Job currentJob;
    public final boolean isOverridingCondition;
    private final String mTag;
    public boolean started;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Callback {
        void onConditionChanged(Condition condition);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shared.condition.Condition$addCallback$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return Condition.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Condition condition = Condition.this;
                this.label = 1;
                if (condition.start(this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.shared.condition.Condition$observe$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    public final class C16031 implements LifecycleEventObserver {
        public /* synthetic */ Callback $listener;
        public /* synthetic */ Condition this$0;

        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            Callback callback = this.$listener;
            Condition condition = this.this$0;
            if (event == Lifecycle.Event.ON_RESUME) {
                condition.addCallback(callback);
            } else if (event == Lifecycle.Event.ON_PAUSE) {
                condition.removeCallback(callback);
            }
        }
    }

    public Condition(CoroutineScope coroutineScope, Boolean bool, boolean z) {
        this._scope = coroutineScope;
        this._isConditionMet = bool;
        this.isOverridingCondition = z;
        this.mTag = getClass().getSimpleName();
        this.callbacks = new ArrayList();
    }

    public final void addCallback(Callback callback) {
        if (Log.isLoggable(this.mTag, 3)) {
            Log.d(this.mTag, "adding callback");
        }
        this.callbacks.add(new WeakReference<>(callback));
        if (this.started) {
            callback.onConditionChanged(this);
        } else {
            this.currentJob = BuildersKt.launch$default(this._scope, null, null, new AnonymousClass1(null), 3);
            this.started = true;
        }
    }

    public final Condition and(Collection<? extends Condition> collection) {
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(this);
        spreadBuilder.addSpread(collection.toArray(new Condition[0]));
        return new CombinedCondition(this._scope, CollectionsKt__CollectionsKt.listOf(spreadBuilder.list.toArray(new Condition[spreadBuilder.list.size()])), 0);
    }

    public final void clearCondition() {
        if (this._isConditionMet == null) {
            return;
        }
        if (Log.isLoggable(this.mTag, 3)) {
            Log.d(this.mTag, "clearing condition");
        }
        this._isConditionMet = null;
        sendUpdate();
    }

    public abstract int getStartStrategy();

    public final String getState() {
        return !isConditionSet() ? "Invalid" : isConditionMet() ? "True" : "False";
    }

    public final String getTag() {
        String str = this.mTag;
        return this.isOverridingCondition ? Bundler$$ExternalSyntheticOutline0.m(str, "[OVRD]") : str;
    }

    public final boolean isConditionMet() {
        return Boolean.TRUE.equals(this._isConditionMet);
    }

    public final boolean isConditionSet() {
        return this._isConditionMet != null;
    }

    public final Callback observe(Lifecycle lifecycle, Callback callback) {
        C16031 c16031 = new C16031();
        c16031.this$0 = this;
        c16031.$listener = callback;
        VarHandle.storeStoreFence();
        lifecycle.addObserver(c16031);
        return callback;
    }

    public final Condition or(Collection<? extends Condition> collection) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this);
        arrayList.addAll(collection);
        return new CombinedCondition(this._scope, arrayList, 1);
    }

    public final void removeCallback(Callback callback) {
        if (Log.isLoggable(this.mTag, 3)) {
            Log.d(this.mTag, "removing callback");
        }
        Iterator<WeakReference<Callback>> it = this.callbacks.iterator();
        while (it.hasNext()) {
            Callback callback2 = it.next().get();
            if (callback2 == null || callback2 == callback) {
                it.remove();
            }
        }
        if (this.callbacks.isEmpty() && this.started) {
            stop();
            Job job = this.currentJob;
            if (job != null) {
                Job.Key key = Job.Key;
                job.cancel(null);
            }
            this.currentJob = null;
            this.started = false;
        }
    }

    public final void sendUpdate() {
        Iterator<WeakReference<Callback>> it = this.callbacks.iterator();
        while (it.hasNext()) {
            Callback callback = it.next().get();
            if (callback == null) {
                it.remove();
            } else {
                callback.onConditionChanged(this);
            }
        }
    }

    public abstract Object start(Continuation continuation);

    public abstract void stop();

    public final void updateCondition(boolean z) {
        Boolean bool = this._isConditionMet;
        if (bool == null || !bool.equals(Boolean.valueOf(z))) {
            if (Log.isLoggable(this.mTag, 3)) {
                BluetoothUtils$$ExternalSyntheticOutline0.m("updating condition to ", this.mTag, z);
            }
            this._isConditionMet = Boolean.valueOf(z);
            sendUpdate();
        }
    }

    public final Callback observe(LifecycleOwner lifecycleOwner, Callback callback) {
        return observe(lifecycleOwner.getLifecycle(), callback);
    }

    public final Condition or(Condition... conditionArr) {
        return or(CollectionsKt__CollectionsKt.listOf(Arrays.copyOf(conditionArr, conditionArr.length)));
    }

    public Condition(CoroutineScope coroutineScope, Boolean bool) {
        this(coroutineScope, bool, 4);
    }

    public Condition(CoroutineScope coroutineScope) {
        this(coroutineScope, (Boolean) null, 6);
    }

    public /* synthetic */ Condition(CoroutineScope coroutineScope, Boolean bool, int i) {
        this(coroutineScope, (i & 2) != 0 ? Boolean.FALSE : bool, false);
    }

    public final Condition and(Condition... conditionArr) {
        return and(CollectionsKt__CollectionsKt.listOf(Arrays.copyOf(conditionArr, conditionArr.length)));
    }
}
