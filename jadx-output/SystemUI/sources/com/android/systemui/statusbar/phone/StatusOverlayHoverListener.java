package com.android.systemui.statusbar.phone;

import android.content.res.Resources;
import android.graphics.drawable.PaintDrawable;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.R;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.statusbar.policy.ConfigurationController;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StatusOverlayHoverListener implements View.OnHoverListener {
    public float cornerRadius;
    private final Integer customHeightPx;
    public int darkColor;
    private HoverTheme lastTheme = HoverTheme.LIGHT;
    public int lightColor;
    private final Resources resources;
    private final Flow themeFlow;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.StatusOverlayHoverListener$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ ConfigurationController $configurationController;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ StatusOverlayHoverListener this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.phone.StatusOverlayHoverListener$1$1, reason: invalid class name and collision with other inner class name */
        final class C05001 extends SuspendLambda implements Function2 {
            final /* synthetic */ LifecycleOwner $$this$repeatWhenAttached;
            final /* synthetic */ ConfigurationController $configurationController;
            Object L$0;
            int label;
            final /* synthetic */ StatusOverlayHoverListener this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.phone.StatusOverlayHoverListener$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C05011 extends SuspendLambda implements Function2 {
                final /* synthetic */ ConfigurationController $configurationController;
                final /* synthetic */ StatusOverlayHoverListener$1$1$configurationListener$1 $configurationListener;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C05011(ConfigurationController configurationController, StatusOverlayHoverListener$1$1$configurationListener$1 statusOverlayHoverListener$1$1$configurationListener$1, Continuation continuation) {
                    super(2, continuation);
                    this.$configurationController = configurationController;
                    this.$configurationListener = statusOverlayHoverListener$1$1$configurationListener$1;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C05011(this.$configurationController, this.$configurationListener, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C05011) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    this.$configurationController.addCallback(this.$configurationListener);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C05001(LifecycleOwner lifecycleOwner, ConfigurationController configurationController, StatusOverlayHoverListener statusOverlayHoverListener, Continuation continuation) {
                super(2, continuation);
                this.$$this$repeatWhenAttached = lifecycleOwner;
                this.$configurationController = configurationController;
                this.this$0 = statusOverlayHoverListener;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C05001(this.$$this$repeatWhenAttached, this.$configurationController, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C05001) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                StatusOverlayHoverListener$1$1$configurationListener$1 statusOverlayHoverListener$1$1$configurationListener$1;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StatusOverlayHoverListener statusOverlayHoverListener = this.this$0;
                    StatusOverlayHoverListener$1$1$configurationListener$1 statusOverlayHoverListener$1$1$configurationListener$12 = new StatusOverlayHoverListener$1$1$configurationListener$1();
                    statusOverlayHoverListener$1$1$configurationListener$12.this$0 = statusOverlayHoverListener;
                    VarHandle.storeStoreFence();
                    LifecycleOwner lifecycleOwner = this.$$this$repeatWhenAttached;
                    Lifecycle.State state = Lifecycle.State.CREATED;
                    C05011 c05011 = new C05011(this.$configurationController, statusOverlayHoverListener$1$1$configurationListener$12, null);
                    this.L$0 = statusOverlayHoverListener$1$1$configurationListener$12;
                    this.label = 1;
                    if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c05011, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    statusOverlayHoverListener$1$1$configurationListener$1 = statusOverlayHoverListener$1$1$configurationListener$12;
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    statusOverlayHoverListener$1$1$configurationListener$1 = (StatusOverlayHoverListener$1$1$configurationListener$1) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                this.$configurationController.removeCallback(statusOverlayHoverListener$1$1$configurationListener$1);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.phone.StatusOverlayHoverListener$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ StatusOverlayHoverListener this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.phone.StatusOverlayHoverListener$1$2$1, reason: invalid class name and collision with other inner class name */
            public final class C05021 implements FlowCollector {
                public /* synthetic */ StatusOverlayHoverListener this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    this.this$0.lastTheme = (HoverTheme) obj;
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(StatusOverlayHoverListener statusOverlayHoverListener, Continuation continuation) {
                super(2, continuation);
                this.this$0 = statusOverlayHoverListener;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.this$0, continuation);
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
                    Flow flow = this.this$0.themeFlow;
                    StatusOverlayHoverListener statusOverlayHoverListener = this.this$0;
                    C05021 c05021 = new C05021();
                    c05021.this$0 = statusOverlayHoverListener;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flow.collect(c05021, this) == coroutine_suspended) {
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
        public AnonymousClass1(ConfigurationController configurationController, StatusOverlayHoverListener statusOverlayHoverListener, Continuation continuation) {
            super(3, continuation);
            this.$configurationController = configurationController;
            this.this$0 = statusOverlayHoverListener;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$configurationController, this.this$0, (Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            CoroutineTracingKt.launchTraced$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, null, new C05001(lifecycleOwner, this.$configurationController, this.this$0, null), 7);
            CoroutineTracingKt.launchTraced$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, null, new AnonymousClass2(this.this$0, null), 7);
            return Unit.INSTANCE;
        }
    }

    public StatusOverlayHoverListener(View view, ConfigurationController configurationController, Resources resources, Flow flow, Integer num) {
        this.resources = resources;
        this.themeFlow = flow;
        this.customHeightPx = num;
        RepeatWhenAttachedKt.repeatWhenAttached$default(view, null, new AnonymousClass1(configurationController, this, null), 3);
        updateResources();
    }

    public final int getBackgroundColor() {
        return this.lastTheme == HoverTheme.LIGHT ? this.lightColor : this.darkColor;
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 9) {
            if (motionEvent.getAction() != 10) {
                return true;
            }
            view.getOverlay().clear();
            return true;
        }
        Integer num = this.customHeightPx;
        int height = (num != null && num.intValue() < view.getHeight() && this.customHeightPx.intValue() > 0) ? (view.getHeight() - this.customHeightPx.intValue()) / 2 : 0;
        PaintDrawable paintDrawable = new PaintDrawable(getBackgroundColor());
        paintDrawable.setCornerRadius(this.cornerRadius);
        paintDrawable.setBounds(0, height, view.getWidth(), view.getHeight() - height);
        view.getOverlay().add(paintDrawable);
        return true;
    }

    public final void updateResources() {
        this.lightColor = this.resources.getColor(R.color.status_bar_icons_hover_color_light);
        this.darkColor = this.resources.getColor(R.color.status_bar_icons_hover_color_dark);
        this.cornerRadius = this.resources.getDimension(R.dimen.status_icons_hover_state_background_radius);
    }
}
