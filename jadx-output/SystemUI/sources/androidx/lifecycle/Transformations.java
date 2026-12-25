package androidx.lifecycle;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class Transformations {
    public static final <X> LiveData distinctUntilChanged(LiveData liveData) {
        MediatorLiveData mediatorLiveData;
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        int i = 1;
        ref$BooleanRef.element = true;
        if (liveData.mData != LiveData.NOT_SET) {
            ref$BooleanRef.element = false;
            mediatorLiveData = new MediatorLiveData(liveData.getValue());
        } else {
            mediatorLiveData = new MediatorLiveData();
        }
        Transformations$$ExternalSyntheticLambda1 transformations$$ExternalSyntheticLambda1 = new Transformations$$ExternalSyntheticLambda1(i);
        transformations$$ExternalSyntheticLambda1.f$0 = mediatorLiveData;
        transformations$$ExternalSyntheticLambda1.f$1 = ref$BooleanRef;
        VarHandle.storeStoreFence();
        mediatorLiveData.addSource(liveData, new Transformations$sam$androidx_lifecycle_Observer$0(transformations$$ExternalSyntheticLambda1));
        return mediatorLiveData;
    }

    public static final <X, Y> LiveData map(LiveData liveData, Function1 function1) {
        MediatorLiveData mediatorLiveData = liveData.mData != LiveData.NOT_SET ? new MediatorLiveData(function1.invoke(liveData.getValue())) : new MediatorLiveData();
        Transformations$$ExternalSyntheticLambda1 transformations$$ExternalSyntheticLambda1 = new Transformations$$ExternalSyntheticLambda1(0);
        transformations$$ExternalSyntheticLambda1.f$0 = mediatorLiveData;
        transformations$$ExternalSyntheticLambda1.f$1 = function1;
        VarHandle.storeStoreFence();
        mediatorLiveData.addSource(liveData, new Transformations$sam$androidx_lifecycle_Observer$0(transformations$$ExternalSyntheticLambda1));
        return mediatorLiveData;
    }

    public static final <X, Y> LiveData switchMap(LiveData liveData, Function1 function1) {
        LiveData liveData2;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Object obj = liveData.mData;
        Object obj2 = LiveData.NOT_SET;
        MediatorLiveData mediatorLiveData = (obj == obj2 || (liveData2 = (LiveData) function1.invoke(liveData.getValue())) == null || liveData2.mData == obj2) ? new MediatorLiveData() : new MediatorLiveData(liveData2.getValue());
        Transformations$$ExternalSyntheticLambda0 transformations$$ExternalSyntheticLambda0 = new Transformations$$ExternalSyntheticLambda0();
        transformations$$ExternalSyntheticLambda0.f$0 = function1;
        transformations$$ExternalSyntheticLambda0.f$1 = ref$ObjectRef;
        transformations$$ExternalSyntheticLambda0.f$2 = mediatorLiveData;
        VarHandle.storeStoreFence();
        mediatorLiveData.addSource(liveData, new Transformations$sam$androidx_lifecycle_Observer$0(transformations$$ExternalSyntheticLambda0));
        return mediatorLiveData;
    }
}
