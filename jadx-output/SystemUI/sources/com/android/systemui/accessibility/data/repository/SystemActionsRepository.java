package com.android.systemui.accessibility.data.repository;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SystemActionsRepository {
    public static final Companion Companion = new Companion();
    private final AccessibilityManager accessibilityManager;
    private final CoroutineDispatcher backgroundDispatcher;
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.data.repository.SystemActionsRepository$registerDismissShadeSystemAction$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SystemActionsRepository.this.registerDismissShadeSystemAction(this);
        }
    }

    public SystemActionsRepository(CoroutineDispatcher coroutineDispatcher, Context context, AccessibilityManager accessibilityManager) {
        this.backgroundDispatcher = coroutineDispatcher;
        this.context = context;
        this.accessibilityManager = accessibilityManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object registerDismissShadeSystemAction(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.accessibility.data.repository.SystemActionsRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.accessibility.data.repository.SystemActionsRepository$registerDismissShadeSystemAction$1 r0 = (com.android.systemui.accessibility.data.repository.SystemActionsRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.accessibility.data.repository.SystemActionsRepository$registerDismissShadeSystemAction$1 r0 = new com.android.systemui.accessibility.data.repository.SystemActionsRepository$registerDismissShadeSystemAction$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            if (r1 == 0) goto L58
            r2 = 1
            if (r1 != r2) goto L51
            java.lang.Object r0 = r0.L$0
            android.content.Intent r0 = (android.content.Intent) r0
            kotlin.ResultKt.throwOnFailure(r5)
            android.app.PendingIntent r5 = (android.app.PendingIntent) r5
            android.view.accessibility.AccessibilityManager r0 = r4.accessibilityManager
            r5.getClass()
            android.content.Context r1 = r4.context
            r2 = 17039640(0x1040118, float:2.4245356E-38)
            java.lang.String r1 = r1.getString(r2)
            android.app.RemoteAction r2 = new android.app.RemoteAction
            android.content.Context r4 = r4.context
            r3 = 17301684(0x10800b4, float:2.497976E-38)
            android.graphics.drawable.Icon r4 = android.graphics.drawable.Icon.createWithResource(r4, r3)
            r2.<init>(r4, r1, r1, r5)
            r4 = 15
            r0.registerSystemAction(r2, r4)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L51:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L58:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.accessibility.data.repository.SystemActionsRepository.registerDismissShadeSystemAction(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object unregisterDismissShadeSystemAction(Continuation continuation) {
        return Unit.INSTANCE;
    }
}
