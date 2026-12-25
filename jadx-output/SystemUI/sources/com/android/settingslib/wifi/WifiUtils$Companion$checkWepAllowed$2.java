package com.android.settingslib.wifi;

import android.content.Context;
import android.content.Intent;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class WifiUtils$Companion$checkWepAllowed$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ int $dialogWindowType;
    final /* synthetic */ Function0 $onAllowed;
    final /* synthetic */ Function1 $onStartActivity;
    final /* synthetic */ String $ssid;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.wifi.WifiUtils$Companion$checkWepAllowed$2$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function0 $onAllowed;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Function0 function0, Continuation continuation) {
            super(2, continuation);
            this.$onAllowed = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$onAllowed, continuation);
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
            this.$onAllowed.invoke();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.wifi.WifiUtils$Companion$checkWepAllowed$2$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Intent $intent;
        final /* synthetic */ Function1 $onStartActivity;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function1 function1, Intent intent, Continuation continuation) {
            super(2, continuation);
            this.$onStartActivity = function1;
            this.$intent = intent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$onStartActivity, this.$intent, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            this.$onStartActivity.invoke(this.$intent);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WifiUtils$Companion$checkWepAllowed$2(Context context, Function0 function0, int i, String str, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.$context = context;
        this.$onAllowed = function0;
        this.$dialogWindowType = i;
        this.$ssid = str;
        this.$onStartActivity = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WifiUtils$Companion$checkWepAllowed$2(this.$context, this.$onAllowed, this.$dialogWindowType, this.$ssid, this.$onStartActivity, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WifiUtils$Companion$checkWepAllowed$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006a, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r9, r1, r8) == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a5, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r1, r3, r8) != r0) goto L29;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 3
            r3 = 2
            r4 = 0
            r5 = 1
            if (r1 == 0) goto L22
            if (r1 == r5) goto L1e
            if (r1 == r3) goto L19
            if (r1 != r2) goto L13
            goto L19
        L13:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r4
        L19:
            kotlin.ResultKt.throwOnFailure(r9)
            goto La8
        L1e:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L51
        L22:
            kotlin.ResultKt.throwOnFailure(r9)
            android.content.Context r9 = r8.$context
            java.lang.Class<android.net.wifi.WifiManager> r1 = android.net.wifi.WifiManager.class
            java.lang.Object r9 = r9.getSystemService(r1)
            android.net.wifi.WifiManager r9 = (android.net.wifi.WifiManager) r9
            if (r9 != 0) goto L34
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L34:
            boolean r1 = r9.isWepSupported()
            if (r1 != r5) goto L6d
            com.android.settingslib.wifi.WifiUtils$Companion r1 = com.android.settingslib.wifi.WifiUtils.Companion
            r8.label = r5
            r1.getClass()
            kotlinx.coroutines.CoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getDefault()
            com.android.settingslib.wifi.WifiUtils$Companion$queryWepAllowed$2 r5 = new com.android.settingslib.wifi.WifiUtils$Companion$queryWepAllowed$2
            r5.<init>(r9, r4)
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r1, r5, r8)
            if (r9 != r0) goto L51
            goto La7
        L51:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L6d
            kotlinx.coroutines.MainCoroutineDispatcher r9 = kotlinx.coroutines.Dispatchers.getMain()
            com.android.settingslib.wifi.WifiUtils$Companion$checkWepAllowed$2$1 r1 = new com.android.settingslib.wifi.WifiUtils$Companion$checkWepAllowed$2$1
            kotlin.jvm.functions.Function0 r2 = r8.$onAllowed
            r1.<init>(r2, r4)
            r8.label = r3
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r9, r1, r8)
            if (r8 != r0) goto La8
            goto La7
        L6d:
            android.content.Intent r9 = new android.content.Intent
            java.lang.String r1 = "android.intent.action.MAIN"
            r9.<init>(r1)
            int r1 = r8.$dialogWindowType
            java.lang.String r3 = r8.$ssid
            android.content.ComponentName r5 = new android.content.ComponentName
            java.lang.String r6 = "com.android.settings"
            java.lang.String r7 = "com.android.settings.network.WepNetworkDialogActivity"
            r5.<init>(r6, r7)
            r9.setComponent(r5)
            java.lang.String r5 = "dialog_window_type"
            r9.putExtra(r5, r1)
            java.lang.String r1 = "ssid"
            r9.putExtra(r1, r3)
            r1 = 268435456(0x10000000, float:2.524355E-29)
            android.content.Intent r9 = r9.addFlags(r1)
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            com.android.settingslib.wifi.WifiUtils$Companion$checkWepAllowed$2$2 r3 = new com.android.settingslib.wifi.WifiUtils$Companion$checkWepAllowed$2$2
            kotlin.jvm.functions.Function1 r5 = r8.$onStartActivity
            r3.<init>(r5, r9, r4)
            r8.label = r2
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r1, r3, r8)
            if (r8 != r0) goto La8
        La7:
            return r0
        La8:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.wifi.WifiUtils$Companion$checkWepAllowed$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
