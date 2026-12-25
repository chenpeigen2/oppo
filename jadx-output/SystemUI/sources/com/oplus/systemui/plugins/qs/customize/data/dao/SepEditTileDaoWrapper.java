package com.oplus.systemui.plugins.qs.customize.data.dao;

import com.oplus.systemui.plugins.qs.customize.data.model.SepTileEntity;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class SepEditTileDaoWrapper implements SepEditTileDao {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper$deleteTilesBySpec$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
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
            return SepEditTileDaoWrapper.deleteTilesBySpec$suspendImpl(SepEditTileDaoWrapper.this, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper$insertBatchTilesByTransaction$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C21361 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C21361(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SepEditTileDaoWrapper.insertBatchTilesByTransaction$suspendImpl(SepEditTileDaoWrapper.this, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper$setTileInfoByTransaction$1, reason: invalid class name and case insensitive filesystem */
    final class C21371 extends ContinuationImpl {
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

        public C21371(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SepEditTileDaoWrapper.setTileInfoByTransaction$suspendImpl(SepEditTileDaoWrapper.this, 0, null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object deleteTilesBySpec$suspendImpl(com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper r11, java.util.List r12, kotlin.coroutines.Continuation r13) {
        /*
            boolean r0 = r13 instanceof com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r13
            com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper$deleteTilesBySpec$1 r0 = (com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper$deleteTilesBySpec$1 r0 = new com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper$deleteTilesBySpec$1
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L4c
            if (r2 != r4) goto L45
            int r11 = r0.I$0
            java.lang.Object r12 = r0.L$5
            com.oplus.systemui.plugins.qs.customize.data.model.SepTileEntity r12 = (com.oplus.systemui.plugins.qs.customize.data.model.SepTileEntity) r12
            java.lang.Object r12 = r0.L$3
            java.util.Iterator r12 = (java.util.Iterator) r12
            java.lang.Object r2 = r0.L$2
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.lang.Object r5 = r0.L$1
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r6 = r0.L$0
            com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper r6 = (com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper) r6
            kotlin.ResultKt.throwOnFailure(r13)
            r13 = r5
            r5 = r2
            r2 = r12
            r12 = r11
            r11 = r6
            goto L59
        L45:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
            r11 = 0
            return r11
        L4c:
            kotlin.ResultKt.throwOnFailure(r13)
            r13 = r12
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.Iterator r2 = r13.iterator()
            r5 = r13
            r13 = r12
            r12 = r3
        L59:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto L97
            java.lang.Object r6 = r2.next()
            r7 = r6
            com.oplus.systemui.plugins.qs.customize.data.model.SepTileEntity r7 = (com.oplus.systemui.plugins.qs.customize.data.model.SepTileEntity) r7
            int r8 = r7.getUserId()
            java.lang.String r9 = r7.getTileSpec()
            r0.L$0 = r11
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)
            r0.L$1 = r10
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$2 = r10
            r0.L$3 = r2
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$4 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$5 = r6
            r0.I$0 = r12
            r0.I$1 = r3
            r0.label = r4
            java.lang.Object r6 = r11.deleteTileInfoBySpec(r8, r9, r0)
            if (r6 != r1) goto L59
            return r1
        L97:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper.deleteTilesBySpec$suspendImpl(com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object insertBatchTilesByTransaction$suspendImpl(com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper r9, java.util.List r10, kotlin.coroutines.Continuation r11) {
        /*
            boolean r0 = r11 instanceof com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper.C21361
            if (r0 == 0) goto L13
            r0 = r11
            com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper$insertBatchTilesByTransaction$1 r0 = (com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper.C21361) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper$insertBatchTilesByTransaction$1 r0 = new com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper$insertBatchTilesByTransaction$1
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L4c
            if (r2 != r4) goto L45
            int r9 = r0.I$0
            java.lang.Object r10 = r0.L$5
            com.oplus.systemui.plugins.qs.customize.data.model.SepTileEntity r10 = (com.oplus.systemui.plugins.qs.customize.data.model.SepTileEntity) r10
            java.lang.Object r10 = r0.L$3
            java.util.Iterator r10 = (java.util.Iterator) r10
            java.lang.Object r2 = r0.L$2
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.lang.Object r5 = r0.L$1
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r6 = r0.L$0
            com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper r6 = (com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper) r6
            kotlin.ResultKt.throwOnFailure(r11)
            r11 = r5
            r5 = r2
            r2 = r10
            r10 = r9
            r9 = r6
            goto L59
        L45:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
            r9 = 0
            return r9
        L4c:
            kotlin.ResultKt.throwOnFailure(r11)
            r11 = r10
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Iterator r2 = r11.iterator()
            r5 = r11
            r11 = r10
            r10 = r3
        L59:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto L8f
            java.lang.Object r6 = r2.next()
            r7 = r6
            com.oplus.systemui.plugins.qs.customize.data.model.SepTileEntity r7 = (com.oplus.systemui.plugins.qs.customize.data.model.SepTileEntity) r7
            r0.L$0 = r9
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
            r0.L$1 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$2 = r8
            r0.L$3 = r2
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$4 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$5 = r6
            r0.I$0 = r10
            r0.I$1 = r3
            r0.label = r4
            java.lang.Object r6 = r9.insertTileInfo(r7, r0)
            if (r6 != r1) goto L59
            return r1
        L8f:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper.insertBatchTilesByTransaction$suspendImpl(com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x006a, code lost:
    
        if (r9.deleteTileInfoByUserID(r10, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object setTileInfoByTransaction$suspendImpl(com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper r9, int r10, java.util.List r11, kotlin.coroutines.Continuation r12) {
        /*
            boolean r0 = r12 instanceof com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper.C21371
            if (r0 == 0) goto L13
            r0 = r12
            com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper$setTileInfoByTransaction$1 r0 = (com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper.C21371) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper$setTileInfoByTransaction$1 r0 = new com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper$setTileInfoByTransaction$1
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L5b
            if (r2 == r5) goto L4c
            if (r2 != r4) goto L45
            int r9 = r0.I$1
            int r10 = r0.I$0
            java.lang.Object r11 = r0.L$5
            com.oplus.systemui.plugins.qs.customize.data.model.SepTileEntity r11 = (com.oplus.systemui.plugins.qs.customize.data.model.SepTileEntity) r11
            java.lang.Object r11 = r0.L$3
            java.util.Iterator r11 = (java.util.Iterator) r11
            java.lang.Object r2 = r0.L$2
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.lang.Object r5 = r0.L$1
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r6 = r0.L$0
            com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper r6 = (com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper) r6
            kotlin.ResultKt.throwOnFailure(r12)
            goto L79
        L45:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
            r9 = 0
            return r9
        L4c:
            int r10 = r0.I$0
            java.lang.Object r9 = r0.L$1
            r11 = r9
            java.util.List r11 = (java.util.List) r11
            java.lang.Object r9 = r0.L$0
            com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper r9 = (com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper) r9
            kotlin.ResultKt.throwOnFailure(r12)
            goto L6d
        L5b:
            kotlin.ResultKt.throwOnFailure(r12)
            r0.L$0 = r9
            r0.L$1 = r11
            r0.I$0 = r10
            r0.label = r5
            java.lang.Object r12 = r9.deleteTileInfoByUserID(r10, r0)
            if (r12 != r1) goto L6d
            goto Lb0
        L6d:
            r12 = r11
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Iterator r2 = r12.iterator()
            r6 = r9
            r5 = r11
            r11 = r2
            r9 = r3
            r2 = r12
        L79:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto Lb1
            java.lang.Object r12 = r11.next()
            r7 = r12
            com.oplus.systemui.plugins.qs.customize.data.model.SepTileEntity r7 = (com.oplus.systemui.plugins.qs.customize.data.model.SepTileEntity) r7
            r0.L$0 = r6
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$1 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$2 = r8
            r0.L$3 = r11
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
            r0.L$4 = r12
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$5 = r12
            r0.I$0 = r10
            r0.I$1 = r9
            r0.I$2 = r3
            r0.label = r4
            java.lang.Object r12 = r6.insertTileInfo(r7, r0)
            if (r12 != r1) goto L79
        Lb0:
            return r1
        Lb1:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper.setTileInfoByTransaction$suspendImpl(com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper, int, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDao
    public abstract /* synthetic */ Object deleteAll(Continuation continuation);

    @Override // com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDao
    public abstract /* synthetic */ Object deleteTileInfoBySpec(int i, String str, Continuation continuation);

    @Override // com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDao
    public abstract /* synthetic */ Object deleteTileInfoByUserID(int i, Continuation continuation);

    public Object deleteTilesBySpec(List<SepTileEntity> list, Continuation continuation) {
        return deleteTilesBySpec$suspendImpl(this, list, continuation);
    }

    public Object insertBatchTilesByTransaction(List<SepTileEntity> list, Continuation continuation) {
        return insertBatchTilesByTransaction$suspendImpl(this, list, continuation);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDao
    public abstract /* synthetic */ Object insertTileInfo(SepTileEntity sepTileEntity, Continuation continuation);

    @Override // com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDao
    public abstract /* synthetic */ Flow queryTileInfoByFlow(int i);

    @Override // com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDao
    public abstract /* synthetic */ List queryTileInfoByUserId(int i);

    @Override // com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDao
    public abstract /* synthetic */ SepTileEntity queryTileInfoByUserIdAndSpec(int i, String str);

    public Object setTileInfoByTransaction(int i, List<SepTileEntity> list, Continuation continuation) {
        return setTileInfoByTransaction$suspendImpl(this, i, list, continuation);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDao
    public abstract /* synthetic */ Object updateTileInfo(SepTileEntity sepTileEntity, Continuation continuation);
}
