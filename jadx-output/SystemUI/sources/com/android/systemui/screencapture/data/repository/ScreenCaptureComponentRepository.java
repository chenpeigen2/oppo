package com.android.systemui.screencapture.data.repository;

import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.enums.EnumEntries;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.MutexKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ScreenCaptureComponentRepository {
    private final Map<ScreenCaptureType, ComponentContext> components;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.data.repository.ScreenCaptureComponentRepository$update$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenCaptureComponentRepository.this.update(null, null, this);
        }
    }

    public ScreenCaptureComponentRepository() {
        EnumEntries entries = ScreenCaptureType.getEntries();
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(entries, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity < 16 ? 16 : iMapCapacity);
        for (Object obj : entries) {
            linkedHashMap.put(obj, new ComponentContext(MutexKt.Mutex(false), StateFlowKt.MutableStateFlow(null)));
        }
        this.components = linkedHashMap;
    }

    public final StateFlow screenCaptureComponent(ScreenCaptureType screenCaptureType) {
        return FlowExtKt.asStateFlowTraced(((ComponentContext) MapsKt__MapsKt.getValue(this.components, screenCaptureType)).getState(), "ScreenCaptureComponent_" + screenCaptureType);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object update(com.android.systemui.screencapture.common.shared.model.ScreenCaptureType r11, kotlin.jvm.functions.Function2 r12, kotlin.coroutines.Continuation r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.data.repository.ScreenCaptureComponentRepository.update(com.android.systemui.screencapture.common.shared.model.ScreenCaptureType, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
