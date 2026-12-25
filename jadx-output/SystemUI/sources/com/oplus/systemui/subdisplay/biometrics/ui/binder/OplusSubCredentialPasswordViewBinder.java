package com.oplus.systemui.subdisplay.biometrics.ui.binder;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.R;
import com.android.systemui.biometrics.AuthContainerView;
import com.android.systemui.biometrics.ui.CredentialView;
import com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel;
import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;
import com.android.systemui.biometrics.ui.viewmodel.SubCredentialViewAnimatorStyle;
import com.android.systemui.biometrics.ui.viewmodel.VerifiedResult;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.coui.appcompat.lockview.COUINumericKeyboard;
import com.oplus.keyguard.security.view.WrongAnimationType;
import com.oplus.keyguard.utils.KeyguardPasswordUtils;
import com.oplus.systemui.media.seedling.utils.StatisticsManager;
import com.oplus.systemui.subdisplay.biometrics.ui.OplusSubCredentialPasswordView;
import com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialPasswordViewBinder;
import com.oplus.systemui.subdisplay.security.AutoConfigTextView;
import com.oplus.systemui.subdisplay.security.SubAnimationUtils;
import com.oplus.systemui.subdisplay.security.SubNumericKeyboardWidget;
import com.oplus.systemui.subdisplay.security.SubPinSimpleLockInputWidget;
import com.oplus.systemui.subdisplay.security.widget.SubEditInputWidget;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSubCredentialPasswordViewBinder {
    public static final OplusSubCredentialPasswordViewBinder INSTANCE = new OplusSubCredentialPasswordViewBinder();
    public static boolean isPinCredential;
    public static int pinLength;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OnImeSubmitListener implements TextView.OnEditorActionListener {
        private final Function1 onSubmit;

        public OnImeSubmitListener(Function1 function1) {
            this.onSubmit = function1;
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            boolean z = keyEvent == null && (i == 0 || i == 6 || i == 5);
            boolean z2 = keyEvent != null && KeyEvent.isConfirmKey(keyEvent.getKeyCode()) && keyEvent.getAction() == 0;
            if (!z && !z2) {
                return false;
            }
            this.onSubmit.invoke(textView.getText());
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OnKeyboardClickItemListener implements COUINumericKeyboard.OnClickItemListener {
        public static final /* synthetic */ KProperty[] $$delegatedProperties;
        private final SubEditInputWidget editInputWidget;
        private final ReadWriteProperty entry$delegate = new ObservableProperty() { // from class: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialPasswordViewBinder$OnKeyboardClickItemListener$special$$inlined$observable$1
            {
                super("");
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty kProperty, Object obj, Object obj2) {
                SubPinSimpleLockInputWidget subPinSimpleLockInputWidget;
                String str = (String) obj2;
                String str2 = (String) obj;
                int i = OplusSubCredentialPasswordViewBinder.pinLength;
                int length = str.length();
                if (length < 0 || length > i) {
                    return;
                }
                int length2 = str.length() - str2.length();
                OplusSubCredentialPasswordViewBinder.OnKeyboardClickItemListener onKeyboardClickItemListener = this.this$0;
                if (length2 != -1) {
                    if (length2 == 1 && (subPinSimpleLockInputWidget = onKeyboardClickItemListener.simpleLockInputWidget) != null) {
                        subPinSimpleLockInputWidget.setOneCode(str.length());
                        return;
                    }
                    return;
                }
                SubPinSimpleLockInputWidget subPinSimpleLockInputWidget2 = onKeyboardClickItemListener.simpleLockInputWidget;
                if (subPinSimpleLockInputWidget2 != null) {
                    subPinSimpleLockInputWidget2.setDeleteLast(true);
                }
            }
        };
        private final CredentialView.Host host;
        private final Function1 onSubmit;
        private final SubPinSimpleLockInputWidget simpleLockInputWidget;
        private final TextView tipTextView;

        static {
            MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(OnKeyboardClickItemListener.class, StatisticsManager.UPLOAD_KEY_ENTRY, "getEntry()Ljava/lang/String;", 0);
            Reflection.factory.getClass();
            $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl};
        }

        public OnKeyboardClickItemListener(CredentialView.Host host, SubEditInputWidget subEditInputWidget, SubPinSimpleLockInputWidget subPinSimpleLockInputWidget, TextView textView, Function1 function1) {
            this.host = host;
            this.editInputWidget = subEditInputWidget;
            this.simpleLockInputWidget = subPinSimpleLockInputWidget;
            this.tipTextView = textView;
            this.onSubmit = function1;
        }

        public final String getEntry() {
            return (String) this.entry$delegate.getValue(this, $$delegatedProperties[0]);
        }

        public final Function1 getOnSubmit() {
            return this.onSubmit;
        }

        @Override // com.coui.appcompat.lockview.COUINumericKeyboard.OnClickItemListener
        public final void onClickLeft() {
            ((AuthContainerView) this.host).onCredentialAborted();
        }

        @Override // com.coui.appcompat.lockview.COUINumericKeyboard.OnClickItemListener
        public final void onClickNumber(int i) {
            OplusSubCredentialPasswordViewBinder.INSTANCE.getClass();
            if (OplusSubCredentialPasswordViewBinder.isPinFourOrPinSix()) {
                SubPinSimpleLockInputWidget subPinSimpleLockInputWidget = this.simpleLockInputWidget;
                if (subPinSimpleLockInputWidget != null) {
                    subPinSimpleLockInputWidget.setVisibility(0);
                }
                SubEditInputWidget subEditInputWidget = this.editInputWidget;
                if (subEditInputWidget != null) {
                    subEditInputWidget.setVisibility(4);
                }
                setEntry(getEntry() + i);
                if (getEntry().length() == OplusSubCredentialPasswordViewBinder.pinLength) {
                    this.onSubmit.invoke(getEntry());
                    setEntry("");
                }
            } else {
                SubEditInputWidget subEditInputWidget2 = this.editInputWidget;
                if (subEditInputWidget2 != null) {
                    subEditInputWidget2.setVisibility(0);
                }
                SubPinSimpleLockInputWidget subPinSimpleLockInputWidget2 = this.simpleLockInputWidget;
                if (subPinSimpleLockInputWidget2 != null) {
                    subPinSimpleLockInputWidget2.setVisibility(4);
                }
                SubEditInputWidget subEditInputWidget3 = this.editInputWidget;
                if (subEditInputWidget3 != null) {
                    subEditInputWidget3.inputRequestFocus();
                }
                SubEditInputWidget subEditInputWidget4 = this.editInputWidget;
                if (subEditInputWidget4 != null) {
                    subEditInputWidget4.sendNumKeyEvent(i);
                }
            }
            TextView textView = this.tipTextView;
            if (textView != null) {
                textView.setVisibility(4);
            }
        }

        @Override // com.coui.appcompat.lockview.COUINumericKeyboard.OnClickItemListener
        public final void onClickRight() {
            OplusSubCredentialPasswordViewBinder.INSTANCE.getClass();
            if (!OplusSubCredentialPasswordViewBinder.isPinFourOrPinSix()) {
                SubEditInputWidget subEditInputWidget = this.editInputWidget;
                if (subEditInputWidget != null) {
                    subEditInputWidget.sendKeyEvent(67);
                    return;
                }
                return;
            }
            String entry = getEntry();
            int i = OplusSubCredentialPasswordViewBinder.pinLength;
            int length = entry.length();
            if (1 > length || length >= i) {
                return;
            }
            setEntry(entry.substring(0, entry.length() - 1));
        }

        public final void setEntry(String str) {
            this.entry$delegate.setValue(this, $$delegatedProperties[0], str);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialPasswordViewBinder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ SubEditInputWidget $editInputWidget;
        final /* synthetic */ CredentialView.Host $host;
        final /* synthetic */ RelativeLayout $keyguardContainView;
        final /* synthetic */ SubNumericKeyboardWidget $numericKeyboardWidget;
        final /* synthetic */ ImageView $okButton;
        final /* synthetic */ SubPinSimpleLockInputWidget $simpleLock;
        final /* synthetic */ Ref$LongRef $timeOut;
        final /* synthetic */ AutoConfigTextView $titleView;
        final /* synthetic */ OplusSubCredentialPasswordView $view;
        final /* synthetic */ CredentialViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialPasswordViewBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        final class C09801 extends SuspendLambda implements Function2 {
            final /* synthetic */ SubEditInputWidget $editInputWidget;
            final /* synthetic */ CredentialView.Host $host;
            final /* synthetic */ RelativeLayout $keyguardContainView;
            final /* synthetic */ SubNumericKeyboardWidget $numericKeyboardWidget;
            final /* synthetic */ ImageView $okButton;
            final /* synthetic */ SubPinSimpleLockInputWidget $simpleLock;
            final /* synthetic */ Ref$LongRef $timeOut;
            final /* synthetic */ AutoConfigTextView $titleView;
            final /* synthetic */ OplusSubCredentialPasswordView $view;
            final /* synthetic */ CredentialViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialPasswordViewBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C09811 extends SuspendLambda implements Function2 {
                final /* synthetic */ SubPinSimpleLockInputWidget $simpleLock;
                final /* synthetic */ CredentialViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialPasswordViewBinder$bind$1$1$1$1, reason: invalid class name and collision with other inner class name */
                public final class C09821 implements FlowCollector {
                    public /* synthetic */ SubPinSimpleLockInputWidget $simpleLock;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        OplusSubCredentialPasswordViewBinder.isPinCredential = ((Boolean) obj).booleanValue();
                        OplusSubCredentialPasswordViewBinder.INSTANCE.getClass();
                        if (OplusSubCredentialPasswordViewBinder.isPinFourOrPinSix()) {
                            int i = OplusSubCredentialPasswordViewBinder.pinLength;
                            SubPinSimpleLockInputWidget subPinSimpleLockInputWidget = this.$simpleLock;
                            if (i == 6) {
                                if (subPinSimpleLockInputWidget != null) {
                                    subPinSimpleLockInputWidget.setSimpleLockType(1);
                                }
                            } else if (subPinSimpleLockInputWidget != null) {
                                subPinSimpleLockInputWidget.setSimpleLockType(0);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C09811(CredentialViewModel credentialViewModel, SubPinSimpleLockInputWidget subPinSimpleLockInputWidget, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                    this.$simpleLock = subPinSimpleLockInputWidget;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C09811(this.$viewModel, this.$simpleLock, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C09811) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowIsPinCredential = this.$viewModel.isPinCredential();
                        SubPinSimpleLockInputWidget subPinSimpleLockInputWidget = this.$simpleLock;
                        C09821 c09821 = new C09821();
                        c09821.$simpleLock = subPinSimpleLockInputWidget;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowIsPinCredential.collect(c09821, this) == coroutine_suspended) {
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

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialPasswordViewBinder$bind$1$1$2, reason: invalid class name */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ SubEditInputWidget $editInputWidget;
                final /* synthetic */ CredentialView.Host $host;
                final /* synthetic */ SubNumericKeyboardWidget $numericKeyboardWidget;
                final /* synthetic */ ImageView $okButton;
                final /* synthetic */ SubPinSimpleLockInputWidget $simpleLock;
                final /* synthetic */ AutoConfigTextView $titleView;
                final /* synthetic */ OplusSubCredentialPasswordView $view;
                final /* synthetic */ CredentialViewModel $viewModel;
                private /* synthetic */ Object L$0;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialPasswordViewBinder$bind$1$1$2$1, reason: invalid class name and collision with other inner class name */
                public final class C09831 implements FlowCollector {
                    public /* synthetic */ CoroutineScope $$this$launch;
                    public /* synthetic */ SubEditInputWidget $editInputWidget;
                    public /* synthetic */ CredentialView.Host $host;
                    public /* synthetic */ SubNumericKeyboardWidget $numericKeyboardWidget;
                    public /* synthetic */ ImageView $okButton;
                    public /* synthetic */ SubPinSimpleLockInputWidget $simpleLock;
                    public /* synthetic */ AutoConfigTextView $titleView;
                    public /* synthetic */ OplusSubCredentialPasswordView $view;
                    public /* synthetic */ CredentialViewModel $viewModel;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialPasswordViewBinder$bind$1$1$2$1$3, reason: invalid class name */
                    public final class AnonymousClass3 implements View.OnClickListener {
                        public /* synthetic */ CoroutineScope $$this$launch;
                        public /* synthetic */ SubEditInputWidget $editInputWidget;
                        public /* synthetic */ CredentialHeaderViewModel $header;
                        public /* synthetic */ CredentialViewModel $viewModel;

                        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                        /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialPasswordViewBinder$bind$1$1$2$1$3$1, reason: invalid class name and collision with other inner class name */
                        final class C09841 extends SuspendLambda implements Function2 {
                            final /* synthetic */ SubEditInputWidget $editInputWidget;
                            final /* synthetic */ CredentialHeaderViewModel $header;
                            final /* synthetic */ CredentialViewModel $viewModel;
                            int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public C09841(CredentialViewModel credentialViewModel, SubEditInputWidget subEditInputWidget, CredentialHeaderViewModel credentialHeaderViewModel, Continuation continuation) {
                                super(2, continuation);
                                this.$viewModel = credentialViewModel;
                                this.$editInputWidget = subEditInputWidget;
                                this.$header = credentialHeaderViewModel;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation create(Object obj, Continuation continuation) {
                                return new C09841(this.$viewModel, this.$editInputWidget, this.$header, continuation);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ((C09841) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                CharSequence entry;
                                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                int i = this.label;
                                if (i == 0) {
                                    ResultKt.throwOnFailure(obj);
                                    OplusSubCredentialPasswordViewBinder.INSTANCE.getClass();
                                    if (!OplusSubCredentialPasswordViewBinder.isPinFourOrPinSix()) {
                                        CredentialViewModel credentialViewModel = this.$viewModel;
                                        SubEditInputWidget subEditInputWidget = this.$editInputWidget;
                                        if (subEditInputWidget == null || (entry = subEditInputWidget.getEntry()) == null) {
                                            entry = "";
                                        }
                                        CredentialHeaderViewModel credentialHeaderViewModel = this.$header;
                                        this.label = 1;
                                        if (credentialViewModel.checkCredential(entry, credentialHeaderViewModel, this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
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

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            BuildersKt.launch$default(this.$$this$launch, null, null, new C09841(this.$viewModel, this.$editInputWidget, this.$header, null), 3);
                        }
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        CredentialHeaderViewModel credentialHeaderViewModel = (CredentialHeaderViewModel) obj;
                        SubEditInputWidget subEditInputWidget = this.$editInputWidget;
                        CredentialViewModel credentialViewModel = this.$viewModel;
                        CoroutineScope coroutineScope = this.$$this$launch;
                        AutoConfigTextView autoConfigTextView = this.$titleView;
                        if (autoConfigTextView != null) {
                            autoConfigTextView.setText(this.$view.getContext().getString(R.string.keyguard_unlock_with_password));
                        }
                        SubNumericKeyboardWidget subNumericKeyboardWidget = this.$numericKeyboardWidget;
                        if (subNumericKeyboardWidget != null) {
                            CredentialView.Host host = this.$host;
                            SubEditInputWidget subEditInputWidget2 = this.$editInputWidget;
                            SubPinSimpleLockInputWidget subPinSimpleLockInputWidget = this.$simpleLock;
                            AutoConfigTextView autoConfigTextView2 = this.$titleView;
                            OplusSubCredentialPasswordViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0 oplusSubCredentialPasswordViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0 = new OplusSubCredentialPasswordViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0(0);
                            oplusSubCredentialPasswordViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0.f$0 = coroutineScope;
                            oplusSubCredentialPasswordViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0.f$1 = credentialViewModel;
                            oplusSubCredentialPasswordViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0.f$2 = credentialHeaderViewModel;
                            VarHandle.storeStoreFence();
                            subNumericKeyboardWidget.setOnClickItemListener(new OnKeyboardClickItemListener(host, subEditInputWidget2, subPinSimpleLockInputWidget, autoConfigTextView2, oplusSubCredentialPasswordViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0));
                        }
                        if (subEditInputWidget != null) {
                            OplusSubCredentialPasswordViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0 oplusSubCredentialPasswordViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda02 = new OplusSubCredentialPasswordViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0(1);
                            oplusSubCredentialPasswordViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda02.f$0 = coroutineScope;
                            oplusSubCredentialPasswordViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda02.f$1 = credentialViewModel;
                            oplusSubCredentialPasswordViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda02.f$2 = credentialHeaderViewModel;
                            VarHandle.storeStoreFence();
                            subEditInputWidget.setOnEditorActionListener(new OnImeSubmitListener(oplusSubCredentialPasswordViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda02));
                        }
                        ImageView imageView = this.$okButton;
                        if (imageView != null) {
                            AnonymousClass3 anonymousClass3 = new AnonymousClass3();
                            anonymousClass3.$$this$launch = coroutineScope;
                            anonymousClass3.$viewModel = credentialViewModel;
                            anonymousClass3.$editInputWidget = subEditInputWidget;
                            anonymousClass3.$header = credentialHeaderViewModel;
                            VarHandle.storeStoreFence();
                            imageView.setOnClickListener(anonymousClass3);
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(CredentialViewModel credentialViewModel, AutoConfigTextView autoConfigTextView, OplusSubCredentialPasswordView oplusSubCredentialPasswordView, SubNumericKeyboardWidget subNumericKeyboardWidget, CredentialView.Host host, SubEditInputWidget subEditInputWidget, SubPinSimpleLockInputWidget subPinSimpleLockInputWidget, ImageView imageView, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                    this.$titleView = autoConfigTextView;
                    this.$view = oplusSubCredentialPasswordView;
                    this.$numericKeyboardWidget = subNumericKeyboardWidget;
                    this.$host = host;
                    this.$editInputWidget = subEditInputWidget;
                    this.$simpleLock = subPinSimpleLockInputWidget;
                    this.$okButton = imageView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$viewModel, this.$titleView, this.$view, this.$numericKeyboardWidget, this.$host, this.$editInputWidget, this.$simpleLock, this.$okButton, continuation);
                    anonymousClass2.L$0 = obj;
                    return anonymousClass2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow header = this.$viewModel.getHeader();
                        AutoConfigTextView autoConfigTextView = this.$titleView;
                        OplusSubCredentialPasswordView oplusSubCredentialPasswordView = this.$view;
                        SubNumericKeyboardWidget subNumericKeyboardWidget = this.$numericKeyboardWidget;
                        CredentialView.Host host = this.$host;
                        SubEditInputWidget subEditInputWidget = this.$editInputWidget;
                        SubPinSimpleLockInputWidget subPinSimpleLockInputWidget = this.$simpleLock;
                        ImageView imageView = this.$okButton;
                        CredentialViewModel credentialViewModel = this.$viewModel;
                        C09831 c09831 = new C09831();
                        c09831.$titleView = autoConfigTextView;
                        c09831.$view = oplusSubCredentialPasswordView;
                        c09831.$numericKeyboardWidget = subNumericKeyboardWidget;
                        c09831.$host = host;
                        c09831.$editInputWidget = subEditInputWidget;
                        c09831.$simpleLock = subPinSimpleLockInputWidget;
                        c09831.$okButton = imageView;
                        c09831.$$this$launch = coroutineScope;
                        c09831.$viewModel = credentialViewModel;
                        VarHandle.storeStoreFence();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.label = 1;
                        if (header.collect(c09831, this) == coroutine_suspended) {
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

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialPasswordViewBinder$bind$1$1$3, reason: invalid class name */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ SubEditInputWidget $editInputWidget;
                final /* synthetic */ RelativeLayout $keyguardContainView;
                final /* synthetic */ SubNumericKeyboardWidget $numericKeyboardWidget;
                final /* synthetic */ SubPinSimpleLockInputWidget $simpleLock;
                final /* synthetic */ AutoConfigTextView $titleView;
                final /* synthetic */ CredentialViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialPasswordViewBinder$bind$1$1$3$1, reason: invalid class name and collision with other inner class name */
                public final class C09851 implements FlowCollector {
                    public /* synthetic */ SubEditInputWidget $editInputWidget;
                    public /* synthetic */ RelativeLayout $keyguardContainView;
                    public /* synthetic */ SubNumericKeyboardWidget $numericKeyboardWidget;
                    public /* synthetic */ SubPinSimpleLockInputWidget $simpleLock;
                    public /* synthetic */ AutoConfigTextView $titleView;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        SubCredentialViewAnimatorStyle subCredentialViewAnimatorStyle = (SubCredentialViewAnimatorStyle) obj;
                        if (!subCredentialViewAnimatorStyle.getLockout()) {
                            if (subCredentialViewAnimatorStyle.getEnter()) {
                                OplusSubCredentialPasswordViewBinder.access$subAnimationEnterInNormal(OplusSubCredentialPasswordViewBinder.INSTANCE, this.$keyguardContainView, this.$numericKeyboardWidget, this.$titleView, this.$simpleLock, this.$editInputWidget, subCredentialViewAnimatorStyle.getRunnable());
                            } else {
                                OplusSubCredentialPasswordViewBinder.access$subAnimationExitInNormal(OplusSubCredentialPasswordViewBinder.INSTANCE, subCredentialViewAnimatorStyle.getAuthSucceeded(), this.$keyguardContainView, this.$numericKeyboardWidget, this.$titleView, this.$simpleLock, this.$editInputWidget, subCredentialViewAnimatorStyle.getRunnable());
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(CredentialViewModel credentialViewModel, RelativeLayout relativeLayout, SubNumericKeyboardWidget subNumericKeyboardWidget, AutoConfigTextView autoConfigTextView, SubPinSimpleLockInputWidget subPinSimpleLockInputWidget, SubEditInputWidget subEditInputWidget, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                    this.$keyguardContainView = relativeLayout;
                    this.$numericKeyboardWidget = subNumericKeyboardWidget;
                    this.$titleView = autoConfigTextView;
                    this.$simpleLock = subPinSimpleLockInputWidget;
                    this.$editInputWidget = subEditInputWidget;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(this.$viewModel, this.$keyguardContainView, this.$numericKeyboardWidget, this.$titleView, this.$simpleLock, this.$editInputWidget, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow subCredentialViewAnimateStyle = this.$viewModel.getSubCredentialViewAnimateStyle();
                        RelativeLayout relativeLayout = this.$keyguardContainView;
                        SubNumericKeyboardWidget subNumericKeyboardWidget = this.$numericKeyboardWidget;
                        AutoConfigTextView autoConfigTextView = this.$titleView;
                        SubPinSimpleLockInputWidget subPinSimpleLockInputWidget = this.$simpleLock;
                        SubEditInputWidget subEditInputWidget = this.$editInputWidget;
                        C09851 c09851 = new C09851();
                        c09851.$keyguardContainView = relativeLayout;
                        c09851.$numericKeyboardWidget = subNumericKeyboardWidget;
                        c09851.$titleView = autoConfigTextView;
                        c09851.$simpleLock = subPinSimpleLockInputWidget;
                        c09851.$editInputWidget = subEditInputWidget;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (subCredentialViewAnimateStyle.collect(c09851, this) == coroutine_suspended) {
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

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialPasswordViewBinder$bind$1$1$4, reason: invalid class name */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                final /* synthetic */ SubEditInputWidget $editInputWidget;
                final /* synthetic */ CredentialView.Host $host;
                final /* synthetic */ SubPinSimpleLockInputWidget $simpleLock;
                final /* synthetic */ CredentialViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialPasswordViewBinder$bind$1$1$4$1, reason: invalid class name and collision with other inner class name */
                public final class C09861 implements FlowCollector {
                    public /* synthetic */ SubEditInputWidget $editInputWidget;
                    public /* synthetic */ CredentialView.Host $host;
                    public /* synthetic */ SubPinSimpleLockInputWidget $simpleLock;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        VerifiedResult verifiedResult = (VerifiedResult) obj;
                        if (verifiedResult.getAttestation() != null) {
                            CredentialView.Host host = this.$host;
                            byte[] attestation = verifiedResult.getAttestation();
                            attestation.getClass();
                            ((AuthContainerView) host).onCredentialMatched(attestation, true);
                        } else if (Intrinsics.areEqual(verifiedResult.getResult(), "Error")) {
                            OplusSubCredentialPasswordViewBinder.INSTANCE.getClass();
                            if (OplusSubCredentialPasswordViewBinder.isPinFourOrPinSix()) {
                                SubPinSimpleLockInputWidget subPinSimpleLockInputWidget = this.$simpleLock;
                                if (subPinSimpleLockInputWidget != null) {
                                    subPinSimpleLockInputWidget.resetPasswordText(true, false, WrongAnimationType.PASSWORD);
                                }
                            } else {
                                SubEditInputWidget subEditInputWidget = this.$editInputWidget;
                                if (subEditInputWidget != null) {
                                    subEditInputWidget.resetPasswordText(true);
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(CredentialViewModel credentialViewModel, CredentialView.Host host, SubPinSimpleLockInputWidget subPinSimpleLockInputWidget, SubEditInputWidget subEditInputWidget, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                    this.$host = host;
                    this.$simpleLock = subPinSimpleLockInputWidget;
                    this.$editInputWidget = subEditInputWidget;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(this.$viewModel, this.$host, this.$simpleLock, this.$editInputWidget, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow verifiedResult = this.$viewModel.getVerifiedResult();
                        CredentialView.Host host = this.$host;
                        SubPinSimpleLockInputWidget subPinSimpleLockInputWidget = this.$simpleLock;
                        SubEditInputWidget subEditInputWidget = this.$editInputWidget;
                        C09861 c09861 = new C09861();
                        c09861.$host = host;
                        c09861.$simpleLock = subPinSimpleLockInputWidget;
                        c09861.$editInputWidget = subEditInputWidget;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (verifiedResult.collect(c09861, this) == coroutine_suspended) {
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

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialPasswordViewBinder$bind$1$1$5, reason: invalid class name */
            final class AnonymousClass5 extends SuspendLambda implements Function2 {
                final /* synthetic */ SubEditInputWidget $editInputWidget;
                final /* synthetic */ RelativeLayout $keyguardContainView;
                final /* synthetic */ SubNumericKeyboardWidget $numericKeyboardWidget;
                final /* synthetic */ SubPinSimpleLockInputWidget $simpleLock;
                final /* synthetic */ Ref$LongRef $timeOut;
                final /* synthetic */ AutoConfigTextView $titleView;
                final /* synthetic */ CredentialViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialPasswordViewBinder$bind$1$1$5$1, reason: invalid class name and collision with other inner class name */
                public final class C09871 implements FlowCollector {
                    public /* synthetic */ SubEditInputWidget $editInputWidget;
                    public /* synthetic */ RelativeLayout $keyguardContainView;
                    public /* synthetic */ SubNumericKeyboardWidget $numericKeyboardWidget;
                    public /* synthetic */ SubPinSimpleLockInputWidget $simpleLock;
                    public /* synthetic */ Ref$LongRef $timeOut;
                    public /* synthetic */ AutoConfigTextView $titleView;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        Long l = (Long) obj;
                        if (l != null) {
                            Ref$LongRef ref$LongRef = this.$timeOut;
                            SubPinSimpleLockInputWidget subPinSimpleLockInputWidget = this.$simpleLock;
                            SubEditInputWidget subEditInputWidget = this.$editInputWidget;
                            RelativeLayout relativeLayout = this.$keyguardContainView;
                            SubNumericKeyboardWidget subNumericKeyboardWidget = this.$numericKeyboardWidget;
                            AutoConfigTextView autoConfigTextView = this.$titleView;
                            long jLongValue = l.longValue();
                            if (jLongValue > 0 && ref$LongRef.element == 0) {
                                OplusSubCredentialPasswordViewBinder oplusSubCredentialPasswordViewBinder = OplusSubCredentialPasswordViewBinder.INSTANCE;
                                oplusSubCredentialPasswordViewBinder.getClass();
                                if (OplusSubCredentialPasswordViewBinder.isPinFourOrPinSix()) {
                                    if (subPinSimpleLockInputWidget != null) {
                                        subPinSimpleLockInputWidget.resetPasswordText(false, false, WrongAnimationType.PASSWORD);
                                    }
                                } else if (subEditInputWidget != null) {
                                    subEditInputWidget.resetPasswordText(false);
                                }
                                OplusSubCredentialPasswordViewBinder.access$subAnimationExitInNormal(oplusSubCredentialPasswordViewBinder, false, relativeLayout, subNumericKeyboardWidget, autoConfigTextView, subPinSimpleLockInputWidget, subEditInputWidget, null);
                            } else if (ref$LongRef.element > 0 && jLongValue == 0) {
                                OplusSubCredentialPasswordViewBinder oplusSubCredentialPasswordViewBinder2 = OplusSubCredentialPasswordViewBinder.INSTANCE;
                                oplusSubCredentialPasswordViewBinder2.getClass();
                                if (OplusSubCredentialPasswordViewBinder.isPinFourOrPinSix()) {
                                    if (subPinSimpleLockInputWidget != null) {
                                        subPinSimpleLockInputWidget.setEnabled(true);
                                    }
                                    if (subPinSimpleLockInputWidget != null) {
                                        subPinSimpleLockInputWidget.setFocusable(true);
                                    }
                                    if (subPinSimpleLockInputWidget != null) {
                                        subPinSimpleLockInputWidget.setFocusableInTouchMode(true);
                                    }
                                    if (subPinSimpleLockInputWidget != null) {
                                        Boxing.boxBoolean(subPinSimpleLockInputWidget.requestFocus());
                                    }
                                } else if (subEditInputWidget != null) {
                                    subEditInputWidget.setPasswordEntryEnabled(true, false);
                                }
                                OplusSubCredentialPasswordViewBinder.access$subAnimationEnterInNormal(oplusSubCredentialPasswordViewBinder2, relativeLayout, subNumericKeyboardWidget, autoConfigTextView, subPinSimpleLockInputWidget, subEditInputWidget, null);
                            }
                            ref$LongRef.element = jLongValue;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass5(CredentialViewModel credentialViewModel, Ref$LongRef ref$LongRef, SubPinSimpleLockInputWidget subPinSimpleLockInputWidget, SubEditInputWidget subEditInputWidget, RelativeLayout relativeLayout, SubNumericKeyboardWidget subNumericKeyboardWidget, AutoConfigTextView autoConfigTextView, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = credentialViewModel;
                    this.$timeOut = ref$LongRef;
                    this.$simpleLock = subPinSimpleLockInputWidget;
                    this.$editInputWidget = subEditInputWidget;
                    this.$keyguardContainView = relativeLayout;
                    this.$numericKeyboardWidget = subNumericKeyboardWidget;
                    this.$titleView = autoConfigTextView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass5(this.$viewModel, this.$timeOut, this.$simpleLock, this.$editInputWidget, this.$keyguardContainView, this.$numericKeyboardWidget, this.$titleView, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow timeOut = this.$viewModel.getTimeOut();
                        Ref$LongRef ref$LongRef = this.$timeOut;
                        SubPinSimpleLockInputWidget subPinSimpleLockInputWidget = this.$simpleLock;
                        SubEditInputWidget subEditInputWidget = this.$editInputWidget;
                        RelativeLayout relativeLayout = this.$keyguardContainView;
                        SubNumericKeyboardWidget subNumericKeyboardWidget = this.$numericKeyboardWidget;
                        AutoConfigTextView autoConfigTextView = this.$titleView;
                        C09871 c09871 = new C09871();
                        c09871.$timeOut = ref$LongRef;
                        c09871.$simpleLock = subPinSimpleLockInputWidget;
                        c09871.$editInputWidget = subEditInputWidget;
                        c09871.$keyguardContainView = relativeLayout;
                        c09871.$numericKeyboardWidget = subNumericKeyboardWidget;
                        c09871.$titleView = autoConfigTextView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (timeOut.collect(c09871, this) == coroutine_suspended) {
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
            public C09801(ImageView imageView, RelativeLayout relativeLayout, CredentialView.Host host, CredentialViewModel credentialViewModel, OplusSubCredentialPasswordView oplusSubCredentialPasswordView, AutoConfigTextView autoConfigTextView, SubNumericKeyboardWidget subNumericKeyboardWidget, SubPinSimpleLockInputWidget subPinSimpleLockInputWidget, SubEditInputWidget subEditInputWidget, Continuation continuation, Ref$LongRef ref$LongRef) {
                super(2, continuation);
                this.$viewModel = credentialViewModel;
                this.$simpleLock = subPinSimpleLockInputWidget;
                this.$titleView = autoConfigTextView;
                this.$view = oplusSubCredentialPasswordView;
                this.$numericKeyboardWidget = subNumericKeyboardWidget;
                this.$host = host;
                this.$editInputWidget = subEditInputWidget;
                this.$okButton = imageView;
                this.$keyguardContainView = relativeLayout;
                this.$timeOut = ref$LongRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                CredentialViewModel credentialViewModel = this.$viewModel;
                SubPinSimpleLockInputWidget subPinSimpleLockInputWidget = this.$simpleLock;
                AutoConfigTextView autoConfigTextView = this.$titleView;
                OplusSubCredentialPasswordView oplusSubCredentialPasswordView = this.$view;
                SubNumericKeyboardWidget subNumericKeyboardWidget = this.$numericKeyboardWidget;
                C09801 c09801 = new C09801(this.$okButton, this.$keyguardContainView, this.$host, credentialViewModel, oplusSubCredentialPasswordView, autoConfigTextView, subNumericKeyboardWidget, subPinSimpleLockInputWidget, this.$editInputWidget, continuation, this.$timeOut);
                c09801.L$0 = obj;
                return c09801;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C09801) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                BuildersKt.launch$default(coroutineScope, null, null, new C09811(this.$viewModel, this.$simpleLock, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.$viewModel, this.$titleView, this.$view, this.$numericKeyboardWidget, this.$host, this.$editInputWidget, this.$simpleLock, this.$okButton, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(this.$viewModel, this.$keyguardContainView, this.$numericKeyboardWidget, this.$titleView, this.$simpleLock, this.$editInputWidget, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass4(this.$viewModel, this.$host, this.$simpleLock, this.$editInputWidget, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass5(this.$viewModel, this.$timeOut, this.$simpleLock, this.$editInputWidget, this.$keyguardContainView, this.$numericKeyboardWidget, this.$titleView, null), 3);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ImageView imageView, RelativeLayout relativeLayout, CredentialView.Host host, CredentialViewModel credentialViewModel, OplusSubCredentialPasswordView oplusSubCredentialPasswordView, AutoConfigTextView autoConfigTextView, SubNumericKeyboardWidget subNumericKeyboardWidget, SubPinSimpleLockInputWidget subPinSimpleLockInputWidget, SubEditInputWidget subEditInputWidget, Continuation continuation, Ref$LongRef ref$LongRef) {
            super(3, continuation);
            this.$view = oplusSubCredentialPasswordView;
            this.$viewModel = credentialViewModel;
            this.$simpleLock = subPinSimpleLockInputWidget;
            this.$titleView = autoConfigTextView;
            this.$numericKeyboardWidget = subNumericKeyboardWidget;
            this.$host = host;
            this.$editInputWidget = subEditInputWidget;
            this.$okButton = imageView;
            this.$keyguardContainView = relativeLayout;
            this.$timeOut = ref$LongRef;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            OplusSubCredentialPasswordView oplusSubCredentialPasswordView = this.$view;
            CredentialViewModel credentialViewModel = this.$viewModel;
            SubPinSimpleLockInputWidget subPinSimpleLockInputWidget = this.$simpleLock;
            AutoConfigTextView autoConfigTextView = this.$titleView;
            SubNumericKeyboardWidget subNumericKeyboardWidget = this.$numericKeyboardWidget;
            CredentialView.Host host = this.$host;
            SubEditInputWidget subEditInputWidget = this.$editInputWidget;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$okButton, this.$keyguardContainView, host, credentialViewModel, oplusSubCredentialPasswordView, autoConfigTextView, subNumericKeyboardWidget, subPinSimpleLockInputWidget, subEditInputWidget, (Continuation) obj3, this.$timeOut);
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
                OplusSubCredentialPasswordViewBinder.pinLength = KeyguardPasswordUtils.getNumericPwdLength(this.$view.getContext(), KeyguardUpdateMonitor.getCurrentUser());
                Lifecycle.State state = Lifecycle.State.STARTED;
                CredentialViewModel credentialViewModel = this.$viewModel;
                SubPinSimpleLockInputWidget subPinSimpleLockInputWidget = this.$simpleLock;
                AutoConfigTextView autoConfigTextView = this.$titleView;
                OplusSubCredentialPasswordView oplusSubCredentialPasswordView = this.$view;
                SubNumericKeyboardWidget subNumericKeyboardWidget = this.$numericKeyboardWidget;
                C09801 c09801 = new C09801(this.$okButton, this.$keyguardContainView, this.$host, credentialViewModel, oplusSubCredentialPasswordView, autoConfigTextView, subNumericKeyboardWidget, subPinSimpleLockInputWidget, this.$editInputWidget, null, this.$timeOut);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c09801, this) == coroutine_suspended) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public static final void access$subAnimationEnterInNormal(OplusSubCredentialPasswordViewBinder oplusSubCredentialPasswordViewBinder, RelativeLayout relativeLayout, SubNumericKeyboardWidget subNumericKeyboardWidget, TextView textView, SubPinSimpleLockInputWidget subPinSimpleLockInputWidget, SubEditInputWidget subEditInputWidget, Runnable runnable) {
        oplusSubCredentialPasswordViewBinder.getClass();
        if (relativeLayout == null || subNumericKeyboardWidget == null || textView == null || subPinSimpleLockInputWidget == null || subEditInputWidget == 0) {
            return;
        }
        INSTANCE.getClass();
        if (!isPinFourOrPinSix()) {
            subPinSimpleLockInputWidget = subEditInputWidget;
        }
        OplusSubCredentialPasswordViewBinder$$ExternalSyntheticLambda0 oplusSubCredentialPasswordViewBinder$$ExternalSyntheticLambda0 = new OplusSubCredentialPasswordViewBinder$$ExternalSyntheticLambda0();
        oplusSubCredentialPasswordViewBinder$$ExternalSyntheticLambda0.f$0 = runnable;
        VarHandle.storeStoreFence();
        SubAnimationUtils.keyguardNumViewEnterAnim(relativeLayout, subNumericKeyboardWidget, textView, subPinSimpleLockInputWidget, oplusSubCredentialPasswordViewBinder$$ExternalSyntheticLambda0).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void access$subAnimationExitInNormal(OplusSubCredentialPasswordViewBinder oplusSubCredentialPasswordViewBinder, boolean z, RelativeLayout relativeLayout, SubNumericKeyboardWidget subNumericKeyboardWidget, TextView textView, SubPinSimpleLockInputWidget subPinSimpleLockInputWidget, SubEditInputWidget subEditInputWidget, final Runnable runnable) {
        oplusSubCredentialPasswordViewBinder.getClass();
        if (relativeLayout == null || subNumericKeyboardWidget == null || textView == null || subPinSimpleLockInputWidget == null || subEditInputWidget == 0) {
            return;
        }
        INSTANCE.getClass();
        if (!isPinFourOrPinSix()) {
            subPinSimpleLockInputWidget = subEditInputWidget;
        }
        Animator animatorKeyguardNumViewExitAnim = SubAnimationUtils.keyguardNumViewExitAnim(z, relativeLayout, subNumericKeyboardWidget, textView, subPinSimpleLockInputWidget);
        animatorKeyguardNumViewExitAnim.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.subdisplay.biometrics.ui.binder.OplusSubCredentialPasswordViewBinder$subAnimationExitInNormal$1$1$1$1$1$1$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
        animatorKeyguardNumViewExitAnim.start();
    }

    public static boolean isPinFourOrPinSix() {
        if (!isPinCredential) {
            return false;
        }
        int i = pinLength;
        return i == 4 || i == 6;
    }

    public final void bind(OplusSubCredentialPasswordView oplusSubCredentialPasswordView, CredentialView.Host host, CredentialViewModel credentialViewModel) {
        AutoConfigTextView autoConfigTextView = (AutoConfigTextView) oplusSubCredentialPasswordView.findViewById(R.id.sub_auth_title);
        SubNumericKeyboardWidget subNumericKeyboardWidget = (SubNumericKeyboardWidget) oplusSubCredentialPasswordView.findViewById(R.id.passwordNumericKeyboard);
        SubPinSimpleLockInputWidget subPinSimpleLockInputWidget = (SubPinSimpleLockInputWidget) oplusSubCredentialPasswordView.findViewById(R.id.pinSimpleLock);
        SubEditInputWidget subEditInputWidget = (SubEditInputWidget) oplusSubCredentialPasswordView.findViewById(R.id.securityEditInputWidget);
        RepeatWhenAttachedKt.repeatWhenAttached$default(oplusSubCredentialPasswordView, null, new AnonymousClass1((ImageView) oplusSubCredentialPasswordView.findViewById(R.id.kgd_security_numeric_ok), (RelativeLayout) oplusSubCredentialPasswordView.findViewById(R.id.keyguard_contain_view), host, credentialViewModel, oplusSubCredentialPasswordView, autoConfigTextView, subNumericKeyboardWidget, subPinSimpleLockInputWidget, subEditInputWidget, null, new Ref$LongRef()), 3);
    }
}
