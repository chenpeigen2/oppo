package kotlinx.coroutines.channels;

import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract /* synthetic */ class ChannelsKt__DeprecatedKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$consumeEach$1, reason: invalid class name */
    final class AnonymousClass1<E> extends ContinuationImpl {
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChannelsKt__DeprecatedKt.consumeEach(null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$distinctBy$1, reason: invalid class name and case insensitive filesystem */
    final class C23481 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $selector;
        final /* synthetic */ ReceiveChannel $this_distinctBy;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23481(ReceiveChannel receiveChannel, Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$this_distinctBy = receiveChannel;
            this.$selector = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C23481 c23481 = new C23481(this.$this_distinctBy, this.$selector, continuation);
            c23481.L$0 = obj;
            return c23481;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C23481) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x006c A[PHI: r2 r7 r12
  0x006c: PHI (r2v5 kotlinx.coroutines.channels.ChannelIterator) = (r2v8 kotlinx.coroutines.channels.ChannelIterator), (r2v13 kotlinx.coroutines.channels.ChannelIterator) binds: [B:14:0x0069, B:11:0x003c] A[DONT_GENERATE, DONT_INLINE]
  0x006c: PHI (r7v4 java.util.HashSet) = (r7v6 java.util.HashSet), (r7v10 java.util.HashSet) binds: [B:14:0x0069, B:11:0x003c] A[DONT_GENERATE, DONT_INLINE]
  0x006c: PHI (r12v3 java.lang.Object) = (r12v8 java.lang.Object), (r12v0 java.lang.Object) binds: [B:14:0x0069, B:11:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0074  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0097  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00b6  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0095 -> B:29:0x00b4). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00ae -> B:28:0x00b0). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Throwable {
            /*
                r11 = this;
                java.lang.Object r0 = r11.L$0
                kotlinx.coroutines.channels.ProducerScope r0 = (kotlinx.coroutines.channels.ProducerScope) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r11.label
                r3 = 0
                r4 = 3
                r5 = 2
                r6 = 1
                if (r2 == 0) goto L48
                if (r2 == r6) goto L3c
                if (r2 == r5) goto L2b
                if (r2 != r4) goto L25
                java.lang.Object r2 = r11.L$4
                java.lang.Object r7 = r11.L$2
                kotlinx.coroutines.channels.ChannelIterator r7 = (kotlinx.coroutines.channels.ChannelIterator) r7
                java.lang.Object r8 = r11.L$1
                java.util.HashSet r8 = (java.util.HashSet) r8
                kotlin.ResultKt.throwOnFailure(r12)
                goto Lb0
            L25:
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
                return r3
            L2b:
                java.lang.Object r2 = r11.L$3
                java.lang.Object r7 = r11.L$2
                kotlinx.coroutines.channels.ChannelIterator r7 = (kotlinx.coroutines.channels.ChannelIterator) r7
                java.lang.Object r8 = r11.L$1
                java.util.HashSet r8 = (java.util.HashSet) r8
                kotlin.ResultKt.throwOnFailure(r12)
                r10 = r7
                r7 = r2
                r2 = r10
                goto L91
            L3c:
                java.lang.Object r2 = r11.L$2
                kotlinx.coroutines.channels.ChannelIterator r2 = (kotlinx.coroutines.channels.ChannelIterator) r2
                java.lang.Object r7 = r11.L$1
                java.util.HashSet r7 = (java.util.HashSet) r7
                kotlin.ResultKt.throwOnFailure(r12)
                goto L6c
            L48:
                kotlin.ResultKt.throwOnFailure(r12)
                java.util.HashSet r12 = new java.util.HashSet
                r12.<init>()
                kotlinx.coroutines.channels.ReceiveChannel r2 = r11.$this_distinctBy
                kotlinx.coroutines.channels.ChannelIterator r2 = r2.iterator()
                r7 = r12
            L57:
                r11.L$0 = r0
                r11.L$1 = r7
                r11.L$2 = r2
                r11.L$3 = r3
                r11.L$4 = r3
                r11.label = r6
                kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r2 = (kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator) r2
                java.lang.Object r12 = r2.hasNext(r11)
                if (r12 != r1) goto L6c
                goto Lad
            L6c:
                java.lang.Boolean r12 = (java.lang.Boolean) r12
                boolean r12 = r12.booleanValue()
                if (r12 == 0) goto Lb6
                kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r2 = (kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator) r2
                java.lang.Object r12 = r2.next()
                kotlin.jvm.functions.Function2 r8 = r11.$selector
                r11.L$0 = r0
                r11.L$1 = r7
                r11.L$2 = r2
                r11.L$3 = r12
                r11.label = r5
                java.lang.Object r8 = r8.invoke(r12, r11)
                if (r8 != r1) goto L8d
                goto Lad
            L8d:
                r10 = r7
                r7 = r12
                r12 = r8
                r8 = r10
            L91:
                boolean r9 = r8.contains(r12)
                if (r9 != 0) goto Lb4
                r11.L$0 = r0
                r11.L$1 = r8
                r11.L$2 = r2
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r11.L$3 = r9
                r11.L$4 = r12
                r11.label = r4
                java.lang.Object r7 = r0.send(r7, r11)
                if (r7 != r1) goto Lae
            Lad:
                return r1
            Lae:
                r7 = r2
                r2 = r12
            Lb0:
                r8.add(r2)
                r2 = r7
            Lb4:
                r7 = r8
                goto L57
            Lb6:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.C23481.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filter$1, reason: invalid class name and case insensitive filesystem */
    final class C23491 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $predicate;
        final /* synthetic */ ReceiveChannel $this_filter;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23491(ReceiveChannel receiveChannel, Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$this_filter = receiveChannel;
            this.$predicate = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C23491 c23491 = new C23491(this.$this_filter, this.$predicate, continuation);
            c23491.L$0 = obj;
            return c23491;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C23491) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x008f, code lost:
        
            if (r0.send(r7, r9) == r1) goto L26;
         */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0055 A[PHI: r2 r10
  0x0055: PHI (r2v2 kotlinx.coroutines.channels.ChannelIterator) = (r2v5 kotlinx.coroutines.channels.ChannelIterator), (r2v8 kotlinx.coroutines.channels.ChannelIterator) binds: [B:14:0x0052, B:11:0x0032] A[DONT_GENERATE, DONT_INLINE]
  0x0055: PHI (r10v8 java.lang.Object) = (r10v14 java.lang.Object), (r10v0 java.lang.Object) binds: [B:14:0x0052, B:11:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:18:0x005d  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x007f  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0094  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x007d -> B:27:0x0092). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x008f -> B:27:0x0092). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
            /*
                r9 = this;
                java.lang.Object r0 = r9.L$0
                kotlinx.coroutines.channels.ProducerScope r0 = (kotlinx.coroutines.channels.ProducerScope) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r9.label
                r3 = 0
                r4 = 3
                r5 = 2
                r6 = 1
                if (r2 == 0) goto L3a
                if (r2 == r6) goto L32
                if (r2 == r5) goto L25
                if (r2 != r4) goto L1f
                java.lang.Object r2 = r9.L$1
                kotlinx.coroutines.channels.ChannelIterator r2 = (kotlinx.coroutines.channels.ChannelIterator) r2
                kotlin.ResultKt.throwOnFailure(r10)
                goto L92
            L1f:
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
                return r3
            L25:
                java.lang.Object r2 = r9.L$2
                java.lang.Object r7 = r9.L$1
                kotlinx.coroutines.channels.ChannelIterator r7 = (kotlinx.coroutines.channels.ChannelIterator) r7
                kotlin.ResultKt.throwOnFailure(r10)
                r8 = r7
                r7 = r2
                r2 = r8
                goto L77
            L32:
                java.lang.Object r2 = r9.L$1
                kotlinx.coroutines.channels.ChannelIterator r2 = (kotlinx.coroutines.channels.ChannelIterator) r2
                kotlin.ResultKt.throwOnFailure(r10)
                goto L55
            L3a:
                kotlin.ResultKt.throwOnFailure(r10)
                kotlinx.coroutines.channels.ReceiveChannel r10 = r9.$this_filter
                kotlinx.coroutines.channels.ChannelIterator r10 = r10.iterator()
            L43:
                r9.L$0 = r0
                r9.L$1 = r10
                r9.L$2 = r3
                r9.label = r6
                r2 = r10
                kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r2 = (kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator) r2
                java.lang.Object r10 = r2.hasNext(r9)
                if (r10 != r1) goto L55
                goto L91
            L55:
                java.lang.Boolean r10 = (java.lang.Boolean) r10
                boolean r10 = r10.booleanValue()
                if (r10 == 0) goto L94
                kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r2 = (kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator) r2
                java.lang.Object r10 = r2.next()
                kotlin.jvm.functions.Function2 r7 = r9.$predicate
                r9.L$0 = r0
                r9.L$1 = r2
                r9.L$2 = r10
                r9.label = r5
                java.lang.Object r7 = r7.invoke(r10, r9)
                if (r7 != r1) goto L74
                goto L91
            L74:
                r8 = r7
                r7 = r10
                r10 = r8
            L77:
                java.lang.Boolean r10 = (java.lang.Boolean) r10
                boolean r10 = r10.booleanValue()
                if (r10 == 0) goto L92
                r9.L$0 = r0
                r9.L$1 = r2
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r9.L$2 = r10
                r9.label = r4
                java.lang.Object r10 = r0.send(r7, r9)
                if (r10 != r1) goto L92
            L91:
                return r1
            L92:
                r10 = r2
                goto L43
            L94:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.C23491.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterNotNull$1, reason: invalid class name and case insensitive filesystem */
    final class C23501 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C23501 c23501 = new C23501(2, continuation);
            c23501.L$0 = obj;
            return c23501;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C23501) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2 = this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(obj2 != null);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$map$1, reason: invalid class name and case insensitive filesystem */
    final class C23511 extends SuspendLambda implements Function2 {
        final /* synthetic */ ReceiveChannel $this_map;
        final /* synthetic */ Function2 $transform;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23511(ReceiveChannel receiveChannel, Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$this_map = receiveChannel;
            this.$transform = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C23511 c23511 = new C23511(this.$this_map, this.$transform, continuation);
            c23511.L$0 = obj;
            return c23511;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C23511) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:27:0x00e2  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00e4  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00f2 A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:8:0x0032, B:25:0x00b9, B:29:0x00ea, B:31:0x00f2, B:35:0x013b, B:21:0x00a1, B:24:0x00af), top: B:48:0x0010 }] */
        /* JADX WARN: Removed duplicated region for block: B:38:0x016f  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x0178  */
        /* JADX WARN: Type inference failed for: r11v9, types: [kotlinx.coroutines.channels.ChannelIterator] */
        /* JADX WARN: Type inference failed for: r15v7, types: [kotlinx.coroutines.channels.ChannelIterator] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x016f -> B:10:0x0037). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instructions count: 388
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.C23511.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$mapIndexed$1, reason: invalid class name and case insensitive filesystem */
    final class C23521 extends SuspendLambda implements Function2 {
        final /* synthetic */ ReceiveChannel $this_mapIndexed;
        final /* synthetic */ Function3 $transform;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23521(ReceiveChannel receiveChannel, Function3 function3, Continuation continuation) {
            super(2, continuation);
            this.$this_mapIndexed = receiveChannel;
            this.$transform = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C23521 c23521 = new C23521(this.$this_mapIndexed, this.$transform, continuation);
            c23521.L$0 = obj;
            return c23521;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C23521) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0067  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x00a6  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00a8  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00a6 -> B:13:0x004b). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Throwable {
            /*
                r11 = this;
                java.lang.Object r0 = r11.L$0
                kotlinx.coroutines.channels.ProducerScope r0 = (kotlinx.coroutines.channels.ProducerScope) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r11.label
                r3 = 0
                r4 = 3
                r5 = 2
                r6 = 1
                if (r2 == 0) goto L41
                if (r2 == r6) goto L37
                if (r2 == r5) goto L27
                if (r2 != r4) goto L21
                int r2 = r11.I$0
                java.lang.Object r7 = r11.L$1
                kotlinx.coroutines.channels.ChannelIterator r7 = (kotlinx.coroutines.channels.ChannelIterator) r7
                kotlin.ResultKt.throwOnFailure(r12)
                r12 = r7
                goto L4b
            L21:
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
                return r3
            L27:
                int r2 = r11.I$0
                java.lang.Object r7 = r11.L$3
                kotlinx.coroutines.channels.ProducerScope r7 = (kotlinx.coroutines.channels.ProducerScope) r7
                java.lang.Object r8 = r11.L$2
                java.lang.Object r9 = r11.L$1
                kotlinx.coroutines.channels.ChannelIterator r9 = (kotlinx.coroutines.channels.ChannelIterator) r9
                kotlin.ResultKt.throwOnFailure(r12)
                goto L8f
            L37:
                int r2 = r11.I$0
                java.lang.Object r7 = r11.L$1
                kotlinx.coroutines.channels.ChannelIterator r7 = (kotlinx.coroutines.channels.ChannelIterator) r7
                kotlin.ResultKt.throwOnFailure(r12)
                goto L5f
            L41:
                kotlin.ResultKt.throwOnFailure(r12)
                kotlinx.coroutines.channels.ReceiveChannel r12 = r11.$this_mapIndexed
                kotlinx.coroutines.channels.ChannelIterator r12 = r12.iterator()
                r2 = 0
            L4b:
                r11.L$0 = r0
                r11.L$1 = r12
                r11.L$2 = r3
                r11.I$0 = r2
                r11.label = r6
                r7 = r12
                kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r7 = (kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator) r7
                java.lang.Object r12 = r7.hasNext(r11)
                if (r12 != r1) goto L5f
                goto La5
            L5f:
                java.lang.Boolean r12 = (java.lang.Boolean) r12
                boolean r12 = r12.booleanValue()
                if (r12 == 0) goto La8
                kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r7 = (kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator) r7
                java.lang.Object r8 = r7.next()
                kotlin.jvm.functions.Function3 r12 = r11.$transform
                int r9 = r2 + 1
                java.lang.Integer r2 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r2)
                r11.L$0 = r0
                r11.L$1 = r7
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r11.L$2 = r10
                r11.L$3 = r0
                r11.I$0 = r9
                r11.label = r5
                java.lang.Object r12 = r12.invoke(r2, r8, r11)
                if (r12 != r1) goto L8c
                goto La5
            L8c:
                r2 = r9
                r9 = r7
                r7 = r0
            L8f:
                r11.L$0 = r0
                r11.L$1 = r9
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r11.L$2 = r8
                r11.L$3 = r3
                r11.I$0 = r2
                r11.label = r4
                java.lang.Object r12 = r7.send(r12, r11)
                if (r12 != r1) goto La6
            La5:
                return r1
            La6:
                r12 = r9
                goto L4b
            La8:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.C23521.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$toChannel$1, reason: invalid class name and case insensitive filesystem */
    final class C23531<E, C extends SendChannel> extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChannelsKt.toChannel(null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$toCollection$1, reason: invalid class name and case insensitive filesystem */
    final class C23541<E, C extends Collection<? super E>> extends ContinuationImpl {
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChannelsKt.toCollection(null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$toMap$2, reason: invalid class name */
    final class AnonymousClass2<K, V, M extends Map<? super K, ? super V>> extends ContinuationImpl {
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChannelsKt.toMap(null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$zip$2, reason: invalid class name and case insensitive filesystem */
    final class C23552 extends SuspendLambda implements Function2 {
        final /* synthetic */ ReceiveChannel $other;
        final /* synthetic */ ReceiveChannel $this_zip;
        final /* synthetic */ Function2 $transform;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23552(ReceiveChannel receiveChannel, ReceiveChannel receiveChannel2, Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$other = receiveChannel;
            this.$this_zip = receiveChannel2;
            this.$transform = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C23552 c23552 = new C23552(this.$other, this.$this_zip, this.$transform, continuation);
            c23552.L$0 = obj;
            return c23552;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C23552) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00ef  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x00f1  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00fe A[Catch: all -> 0x003d, TryCatch #1 {all -> 0x003d, blocks: (B:8:0x0036, B:24:0x00c2, B:28:0x00f6, B:30:0x00fe, B:34:0x0146, B:36:0x014e, B:20:0x00a3, B:23:0x00b7), top: B:51:0x0010 }] */
        /* JADX WARN: Removed duplicated region for block: B:36:0x014e A[Catch: all -> 0x003d, TRY_LEAVE, TryCatch #1 {all -> 0x003d, blocks: (B:8:0x0036, B:24:0x00c2, B:28:0x00f6, B:30:0x00fe, B:34:0x0146, B:36:0x014e, B:20:0x00a3, B:23:0x00b7), top: B:51:0x0010 }] */
        /* JADX WARN: Removed duplicated region for block: B:41:0x019e  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x01aa  */
        /* JADX WARN: Type inference failed for: r4v14, types: [kotlinx.coroutines.channels.ChannelIterator] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0194 -> B:40:0x0198). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x019e -> B:42:0x01a5). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instructions count: 439
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.C23552.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Deprecated
    public static final <E, R> R consume(BroadcastChannel broadcastChannel, Function1 function1) {
        ReceiveChannel receiveChannelOpenSubscription = broadcastChannel.openSubscription();
        try {
            return (R) function1.invoke(receiveChannelOpenSubscription);
        } finally {
            receiveChannelOpenSubscription.cancel(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ab A[Catch: all -> 0x00b8, TRY_LEAVE, TryCatch #2 {all -> 0x00b8, blocks: (B:32:0x00a3, B:34:0x00ab), top: B:48:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x009e -> B:48:0x00a3). Please report as a decompilation issue!!! */
    @kotlin.Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <E> java.lang.Object consumeEach(kotlinx.coroutines.channels.BroadcastChannel r12, kotlin.jvm.functions.Function1 r13, kotlin.coroutines.Continuation r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.consumeEach(kotlinx.coroutines.channels.BroadcastChannel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Function1 consumes(ReceiveChannel receiveChannel) {
        ChannelsKt__DeprecatedKt$$ExternalSyntheticLambda0 channelsKt__DeprecatedKt$$ExternalSyntheticLambda0 = new ChannelsKt__DeprecatedKt$$ExternalSyntheticLambda0(0);
        channelsKt__DeprecatedKt$$ExternalSyntheticLambda0.f$0 = receiveChannel;
        VarHandle.storeStoreFence();
        return channelsKt__DeprecatedKt$$ExternalSyntheticLambda0;
    }

    public static final Function1 consumesAll(ReceiveChannel... receiveChannelArr) {
        ChannelsKt__DeprecatedKt$$ExternalSyntheticLambda0 channelsKt__DeprecatedKt$$ExternalSyntheticLambda0 = new ChannelsKt__DeprecatedKt$$ExternalSyntheticLambda0(1);
        channelsKt__DeprecatedKt$$ExternalSyntheticLambda0.f$0 = receiveChannelArr;
        VarHandle.storeStoreFence();
        return channelsKt__DeprecatedKt$$ExternalSyntheticLambda0;
    }

    public static final <E, K> ReceiveChannel distinctBy(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function2 function2) {
        return ProduceKt.produce(GlobalScope.INSTANCE, coroutineContext, 0, CoroutineStart.DEFAULT, ChannelsKt.consumes(receiveChannel), new C23481(receiveChannel, function2, null));
    }

    public static final <E> ReceiveChannel filter(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function2 function2) {
        return ProduceKt.produce(GlobalScope.INSTANCE, coroutineContext, 0, CoroutineStart.DEFAULT, ChannelsKt.consumes(receiveChannel), new C23491(receiveChannel, function2, null));
    }

    public static final <E> ReceiveChannel filterNotNull(ReceiveChannel receiveChannel) {
        return ChannelsKt.filter(receiveChannel, Dispatchers.getUnconfined(), new C23501(2, null));
    }

    public static final <E, R> ReceiveChannel map(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function2 function2) {
        return ProduceKt.produce(GlobalScope.INSTANCE, coroutineContext, 0, CoroutineStart.DEFAULT, ChannelsKt.consumes(receiveChannel), new C23511(receiveChannel, function2, null));
    }

    public static final <E, R> ReceiveChannel mapIndexed(ReceiveChannel receiveChannel, CoroutineContext coroutineContext, Function3 function3) {
        return ProduceKt.produce(GlobalScope.INSTANCE, coroutineContext, 0, CoroutineStart.DEFAULT, ChannelsKt.consumes(receiveChannel), new C23521(receiveChannel, function3, null));
    }

    /* JADX WARN: Not initialized variable reg: 12, insn: 0x005c: MOVE (r3 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]), block:B:17:0x005b */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e6 A[Catch: all -> 0x012c, TRY_LEAVE, TryCatch #3 {all -> 0x012c, blocks: (B:26:0x00a0, B:30:0x00de, B:32:0x00e6), top: B:52:0x00a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0129 -> B:52:0x00a0). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <E, C extends kotlinx.coroutines.channels.SendChannel> java.lang.Object toChannel(kotlinx.coroutines.channels.ReceiveChannel r17, C r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.toChannel(kotlinx.coroutines.channels.ReceiveChannel, kotlinx.coroutines.channels.SendChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0093 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a2 A[Catch: all -> 0x0051, TRY_LEAVE, TryCatch #0 {all -> 0x0051, blocks: (B:12:0x0044, B:25:0x009a, B:27:0x00a2), top: B:39:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0094 -> B:25:0x009a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <E, C extends java.util.Collection<? super E>> java.lang.Object toCollection(kotlinx.coroutines.channels.ReceiveChannel r12, C r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instructions count: 193
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.toCollection(kotlinx.coroutines.channels.ReceiveChannel, java.util.Collection, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0093 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a2 A[Catch: all -> 0x0051, TRY_LEAVE, TryCatch #1 {all -> 0x0051, blocks: (B:12:0x0044, B:25:0x009a, B:27:0x00a2), top: B:41:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0094 -> B:25:0x009a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <K, V, M extends java.util.Map<? super K, ? super V>> java.lang.Object toMap(kotlinx.coroutines.channels.ReceiveChannel r13, M r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 203
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.toMap(kotlinx.coroutines.channels.ReceiveChannel, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final <E> Object toMutableSet(ReceiveChannel receiveChannel, Continuation continuation) {
        return ChannelsKt.toCollection(receiveChannel, new LinkedHashSet(), continuation);
    }

    public static final <E, R, V> ReceiveChannel zip(ReceiveChannel receiveChannel, ReceiveChannel receiveChannel2, CoroutineContext coroutineContext, Function2 function2) {
        return ProduceKt.produce(GlobalScope.INSTANCE, coroutineContext, 0, CoroutineStart.DEFAULT, ChannelsKt.consumesAll(receiveChannel, receiveChannel2), new C23552(receiveChannel2, receiveChannel, function2, null));
    }
}
