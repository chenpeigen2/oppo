package com.android.systemui.wallpapers.data.repository;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WallpaperRepositoryImpl$special$$inlined$map$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ WallpaperRepositoryImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$1$2, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ WallpaperRepositoryImpl this$0;

        /* renamed from: com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$1$2$1, reason: invalid class name */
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
                com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl r0 = r7.this$0
                boolean r1 = r9 instanceof com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r1 == 0) goto L15
                r1 = r9
                com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$1$2$1 r1 = (com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.label = r2
                goto L1a
            L15:
                com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$1$2$1 r1 = new com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$1$2$1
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
                com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$1$2$1 r7 = (com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r7
                kotlin.ResultKt.throwOnFailure(r9)
                goto L95
            L33:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                r7 = 0
                return r7
            L3a:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlinx.coroutines.flow.FlowCollector r7 = r7.$this_unsafeFlow
                r9 = r8
                kotlin.Triple r9 = (kotlin.Triple) r9
                com.android.systemui.util.settings.SecureSettings r9 = com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl.access$getSecureSettings$p(r0)
                java.lang.String r3 = "doze_always_on"
                r5 = 0
                int r9 = r9.getInt(r3, r5)
                if (r9 != r4) goto L51
                r9 = r4
                goto L52
            L51:
                r9 = r5
            L52:
                com.android.systemui.util.settings.SecureSettings r3 = com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl.access$getSecureSettings$p(r0)
                java.lang.String r6 = "doze_always_on_wallpaper_enabled"
                int r3 = r3.getInt(r6, r5)
                if (r3 != r4) goto L60
                r3 = r4
                goto L61
            L60:
                r3 = r5
            L61:
                if (r9 == 0) goto L6d
                if (r3 == 0) goto L6d
                boolean r9 = com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl.access$configEnabled(r0)
                if (r9 == 0) goto L6d
                r9 = r4
                goto L6e
            L6d:
                r9 = r5
            L6e:
                java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r9)
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r1.L$0 = r0
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r1.L$1 = r0
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r1.L$2 = r8
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r1.L$3 = r8
                r1.I$0 = r5
                r1.label = r4
                java.lang.Object r7 = r7.emit(r9, r1)
                if (r7 != r2) goto L95
                return r2
            L95:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ WallpaperRepositoryImpl$special$$inlined$map$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                Flow flow = this.$this_unsafeTransform$inlined;
                WallpaperRepositoryImpl wallpaperRepositoryImpl = this.this$0;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.this$0 = wallpaperRepositoryImpl;
                VarHandle.storeStoreFence();
                Object objCollect = flow.collect(anonymousClass2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                StateFlow stateFlow = (StateFlow) this.$this_unsafeTransform$inlined;
                WallpaperRepositoryImpl wallpaperRepositoryImpl2 = this.this$0;
                WallpaperRepositoryImpl$special$$inlined$map$2$2 wallpaperRepositoryImpl$special$$inlined$map$2$2 = new WallpaperRepositoryImpl$special$$inlined$map$2$2();
                wallpaperRepositoryImpl$special$$inlined$map$2$2.$this_unsafeFlow = flowCollector;
                wallpaperRepositoryImpl$special$$inlined$map$2$2.this$0 = wallpaperRepositoryImpl2;
                VarHandle.storeStoreFence();
                Object objCollect2 = stateFlow.collect(wallpaperRepositoryImpl$special$$inlined$map$2$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
