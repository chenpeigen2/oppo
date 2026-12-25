package com.oplus.systemui.keyguard.domain.quickaffordance;

import android.content.Context;
import com.android.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractorEx;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AffordanceSqlHelper {
    public static final Companion Companion = new Companion();
    public static final String TAG = "AffordanceSqlHelper";
    private static AffordanceSqlHelper instance;
    private final Lazy interactor$delegate = LazyKt__LazyJVMKt.lazy(new AffordanceSqlHelper$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final AffordanceSqlHelper getInstance() {
            AffordanceSqlHelper affordanceSqlHelper;
            AffordanceSqlHelper affordanceSqlHelper2 = AffordanceSqlHelper.instance;
            if (affordanceSqlHelper2 != null) {
                return affordanceSqlHelper2;
            }
            synchronized (AffordanceSqlHelper.class) {
                affordanceSqlHelper = AffordanceSqlHelper.instance;
                if (affordanceSqlHelper == null) {
                    affordanceSqlHelper = new AffordanceSqlHelper();
                    AffordanceSqlHelper.instance = affordanceSqlHelper;
                }
            }
            return affordanceSqlHelper;
        }

        public final boolean isDeviceNotSupportFlashlight(String str) {
            return Intrinsics.areEqual(str, "flashlight") && !FeatureOption.INSTANCE.getHasFlashlight();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.domain.quickaffordance.AffordanceSqlHelper$clearSelection$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ AffordanceSqlHelper this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.keyguard.domain.quickaffordance.AffordanceSqlHelper$clearSelection$1$1, reason: invalid class name and collision with other inner class name */
        final class C07221 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ AffordanceSqlHelper this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C07221(AffordanceSqlHelper affordanceSqlHelper, Continuation continuation) {
                super(2, continuation);
                this.this$0 = affordanceSqlHelper;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C07221(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C07221) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                OplusKeyguardQuickAffordanceInteractorEx interactor = this.this$0.getInteractor();
                this.label = 1;
                Object objClearselect = interactor.clearselect(this);
                return objClearselect == coroutine_suspended ? coroutine_suspended : objClearselect;
            }
        }

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    KgdLogUtil.i(AffordanceSqlHelper.TAG, "deleteEndSelection: start");
                    BuildersKt.runBlocking(EmptyCoroutineContext.INSTANCE, new C07221(this.this$0, null));
                    KgdLogUtil.i(AffordanceSqlHelper.TAG, "deleteEndSelection: finish");
                    break;
                case 1:
                    KgdLogUtil.i(AffordanceSqlHelper.TAG, "deleteEndSelection: start");
                    BuildersKt.runBlocking(EmptyCoroutineContext.INSTANCE, new AffordanceSqlHelper$deleteEndSelection$1$1(this.this$0, null));
                    KgdLogUtil.i(AffordanceSqlHelper.TAG, "deleteEndSelection: finish");
                    break;
                default:
                    KgdLogUtil.i(AffordanceSqlHelper.TAG, "deleteStartSelection: start");
                    BuildersKt.runBlocking(EmptyCoroutineContext.INSTANCE, new AffordanceSqlHelper$deleteStartSelection$1$1(this.this$0, null));
                    KgdLogUtil.i(AffordanceSqlHelper.TAG, "deleteStartSelection: finish");
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.domain.quickaffordance.AffordanceSqlHelper$insertEndSelection$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC20711 implements Runnable {
        public /* synthetic */ String $affordanceId;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ AffordanceSqlHelper this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.keyguard.domain.quickaffordance.AffordanceSqlHelper$insertEndSelection$1$1, reason: invalid class name and collision with other inner class name */
        final class C07231 extends SuspendLambda implements Function2 {
            final /* synthetic */ String $affordanceId;
            int label;
            final /* synthetic */ AffordanceSqlHelper this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C07231(AffordanceSqlHelper affordanceSqlHelper, String str, Continuation continuation) {
                super(2, continuation);
                this.this$0 = affordanceSqlHelper;
                this.$affordanceId = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C07231(this.this$0, this.$affordanceId, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C07231) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                OplusKeyguardQuickAffordanceInteractorEx interactor = this.this$0.getInteractor();
                String str = this.$affordanceId;
                this.label = 1;
                Object objSelect = interactor.select("bottom_end", str, this);
                return objSelect == coroutine_suspended ? coroutine_suspended : objSelect;
            }
        }

        public /* synthetic */ RunnableC20711(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    KgdLogUtil.i(AffordanceSqlHelper.TAG, "insertEndSelection: start: " + this.$affordanceId);
                    BuildersKt.runBlocking(EmptyCoroutineContext.INSTANCE, new C07231(this.this$0, this.$affordanceId, null));
                    KgdLogUtil.i(AffordanceSqlHelper.TAG, "insertEndSelection: finish");
                    break;
                default:
                    KgdLogUtil.i(AffordanceSqlHelper.TAG, "insertStartSelection: start: " + this.$affordanceId);
                    BuildersKt.runBlocking(EmptyCoroutineContext.INSTANCE, new AffordanceSqlHelper$insertStartSelection$1$1(this.this$0, this.$affordanceId, null));
                    KgdLogUtil.i(AffordanceSqlHelper.TAG, "insertStartSelection: finish");
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OplusKeyguardQuickAffordanceInteractorEx getInteractor() {
        return (OplusKeyguardQuickAffordanceInteractorEx) this.interactor$delegate.getValue();
    }

    public final void clearSelection(Context context) {
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(anonymousClass1);
    }

    public final void deleteEndSelection(Context context) {
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(anonymousClass1);
    }

    public final void deleteStartSelection(Context context) {
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(2);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(anonymousClass1);
    }

    public final void insertEndSelection(Context context, String str) {
        if (Companion.isDeviceNotSupportFlashlight(str)) {
            KeyguardVFXController$$ExternalSyntheticOutline0.m("insertEndSelection skip unsupported affordance: ", str, TAG);
            return;
        }
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        RunnableC20711 runnableC20711 = new RunnableC20711(0);
        runnableC20711.$affordanceId = str;
        runnableC20711.this$0 = this;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(runnableC20711);
    }

    public final void insertStartSelection(Context context, String str) {
        if (Companion.isDeviceNotSupportFlashlight(str)) {
            KeyguardVFXController$$ExternalSyntheticOutline0.m("insertStartSelection skip unsupported affordance: ", str, TAG);
            return;
        }
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        RunnableC20711 runnableC20711 = new RunnableC20711(1);
        runnableC20711.$affordanceId = str;
        runnableC20711.this$0 = this;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(runnableC20711);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0044 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String queryEndSelection(android.content.Context r4) {
        /*
            r3 = this;
            com.oplus.systemui.keyguard.domain.quickaffordance.AffordanceSqlHelper$queryEndSelection$task$1 r4 = new com.oplus.systemui.keyguard.domain.quickaffordance.AffordanceSqlHelper$queryEndSelection$task$1
            r0 = 0
            r4.<init>(r0)
            r4.this$0 = r3
            java.lang.invoke.VarHandle.storeStoreFence()
            r3 = 0
            com.oplusos.keyguard.utils.KeyguardThreadUtil$Companion r0 = com.oplusos.keyguard.utils.KeyguardThreadUtil.Companion     // Catch: java.lang.Throwable -> L1f
            java.util.concurrent.Future r4 = r0.postOnBackgroundThread(r4)     // Catch: java.lang.Throwable -> L1f
            java.lang.Object r4 = r4.get()     // Catch: java.lang.Throwable -> L1f
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L1d
            java.lang.Object r0 = kotlin.Result.m10817constructorimpl(r0)     // Catch: java.lang.Throwable -> L1d
            goto L29
        L1d:
            r0 = move-exception
            goto L21
        L1f:
            r0 = move-exception
            r4 = r3
        L21:
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m10817constructorimpl(r0)
        L29:
            java.lang.Throwable r0 = kotlin.Result.m10818exceptionOrNullimpl(r0)
            if (r0 == 0) goto L3b
            java.lang.String r0 = r0.getMessage()
            java.lang.String r1 = "queryEndSelection Exception: "
            java.lang.String r2 = "AffordanceSqlHelper"
            com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0.m$1(r1, r0, r2)
        L3b:
            boolean r0 = r4 instanceof java.lang.String
            if (r0 == 0) goto L42
            r3 = r4
            java.lang.String r3 = (java.lang.String) r3
        L42:
            if (r3 != 0) goto L47
            java.lang.String r3 = "none"
        L47:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.domain.quickaffordance.AffordanceSqlHelper.queryEndSelection(android.content.Context):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0044 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String queryStartSelection(android.content.Context r4) {
        /*
            r3 = this;
            com.oplus.systemui.keyguard.domain.quickaffordance.AffordanceSqlHelper$queryEndSelection$task$1 r4 = new com.oplus.systemui.keyguard.domain.quickaffordance.AffordanceSqlHelper$queryEndSelection$task$1
            r0 = 1
            r4.<init>(r0)
            r4.this$0 = r3
            java.lang.invoke.VarHandle.storeStoreFence()
            r3 = 0
            com.oplusos.keyguard.utils.KeyguardThreadUtil$Companion r0 = com.oplusos.keyguard.utils.KeyguardThreadUtil.Companion     // Catch: java.lang.Throwable -> L1f
            java.util.concurrent.Future r4 = r0.postOnBackgroundThread(r4)     // Catch: java.lang.Throwable -> L1f
            java.lang.Object r4 = r4.get()     // Catch: java.lang.Throwable -> L1f
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L1d
            java.lang.Object r0 = kotlin.Result.m10817constructorimpl(r0)     // Catch: java.lang.Throwable -> L1d
            goto L29
        L1d:
            r0 = move-exception
            goto L21
        L1f:
            r0 = move-exception
            r4 = r3
        L21:
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m10817constructorimpl(r0)
        L29:
            java.lang.Throwable r0 = kotlin.Result.m10818exceptionOrNullimpl(r0)
            if (r0 == 0) goto L3b
            java.lang.String r0 = r0.getMessage()
            java.lang.String r1 = "queryStartSelection Exception: "
            java.lang.String r2 = "AffordanceSqlHelper"
            com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0.m$1(r1, r0, r2)
        L3b:
            boolean r0 = r4 instanceof java.lang.String
            if (r0 == 0) goto L42
            r3 = r4
            java.lang.String r3 = (java.lang.String) r3
        L42:
            if (r3 != 0) goto L47
            java.lang.String r3 = "none"
        L47:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.domain.quickaffordance.AffordanceSqlHelper.queryStartSelection(android.content.Context):java.lang.String");
    }
}
