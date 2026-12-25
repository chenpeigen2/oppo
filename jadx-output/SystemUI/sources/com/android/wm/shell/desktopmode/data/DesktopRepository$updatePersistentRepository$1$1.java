package com.android.wm.shell.desktopmode.data;

import android.graphics.RectF;
import android.util.ArrayMap;
import androidx.tracing.Trace;
import com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class DesktopRepository$updatePersistentRepository$1$1 extends SuspendLambda implements Function1 {
    final /* synthetic */ List<Desk> $desks;
    int label;
    final /* synthetic */ DesktopRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DesktopRepository$updatePersistentRepository$1$1(DesktopRepository desktopRepository, List<Desk> list, Continuation continuation) {
        super(1, continuation);
        this.this$0 = desktopRepository;
        this.$desks = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new DesktopRepository$updatePersistentRepository$1$1(this.this$0, this.$desks, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((DesktopRepository$updatePersistentRepository$1$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Exception exc;
        DesktopRepository$updatePersistentRepository$1$1 desktopRepository$updatePersistentRepository$1$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Trace.beginSection("DesktopRepository#UpdateRepoWork");
                    DesktopRepository desktopRepository = this.this$0;
                    desktopRepository.logD("updatePersistentRepository user=%d", Boxing.boxInt(desktopRepository.getUserId()));
                    try {
                        DesktopPersistentRepository desktopPersistentRepository = this.this$0.persistentRepository;
                        int userId = this.this$0.getUserId();
                        List<Desk> list = this.$desks;
                        Set<Desk> allActiveDesks = this.this$0.desktopData.getAllActiveDesks();
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(allActiveDesks, 10));
                        for (Desk desk : allActiveDesks) {
                            arrayList.add(TuplesKt.to(desk.getUniqueDisplayId(), Boxing.boxInt(desk.getDeskId())));
                        }
                        Map<String, Integer> map = MapsKt__MapsKt.toMap(arrayList);
                        ArrayMap<String, DesktopDisplay> arrayMap = this.this$0.preservedDisplaysByUniqueId;
                        ArrayMap<String, RectF> arrayMap2 = this.this$0.rememberedBoundsRatioByPackageName;
                        this.label = 1;
                        desktopRepository$updatePersistentRepository$1$1 = this;
                        try {
                            if (desktopPersistentRepository.addOrUpdateRepository(userId, list, map, arrayMap, arrayMap2, desktopRepository$updatePersistentRepository$1$1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } catch (Exception e) {
                            e = e;
                            exc = e;
                            desktopRepository$updatePersistentRepository$1$1.this$0.logE("An exception occurred while updating the persistent repository \n%s", exc.getStackTrace());
                            return Unit.INSTANCE;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        desktopRepository$updatePersistentRepository$1$1 = this;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception e3) {
                exc = e3;
                desktopRepository$updatePersistentRepository$1$1 = this;
            }
            return Unit.INSTANCE;
        } finally {
            android.os.Trace.endSection();
        }
    }
}
