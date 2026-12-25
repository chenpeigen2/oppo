package com.android.systemui.qs.pipeline.data.restoreprocessors;

import com.android.systemui.qs.pipeline.data.model.RestoreData;
import com.android.systemui.qs.pipeline.data.model.RestoreProcessor;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CellTileRestoreProcessor implements RestoreProcessor {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final Companion Companion = new Companion();
    private static final TileSpec cellTileSpec = TileSpec.Companion.create("cell");
    private final Mutex mutex = MutexKt.Mutex(false);
    private final Map<Integer, Channel> channelPerUser = new LinkedHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final TileSpec getCellTileSpec() {
            return CellTileRestoreProcessor.cellTileSpec;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.data.restoreprocessors.CellTileRestoreProcessor$getChannelForUser$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            CellTileRestoreProcessor cellTileRestoreProcessor = CellTileRestoreProcessor.this;
            int i = CellTileRestoreProcessor.$r8$clinit;
            return cellTileRestoreProcessor.getChannelForUser(0, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.data.restoreprocessors.CellTileRestoreProcessor$postProcessRestore$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C15031 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C15031(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CellTileRestoreProcessor.this.postProcessRestore(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.data.restoreprocessors.CellTileRestoreProcessor$restoredWithoutAutoAddedCell$1, reason: invalid class name and case insensitive filesystem */
    final class C15041 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C15041(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CellTileRestoreProcessor.this.restoredWithoutAutoAddedCell(0, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getChannelForUser(int r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.systemui.qs.pipeline.data.restoreprocessors.CellTileRestoreProcessor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.qs.pipeline.data.restoreprocessors.CellTileRestoreProcessor$getChannelForUser$1 r0 = (com.android.systemui.qs.pipeline.data.restoreprocessors.CellTileRestoreProcessor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.pipeline.data.restoreprocessors.CellTileRestoreProcessor$getChannelForUser$1 r0 = new com.android.systemui.qs.pipeline.data.restoreprocessors.CellTileRestoreProcessor$getChannelForUser$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L36
            if (r2 != r3) goto L30
            int r6 = r0.I$0
            java.lang.Object r0 = r0.L$0
            kotlinx.coroutines.sync.Mutex r0 = (kotlinx.coroutines.sync.Mutex) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4c
        L30:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r4
        L36:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.sync.Mutex r7 = r5.mutex
            r0.L$0 = r7
            r0.I$0 = r6
            r2 = 0
            r0.I$1 = r2
            r0.label = r3
            java.lang.Object r0 = r7.lock(r4, r0)
            if (r0 != r1) goto L4b
            return r1
        L4b:
            r0 = r7
        L4c:
            java.util.Map<java.lang.Integer, kotlinx.coroutines.channels.Channel> r5 = r5.channelPerUser     // Catch: java.lang.Throwable -> L64
            java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r6)     // Catch: java.lang.Throwable -> L64
            java.lang.Object r7 = r5.get(r6)     // Catch: java.lang.Throwable -> L64
            if (r7 != 0) goto L66
            kotlinx.coroutines.channels.BufferOverflow r7 = kotlinx.coroutines.channels.BufferOverflow.DROP_OLDEST     // Catch: java.lang.Throwable -> L64
            r1 = 4
            r2 = 5
            kotlinx.coroutines.channels.Channel r7 = kotlinx.coroutines.channels.ChannelKt.Channel$default(r2, r1, r7)     // Catch: java.lang.Throwable -> L64
            r5.put(r6, r7)     // Catch: java.lang.Throwable -> L64
            goto L66
        L64:
            r5 = move-exception
            goto L6c
        L66:
            kotlinx.coroutines.channels.Channel r7 = (kotlinx.coroutines.channels.Channel) r7     // Catch: java.lang.Throwable -> L64
            r0.unlock(r4)
            return r7
        L6c:
            r0.unlock(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.restoreprocessors.CellTileRestoreProcessor.getChannelForUser(int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0091, code lost:
    
        if (((kotlinx.coroutines.channels.Channel) r8).send(r6, r0) == r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.qs.pipeline.data.model.RestoreProcessor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object postProcessRestore(com.android.systemui.qs.pipeline.data.model.RestoreData r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.android.systemui.qs.pipeline.data.restoreprocessors.CellTileRestoreProcessor.C15031
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.qs.pipeline.data.restoreprocessors.CellTileRestoreProcessor$postProcessRestore$1 r0 = (com.android.systemui.qs.pipeline.data.restoreprocessors.CellTileRestoreProcessor.C15031) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.pipeline.data.restoreprocessors.CellTileRestoreProcessor$postProcessRestore$1 r0 = new com.android.systemui.qs.pipeline.data.restoreprocessors.CellTileRestoreProcessor$postProcessRestore$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L37
            if (r2 != r3) goto L30
            java.lang.Object r6 = r0.L$0
            com.android.systemui.qs.pipeline.data.model.RestoreData r6 = (com.android.systemui.qs.pipeline.data.model.RestoreData) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L94
        L30:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            r6 = 0
            return r6
        L37:
            java.lang.Object r6 = r0.L$0
            r7 = r6
            com.android.systemui.qs.pipeline.data.model.RestoreData r7 = (com.android.systemui.qs.pipeline.data.model.RestoreData) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L81
        L40:
            kotlin.ResultKt.throwOnFailure(r8)
            java.util.Set r8 = r7.getRestoredAutoAddedTiles()
            com.android.systemui.qs.pipeline.shared.TileSpec r2 = com.android.systemui.qs.pipeline.data.restoreprocessors.CellTileRestoreProcessor.cellTileSpec
            boolean r8 = r8.contains(r2)
            if (r8 != 0) goto L97
            com.android.systemui.qs.pipeline.shared.TileSpec$Companion r8 = com.android.systemui.qs.pipeline.shared.TileSpec.Companion
            java.lang.String r2 = "internet"
            com.android.systemui.qs.pipeline.shared.TileSpec r8 = r8.create(r2)
            java.util.List r5 = r7.getRestoredTiles()
            boolean r8 = r5.contains(r8)
            if (r8 != 0) goto L6e
            java.lang.String r8 = r7.getSepRestoredTiles()
            if (r8 == 0) goto L97
            r5 = 0
            boolean r8 = kotlin.text.StringsKt__StringsKt.contains(r8, r2, r5)
            if (r8 != r4) goto L97
        L6e:
            int r8 = r7.getUserId()
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r2
            r0.label = r4
            java.lang.Object r8 = r6.getChannelForUser(r8, r0)
            if (r8 != r1) goto L81
            goto L93
        L81:
            kotlinx.coroutines.channels.Channel r8 = (kotlinx.coroutines.channels.Channel) r8
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r6 = r8.send(r6, r0)
            if (r6 != r1) goto L94
        L93:
            return r1
        L94:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L97:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.restoreprocessors.CellTileRestoreProcessor.postProcessRestore(com.android.systemui.qs.pipeline.data.model.RestoreData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.systemui.qs.pipeline.data.model.RestoreProcessor
    public /* bridge */ /* synthetic */ Object preProcessRestore(RestoreData restoreData, Continuation continuation) {
        return super.preProcessRestore(restoreData, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object restoredWithoutAutoAddedCell(int r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.qs.pipeline.data.restoreprocessors.CellTileRestoreProcessor.C15041
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.qs.pipeline.data.restoreprocessors.CellTileRestoreProcessor$restoredWithoutAutoAddedCell$1 r0 = (com.android.systemui.qs.pipeline.data.restoreprocessors.CellTileRestoreProcessor.C15041) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.pipeline.data.restoreprocessors.CellTileRestoreProcessor$restoredWithoutAutoAddedCell$1 r0 = new com.android.systemui.qs.pipeline.data.restoreprocessors.CellTileRestoreProcessor$restoredWithoutAutoAddedCell$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L3e
        L29:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.I$0 = r5
            r0.label = r3
            java.lang.Object r6 = r4.getChannelForUser(r5, r0)
            if (r6 != r1) goto L3e
            return r1
        L3e:
            kotlinx.coroutines.channels.ReceiveChannel r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6
            kotlinx.coroutines.flow.Flow r4 = kotlinx.coroutines.flow.FlowKt.receiveAsFlow(r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.restoreprocessors.CellTileRestoreProcessor.restoredWithoutAutoAddedCell(int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
