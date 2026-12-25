package androidx.lifecycle;

import androidx.lifecycle.MediatorLiveData;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class Transformations$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ Ref$ObjectRef f$1;
    public /* synthetic */ MediatorLiveData f$2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [T, androidx.lifecycle.LiveData] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 function1 = this.f$0;
        Ref$ObjectRef ref$ObjectRef = this.f$1;
        MediatorLiveData mediatorLiveData = this.f$2;
        ?? r4 = (LiveData) function1.invoke(obj);
        T t = ref$ObjectRef.element;
        if (t != r4) {
            if (t != 0) {
                MediatorLiveData.Source source = (MediatorLiveData.Source) mediatorLiveData.mSources.remove((LiveData) t);
                if (source != null) {
                    source.mLiveData.removeObserver(source);
                }
            }
            ref$ObjectRef.element = r4;
            if (r4 != 0) {
                Transformations$$ExternalSyntheticLambda3 transformations$$ExternalSyntheticLambda3 = new Transformations$$ExternalSyntheticLambda3();
                transformations$$ExternalSyntheticLambda3.f$0 = mediatorLiveData;
                VarHandle.storeStoreFence();
                mediatorLiveData.addSource(r4, new Transformations$sam$androidx_lifecycle_Observer$0(transformations$$ExternalSyntheticLambda3));
            }
        }
        return Unit.INSTANCE;
    }
}
