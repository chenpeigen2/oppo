package com.oplus.flashback.base;

import androidx.core.util.Pools$SynchronizedPool;
import com.oplus.flashback.model.data.FlashViewsImpl;
import com.oplus.flashback.utils.PerformanceTrace;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class Container {
    public boolean isClearingAllData;
    private final Pools$SynchronizedPool mConsumerPools;
    private final LinkedHashMap<Object, Object> mElements;
    private final Pools$SynchronizedPool mFunctionPools;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ForAllConsumerWrapper implements ToBooleanFunction {
        private Consumer<Object> consumer;

        @Override // com.oplus.flashback.base.ToBooleanFunction
        public final boolean apply(Object obj) {
            Consumer<Object> consumer = this.consumer;
            if (consumer == null) {
                return false;
            }
            consumer.accept(obj);
            return false;
        }

        public final void setConsumer(Consumer<Object> consumer) {
            this.consumer = consumer;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ForAllFunctionWrapper implements ToBooleanFunction {
        private Function<Object, Boolean> function;

        @Override // com.oplus.flashback.base.ToBooleanFunction
        public final boolean apply(Object obj) {
            Function<Object, Boolean> function = this.function;
            Boolean boolApply = function != null ? function.apply(obj) : null;
            if (boolApply == null) {
                return false;
            }
            return boolApply.booleanValue();
        }

        public final void setConsumer(Function<Object, Boolean> function) {
            this.function = function;
        }
    }

    public Container(LinkedHashMap<Object, Object> linkedHashMap, int i) {
        this.mElements = linkedHashMap;
        this.mConsumerPools = new Pools$SynchronizedPool(i);
        this.mFunctionPools = new Pools$SynchronizedPool(i);
    }

    public final void addElement(Object obj, FlashViewsImpl flashViewsImpl) {
        synchronized (this.mElements) {
            this.mElements.put(obj, flashViewsImpl);
        }
    }

    public final void forAllElements(Consumer<Object> consumer) {
        ForAllConsumerWrapper forAllConsumerWrapper = (ForAllConsumerWrapper) this.mConsumerPools.acquire();
        if (forAllConsumerWrapper == null) {
            forAllConsumerWrapper = new ForAllConsumerWrapper();
        }
        forAllConsumerWrapper.setConsumer(consumer);
        PerformanceTrace.begin();
        synchronized (this.mElements) {
            Iterator<Map.Entry<Object, Object>> it = this.mElements.entrySet().iterator();
            while (it.hasNext()) {
                forAllConsumerWrapper.apply(it.next().getValue());
            }
        }
        PerformanceTrace.end();
    }

    public final void forAllElementsWithRemove(Function<Object, Boolean> function) {
        ForAllFunctionWrapper forAllFunctionWrapper = (ForAllFunctionWrapper) this.mFunctionPools.acquire();
        if (forAllFunctionWrapper == null) {
            forAllFunctionWrapper = new ForAllFunctionWrapper();
        }
        forAllFunctionWrapper.setConsumer(function);
        this.isClearingAllData = true;
        PerformanceTrace.begin();
        synchronized (this.mElements) {
            Iterator<Object> it = this.mElements.values().iterator();
            while (it.hasNext()) {
                if (forAllFunctionWrapper.apply(it.next())) {
                    it.remove();
                }
            }
        }
        this.isClearingAllData = false;
        PerformanceTrace.end();
    }

    public final Object getElement(Object obj) {
        Object obj2;
        synchronized (this.mElements) {
            obj2 = this.mElements.get(obj);
        }
        return obj2;
    }

    public final int getSize() {
        int size;
        synchronized (this.mElements) {
            size = this.mElements.size();
        }
        return size;
    }

    public final Object removeElement(Object obj) {
        Object objRemove;
        synchronized (this.mElements) {
            objRemove = this.mElements.remove(obj);
        }
        return objRemove;
    }
}
