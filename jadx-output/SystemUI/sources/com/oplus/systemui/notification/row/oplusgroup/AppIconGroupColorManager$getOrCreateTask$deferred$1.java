package com.oplus.systemui.notification.row.oplusgroup;

import android.graphics.drawable.Drawable;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.oplus.systemui.notification.row.oplusgroup.AppIconGroupColorManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
final class AppIconGroupColorManager$getOrCreateTask$deferred$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ NotificationEntry $entry;
    final /* synthetic */ Drawable $existingIcon;
    final /* synthetic */ String $key;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ AppIconGroupColorManager this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.row.oplusgroup.AppIconGroupColorManager$getOrCreateTask$deferred$1$1, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ AppIconGroupColorManager.AppIconColorConfig $config;
        final /* synthetic */ String $key;
        int label;
        final /* synthetic */ AppIconGroupColorManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AppIconGroupColorManager appIconGroupColorManager, String str, AppIconGroupColorManager.AppIconColorConfig appIconColorConfig, Continuation continuation) {
            super(2, continuation);
            this.this$0 = appIconGroupColorManager;
            this.$key = str;
            this.$config = appIconColorConfig;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, this.$key, this.$config, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.configMap.put(this.$key, this.$config);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.row.oplusgroup.AppIconGroupColorManager$getOrCreateTask$deferred$1$3, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $key;
        int label;
        final /* synthetic */ AppIconGroupColorManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(AppIconGroupColorManager appIconGroupColorManager, String str, Continuation continuation) {
            super(2, continuation);
            this.this$0 = appIconGroupColorManager;
            this.$key = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass3(this.this$0, this.$key, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return this.this$0.taskMap.remove(this.$key);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppIconGroupColorManager$getOrCreateTask$deferred$1(Drawable drawable, AppIconGroupColorManager appIconGroupColorManager, NotificationEntry notificationEntry, String str, Continuation continuation) {
        super(2, continuation);
        this.$existingIcon = drawable;
        this.this$0 = appIconGroupColorManager;
        this.$entry = notificationEntry;
        this.$key = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AppIconGroupColorManager$getOrCreateTask$deferred$1(this.$existingIcon, this.this$0, this.$entry, this.$key, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AppIconGroupColorManager$getOrCreateTask$deferred$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x008e A[Catch: all -> 0x0048, PHI: r15
  0x008e: PHI (r15v8 android.graphics.drawable.Drawable) = (r15v2 android.graphics.drawable.Drawable), (r15v14 android.graphics.drawable.Drawable) binds: [B:25:0x0058, B:30:0x0074] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #0 {all -> 0x0048, blocks: (B:15:0x0043, B:46:0x00fc, B:48:0x0106, B:50:0x010c, B:21:0x004f, B:29:0x0072, B:35:0x008e, B:37:0x0094, B:39:0x009a, B:42:0x00a1, B:24:0x0056, B:26:0x005a), top: B:60:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x016f A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.row.oplusgroup.AppIconGroupColorManager$getOrCreateTask$deferred$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
