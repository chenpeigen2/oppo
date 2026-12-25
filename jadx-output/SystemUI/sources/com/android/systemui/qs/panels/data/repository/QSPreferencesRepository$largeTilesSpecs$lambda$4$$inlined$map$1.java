package com.android.systemui.qs.panels.data.repository;

import android.content.SharedPreferences;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class QSPreferencesRepository$largeTilesSpecs$lambda$4$$inlined$map$1 implements Flow {
    public /* synthetic */ SharedPreferences $prefs$inlined;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ QSPreferencesRepository this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.panels.data.repository.QSPreferencesRepository$largeTilesSpecs$lambda$4$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ SharedPreferences $prefs$inlined;
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ QSPreferencesRepository this$0;

        /* renamed from: com.android.systemui.qs.panels.data.repository.QSPreferencesRepository$largeTilesSpecs$lambda$4$$inlined$map$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;
            /* synthetic */ Object result;

            public AnonymousClass1(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass2.this.emit(null, this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
            /*
                r7 = this;
                com.android.systemui.qs.panels.data.repository.QSPreferencesRepository r0 = r7.this$0
                boolean r1 = r9 instanceof com.android.systemui.qs.panels.data.repository.QSPreferencesRepository$largeTilesSpecs$lambda$4$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r1 == 0) goto L15
                r1 = r9
                com.android.systemui.qs.panels.data.repository.QSPreferencesRepository$largeTilesSpecs$lambda$4$$inlined$map$1$2$1 r1 = (com.android.systemui.qs.panels.data.repository.QSPreferencesRepository$largeTilesSpecs$lambda$4$$inlined$map$1.AnonymousClass2.AnonymousClass1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.label = r2
                goto L1a
            L15:
                com.android.systemui.qs.panels.data.repository.QSPreferencesRepository$largeTilesSpecs$lambda$4$$inlined$map$1$2$1 r1 = new com.android.systemui.qs.panels.data.repository.QSPreferencesRepository$largeTilesSpecs$lambda$4$$inlined$map$1$2$1
                r1.<init>(r9)
            L1a:
                java.lang.Object r9 = r1.result
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.label
                r4 = 1
                if (r3 == 0) goto L3a
                if (r3 != r4) goto L33
                java.lang.Object r7 = r1.L$3
                kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                java.lang.Object r7 = r1.L$1
                com.android.systemui.qs.panels.data.repository.QSPreferencesRepository$largeTilesSpecs$lambda$4$$inlined$map$1$2$1 r7 = (com.android.systemui.qs.panels.data.repository.QSPreferencesRepository$largeTilesSpecs$lambda$4$$inlined$map$1.AnonymousClass2.AnonymousClass1) r7
                kotlin.ResultKt.throwOnFailure(r9)
                goto L82
            L33:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                r7 = 0
                return r7
            L3a:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlinx.coroutines.flow.FlowCollector r9 = r7.$this_unsafeFlow
                r3 = r8
                kotlin.Unit r3 = (kotlin.Unit) r3
                android.content.SharedPreferences r7 = r7.$prefs$inlined
                java.util.Set r7 = r0.getLargeTilesSpecs(r7)
                java.util.Set r3 = com.android.systemui.qs.pipeline.shared.InternetTileMigration.migrateInternetTile(r7)
                boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r3)
                r5 = 0
                if (r7 != 0) goto L5f
                com.android.systemui.qs.pipeline.shared.InternetTileMigration r7 = com.android.systemui.qs.pipeline.shared.InternetTileMigration.INSTANCE
                com.android.systemui.log.core.Logger r6 = com.android.systemui.qs.panels.data.repository.QSPreferencesRepository.access$getLogger(r0)
                r7.logMigration(r6)
                r0.writeLargeTileSpecs(r3, r5)
            L5f:
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r1.L$0 = r7
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r1.L$1 = r7
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r1.L$2 = r7
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r1.L$3 = r7
                r1.I$0 = r5
                r1.label = r4
                java.lang.Object r7 = r9.emit(r3, r1)
                if (r7 != r2) goto L82
                return r2
            L82:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.data.repository.QSPreferencesRepository$largeTilesSpecs$lambda$4$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        QSPreferencesRepository qSPreferencesRepository = this.this$0;
        SharedPreferences sharedPreferences = this.$prefs$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = qSPreferencesRepository;
        anonymousClass2.$prefs$inlined = sharedPreferences;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
