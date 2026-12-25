package com.android.systemui.wallpapers.data.repository;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WallpaperRepositoryImpl$special$$inlined$map$2$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;
    public /* synthetic */ WallpaperRepositoryImpl this$0;

    /* renamed from: com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$2$2$1, reason: invalid class name */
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
            return WallpaperRepositoryImpl$special$$inlined$map$2$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) throws android.content.res.Resources.NotFoundException {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$2$2.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$2$2$1 r0 = (com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$2$2.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$2$2$1 r0 = new com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$2$2$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 != r4) goto L33
            java.lang.Object r7 = r0.L$3
            kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
            java.lang.Object r7 = r0.L$1
            com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$2$2$1 r7 = (com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$2$2.AnonymousClass1) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto Lba
        L33:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r3
        L39:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.flow.FlowCollector r9 = r7.$this_unsafeFlow
            r2 = r8
            android.app.WallpaperInfo r2 = (android.app.WallpaperInfo) r2
            com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl r7 = r7.this$0
            android.content.Context r7 = com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl.access$getContext$p(r7)
            android.content.res.Resources r7 = r7.getResources()
            r5 = 2131953375(0x7f1306df, float:1.954322E38)
            java.lang.String r7 = r7.getString(r5)
            if (r2 == 0) goto L5f
            android.content.ComponentName r5 = r2.getComponent()
            if (r5 == 0) goto L5f
            java.lang.String r5 = r5.getClassName()
            goto L60
        L5f:
            r5 = r3
        L60:
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r7)
            boolean r5 = com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl.DEBUG
            if (r5 == 0) goto L92
            java.lang.String r5 = com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl.access$getTAG$cp()
            if (r2 == 0) goto L78
            android.content.ComponentName r2 = r2.getComponent()
            if (r2 == 0) goto L78
            java.lang.String r3 = r2.getClassName()
        L78:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r6 = "shouldSendNotificationLayout:"
            r2.<init>(r6)
            r2.append(r7)
            java.lang.String r6 = " wallpaperInfo:"
            r2.append(r6)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            android.util.Log.d(r5, r2)
        L92:
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$0 = r2
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r0.L$1 = r2
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$2 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$3 = r8
            r8 = 0
            r0.I$0 = r8
            r0.label = r4
            java.lang.Object r7 = r9.emit(r7, r0)
            if (r7 != r1) goto Lba
            return r1
        Lba:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$2$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
