package com.android.systemui.shared.condition;

import android.util.ArraySet;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.shared.condition.Condition;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class Monitor {
    public final AnonymousClass1 mConditionCallback;
    public final HashMap mConditions;
    public final Executor mExecutor;
    public final TableLogBuffer mLogBuffer;
    public final Set mPreconditions;
    public final HashMap mSubscriptions;
    public final String mTag;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shared.condition.Monitor$1, reason: invalid class name */
    public final class AnonymousClass1 implements Condition.Callback {
        public /* synthetic */ Monitor this$0;

        @Override // com.android.systemui.shared.condition.Condition.Callback
        public final void onConditionChanged(Condition condition) {
            Executor executor = this.this$0.mExecutor;
            Monitor$$ExternalSyntheticLambda3 monitor$$ExternalSyntheticLambda3 = new Monitor$$ExternalSyntheticLambda3(1);
            monitor$$ExternalSyntheticLambda3.f$0 = this;
            monitor$$ExternalSyntheticLambda3.f$1 = condition;
            VarHandle.storeStoreFence();
            executor.execute(monitor$$ExternalSyntheticLambda3);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Callback {
        default ArrayList<Condition> getConditions() {
            return new ArrayList<>();
        }

        void onConditionsChanged(boolean z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Subscription {
        public Callback mCallback;
        public Set mConditions;
        public Subscription mNestedSubscription;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Token {
        }

        public Callback getCallback() {
            return this.mCallback;
        }

        public Set<Condition> getConditions() {
            return this.mConditions;
        }

        public Subscription getNestedSubscription() {
            return this.mNestedSubscription;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SubscriptionState {
        public boolean mActive;
        public Boolean mAllConditionsMet;
        public Subscription.Token mNestedSubscriptionToken;
        public Subscription mSubscription;

        private void setActive(boolean z) {
            if (this.mActive == z) {
                return;
            }
            this.mActive = z;
            this.mSubscription.getCallback();
        }

        public Set<Condition> getConditions() {
            return this.mSubscription.mConditions;
        }

        public final void onAdded() {
            setActive(true);
        }

        public final void onRemoved(Monitor monitor) {
            setActive(false);
            Subscription.Token token = this.mNestedSubscriptionToken;
            if (token == null) {
                return;
            }
            monitor.removeSubscription(token);
            this.mNestedSubscriptionToken = null;
        }

        public final void update(Monitor monitor) {
            Subscription.Token token;
            Evaluator evaluator = Evaluator.INSTANCE;
            Subscription subscription = this.mSubscription;
            Boolean boolEvaluate = evaluator.evaluate(subscription.mConditions, 0);
            boolean z = boolEvaluate == null || boolEvaluate.booleanValue();
            Boolean bool = this.mAllConditionsMet;
            if (bool == null || z != bool.booleanValue()) {
                this.mAllConditionsMet = Boolean.valueOf(z);
                Subscription nestedSubscription = subscription.getNestedSubscription();
                if (nestedSubscription == null) {
                    subscription.getCallback().onConditionsChanged(this.mAllConditionsMet.booleanValue());
                    return;
                }
                if (this.mAllConditionsMet.booleanValue() && this.mNestedSubscriptionToken == null) {
                    this.mNestedSubscriptionToken = monitor.addSubscription(nestedSubscription, null);
                } else {
                    if (this.mAllConditionsMet.booleanValue() || (token = this.mNestedSubscriptionToken) == null || token == null) {
                        return;
                    }
                    monitor.removeSubscription(token);
                    this.mNestedSubscriptionToken = null;
                }
            }
        }
    }

    public Monitor(Executor executor, Set set, TableLogBuffer tableLogBuffer) {
        this.mTag = getClass().getSimpleName();
        this.mConditions = new HashMap();
        this.mSubscriptions = new HashMap();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mConditionCallback = anonymousClass1;
        this.mExecutor = executor;
        this.mPreconditions = set;
        this.mLogBuffer = tableLogBuffer;
    }

    public final Subscription.Token addSubscription(Subscription subscription, Set set) {
        if (set != null) {
            ArraySet arraySet = new ArraySet();
            arraySet.addAll(set);
            Subscription subscription2 = new Subscription();
            subscription2.mConditions = Collections.unmodifiableSet(arraySet);
            subscription2.mCallback = null;
            subscription2.mNestedSubscription = subscription;
            VarHandle.storeStoreFence();
            subscription = subscription2;
        }
        Subscription.Token token = new Subscription.Token();
        SubscriptionState subscriptionState = new SubscriptionState();
        subscriptionState.mSubscription = subscription;
        VarHandle.storeStoreFence();
        Executor executor = this.mExecutor;
        Monitor$$ExternalSyntheticLambda0 monitor$$ExternalSyntheticLambda0 = new Monitor$$ExternalSyntheticLambda0();
        monitor$$ExternalSyntheticLambda0.f$0 = this;
        monitor$$ExternalSyntheticLambda0.f$1 = token;
        monitor$$ExternalSyntheticLambda0.f$2 = subscriptionState;
        monitor$$ExternalSyntheticLambda0.f$3 = subscription;
        VarHandle.storeStoreFence();
        executor.execute(monitor$$ExternalSyntheticLambda0);
        return token;
    }

    public final void removeSubscription(Subscription.Token token) {
        Executor executor = this.mExecutor;
        Monitor$$ExternalSyntheticLambda3 monitor$$ExternalSyntheticLambda3 = new Monitor$$ExternalSyntheticLambda3(0);
        monitor$$ExternalSyntheticLambda3.f$0 = this;
        monitor$$ExternalSyntheticLambda3.f$1 = token;
        VarHandle.storeStoreFence();
        executor.execute(monitor$$ExternalSyntheticLambda3);
    }

    public Monitor(Executor executor) {
        this(executor, Collections.EMPTY_SET, null);
    }
}
