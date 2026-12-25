package com.oplus.systemui.qs.pipeline.domain.interactor;

import android.content.Context;
import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.pipeline.airplane.data.repository.AirplaneModeRepository;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.systemui.qs.pipeline.data.repository.AirplaneModeConfirmRepository;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AirplaneModeConfirmInteractor implements DialogInterface.OnClickListener {
    public static final Companion Companion = new Companion();
    private static final String TAG = "AirplaneModeConfirmInteractor";
    private AlertDialog airplaneConfirmDialog;
    private final AirplaneModeConfirmRepository airplaneModeConfirmRepository;
    private final AirplaneModeRepository airplaneModeRepository;
    private final Context context;
    private final AtomicBoolean initialized = new AtomicBoolean(false);
    private final KeyguardInteractor keyguardInteractor;
    private final CoroutineContext mainCoroutineContext;
    private final CoroutineScope scope;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.pipeline.domain.interactor.AirplaneModeConfirmInteractor$init$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.qs.pipeline.domain.interactor.AirplaneModeConfirmInteractor$init$1$1, reason: invalid class name and collision with other inner class name */
        final class C08511 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ AirplaneModeConfirmInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C08511(AirplaneModeConfirmInteractor airplaneModeConfirmInteractor, Continuation continuation) {
                super(2, continuation);
                this.this$0 = airplaneModeConfirmInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C08511(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C08511) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    AirplaneModeConfirmInteractor airplaneModeConfirmInteractor = this.this$0;
                    this.label = 1;
                    if (AirplaneModeConfirmInteractor.access$collectAirplaneModeConfirmEvent(airplaneModeConfirmInteractor, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = AirplaneModeConfirmInteractor.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            BuildersKt.launch$default(coroutineScope, AirplaneModeConfirmInteractor.this.mainCoroutineContext, null, new C08511(AirplaneModeConfirmInteractor.this, null), 2);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.pipeline.domain.interactor.AirplaneModeConfirmInteractor$setEnabled$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C22201 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $enabled;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22201(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$enabled = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AirplaneModeConfirmInteractor.this.new C22201(this.$enabled, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C22201) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AirplaneModeRepository airplaneModeRepository = AirplaneModeConfirmInteractor.this.airplaneModeRepository;
                boolean z = this.$enabled;
                this.label = 1;
                if (airplaneModeRepository.setIsAirplaneMode(z, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public AirplaneModeConfirmInteractor(Context context, CoroutineScope coroutineScope, CoroutineContext coroutineContext, KeyguardInteractor keyguardInteractor, AirplaneModeRepository airplaneModeRepository, AirplaneModeConfirmRepository airplaneModeConfirmRepository) {
        this.context = context;
        this.scope = coroutineScope;
        this.mainCoroutineContext = coroutineContext;
        this.keyguardInteractor = keyguardInteractor;
        this.airplaneModeRepository = airplaneModeRepository;
        this.airplaneModeConfirmRepository = airplaneModeConfirmRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$collectAirplaneModeConfirmEvent(com.oplus.systemui.qs.pipeline.domain.interactor.AirplaneModeConfirmInteractor r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r5.getClass()
            boolean r0 = r6 instanceof com.oplus.systemui.qs.pipeline.domain.interactor.AirplaneModeConfirmInteractor$collectAirplaneModeConfirmEvent$1
            if (r0 == 0) goto L16
            r0 = r6
            com.oplus.systemui.qs.pipeline.domain.interactor.AirplaneModeConfirmInteractor$collectAirplaneModeConfirmEvent$1 r0 = (com.oplus.systemui.qs.pipeline.domain.interactor.AirplaneModeConfirmInteractor$collectAirplaneModeConfirmEvent$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.oplus.systemui.qs.pipeline.domain.interactor.AirplaneModeConfirmInteractor$collectAirplaneModeConfirmEvent$1 r0 = new com.oplus.systemui.qs.pipeline.domain.interactor.AirplaneModeConfirmInteractor$collectAirplaneModeConfirmEvent$1
            r0.<init>(r5, r6)
        L1b:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L33
            if (r2 == r4) goto L2f
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L2f:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4f
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            com.oplus.systemui.qs.pipeline.data.repository.AirplaneModeConfirmRepository r6 = r5.airplaneModeConfirmRepository
            kotlinx.coroutines.flow.SharedFlow r6 = r6.getAirplaneModeConfirmEvent()
            com.oplus.systemui.qs.pipeline.domain.interactor.AirplaneModeConfirmInteractor$collectAirplaneModeConfirmEvent$2 r2 = new com.oplus.systemui.qs.pipeline.domain.interactor.AirplaneModeConfirmInteractor$collectAirplaneModeConfirmEvent$2
            r2.<init>()
            r2.this$0 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.label = r4
            java.lang.Object r5 = r6.collect(r2, r0)
            if (r5 != r1) goto L4f
            return r1
        L4f:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.pipeline.domain.interactor.AirplaneModeConfirmInteractor.access$collectAirplaneModeConfirmEvent(com.oplus.systemui.qs.pipeline.domain.interactor.AirplaneModeConfirmInteractor, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final void access$showDialog(AirplaneModeConfirmInteractor airplaneModeConfirmInteractor) {
        airplaneModeConfirmInteractor.getClass();
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "showDialog: ", null, 8);
        AlertDialog alertDialogCreate = airplaneModeConfirmInteractor.airplaneConfirmDialog;
        if (alertDialogCreate == null) {
            COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(airplaneModeConfirmInteractor.context, R.style.COUIAlertDialog_Center);
            cOUIAlertDialogBuilder.m8901setPositiveButton(R.string.oplusos_customize_airplane_mode_dialog_continue, (DialogInterface.OnClickListener) airplaneModeConfirmInteractor);
            cOUIAlertDialogBuilder.m8897setNegativeButton(R.string.oplusos_customize_airplane_mode_dialog_cancel, (DialogInterface.OnClickListener) airplaneModeConfirmInteractor);
            cOUIAlertDialogBuilder.setMessage(R.string.oplusos_customize_airplane_mode_dialog).setTitle(R.string.oplus_alert_dialog_title_tips);
            alertDialogCreate = cOUIAlertDialogBuilder.create();
            alertDialogCreate.setCancelable(false);
            alertDialogCreate.setCanceledOnTouchOutside(false);
            if (alertDialogCreate.getWindow() != null) {
                SystemUIDialog.setWindowOnTop(alertDialogCreate, airplaneModeConfirmInteractor.keyguardInteractor.isKeyguardCurrentlyShowing());
            }
        }
        alertDialogCreate.show();
        airplaneModeConfirmInteractor.airplaneConfirmDialog = alertDialogCreate;
    }

    private final void setEnabled(boolean z) {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("setEnabled: ", z), null, 8);
        BuildersKt.launch$default(this.scope, null, null, new C22201(z, null), 3);
    }

    public final void init() {
        if (this.initialized.compareAndSet(false, true)) {
            this.airplaneModeConfirmRepository.init();
            BuildersKt.launch$default(this.scope, null, null, new AnonymousClass1(null), 3);
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        setEnabled(-1 == i);
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "dismissDialog: ", null, 8);
        AlertDialog alertDialog = this.airplaneConfirmDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        this.airplaneConfirmDialog = null;
    }
}
