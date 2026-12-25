package com.android.systemui.statusbar.pipeline.mobile.ui.binder;

import android.view.ViewGroup;
import com.android.settingslib.graph.SignalDrawable;
import com.android.systemui.kairos.KairosNetwork;
import com.android.systemui.kairos.MutableState;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.kairos.util.NameTag;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.statusbar.pipeline.mobile.ui.MobileViewLogger;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MobileIconBinderKairos {
    public static final MobileIconBinderKairos INSTANCE = new MobileIconBinderKairos();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ModernStatusBarViewBindingKairosImpl implements ModernStatusBarViewBinding {
        private final MutableState decorTint;
        private final MutableState iconTint;
        public boolean isCollecting;
        public boolean shouldIconBeVisible;
        private final MutableState visibility;

        public ModernStatusBarViewBindingKairosImpl(int i, int i2) {
            Integer numValueOf = Integer.valueOf(i2);
            MobileIconBinderKairos$bind$1$$ExternalSyntheticLambda0 mobileIconBinderKairos$bind$1$$ExternalSyntheticLambda0 = new MobileIconBinderKairos$bind$1$$ExternalSyntheticLambda0(1);
            mobileIconBinderKairos$bind$1$$ExternalSyntheticLambda0.f$0 = i;
            VarHandle.storeStoreFence();
            this.visibility = StateKt.MutableState(numValueOf, TaggingKt.nameTag(mobileIconBinderKairos$bind$1$$ExternalSyntheticLambda0));
            MobileIconColors mobileIconColors = new MobileIconColors(DarkIconDispatcher.DEFAULT_ICON_TINT, -16777216);
            MobileIconBinderKairos$bind$1$$ExternalSyntheticLambda0 mobileIconBinderKairos$bind$1$$ExternalSyntheticLambda02 = new MobileIconBinderKairos$bind$1$$ExternalSyntheticLambda0(2);
            mobileIconBinderKairos$bind$1$$ExternalSyntheticLambda02.f$0 = i;
            VarHandle.storeStoreFence();
            this.iconTint = StateKt.MutableState(mobileIconColors, TaggingKt.nameTag(mobileIconBinderKairos$bind$1$$ExternalSyntheticLambda02));
            MobileIconBinderKairos$bind$1$$ExternalSyntheticLambda0 mobileIconBinderKairos$bind$1$$ExternalSyntheticLambda03 = new MobileIconBinderKairos$bind$1$$ExternalSyntheticLambda0(3);
            mobileIconBinderKairos$bind$1$$ExternalSyntheticLambda03.f$0 = i;
            VarHandle.storeStoreFence();
            this.decorTint = StateKt.MutableState(-1, TaggingKt.nameTag(mobileIconBinderKairos$bind$1$$ExternalSyntheticLambda03));
        }

        public final MutableState getDecorTint() {
            return this.decorTint;
        }

        public final MutableState getIconTint() {
            return this.iconTint;
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
        public boolean getShouldIconBeVisible() {
            return this.shouldIconBeVisible;
        }

        public final MutableState getVisibility() {
            return this.visibility;
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
        public final boolean isCollecting() {
            return this.isCollecting;
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
        public final void onDecorTintChanged(int i) {
            this.decorTint.setValue(Integer.valueOf(i));
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
        public final void onIconTintChanged(int i, int i2) {
            this.iconTint.setValue(new MobileIconColors(i, i2));
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
        public final void onVisibilityStateChanged(int i) {
            this.visibility.setValue(Integer.valueOf(i));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinderKairos$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ModernStatusBarViewBindingKairosImpl $binding;
        final /* synthetic */ KairosNetwork $kairosNetwork;
        final /* synthetic */ MobileViewLogger $logger;
        final /* synthetic */ SignalDrawable $mobileDrawable;
        final /* synthetic */ int $subId;
        final /* synthetic */ ViewGroup $view;
        final /* synthetic */ Function1 $viewModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(KairosNetwork kairosNetwork, int i, ViewGroup viewGroup, SignalDrawable signalDrawable, Function1 function1, MobileViewLogger mobileViewLogger, ModernStatusBarViewBindingKairosImpl modernStatusBarViewBindingKairosImpl, Continuation continuation) {
            super(2, continuation);
            this.$kairosNetwork = kairosNetwork;
            this.$subId = i;
            this.$view = viewGroup;
            this.$mobileDrawable = signalDrawable;
            this.$viewModel = function1;
            this.$logger = mobileViewLogger;
            this.$binding = modernStatusBarViewBindingKairosImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$kairosNetwork, this.$subId, this.$view, this.$mobileDrawable, this.$viewModel, this.$logger, this.$binding, continuation);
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
                KairosNetwork kairosNetwork = this.$kairosNetwork;
                int i2 = this.$subId;
                MobileIconBinderKairos$bind$1$$ExternalSyntheticLambda0 mobileIconBinderKairos$bind$1$$ExternalSyntheticLambda0 = new MobileIconBinderKairos$bind$1$$ExternalSyntheticLambda0(0);
                mobileIconBinderKairos$bind$1$$ExternalSyntheticLambda0.f$0 = i2;
                VarHandle.storeStoreFence();
                NameTag nameTag = TaggingKt.nameTag(mobileIconBinderKairos$bind$1$$ExternalSyntheticLambda0);
                ViewGroup viewGroup = this.$view;
                SignalDrawable signalDrawable = this.$mobileDrawable;
                Function1 function1 = this.$viewModel;
                MobileViewLogger mobileViewLogger = this.$logger;
                ModernStatusBarViewBindingKairosImpl modernStatusBarViewBindingKairosImpl = this.$binding;
                MobileIconBinderKairos$bind$1$$ExternalSyntheticLambda1 mobileIconBinderKairos$bind$1$$ExternalSyntheticLambda1 = new MobileIconBinderKairos$bind$1$$ExternalSyntheticLambda1();
                mobileIconBinderKairos$bind$1$$ExternalSyntheticLambda1.f$0 = viewGroup;
                mobileIconBinderKairos$bind$1$$ExternalSyntheticLambda1.f$1 = signalDrawable;
                mobileIconBinderKairos$bind$1$$ExternalSyntheticLambda1.f$2 = function1;
                mobileIconBinderKairos$bind$1$$ExternalSyntheticLambda1.f$3 = mobileViewLogger;
                mobileIconBinderKairos$bind$1$$ExternalSyntheticLambda1.f$4 = modernStatusBarViewBindingKairosImpl;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (kairosNetwork.activateSpec(nameTag, mobileIconBinderKairos$bind$1$$ExternalSyntheticLambda1, this) == coroutine_suspended) {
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

    public final Pair<ModernStatusBarViewBinding, Job> bind(int i, ViewGroup viewGroup, Function1 function1, int i2, MobileViewLogger mobileViewLogger, CoroutineScope coroutineScope, KairosNetwork kairosNetwork) {
        ModernStatusBarViewBindingKairosImpl modernStatusBarViewBindingKairosImpl = new ModernStatusBarViewBindingKairosImpl(i, i2);
        return TuplesKt.to(modernStatusBarViewBindingKairosImpl, BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(kairosNetwork, i, viewGroup, new SignalDrawable(viewGroup.getContext()), function1, mobileViewLogger, modernStatusBarViewBindingKairosImpl, null), 3));
    }
}
