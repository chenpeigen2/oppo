package com.android.systemui.common.data.datastore;

import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKeys;
import androidx.datastore.preferences.core.PreferencesKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DataStoreWrapperImpl implements DataStoreWrapper {
    private final Flow data;
    private final DataStore dataStore;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.common.data.datastore.DataStoreWrapperImpl$edit$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1 $block;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = DataStoreWrapperImpl.this.new AnonymousClass2(this.$block, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((MutablePreferences) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Map mutableMap = MapsKt__MapsKt.toMutableMap(DataStoreWrapperImpl.access$toStringMap(DataStoreWrapperImpl.this, mutablePreferences));
            this.$block.invoke(mutableMap);
            mutablePreferences.clear();
            for (Map.Entry entry : mutableMap.entrySet()) {
                String str = (String) entry.getKey();
                mutablePreferences.set(PreferencesKeys.stringKey(str), (String) entry.getValue());
            }
            return Unit.INSTANCE;
        }
    }

    public DataStoreWrapperImpl(DataStore dataStore) {
        this.dataStore = dataStore;
        Flow data = dataStore.getData();
        DataStoreWrapperImpl$special$$inlined$map$1 dataStoreWrapperImpl$special$$inlined$map$1 = new DataStoreWrapperImpl$special$$inlined$map$1();
        dataStoreWrapperImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = data;
        dataStoreWrapperImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.data = dataStoreWrapperImpl$special$$inlined$map$1;
    }

    public static final Map access$toStringMap(DataStoreWrapperImpl dataStoreWrapperImpl, Preferences preferences) {
        dataStoreWrapperImpl.getClass();
        Map<Preferences.Key, Object> mapAsMap = preferences.asMap();
        ArrayList arrayList = new ArrayList(mapAsMap.size());
        for (Map.Entry<Preferences.Key, Object> entry : mapAsMap.entrySet()) {
            arrayList.add(TuplesKt.to(entry.getKey().getName(), entry.getValue().toString()));
        }
        return MapsKt__MapsKt.toMap(arrayList);
    }

    @Override // com.android.systemui.common.data.datastore.DataStoreWrapper
    public Object edit(Function1 function1, Continuation continuation) {
        Object objEdit = PreferencesKt.edit(this.dataStore, new AnonymousClass2(function1, null), continuation);
        return objEdit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEdit : Unit.INSTANCE;
    }

    @Override // com.android.systemui.common.data.datastore.DataStoreWrapper
    public Flow getData() {
        return this.data;
    }
}
