package com.oplus.systemui.biometrics.ui.binder;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.biometrics.shared.model.FallbackOptionModel;
import com.android.systemui.biometrics.shared.model.IconType;
import com.android.systemui.biometrics.shared.model.PromptKind;
import com.android.systemui.biometrics.ui.binder.Spaghetti;
import com.android.systemui.biometrics.ui.viewmodel.PromptFallbackViewModel;
import com.android.systemui.biometrics.ui.viewmodel.PromptViewModel;
import com.coui.appcompat.grid.COUIPercentWidthRecyclerView;
import com.oplus.systemui.biometrics.material.OplusBiometricToolbarButton;
import com.oplus.systemui.biometrics.ui.binder.RowAction;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusBiometricPromptFallbackListBinder {
    public static final OplusBiometricPromptFallbackListBinder INSTANCE = new OplusBiometricPromptFallbackListBinder();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FallbackListState {
        private final PromptKind credentialKind;
        public final int credentialTextRes;
        public final boolean icCredentialEnabled;
        public final boolean icShowFooter;
        private final Integer icSubtitleRes;
        private final List<FallbackOptionModel> options;
        public final boolean showCredential;
        public final boolean showIdentityCheckCredentialFallback;
        public final boolean showManageIdentityCheck;

        public FallbackListState(List<FallbackOptionModel> list, boolean z, int i, PromptKind promptKind, boolean z2, boolean z3, boolean z4, Integer num, boolean z5) {
            this.options = list;
            this.showCredential = z;
            this.credentialTextRes = i;
            this.credentialKind = promptKind;
            this.showManageIdentityCheck = z2;
            this.showIdentityCheckCredentialFallback = z3;
            this.icCredentialEnabled = z4;
            this.icSubtitleRes = num;
            this.icShowFooter = z5;
        }

        public final List<FallbackOptionModel> component1() {
            return this.options;
        }

        public final PromptKind component4() {
            return this.credentialKind;
        }

        public final Integer component8() {
            return this.icSubtitleRes;
        }

        public final FallbackListState copy(List<FallbackOptionModel> list, boolean z, int i, PromptKind promptKind, boolean z2, boolean z3, boolean z4, Integer num, boolean z5) {
            return new FallbackListState(list, z, i, promptKind, z2, z3, z4, num, z5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FallbackListState)) {
                return false;
            }
            FallbackListState fallbackListState = (FallbackListState) obj;
            return Intrinsics.areEqual(this.options, fallbackListState.options) && this.showCredential == fallbackListState.showCredential && this.credentialTextRes == fallbackListState.credentialTextRes && Intrinsics.areEqual(this.credentialKind, fallbackListState.credentialKind) && this.showManageIdentityCheck == fallbackListState.showManageIdentityCheck && this.showIdentityCheckCredentialFallback == fallbackListState.showIdentityCheckCredentialFallback && this.icCredentialEnabled == fallbackListState.icCredentialEnabled && Intrinsics.areEqual(this.icSubtitleRes, fallbackListState.icSubtitleRes) && this.icShowFooter == fallbackListState.icShowFooter;
        }

        public final PromptKind getCredentialKind() {
            return this.credentialKind;
        }

        public final int getCredentialTextRes() {
            return this.credentialTextRes;
        }

        public final boolean getIcCredentialEnabled() {
            return this.icCredentialEnabled;
        }

        public final boolean getIcShowFooter() {
            return this.icShowFooter;
        }

        public final Integer getIcSubtitleRes() {
            return this.icSubtitleRes;
        }

        public final List<FallbackOptionModel> getOptions() {
            return this.options;
        }

        public final boolean getShowCredential() {
            return this.showCredential;
        }

        public final boolean getShowIdentityCheckCredentialFallback() {
            return this.showIdentityCheckCredentialFallback;
        }

        public final boolean getShowManageIdentityCheck() {
            return this.showManageIdentityCheck;
        }

        public final int hashCode() {
            int iM = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((this.credentialKind.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.credentialTextRes, ChangeSize$$ExternalSyntheticOutline0.m(this.options.hashCode() * 31, 31, this.showCredential), 31)) * 31, 31, this.showManageIdentityCheck), 31, this.showIdentityCheckCredentialFallback), 31, this.icCredentialEnabled);
            Integer num = this.icSubtitleRes;
            return Boolean.hashCode(this.icShowFooter) + ((iM + (num == null ? 0 : num.hashCode())) * 31);
        }

        public String toString() {
            List<FallbackOptionModel> list = this.options;
            PromptKind promptKind = this.credentialKind;
            Integer num = this.icSubtitleRes;
            StringBuilder sb = new StringBuilder("FallbackListState(options=");
            sb.append(list);
            sb.append(", showCredential=");
            sb.append(this.showCredential);
            sb.append(", credentialTextRes=");
            sb.append(this.credentialTextRes);
            sb.append(", credentialKind=");
            sb.append(promptKind);
            sb.append(", showManageIdentityCheck=");
            KeyguardLogger$$ExternalSyntheticOutline0.m(", showIdentityCheckCredentialFallback=", ", icCredentialEnabled=", sb, this.showManageIdentityCheck, this.showIdentityCheckCredentialFallback);
            sb.append(this.icCredentialEnabled);
            sb.append(", icSubtitleRes=");
            sb.append(num);
            sb.append(", icShowFooter=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, this.icShowFooter);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusBiometricPromptFallbackListBinder$attach$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ Spaghetti.Callback $callback;
        public /* synthetic */ PromptViewModel $promptViewModel;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.$promptViewModel.onSwitchToAuth();
            this.$callback.onResumeAuthentication();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusBiometricPromptFallbackListBinder$attach$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ OplusBiometricFallbackListAdapter $adapter;
        final /* synthetic */ Spaghetti.Callback $callback;
        final /* synthetic */ Context $ctx;
        final /* synthetic */ TextView $footer;
        final /* synthetic */ PromptFallbackViewModel $fvm;
        final /* synthetic */ LifecycleOwner $lifecycleOwner;
        final /* synthetic */ PromptViewModel $promptViewModel;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusBiometricPromptFallbackListBinder$attach$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ OplusBiometricFallbackListAdapter $adapter;
            final /* synthetic */ Spaghetti.Callback $callback;
            final /* synthetic */ Context $ctx;
            final /* synthetic */ TextView $footer;
            final /* synthetic */ PromptFallbackViewModel $fvm;
            final /* synthetic */ PromptViewModel $promptViewModel;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.biometrics.ui.binder.OplusBiometricPromptFallbackListBinder$attach$2$1$2, reason: invalid class name and collision with other inner class name */
            final class C06822 extends SuspendLambda implements Function2 {
                final /* synthetic */ OplusBiometricFallbackListAdapter $adapter;
                final /* synthetic */ Spaghetti.Callback $callback;
                final /* synthetic */ Context $ctx;
                final /* synthetic */ TextView $footer;
                /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C06822(Context context, OplusBiometricFallbackListAdapter oplusBiometricFallbackListAdapter, TextView textView, Spaghetti.Callback callback, Continuation continuation) {
                    super(2, continuation);
                    this.$ctx = context;
                    this.$adapter = oplusBiometricFallbackListAdapter;
                    this.$footer = textView;
                    this.$callback = callback;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    C06822 c06822 = new C06822(this.$ctx, this.$adapter, this.$footer, this.$callback, continuation);
                    c06822.L$0 = obj;
                    return c06822;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C06822) create((FallbackListState) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    FallbackListState fallbackListState = (FallbackListState) this.L$0;
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    OplusBiometricPromptFallbackListBinder oplusBiometricPromptFallbackListBinder = OplusBiometricPromptFallbackListBinder.INSTANCE;
                    Context context = this.$ctx;
                    context.getClass();
                    oplusBiometricPromptFallbackListBinder.getClass();
                    ArrayList arrayList = new ArrayList();
                    if (fallbackListState.getShowCredential()) {
                        arrayList.add(new OplusBiometricFallbackListRowModel(context.getString(fallbackListState.getCredentialTextRes()), OplusBiometricFallbackListIconMapper.INSTANCE.forCredentialKind(fallbackListState.getCredentialKind()), RowAction.UseCredential.INSTANCE));
                    }
                    if (fallbackListState.getShowManageIdentityCheck()) {
                        arrayList.add(new OplusBiometricFallbackListRowModel(context.getString(R.string.oplus_biometric_dialog_manage_identity_check), OplusBiometricFallbackListIconMapper.INSTANCE.forFallbackOption(IconType.SETTING), RowAction.ManageIdentityCheck.INSTANCE));
                    }
                    int i = 0;
                    for (FallbackOptionModel fallbackOptionModel : fallbackListState.getOptions()) {
                        arrayList.add(new OplusBiometricFallbackListRowModel(fallbackOptionModel.getText().toString(), OplusBiometricFallbackListIconMapper.INSTANCE.forFallbackOption(fallbackOptionModel.getIconType()), new RowAction.FallbackOption(i)));
                        i++;
                    }
                    if (fallbackListState.getShowIdentityCheckCredentialFallback()) {
                        String string = context.getString(fallbackListState.getCredentialTextRes());
                        Integer icSubtitleRes = fallbackListState.getIcSubtitleRes();
                        arrayList.add(new OplusBiometricFallbackListRowModel(string, icSubtitleRes != null ? context.getString(icSubtitleRes.intValue()) : null, OplusBiometricFallbackListIconMapper.INSTANCE.forCredentialKind(fallbackListState.getCredentialKind()), fallbackListState.getIcCredentialEnabled(), RowAction.UseCredential.INSTANCE));
                    }
                    this.$adapter.submitList(arrayList);
                    OplusBiometricPromptFallbackListBinder oplusBiometricPromptFallbackListBinder2 = OplusBiometricPromptFallbackListBinder.INSTANCE;
                    TextView textView = this.$footer;
                    textView.getClass();
                    boolean z = fallbackListState.getShowIdentityCheckCredentialFallback() && fallbackListState.getIcShowFooter();
                    final Context context2 = this.$ctx;
                    context2.getClass();
                    final Spaghetti.Callback callback = this.$callback;
                    oplusBiometricPromptFallbackListBinder2.getClass();
                    if (z) {
                        final String string2 = context2.getString(R.string.biometric_dialog_identity_check_learn_more_link);
                        String string3 = context2.getString(R.string.oplus_biometric_dialog_identity_check_footer_link_text);
                        String string4 = context2.getString(R.string.oplus_biometric_dialog_identity_check_footer);
                        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) string4, "%1$s", 0, false, 6);
                        SpannableString spannableString = new SpannableString(Bundler$$ExternalSyntheticOutline0.m(string4.substring(0, iIndexOf$default), string3));
                        spannableString.setSpan(new ClickableSpan() { // from class: com.oplus.systemui.biometrics.ui.binder.OplusBiometricPromptFallbackListBinder$bindFooter$span$1$1
                            @Override // android.text.style.ClickableSpan
                            public final void onClick(View view) {
                                callback.onUserCanceled();
                                context2.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(string2)).addFlags(268435456));
                            }
                        }, iIndexOf$default, string3.length() + iIndexOf$default, 33);
                        textView.setText(spannableString);
                        textView.setMovementMethod(LinkMovementMethod.getInstance());
                        textView.setVisibility(0);
                    } else {
                        textView.setVisibility(8);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PromptFallbackViewModel promptFallbackViewModel, PromptViewModel promptViewModel, Context context, OplusBiometricFallbackListAdapter oplusBiometricFallbackListAdapter, TextView textView, Spaghetti.Callback callback, Continuation continuation) {
                super(2, continuation);
                this.$fvm = promptFallbackViewModel;
                this.$promptViewModel = promptViewModel;
                this.$ctx = context;
                this.$adapter = oplusBiometricFallbackListAdapter;
                this.$footer = textView;
                this.$callback = callback;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.$fvm, this.$promptViewModel, this.$ctx, this.$adapter, this.$footer, this.$callback, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow[] flowArr = {this.$fvm.getFallbackOptions(), this.$fvm.getShowCredential(), this.$fvm.getCredentialKindText(), this.$promptViewModel.getCredentialKind(), this.$fvm.getShowManageIdentityCheck(), this.$fvm.getShowIdentityCheckCredentialFallback(), this.$fvm.getIcCredentialButtonEnabled(), this.$fvm.getIcCredentialSubtitle(), this.$fvm.getIcShowFooter()};
                    OplusBiometricPromptFallbackListBinder$attach$2$1$invokeSuspend$$inlined$combine$1 oplusBiometricPromptFallbackListBinder$attach$2$1$invokeSuspend$$inlined$combine$1 = new OplusBiometricPromptFallbackListBinder$attach$2$1$invokeSuspend$$inlined$combine$1();
                    oplusBiometricPromptFallbackListBinder$attach$2$1$invokeSuspend$$inlined$combine$1.$flows$inlined = flowArr;
                    VarHandle.storeStoreFence();
                    C06822 c06822 = new C06822(this.$ctx, this.$adapter, this.$footer, this.$callback, null);
                    this.label = 1;
                    if (FlowKt.collectLatest(oplusBiometricPromptFallbackListBinder$attach$2$1$invokeSuspend$$inlined$combine$1, c06822, this) == coroutine_suspended) {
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
        public AnonymousClass2(LifecycleOwner lifecycleOwner, PromptFallbackViewModel promptFallbackViewModel, PromptViewModel promptViewModel, Context context, OplusBiometricFallbackListAdapter oplusBiometricFallbackListAdapter, TextView textView, Spaghetti.Callback callback, Continuation continuation) {
            super(2, continuation);
            this.$lifecycleOwner = lifecycleOwner;
            this.$fvm = promptFallbackViewModel;
            this.$promptViewModel = promptViewModel;
            this.$ctx = context;
            this.$adapter = oplusBiometricFallbackListAdapter;
            this.$footer = textView;
            this.$callback = callback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$lifecycleOwner, this.$fvm, this.$promptViewModel, this.$ctx, this.$adapter, this.$footer, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LifecycleOwner lifecycleOwner = this.$lifecycleOwner;
                Lifecycle.State state = Lifecycle.State.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$fvm, this.$promptViewModel, this.$ctx, this.$adapter, this.$footer, this.$callback, null);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, anonymousClass1, this) == coroutine_suspended) {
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

    public final void attach(View view, LifecycleOwner lifecycleOwner, PromptViewModel promptViewModel, Spaghetti.Callback callback) throws Resources.NotFoundException {
        Context context = view.getContext();
        ImageButton imageButton = (ImageButton) view.findViewById(R.id.fallback_back);
        TextView textView = (TextView) view.findViewById(R.id.fallback_title);
        COUIPercentWidthRecyclerView cOUIPercentWidthRecyclerView = (COUIPercentWidthRecyclerView) view.findViewById(R.id.fallback_recycler);
        TextView textView2 = (TextView) view.findViewById(R.id.fallback_footer);
        OplusBiometricFallbackListAdapter oplusBiometricFallbackListAdapter = new OplusBiometricFallbackListAdapter(promptViewModel, callback);
        cOUIPercentWidthRecyclerView.setLayoutManager(new LinearLayoutManager(1));
        cOUIPercentWidthRecyclerView.setAdapter(oplusBiometricFallbackListAdapter);
        cOUIPercentWidthRecyclerView.addItemDecoration(new COUIRecyclerView.COUIRecyclerViewItemDecoration(context));
        RecyclerView.ItemAnimator itemAnimator = cOUIPercentWidthRecyclerView.getItemAnimator();
        SimpleItemAnimator simpleItemAnimator = itemAnimator instanceof SimpleItemAnimator ? (SimpleItemAnimator) itemAnimator : null;
        if (simpleItemAnimator != null) {
            simpleItemAnimator.setSupportsChangeAnimations(false);
        }
        cOUIPercentWidthRecyclerView.setItemAnimator(null);
        OplusBiometricToolbarButton.Companion companion = OplusBiometricToolbarButton.Companion;
        imageButton.getClass();
        companion.bindToolbarMaterial(imageButton);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$promptViewModel = promptViewModel;
        anonymousClass1.$callback = callback;
        VarHandle.storeStoreFence();
        imageButton.setOnClickListener(anonymousClass1);
        textView.setText(context.getString(R.string.oplus_biometric_dialog_fallback_button));
        CoroutineTracingKt.launchTraced$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, null, new AnonymousClass2(lifecycleOwner, promptViewModel.getPromptFallbackViewModel(), promptViewModel, context, oplusBiometricFallbackListAdapter, textView2, callback, null), 7);
    }
}
