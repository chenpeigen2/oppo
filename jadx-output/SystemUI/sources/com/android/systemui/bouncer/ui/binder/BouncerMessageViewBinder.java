package com.android.systemui.bouncer.ui.binder;

import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.systemui.bouncer.domain.interactor.BouncerMessageInteractor;
import com.android.systemui.bouncer.shared.model.BouncerMessageModel;
import com.android.systemui.bouncer.ui.BouncerMessageView;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.log.BouncerLogger;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BouncerMessageViewBinder {
    public static final BouncerMessageViewBinder INSTANCE = new BouncerMessageViewBinder();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bouncer.ui.binder.BouncerMessageViewBinder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ BouncerLogger $bouncerLogger;
        final /* synthetic */ KeyguardMessageAreaController.Factory $factory;
        final /* synthetic */ BouncerMessageInteractor $interactor;
        final /* synthetic */ BouncerMessageView $view;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.bouncer.ui.binder.BouncerMessageViewBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        final class C01331 extends SuspendLambda implements Function2 {
            final /* synthetic */ BouncerLogger $bouncerLogger;
            final /* synthetic */ BouncerMessageInteractor $interactor;
            final /* synthetic */ BouncerMessageView $view;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.bouncer.ui.binder.BouncerMessageViewBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C01341 extends SuspendLambda implements Function2 {
                final /* synthetic */ BouncerLogger $bouncerLogger;
                final /* synthetic */ BouncerMessageInteractor $interactor;
                final /* synthetic */ BouncerMessageView $view;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.bouncer.ui.binder.BouncerMessageViewBinder$bind$1$1$1$1, reason: invalid class name and collision with other inner class name */
                public final class C01351 implements FlowCollector {
                    public /* synthetic */ BouncerLogger $bouncerLogger;
                    public /* synthetic */ BouncerMessageView $view;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) throws Resources.NotFoundException {
                        BouncerMessageModel bouncerMessageModel = (BouncerMessageModel) obj;
                        this.$bouncerLogger.bouncerMessageUpdated(bouncerMessageModel);
                        BouncerMessageViewBinder bouncerMessageViewBinder = BouncerMessageViewBinder.INSTANCE;
                        BouncerMessageView bouncerMessageView = this.$view;
                        BouncerMessageViewBinder.access$updateView(bouncerMessageViewBinder, bouncerMessageView.getPrimaryMessage(), bouncerMessageView.getPrimaryMessageView(), bouncerMessageModel != null ? bouncerMessageModel.getMessage() : null, true);
                        BouncerMessageViewBinder.access$updateView(bouncerMessageViewBinder, bouncerMessageView.getSecondaryMessage(), bouncerMessageView.getSecondaryMessageView(), bouncerMessageModel != null ? bouncerMessageModel.getSecondaryMessage() : null, false);
                        bouncerMessageView.requestLayout();
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C01341(BouncerMessageInteractor bouncerMessageInteractor, BouncerMessageView bouncerMessageView, BouncerLogger bouncerLogger, Continuation continuation) {
                    super(2, continuation);
                    this.$interactor = bouncerMessageInteractor;
                    this.$bouncerLogger = bouncerLogger;
                    this.$view = bouncerMessageView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C01341(this.$interactor, this.$view, this.$bouncerLogger, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C01341) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow bouncerMessage = this.$interactor.getBouncerMessage();
                        BouncerLogger bouncerLogger = this.$bouncerLogger;
                        BouncerMessageView bouncerMessageView = this.$view;
                        C01351 c01351 = new C01351();
                        c01351.$bouncerLogger = bouncerLogger;
                        c01351.$view = bouncerMessageView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (bouncerMessage.collect(c01351, this) == coroutine_suspended) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01331(BouncerMessageInteractor bouncerMessageInteractor, BouncerMessageView bouncerMessageView, BouncerLogger bouncerLogger, Continuation continuation) {
                super(2, continuation);
                this.$bouncerLogger = bouncerLogger;
                this.$interactor = bouncerMessageInteractor;
                this.$view = bouncerMessageView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C01331 c01331 = new C01331(this.$interactor, this.$view, this.$bouncerLogger, continuation);
                c01331.L$0 = obj;
                return c01331;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C01331) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                this.$bouncerLogger.startBouncerMessageInteractor();
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C01341(this.$interactor, this.$view, this.$bouncerLogger, null), 7);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BouncerMessageView bouncerMessageView, KeyguardMessageAreaController.Factory factory, BouncerLogger bouncerLogger, BouncerMessageInteractor bouncerMessageInteractor, Continuation continuation) {
            super(3, continuation);
            this.$view = bouncerMessageView;
            this.$factory = factory;
            this.$bouncerLogger = bouncerLogger;
            this.$interactor = bouncerMessageInteractor;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$view, this.$factory, this.$bouncerLogger, this.$interactor, (Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.$view.init(this.$factory);
                KeyguardMessageAreaController primaryMessage = this.$view.getPrimaryMessage();
                if (primaryMessage != null) {
                    primaryMessage.setIsVisible(true);
                }
                KeyguardMessageAreaController secondaryMessage = this.$view.getSecondaryMessage();
                if (secondaryMessage != null) {
                    secondaryMessage.setIsVisible(true);
                }
                Lifecycle.State state = Lifecycle.State.STARTED;
                C01331 c01331 = new C01331(this.$interactor, this.$view, this.$bouncerLogger, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c01331, this) == coroutine_suspended) {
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

    /* JADX WARN: Removed duplicated region for block: B:16:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void access$updateView(com.android.systemui.bouncer.ui.binder.BouncerMessageViewBinder r2, com.android.keyguard.KeyguardMessageAreaController r3, com.android.keyguard.BouncerKeyguardMessageArea r4, com.android.systemui.bouncer.shared.model.Message r5, boolean r6) throws android.content.res.Resources.NotFoundException {
        /*
            r2.getClass()
            if (r4 == 0) goto L8a
            if (r3 != 0) goto L9
            goto L8a
        L9:
            r2 = 0
            if (r5 == 0) goto L11
            java.lang.String r0 = r5.getMessage()
            goto L12
        L11:
            r0 = r2
        L12:
            if (r0 != 0) goto L25
            if (r5 == 0) goto L1a
            java.lang.Integer r2 = r5.getMessageResId()
        L1a:
            if (r2 == 0) goto L1d
            goto L25
        L1d:
            r2 = 0
            r3.setIsVisible(r2)
            r3.setMessage(r2)
            goto L75
        L25:
            r2 = 1
            r3.setIsVisible(r2)
            java.lang.String r2 = r5.getMessage()
            if (r2 != 0) goto L31
            java.lang.String r2 = ""
        L31:
            java.lang.Integer r0 = r5.getMessageResId()
            if (r0 == 0) goto L6e
            java.lang.Integer r0 = r5.getMessageResId()
            if (r0 != 0) goto L3e
            goto L44
        L3e:
            int r0 = r0.intValue()
            if (r0 == 0) goto L6e
        L44:
            android.content.res.Resources r2 = r4.getResources()
            java.lang.Integer r0 = r5.getMessageResId()
            int r0 = r0.intValue()
            java.lang.String r2 = r2.getString(r0)
            java.util.Map r0 = r5.getFormatterArgs()
            if (r0 == 0) goto L6e
            android.content.res.Resources r2 = r4.getResources()
            java.util.Map r0 = r5.getFormatterArgs()
            java.lang.Integer r1 = r5.getMessageResId()
            int r1 = r1.intValue()
            java.lang.String r2 = android.util.PluralsMessageFormatter.format(r2, r0, r1)
        L6e:
            boolean r0 = r5.getAnimate()
            r3.setMessage(r2, r0)
        L75:
            if (r5 == 0) goto L80
            android.content.res.ColorStateList r2 = r5.getColorState()
            if (r2 == 0) goto L80
            r3.setNextMessageColor(r2)
        L80:
            if (r6 == 0) goto L85
            android.text.TextUtils$TruncateAt r2 = android.text.TextUtils.TruncateAt.END
            goto L87
        L85:
            android.text.TextUtils$TruncateAt r2 = android.text.TextUtils.TruncateAt.MARQUEE
        L87:
            r4.setEllipsize(r2)
        L8a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.binder.BouncerMessageViewBinder.access$updateView(com.android.systemui.bouncer.ui.binder.BouncerMessageViewBinder, com.android.keyguard.KeyguardMessageAreaController, com.android.keyguard.BouncerKeyguardMessageArea, com.android.systemui.bouncer.shared.model.Message, boolean):void");
    }

    public static final void bind(BouncerMessageView bouncerMessageView, BouncerMessageInteractor bouncerMessageInteractor, KeyguardMessageAreaController.Factory factory, BouncerLogger bouncerLogger) {
        RepeatWhenAttachedKt.repeatWhenAttached$default(bouncerMessageView, null, new AnonymousClass1(bouncerMessageView, factory, bouncerLogger, bouncerMessageInteractor, null), 3);
    }
}
