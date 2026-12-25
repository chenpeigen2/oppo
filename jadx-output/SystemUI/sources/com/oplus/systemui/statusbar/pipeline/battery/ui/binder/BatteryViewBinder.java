package com.oplus.systemui.statusbar.pipeline.battery.ui.binder;

import android.animation.LayoutTransition;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Trace;
import android.util.Log;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.animation.Interpolators;
import com.android.systemui.DualToneHandler;
import com.android.systemui.FontSizeUtils;
import com.android.systemui.R;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.statusbar.pipeline.battery.ui.drawable.BatteryContentDrawableBase;
import com.oplus.systemui.statusbar.pipeline.battery.ui.drawable.BatteryContentDrawableFactory;
import com.oplus.systemui.statusbar.pipeline.battery.ui.drawable.HorizontalBatteryContentDrawable;
import com.oplus.systemui.statusbar.pipeline.battery.ui.model.BatteryIconStyle;
import com.oplus.systemui.statusbar.pipeline.battery.ui.model.ChargeIcon;
import com.oplus.systemui.statusbar.pipeline.battery.ui.model.OldHorizontal;
import com.oplus.systemui.statusbar.pipeline.battery.ui.model.PercentOutIcon;
import com.oplus.systemui.statusbar.pipeline.battery.ui.model.StatBatteryIcon;
import com.oplus.systemui.statusbar.pipeline.battery.ui.view.StatBatteryMeterView;
import com.oplus.systemui.statusbar.pipeline.battery.ui.viewmodel.LocationBasedBatteryViewModel;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.text.NumberFormat;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BatteryViewBinder {
    public static final BatteryViewBinder INSTANCE = new BatteryViewBinder();
    private static final String TAG = "BatteryViewBinder";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Binding {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.pipeline.battery.ui.binder.BatteryViewBinder$bind$1, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ ImageView $batteryCharge;
        final /* synthetic */ ImageView $batteryChargeReverse;
        final /* synthetic */ ImageView $batteryIconView;
        final /* synthetic */ TextView $batteryPercentInView;
        final /* synthetic */ TextView $batteryPercentOutView;
        final /* synthetic */ ProgressBar $progressBar;
        final /* synthetic */ FrameLayout $statBatteryView;
        final /* synthetic */ StatBatteryMeterView $view;
        final /* synthetic */ LocationBasedBatteryViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.statusbar.pipeline.battery.ui.binder.BatteryViewBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        final class C09361 extends SuspendLambda implements Function2 {
            final /* synthetic */ ImageView $batteryCharge;
            final /* synthetic */ ImageView $batteryChargeReverse;
            final /* synthetic */ ImageView $batteryIconView;
            final /* synthetic */ TextView $batteryPercentInView;
            final /* synthetic */ TextView $batteryPercentOutView;
            final /* synthetic */ ProgressBar $progressBar;
            final /* synthetic */ FrameLayout $statBatteryView;
            final /* synthetic */ StatBatteryMeterView $view;
            final /* synthetic */ LocationBasedBatteryViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.statusbar.pipeline.battery.ui.binder.BatteryViewBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C09371 extends SuspendLambda implements Function2 {
                final /* synthetic */ StatBatteryMeterView $view;
                final /* synthetic */ LocationBasedBatteryViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.statusbar.pipeline.battery.ui.binder.BatteryViewBinder$bind$1$1$1$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes2.dex */
                public final class C09381 implements FlowCollector {
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ StatBatteryMeterView $view;
                    public /* synthetic */ LocationBasedBatteryViewModel $viewModel;

                    public /* synthetic */ C09381(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                ((Boolean) obj).booleanValue();
                                StatBatteryMeterView statBatteryMeterView = this.$view;
                                LocationBasedBatteryViewModel locationBasedBatteryViewModel = this.$viewModel;
                                if (statBatteryMeterView.getAllowLayoutTransition() != ((Boolean) locationBasedBatteryViewModel.getAllowLayoutTransition().getValue()).booleanValue()) {
                                    BatteryViewBinder batteryViewBinder = BatteryViewBinder.INSTANCE;
                                    boolean zBooleanValue = ((Boolean) locationBasedBatteryViewModel.getAllowLayoutTransition().getValue()).booleanValue();
                                    String moduleTag = locationBasedBatteryViewModel.getModuleTag();
                                    batteryViewBinder.getClass();
                                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                                        Log.d("SystemUi--Statusbar", "BatteryViewBinder-->".concat(moduleTag + " setupLayoutTransition view:" + statBatteryMeterView + " " + zBooleanValue));
                                    }
                                    if (zBooleanValue) {
                                        Object tag = statBatteryMeterView.getTag(R.id.tag_status_bar_battery_layout_transition);
                                        LayoutTransition layoutTransition = tag instanceof LayoutTransition ? (LayoutTransition) tag : null;
                                        if (layoutTransition == null) {
                                            layoutTransition = new LayoutTransition();
                                            layoutTransition.setDuration(200L);
                                            Property property = View.ALPHA;
                                            layoutTransition.setAnimator(2, ObjectAnimator.ofFloat((Object) null, (Property<Object, Float>) property, 0.0f, 1.0f));
                                            layoutTransition.setInterpolator(2, Interpolators.ALPHA_IN);
                                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat((Object) null, (Property<Object, Float>) property, 1.0f, 0.0f);
                                            layoutTransition.setInterpolator(3, Interpolators.ALPHA_OUT);
                                            layoutTransition.setAnimator(3, objectAnimatorOfFloat);
                                            statBatteryMeterView.setTag(R.id.tag_status_bar_battery_layout_transition, layoutTransition);
                                            BatteryViewBinder$setupLayoutTransition$layoutTransition$1$1 batteryViewBinder$setupLayoutTransition$layoutTransition$1$1 = new BatteryViewBinder$setupLayoutTransition$layoutTransition$1$1();
                                            batteryViewBinder$setupLayoutTransition$layoutTransition$1$1.$view = statBatteryMeterView;
                                            batteryViewBinder$setupLayoutTransition$layoutTransition$1$1.$moduleTag = moduleTag;
                                            VarHandle.storeStoreFence();
                                            layoutTransition.addTransitionListener(batteryViewBinder$setupLayoutTransition$layoutTransition$1$1);
                                        }
                                        statBatteryMeterView.setLayoutTransition(layoutTransition);
                                    } else {
                                        if (statBatteryMeterView.getLayoutTransition() != null && statBatteryMeterView.getLayoutTransition().isRunning()) {
                                            statBatteryMeterView.getLayoutTransition().endChangingAnimations();
                                        }
                                        statBatteryMeterView.setLayoutTransition(null);
                                    }
                                    statBatteryMeterView.setAllowLayoutTransition(((Boolean) locationBasedBatteryViewModel.getAllowLayoutTransition().getValue()).booleanValue());
                                }
                                break;
                            case 1:
                                ((Boolean) obj).booleanValue();
                                StatBatteryMeterView statBatteryMeterView2 = this.$view;
                                if (statBatteryMeterView2.isShown() && AODDisplayUtil.getInstance(statBatteryMeterView2.getContext()).isPanoramicProcessType()) {
                                    LocationBasedBatteryViewModel locationBasedBatteryViewModel2 = this.$viewModel;
                                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                                        MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("aodBatteryUpdate moduleTag:", locationBasedBatteryViewModel2.getModuleTag(), "BatteryViewBinder-->", "SystemUi--Statusbar");
                                    }
                                    SmoothTransitionController.Companion.getInstance(statBatteryMeterView2.getContext()).requestScreenStateForSysUiComponent(BatteryViewBinder.TAG, 100);
                                }
                                break;
                            default:
                                StatBatteryIcon statBatteryIcon = (StatBatteryIcon) obj;
                                Trace.traceBegin(8L, this.$viewModel.getModuleTag() + "#BatteryViewBinder#updateBatteryContentView");
                                StatBatteryMeterView statBatteryMeterView3 = this.$view;
                                if (!Intrinsics.areEqual(statBatteryMeterView3.getBatteryIcon(), statBatteryIcon)) {
                                    statBatteryMeterView3.setBatteryIcon(statBatteryIcon);
                                    BatteryViewBinder.bind$updateBatteryContentView(statBatteryMeterView3, statBatteryIcon);
                                }
                                Trace.traceEnd(8L);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C09371(LocationBasedBatteryViewModel locationBasedBatteryViewModel, StatBatteryMeterView statBatteryMeterView, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = locationBasedBatteryViewModel;
                    this.$view = statBatteryMeterView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C09371(this.$viewModel, this.$view, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C09371) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        MutableStateFlow allowLayoutTransition = this.$viewModel.getAllowLayoutTransition();
                        StatBatteryMeterView statBatteryMeterView = this.$view;
                        LocationBasedBatteryViewModel locationBasedBatteryViewModel = this.$viewModel;
                        C09381 c09381 = new C09381(0);
                        c09381.$view = statBatteryMeterView;
                        c09381.$viewModel = locationBasedBatteryViewModel;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (allowLayoutTransition.collect(c09381, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    Regex$$ExternalSyntheticBUOutline0.m$1();
                    return null;
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.statusbar.pipeline.battery.ui.binder.BatteryViewBinder$bind$1$1$2, reason: invalid class name */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ ImageView $batteryCharge;
                final /* synthetic */ ImageView $batteryChargeReverse;
                final /* synthetic */ ImageView $batteryIconView;
                final /* synthetic */ TextView $batteryPercentInView;
                final /* synthetic */ TextView $batteryPercentOutView;
                final /* synthetic */ FrameLayout $statBatteryView;
                final /* synthetic */ StatBatteryMeterView $view;
                final /* synthetic */ LocationBasedBatteryViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.statusbar.pipeline.battery.ui.binder.BatteryViewBinder$bind$1$1$2$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes2.dex */
                public final class C09391 implements FlowCollector {
                    public /* synthetic */ ImageView $batteryCharge;
                    public /* synthetic */ ImageView $batteryChargeReverse;
                    public /* synthetic */ ImageView $batteryIconView;
                    public /* synthetic */ TextView $batteryPercentInView;
                    public /* synthetic */ TextView $batteryPercentOutView;
                    public /* synthetic */ FrameLayout $statBatteryView;
                    public /* synthetic */ StatBatteryMeterView $view;
                    public /* synthetic */ LocationBasedBatteryViewModel $viewModel;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) throws Resources.NotFoundException {
                        BatteryIconStyle batteryIconStyle = (BatteryIconStyle) obj;
                        LocationBasedBatteryViewModel locationBasedBatteryViewModel = this.$viewModel;
                        Trace.traceBegin(8L, locationBasedBatteryViewModel.getModuleTag() + "#BatteryViewBinder#updateBatteryIconStyle");
                        StatBatteryMeterView statBatteryMeterView = this.$view;
                        if (!Intrinsics.areEqual(statBatteryMeterView.getBatteryIconStyle(), batteryIconStyle)) {
                            BatteryIconStyle batteryIconStyle2 = statBatteryMeterView.getBatteryIconStyle();
                            if (!Intrinsics.areEqual(batteryIconStyle2 != null ? Boxing.boxInt(batteryIconStyle2.getDensityDpi()) : null, batteryIconStyle != null ? Boxing.boxInt(batteryIconStyle.getDensityDpi()) : null)) {
                                TextView textView = this.$batteryPercentOutView;
                                ImageView imageView = this.$batteryChargeReverse;
                                ImageView imageView2 = this.$batteryCharge;
                                FontSizeUtils.updateFontSize(textView, R.dimen.battery_size);
                                if (imageView != null && imageView.getVisibility() == 0) {
                                    imageView.setImageDrawable(statBatteryMeterView.getContext().getDrawable(R.drawable.stat_charge_wireless_reverse));
                                }
                                ChargeIcon chargeIcon = (ChargeIcon) locationBasedBatteryViewModel.getBatteryCharge().getValue();
                                if (chargeIcon != null && chargeIcon.getIconId() > 0 && imageView2 != null && imageView2.getVisibility() == 0) {
                                    imageView2.setImageDrawable(statBatteryMeterView.getContext().getDrawable(chargeIcon.getIconId()));
                                }
                            }
                            statBatteryMeterView.setBatteryIconStyle(batteryIconStyle);
                            BatteryViewBinder.bind$updateBatteryIconStyle(this.$batteryIconView, this.$view, this.$viewModel, this.$statBatteryView, this.$batteryPercentInView, batteryIconStyle);
                        }
                        Trace.traceEnd(8L);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(LocationBasedBatteryViewModel locationBasedBatteryViewModel, StatBatteryMeterView statBatteryMeterView, TextView textView, ImageView imageView, ImageView imageView2, ImageView imageView3, FrameLayout frameLayout, TextView textView2, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = locationBasedBatteryViewModel;
                    this.$view = statBatteryMeterView;
                    this.$batteryPercentOutView = textView;
                    this.$batteryChargeReverse = imageView;
                    this.$batteryCharge = imageView2;
                    this.$batteryIconView = imageView3;
                    this.$statBatteryView = frameLayout;
                    this.$batteryPercentInView = textView2;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.$viewModel, this.$view, this.$batteryPercentOutView, this.$batteryChargeReverse, this.$batteryCharge, this.$batteryIconView, this.$statBatteryView, this.$batteryPercentInView, continuation);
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
                        MutableStateFlow batteryIconViewStyle = this.$viewModel.getBatteryIconViewStyle();
                        LocationBasedBatteryViewModel locationBasedBatteryViewModel = this.$viewModel;
                        StatBatteryMeterView statBatteryMeterView = this.$view;
                        TextView textView = this.$batteryPercentOutView;
                        ImageView imageView = this.$batteryChargeReverse;
                        ImageView imageView2 = this.$batteryCharge;
                        ImageView imageView3 = this.$batteryIconView;
                        FrameLayout frameLayout = this.$statBatteryView;
                        TextView textView2 = this.$batteryPercentInView;
                        C09391 c09391 = new C09391();
                        c09391.$viewModel = locationBasedBatteryViewModel;
                        c09391.$view = statBatteryMeterView;
                        c09391.$batteryPercentOutView = textView;
                        c09391.$batteryChargeReverse = imageView;
                        c09391.$batteryCharge = imageView2;
                        c09391.$batteryIconView = imageView3;
                        c09391.$statBatteryView = frameLayout;
                        c09391.$batteryPercentInView = textView2;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (batteryIconViewStyle.collect(c09391, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    Regex$$ExternalSyntheticBUOutline0.m$1();
                    return null;
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.statusbar.pipeline.battery.ui.binder.BatteryViewBinder$bind$1$1$3, reason: invalid class name */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ StatBatteryMeterView $view;
                final /* synthetic */ LocationBasedBatteryViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(LocationBasedBatteryViewModel locationBasedBatteryViewModel, StatBatteryMeterView statBatteryMeterView, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = locationBasedBatteryViewModel;
                    this.$view = statBatteryMeterView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(this.$viewModel, this.$view, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        MutableSharedFlow mutableSharedFlowIsLevelOrChargeUpdate = this.$viewModel.isLevelOrChargeUpdate();
                        StatBatteryMeterView statBatteryMeterView = this.$view;
                        LocationBasedBatteryViewModel locationBasedBatteryViewModel = this.$viewModel;
                        C09371.C09381 c09381 = new C09371.C09381(i2);
                        c09381.$view = statBatteryMeterView;
                        c09381.$viewModel = locationBasedBatteryViewModel;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (mutableSharedFlowIsLevelOrChargeUpdate.collect(c09381, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    Regex$$ExternalSyntheticBUOutline0.m$1();
                    return null;
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.statusbar.pipeline.battery.ui.binder.BatteryViewBinder$bind$1$1$4, reason: invalid class name */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                final /* synthetic */ TextView $batteryPercentOutView;
                final /* synthetic */ StatBatteryMeterView $view;
                final /* synthetic */ LocationBasedBatteryViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(LocationBasedBatteryViewModel locationBasedBatteryViewModel, StatBatteryMeterView statBatteryMeterView, TextView textView, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = locationBasedBatteryViewModel;
                    this.$view = statBatteryMeterView;
                    this.$batteryPercentOutView = textView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(this.$viewModel, this.$view, this.$batteryPercentOutView, continuation);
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
                        MutableStateFlow batteryPercentOut = this.$viewModel.getBatteryPercentOut();
                        LocationBasedBatteryViewModel locationBasedBatteryViewModel = this.$viewModel;
                        StatBatteryMeterView statBatteryMeterView = this.$view;
                        TextView textView = this.$batteryPercentOutView;
                        AnonymousClass5.C09401 c09401 = new AnonymousClass5.C09401(2);
                        c09401.$viewModel = locationBasedBatteryViewModel;
                        c09401.$view = statBatteryMeterView;
                        c09401.$batteryCharge = textView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (batteryPercentOut.collect(c09401, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    Regex$$ExternalSyntheticBUOutline0.m$1();
                    return null;
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.statusbar.pipeline.battery.ui.binder.BatteryViewBinder$bind$1$1$5, reason: invalid class name */
            final class AnonymousClass5 extends SuspendLambda implements Function2 {
                final /* synthetic */ ImageView $batteryCharge;
                final /* synthetic */ StatBatteryMeterView $view;
                final /* synthetic */ LocationBasedBatteryViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.statusbar.pipeline.battery.ui.binder.BatteryViewBinder$bind$1$1$5$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes2.dex */
                public final class C09401 implements FlowCollector {
                    public /* synthetic */ Object $batteryCharge;
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ StatBatteryMeterView $view;
                    public /* synthetic */ LocationBasedBatteryViewModel $viewModel;

                    public /* synthetic */ C09401(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                ChargeIcon chargeIcon = (ChargeIcon) obj;
                                Trace.traceBegin(8L, this.$viewModel.getModuleTag() + "#BatteryViewBinder#updateChargingView");
                                StatBatteryMeterView statBatteryMeterView = this.$view;
                                if (!Intrinsics.areEqual(statBatteryMeterView.getBatteryCharge(), chargeIcon)) {
                                    BatteryViewBinder.bind$updateChargingView((ImageView) this.$batteryCharge, statBatteryMeterView, chargeIcon);
                                    statBatteryMeterView.setBatteryCharge(chargeIcon);
                                }
                                Trace.traceEnd(8L);
                                break;
                            case 1:
                                ChargeIcon chargeIcon2 = (ChargeIcon) obj;
                                Trace.traceBegin(8L, this.$viewModel.getModuleTag() + "#BatteryViewBinder#updateReverseChargeView");
                                StatBatteryMeterView statBatteryMeterView2 = this.$view;
                                if (!Intrinsics.areEqual(statBatteryMeterView2.getBatteryReverse(), chargeIcon2)) {
                                    BatteryViewBinder.bind$updateReverseChargeView((ImageView) this.$batteryCharge, statBatteryMeterView2, chargeIcon2);
                                    statBatteryMeterView2.setBatteryReverse(chargeIcon2);
                                }
                                Trace.traceEnd(8L);
                                break;
                            default:
                                PercentOutIcon percentOutIcon = (PercentOutIcon) obj;
                                Trace.traceBegin(8L, this.$viewModel.getModuleTag() + "#BatteryViewBinder#updatePercentOutView");
                                StatBatteryMeterView statBatteryMeterView3 = this.$view;
                                if (!Intrinsics.areEqual(statBatteryMeterView3.getBatteryPercentOut(), percentOutIcon)) {
                                    statBatteryMeterView3.setBatteryPercentOut(percentOutIcon);
                                    BatteryViewBinder.bind$updatePercentOutView((TextView) this.$batteryCharge, statBatteryMeterView3, percentOutIcon);
                                }
                                Trace.traceEnd(8L);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass5(LocationBasedBatteryViewModel locationBasedBatteryViewModel, StatBatteryMeterView statBatteryMeterView, ImageView imageView, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = locationBasedBatteryViewModel;
                    this.$view = statBatteryMeterView;
                    this.$batteryCharge = imageView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass5(this.$viewModel, this.$view, this.$batteryCharge, continuation);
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
                        MutableStateFlow batteryCharge = this.$viewModel.getBatteryCharge();
                        LocationBasedBatteryViewModel locationBasedBatteryViewModel = this.$viewModel;
                        StatBatteryMeterView statBatteryMeterView = this.$view;
                        ImageView imageView = this.$batteryCharge;
                        C09401 c09401 = new C09401(0);
                        c09401.$viewModel = locationBasedBatteryViewModel;
                        c09401.$view = statBatteryMeterView;
                        c09401.$batteryCharge = imageView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (batteryCharge.collect(c09401, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    Regex$$ExternalSyntheticBUOutline0.m$1();
                    return null;
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.statusbar.pipeline.battery.ui.binder.BatteryViewBinder$bind$1$1$6, reason: invalid class name */
            final class AnonymousClass6 extends SuspendLambda implements Function2 {
                final /* synthetic */ StatBatteryMeterView $view;
                final /* synthetic */ LocationBasedBatteryViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass6(LocationBasedBatteryViewModel locationBasedBatteryViewModel, StatBatteryMeterView statBatteryMeterView, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = locationBasedBatteryViewModel;
                    this.$view = statBatteryMeterView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass6(this.$viewModel, this.$view, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass6) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        MutableStateFlow batteryIcon = this.$viewModel.getBatteryIcon();
                        LocationBasedBatteryViewModel locationBasedBatteryViewModel = this.$viewModel;
                        StatBatteryMeterView statBatteryMeterView = this.$view;
                        C09371.C09381 c09381 = new C09371.C09381(2);
                        c09381.$viewModel = locationBasedBatteryViewModel;
                        c09381.$view = statBatteryMeterView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (batteryIcon.collect(c09381, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    Regex$$ExternalSyntheticBUOutline0.m$1();
                    return null;
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.statusbar.pipeline.battery.ui.binder.BatteryViewBinder$bind$1$1$7, reason: invalid class name */
            final class AnonymousClass7 extends SuspendLambda implements Function2 {
                final /* synthetic */ ImageView $batteryChargeReverse;
                final /* synthetic */ StatBatteryMeterView $view;
                final /* synthetic */ LocationBasedBatteryViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass7(LocationBasedBatteryViewModel locationBasedBatteryViewModel, StatBatteryMeterView statBatteryMeterView, ImageView imageView, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = locationBasedBatteryViewModel;
                    this.$view = statBatteryMeterView;
                    this.$batteryChargeReverse = imageView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass7(this.$viewModel, this.$view, this.$batteryChargeReverse, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass7) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        MutableStateFlow reverseCharge = this.$viewModel.getReverseCharge();
                        LocationBasedBatteryViewModel locationBasedBatteryViewModel = this.$viewModel;
                        StatBatteryMeterView statBatteryMeterView = this.$view;
                        ImageView imageView = this.$batteryChargeReverse;
                        AnonymousClass5.C09401 c09401 = new AnonymousClass5.C09401(i2);
                        c09401.$viewModel = locationBasedBatteryViewModel;
                        c09401.$view = statBatteryMeterView;
                        c09401.$batteryCharge = imageView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (reverseCharge.collect(c09401, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    Regex$$ExternalSyntheticBUOutline0.m$1();
                    return null;
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.statusbar.pipeline.battery.ui.binder.BatteryViewBinder$bind$1$1$8, reason: invalid class name */
            final class AnonymousClass8 extends SuspendLambda implements Function2 {
                final /* synthetic */ TextView $batteryPercentInView;
                final /* synthetic */ ProgressBar $progressBar;
                final /* synthetic */ StatBatteryMeterView $view;
                final /* synthetic */ LocationBasedBatteryViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.statusbar.pipeline.battery.ui.binder.BatteryViewBinder$bind$1$1$8$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes2.dex */
                public final class C09411 implements FlowCollector {
                    public /* synthetic */ TextView $batteryPercentInView;
                    public /* synthetic */ ProgressBar $progressBar;
                    public /* synthetic */ StatBatteryMeterView $view;
                    public /* synthetic */ LocationBasedBatteryViewModel $viewModel;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        OldHorizontal oldHorizontal = (OldHorizontal) obj;
                        Trace.traceBegin(8L, "BatteryViewBinder#" + this.$viewModel.getModuleTag() + "#updateOldHorizontalViewContent");
                        StatBatteryMeterView statBatteryMeterView = this.$view;
                        if (!Intrinsics.areEqual(statBatteryMeterView.getOldHorizontal(), oldHorizontal)) {
                            statBatteryMeterView.setOldHorizontal(oldHorizontal);
                            BatteryViewBinder.bind$updateOldHorizontalViewContent(this.$progressBar, this.$batteryPercentInView, oldHorizontal);
                        }
                        Trace.traceEnd(8L);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass8(LocationBasedBatteryViewModel locationBasedBatteryViewModel, StatBatteryMeterView statBatteryMeterView, ProgressBar progressBar, TextView textView, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = locationBasedBatteryViewModel;
                    this.$view = statBatteryMeterView;
                    this.$progressBar = progressBar;
                    this.$batteryPercentInView = textView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass8(this.$viewModel, this.$view, this.$progressBar, this.$batteryPercentInView, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass8) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        MutableStateFlow oldHorizontal = this.$viewModel.getOldHorizontal();
                        LocationBasedBatteryViewModel locationBasedBatteryViewModel = this.$viewModel;
                        StatBatteryMeterView statBatteryMeterView = this.$view;
                        ProgressBar progressBar = this.$progressBar;
                        TextView textView = this.$batteryPercentInView;
                        C09411 c09411 = new C09411();
                        c09411.$viewModel = locationBasedBatteryViewModel;
                        c09411.$view = statBatteryMeterView;
                        c09411.$progressBar = progressBar;
                        c09411.$batteryPercentInView = textView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (oldHorizontal.collect(c09411, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    Regex$$ExternalSyntheticBUOutline0.m$1();
                    return null;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C09361(FrameLayout frameLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ProgressBar progressBar, TextView textView, TextView textView2, StatBatteryMeterView statBatteryMeterView, LocationBasedBatteryViewModel locationBasedBatteryViewModel, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = locationBasedBatteryViewModel;
                this.$view = statBatteryMeterView;
                this.$batteryPercentOutView = textView;
                this.$batteryChargeReverse = imageView;
                this.$batteryCharge = imageView2;
                this.$batteryIconView = imageView3;
                this.$statBatteryView = frameLayout;
                this.$batteryPercentInView = textView2;
                this.$progressBar = progressBar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                LocationBasedBatteryViewModel locationBasedBatteryViewModel = this.$viewModel;
                StatBatteryMeterView statBatteryMeterView = this.$view;
                TextView textView = this.$batteryPercentOutView;
                ImageView imageView = this.$batteryChargeReverse;
                ImageView imageView2 = this.$batteryCharge;
                ImageView imageView3 = this.$batteryIconView;
                C09361 c09361 = new C09361(this.$statBatteryView, imageView, imageView2, imageView3, this.$progressBar, textView, this.$batteryPercentInView, statBatteryMeterView, locationBasedBatteryViewModel, continuation);
                c09361.L$0 = obj;
                return c09361;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C09361) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                BuildersKt.launch$default(coroutineScope, null, null, new C09371(this.$viewModel, this.$view, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.$viewModel, this.$view, this.$batteryPercentOutView, this.$batteryChargeReverse, this.$batteryCharge, this.$batteryIconView, this.$statBatteryView, this.$batteryPercentInView, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(this.$viewModel, this.$view, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass4(this.$viewModel, this.$view, this.$batteryPercentOutView, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass5(this.$viewModel, this.$view, this.$batteryCharge, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass6(this.$viewModel, this.$view, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass7(this.$viewModel, this.$view, this.$batteryChargeReverse, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass8(this.$viewModel, this.$view, this.$progressBar, this.$batteryPercentInView, null), 3);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FrameLayout frameLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ProgressBar progressBar, TextView textView, TextView textView2, StatBatteryMeterView statBatteryMeterView, LocationBasedBatteryViewModel locationBasedBatteryViewModel, Continuation continuation) {
            super(3, continuation);
            this.$view = statBatteryMeterView;
            this.$viewModel = locationBasedBatteryViewModel;
            this.$batteryPercentOutView = textView;
            this.$batteryChargeReverse = imageView;
            this.$batteryCharge = imageView2;
            this.$batteryIconView = imageView3;
            this.$statBatteryView = frameLayout;
            this.$batteryPercentInView = textView2;
            this.$progressBar = progressBar;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            StatBatteryMeterView statBatteryMeterView = this.$view;
            LocationBasedBatteryViewModel locationBasedBatteryViewModel = this.$viewModel;
            TextView textView = this.$batteryPercentOutView;
            ImageView imageView = this.$batteryChargeReverse;
            ImageView imageView2 = this.$batteryCharge;
            ImageView imageView3 = this.$batteryIconView;
            FrameLayout frameLayout = this.$statBatteryView;
            TextView textView2 = this.$batteryPercentInView;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(frameLayout, imageView, imageView2, imageView3, this.$progressBar, textView, textView2, statBatteryMeterView, locationBasedBatteryViewModel, (Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [com.oplus.systemui.statusbar.pipeline.battery.ui.binder.BatteryViewBinder$bind$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r1v3, types: [android.view.ViewGroup, com.oplus.systemui.statusbar.pipeline.battery.ui.view.StatBatteryMeterView] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AnonymousClass1 anonymousClass1 = this;
            LifecycleOwner lifecycleOwner = (LifecycleOwner) anonymousClass1.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = anonymousClass1.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Lifecycle.State state = Lifecycle.State.STARTED;
                    LocationBasedBatteryViewModel locationBasedBatteryViewModel = anonymousClass1.$viewModel;
                    StatBatteryMeterView statBatteryMeterView = anonymousClass1.$view;
                    TextView textView = anonymousClass1.$batteryPercentOutView;
                    ImageView imageView = anonymousClass1.$batteryChargeReverse;
                    ImageView imageView2 = anonymousClass1.$batteryCharge;
                    ImageView imageView3 = anonymousClass1.$batteryIconView;
                    C09361 c09361 = new C09361(anonymousClass1.$statBatteryView, imageView, imageView2, imageView3, anonymousClass1.$progressBar, textView, anonymousClass1.$batteryPercentInView, statBatteryMeterView, locationBasedBatteryViewModel, null);
                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                    anonymousClass1.label = 1;
                    if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c09361, (Continuation) anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                BatteryViewBinder batteryViewBinder = BatteryViewBinder.INSTANCE;
                anonymousClass1 = anonymousClass1.$view;
                batteryViewBinder.getClass();
                anonymousClass1.setLayoutTransition(null);
                anonymousClass1.setTag(R.id.tag_status_bar_battery_layout_transition, null);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                BatteryViewBinder batteryViewBinder2 = BatteryViewBinder.INSTANCE;
                StatBatteryMeterView statBatteryMeterView2 = anonymousClass1.$view;
                batteryViewBinder2.getClass();
                statBatteryMeterView2.setLayoutTransition(null);
                statBatteryMeterView2.setTag(R.id.tag_status_bar_battery_layout_transition, null);
                throw th;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.pipeline.battery.ui.binder.BatteryViewBinder$bind$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements Binding {
        public /* synthetic */ DualToneHandler $dualToneHandler;
        public /* synthetic */ LocationBasedBatteryViewModel $viewModel;
    }

    public static final void access$updateChildrenPosition(BatteryViewBinder batteryViewBinder, ViewGroup viewGroup, View view, boolean z) {
        batteryViewBinder.getClass();
        int iIndexOfChild = viewGroup.indexOfChild(view);
        if (z) {
            int right = view.getRight();
            for (int i = iIndexOfChild - 1; -1 < i; i--) {
                View childAt = viewGroup.getChildAt(i);
                childAt.setLeft(right);
                childAt.setRight(childAt.getMeasuredWidth() + right);
                right = childAt.getRight();
            }
            return;
        }
        int left = view.getLeft();
        for (int i2 = iIndexOfChild - 1; -1 < i2; i2--) {
            View childAt2 = viewGroup.getChildAt(i2);
            childAt2.setRight(left);
            childAt2.setLeft(childAt2.getRight() - childAt2.getMeasuredWidth());
            left = childAt2.getLeft();
        }
    }

    public static final Binding bind(StatBatteryMeterView statBatteryMeterView, LocationBasedBatteryViewModel locationBasedBatteryViewModel) throws Resources.NotFoundException {
        ImageView imageView = (ImageView) statBatteryMeterView.findViewById(R.id.battery_icon_view);
        TextView textView = (TextView) statBatteryMeterView.findViewById(R.id.battery_percentage_view);
        ImageView imageView2 = (ImageView) statBatteryMeterView.findViewById(R.id.battery_charge_icon);
        ImageView imageView3 = (ImageView) statBatteryMeterView.findViewById(R.id.battery_charge_reverse);
        DualToneHandler dualToneHandler = new DualToneHandler(statBatteryMeterView.getContext());
        FrameLayout frameLayout = (FrameLayout) statBatteryMeterView.findViewById(R.id.battery_content);
        TextView textView2 = (TextView) statBatteryMeterView.findViewById(R.id.battery_text);
        ProgressBar progressBar = (ProgressBar) statBatteryMeterView.findViewById(R.id.stat_battery_view);
        bind$updateBatteryIconStyle(imageView, statBatteryMeterView, locationBasedBatteryViewModel, frameLayout, textView2, (BatteryIconStyle) locationBasedBatteryViewModel.getBatteryIconViewStyle().getValue());
        bind$updatePercentOutView(textView, statBatteryMeterView, (PercentOutIcon) locationBasedBatteryViewModel.getBatteryPercentOut().getValue());
        bind$updateChargingView(imageView2, statBatteryMeterView, (ChargeIcon) locationBasedBatteryViewModel.getBatteryCharge().getValue());
        bind$updateReverseChargeView(imageView3, statBatteryMeterView, (ChargeIcon) locationBasedBatteryViewModel.getReverseCharge().getValue());
        bind$updateOldHorizontalViewContent(progressBar, textView2, (OldHorizontal) locationBasedBatteryViewModel.getOldHorizontal().getValue());
        RepeatWhenAttachedKt.repeatWhenAttached$default(statBatteryMeterView, Dispatchers.getMain().getImmediate(), new AnonymousClass1(frameLayout, imageView3, imageView2, imageView, progressBar, textView, textView2, statBatteryMeterView, locationBasedBatteryViewModel, null), 2);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$viewModel = locationBasedBatteryViewModel;
        anonymousClass2.$dualToneHandler = dualToneHandler;
        VarHandle.storeStoreFence();
        return anonymousClass2;
    }

    public static final void bind$hideBatteryIcon(ImageView imageView, StatBatteryMeterView statBatteryMeterView) {
        if (imageView != null && imageView.getVisibility() == 0) {
            imageView.setVisibility(8);
        }
        BatteryContentDrawableBase batteryStyleDrawable = statBatteryMeterView.getBatteryStyleDrawable();
        if (batteryStyleDrawable != null) {
            batteryStyleDrawable.onDestroy();
        }
        statBatteryMeterView.setBatteryStyleDrawable(null);
        if ((imageView != null ? imageView.getDrawable() : null) != null) {
            imageView.setImageDrawable(null);
        }
    }

    public static final void bind$updateBatteryContentView(StatBatteryMeterView statBatteryMeterView, StatBatteryIcon statBatteryIcon) {
        if (statBatteryIcon == null) {
            return;
        }
        statBatteryMeterView.setContentDescription(statBatteryIcon.getContentDescription());
        if ((statBatteryIcon instanceof StatBatteryIcon.Horizontal) && (statBatteryMeterView.getBatteryStyleDrawable() instanceof HorizontalBatteryContentDrawable)) {
            HorizontalBatteryContentDrawable horizontalBatteryContentDrawable = (HorizontalBatteryContentDrawable) statBatteryMeterView.getBatteryStyleDrawable();
            StatBatteryIcon.Horizontal horizontal = (StatBatteryIcon.Horizontal) statBatteryIcon;
            horizontalBatteryContentDrawable.setShowPercentIn(horizontal.getPercentIn());
            horizontalBatteryContentDrawable.setChargingBgIconId(horizontal.getChargeBgIconId());
        }
        BatteryContentDrawableBase batteryStyleDrawable = statBatteryMeterView.getBatteryStyleDrawable();
        if (batteryStyleDrawable != null) {
            batteryStyleDrawable.setChargeIconId(statBatteryIcon.getChargeIconId());
            batteryStyleDrawable.setBatteryLevel(statBatteryIcon.getPowerLevel());
            batteryStyleDrawable.setSpecialColor(statBatteryIcon.getSpecialProgressColor());
        }
        BatteryContentDrawableBase batteryStyleDrawable2 = statBatteryMeterView.getBatteryStyleDrawable();
        if (batteryStyleDrawable2 != null) {
            batteryStyleDrawable2.setColors(statBatteryIcon.getProgressColor(), statBatteryIcon.getBackgroundColor(), statBatteryIcon.getTintColor());
        }
        BatteryContentDrawableBase batteryStyleDrawable3 = statBatteryMeterView.getBatteryStyleDrawable();
        if (batteryStyleDrawable3 != null) {
            batteryStyleDrawable3.invalidateSelf();
        }
    }

    public static final void bind$updateBatteryIconStyle(ImageView imageView, StatBatteryMeterView statBatteryMeterView, LocationBasedBatteryViewModel locationBasedBatteryViewModel, FrameLayout frameLayout, TextView textView, BatteryIconStyle batteryIconStyle) throws Resources.NotFoundException {
        ViewGroup.LayoutParams layoutParams = imageView != null ? imageView.getLayoutParams() : null;
        LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
        float scaleFactor = batteryIconStyle != null ? batteryIconStyle.getScaleFactor() : 1.0f;
        Integer numValueOf = batteryIconStyle != null ? Integer.valueOf(batteryIconStyle.getIconStyle()) : null;
        if (numValueOf != null && numValueOf.intValue() == 1) {
            if (imageView != null) {
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            }
            if (layoutParams2 != null) {
                layoutParams2.width = (int) (statBatteryMeterView.getContext().getResources().getDimensionPixelSize(R.dimen.status_bar_battery_horizontal_width) * scaleFactor);
            }
            if (layoutParams2 != null) {
                layoutParams2.height = (int) (statBatteryMeterView.getContext().getResources().getDimensionPixelSize(R.dimen.status_bar_battery_horizontal_height) * scaleFactor);
            }
        } else if (numValueOf != null && numValueOf.intValue() == 3) {
            if (imageView != null) {
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            }
            if (layoutParams2 != null) {
                layoutParams2.width = (int) (statBatteryMeterView.getContext().getResources().getDimensionPixelSize(R.dimen.status_bar_battery_vertical_width) * scaleFactor);
            }
            if (layoutParams2 != null) {
                layoutParams2.height = (int) (statBatteryMeterView.getContext().getResources().getDimensionPixelSize(R.dimen.status_bar_battery_vertical_height) * scaleFactor);
            }
        } else {
            if (numValueOf == null || numValueOf.intValue() != 4) {
                if (numValueOf != null && numValueOf.intValue() == 5) {
                    bind$hideBatteryIcon(imageView, statBatteryMeterView);
                    bind$updateOldHorizontal(frameLayout, statBatteryMeterView, textView, scaleFactor, true, batteryIconStyle.getOldStylePercentIn());
                    return;
                } else {
                    bind$hideBatteryIcon(imageView, statBatteryMeterView);
                    bind$updateOldHorizontal(frameLayout, statBatteryMeterView, textView, scaleFactor, false, false);
                    return;
                }
            }
            if (imageView != null) {
                imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            }
            if (layoutParams2 != null) {
                layoutParams2.width = (int) (statBatteryMeterView.getContext().getResources().getDimensionPixelSize(R.dimen.status_bar_battery_circle_width) * scaleFactor);
            }
            if (layoutParams2 != null) {
                layoutParams2.height = (int) (statBatteryMeterView.getContext().getResources().getDimensionPixelSize(R.dimen.status_bar_battery_circle_height) * scaleFactor);
            }
        }
        bind$updateOldHorizontal(frameLayout, statBatteryMeterView, textView, scaleFactor, false, false);
        BatteryContentDrawableBase batteryStyleDrawable = statBatteryMeterView.getBatteryStyleDrawable();
        if (batteryStyleDrawable != null) {
            batteryStyleDrawable.onDestroy();
        }
        BatteryContentDrawableBase batteryContentDrawableBaseCreateContentDrawable = BatteryContentDrawableFactory.INSTANCE.createContentDrawable(statBatteryMeterView.getContext(), batteryIconStyle.getIconStyle(), 0);
        if (batteryIconStyle.getIconStyle() == 1 && (batteryContentDrawableBaseCreateContentDrawable instanceof HorizontalBatteryContentDrawable)) {
            HorizontalBatteryContentDrawable horizontalBatteryContentDrawable = (HorizontalBatteryContentDrawable) batteryContentDrawableBaseCreateContentDrawable;
            horizontalBatteryContentDrawable.setFrameColorMode(batteryIconStyle.getFrameColorMode());
            horizontalBatteryContentDrawable.setThemeModeColor(batteryIconStyle.isThemeModeColor);
            horizontalBatteryContentDrawable.setPercentOutBgMode(batteryIconStyle.isPercentOutBgMode);
            horizontalBatteryContentDrawable.setPercentOutPbMode(batteryIconStyle.isPercentOutPbMode);
            horizontalBatteryContentDrawable.setBatteryOutChargeBgMode(batteryIconStyle.getBatteryOutChargeBgMode());
            horizontalBatteryContentDrawable.setThemeId(batteryIconStyle.getThemeId());
        }
        statBatteryMeterView.setBatteryStyleDrawable(batteryContentDrawableBaseCreateContentDrawable);
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        if (imageView != null) {
            imageView.setImageDrawable(statBatteryMeterView.getBatteryStyleDrawable());
        }
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, TAG, locationBasedBatteryViewModel.getModuleTag() + " create drawable: " + statBatteryMeterView.getBatteryStyleDrawable() + " iconStyle:" + batteryIconStyle, null, 8);
        bind$updateBatteryContentView(statBatteryMeterView, (StatBatteryIcon) locationBasedBatteryViewModel.getBatteryIcon().getValue());
        if (imageView != null) {
            imageView.requestLayout();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void bind$updateChargingView(android.widget.ImageView r5, com.oplus.systemui.statusbar.pipeline.battery.ui.view.StatBatteryMeterView r6, com.oplus.systemui.statusbar.pipeline.battery.ui.model.ChargeIcon r7) {
        /*
            if (r7 == 0) goto L77
            boolean r0 = r7.isVisible
            r1 = 0
            r2 = 1
            if (r5 == 0) goto L34
            int r3 = r5.getVisibility()
            if (r3 != 0) goto L10
            r3 = r2
            goto L11
        L10:
            r3 = r1
        L11:
            if (r3 != r0) goto L34
            com.oplus.systemui.statusbar.pipeline.battery.ui.model.ChargeIcon r3 = r6.getBatteryCharge()
            if (r3 == 0) goto L34
            int r3 = r3.getIconId()
            int r4 = r7.getIconId()
            if (r3 != r4) goto L34
            com.oplus.systemui.statusbar.pipeline.battery.ui.model.ChargeIcon r3 = r6.getBatteryCharge()
            if (r3 == 0) goto L34
            int r3 = r3.getThemeId()
            int r4 = r7.getThemeId()
            if (r3 != r4) goto L34
            goto L64
        L34:
            if (r5 == 0) goto L3e
            if (r0 == 0) goto L39
            goto L3b
        L39:
            r1 = 8
        L3b:
            r5.setVisibility(r1)
        L3e:
            if (r5 == 0) goto L64
            int r0 = r5.getVisibility()
            if (r0 != 0) goto L64
            int r0 = r7.getIconId()
            if (r0 <= 0) goto L64
            android.content.Context r6 = r6.getContext()
            int r0 = r7.getIconId()
            android.graphics.drawable.Drawable r6 = r6.getDrawable(r0)
            r5.setImageDrawable(r6)
            android.graphics.drawable.Drawable r6 = r5.getDrawable()
            if (r6 == 0) goto L64
            r6.setAutoMirrored(r2)
        L64:
            if (r5 == 0) goto L77
            int r6 = r5.getVisibility()
            if (r6 != 0) goto L77
            int r6 = r7.getTintColor()
            android.content.res.ColorStateList r6 = android.content.res.ColorStateList.valueOf(r6)
            r5.setImageTintList(r6)
        L77:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.pipeline.battery.ui.binder.BatteryViewBinder.bind$updateChargingView(android.widget.ImageView, com.oplus.systemui.statusbar.pipeline.battery.ui.view.StatBatteryMeterView, com.oplus.systemui.statusbar.pipeline.battery.ui.model.ChargeIcon):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void bind$updateOldHorizontal(android.widget.FrameLayout r5, com.oplus.systemui.statusbar.pipeline.battery.ui.view.StatBatteryMeterView r6, android.widget.TextView r7, float r8, boolean r9, boolean r10) throws android.content.res.Resources.NotFoundException {
        /*
            r0 = 8
            r1 = 1
            r2 = 0
            if (r5 == 0) goto L12
            int r3 = r5.getVisibility()
            if (r3 != 0) goto Le
            r3 = r1
            goto Lf
        Le:
            r3 = r2
        Lf:
            if (r3 != r9) goto L12
            goto L1c
        L12:
            if (r5 == 0) goto L1c
            if (r9 == 0) goto L18
            r3 = r2
            goto L19
        L18:
            r3 = r0
        L19:
            r5.setVisibility(r3)
        L1c:
            if (r9 != 0) goto L1f
            goto L6d
        L1f:
            android.content.Context r6 = r6.getContext()
            android.content.res.Resources r6 = r6.getResources()
            r9 = 2131165609(0x7f0701a9, float:1.794544E38)
            int r9 = r6.getDimensionPixelSize(r9)
            r3 = 2131165610(0x7f0701aa, float:1.7945442E38)
            int r3 = r6.getDimensionPixelSize(r3)
            r4 = 2131165617(0x7f0701b1, float:1.7945456E38)
            int r6 = r6.getDimensionPixelSize(r4)
            android.widget.LinearLayout$LayoutParams r4 = new android.widget.LinearLayout$LayoutParams
            float r3 = (float) r3
            float r3 = r3 * r8
            int r3 = (int) r3
            float r9 = (float) r9
            float r9 = r9 * r8
            int r9 = (int) r9
            r4.<init>(r3, r9)
            float r6 = (float) r6
            float r6 = r6 * r8
            int r6 = (int) r6
            r4.setMarginStart(r6)
            if (r5 == 0) goto L52
            r5.setLayoutParams(r4)
        L52:
            r5 = 2131165624(0x7f0701b8, float:1.794547E38)
            com.android.systemui.FontSizeUtils.updateFontSize(r7, r5)
            if (r7 == 0) goto L65
            int r5 = r7.getVisibility()
            if (r5 != 0) goto L61
            goto L62
        L61:
            r1 = r2
        L62:
            if (r1 != r10) goto L65
            goto L6d
        L65:
            if (r7 == 0) goto L6d
            if (r10 == 0) goto L6a
            r0 = r2
        L6a:
            r7.setVisibility(r0)
        L6d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.pipeline.battery.ui.binder.BatteryViewBinder.bind$updateOldHorizontal(android.widget.FrameLayout, com.oplus.systemui.statusbar.pipeline.battery.ui.view.StatBatteryMeterView, android.widget.TextView, float, boolean, boolean):void");
    }

    public static final void bind$updateOldHorizontalViewContent(ProgressBar progressBar, TextView textView, OldHorizontal oldHorizontal) {
        Drawable foreground;
        if (oldHorizontal != null) {
            if (progressBar != null) {
                progressBar.setForeground(oldHorizontal.getForegroundDrawable());
            }
            if (progressBar != null) {
                progressBar.setProgressDrawable(oldHorizontal.getProgressDrawable());
            }
            if (progressBar != null) {
                progressBar.setProgress(oldHorizontal.getPowerLevel());
            }
            if (textView != null) {
                textView.setTextColor(oldHorizontal.getTintColor());
            }
            BatteryViewBinder batteryViewBinder = INSTANCE;
            String str = NumberFormat.getIntegerInstance().format(oldHorizontal.getPowerLevel());
            batteryViewBinder.getClass();
            if (!Intrinsics.areEqual(str, textView != null ? textView.getText() : null) && textView != null) {
                textView.setText(str);
            }
            if (progressBar == null || (foreground = progressBar.getForeground()) == null) {
                return;
            }
            foreground.setTint(oldHorizontal.getTintColor());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void bind$updatePercentOutView(android.widget.TextView r4, com.oplus.systemui.statusbar.pipeline.battery.ui.view.StatBatteryMeterView r5, com.oplus.systemui.statusbar.pipeline.battery.ui.model.PercentOutIcon r6) {
        /*
            if (r6 == 0) goto L55
            boolean r0 = r6.isVisible
            r1 = 0
            r2 = 1
            if (r4 == 0) goto L14
            int r3 = r4.getVisibility()
            if (r3 != 0) goto L10
            r3 = r2
            goto L11
        L10:
            r3 = r1
        L11:
            if (r3 != r0) goto L14
            goto L21
        L14:
            if (r4 == 0) goto L1e
            if (r0 == 0) goto L19
            goto L1b
        L19:
            r1 = 8
        L1b:
            r4.setVisibility(r1)
        L1e:
            r5.requestLayout()
        L21:
            if (r0 != r2) goto L55
            com.oplus.systemui.statusbar.pipeline.battery.ui.binder.BatteryViewBinder r5 = com.oplus.systemui.statusbar.pipeline.battery.ui.binder.BatteryViewBinder.INSTANCE
            java.text.NumberFormat r0 = java.text.NumberFormat.getPercentInstance()
            int r1 = r6.getBatteryLevel()
            float r1 = (float) r1
            r2 = 1120403456(0x42c80000, float:100.0)
            float r1 = r1 / r2
            double r1 = (double) r1
            java.lang.String r0 = r0.format(r1)
            r5.getClass()
            if (r4 == 0) goto L40
            java.lang.CharSequence r5 = r4.getText()
            goto L41
        L40:
            r5 = 0
        L41:
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r5 != 0) goto L4c
            if (r4 == 0) goto L4c
            r4.setText(r0)
        L4c:
            if (r4 == 0) goto L55
            int r5 = r6.getTintColor()
            r4.setTextColor(r5)
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.pipeline.battery.ui.binder.BatteryViewBinder.bind$updatePercentOutView(android.widget.TextView, com.oplus.systemui.statusbar.pipeline.battery.ui.view.StatBatteryMeterView, com.oplus.systemui.statusbar.pipeline.battery.ui.model.PercentOutIcon):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void bind$updateReverseChargeView(android.widget.ImageView r5, com.oplus.systemui.statusbar.pipeline.battery.ui.view.StatBatteryMeterView r6, com.oplus.systemui.statusbar.pipeline.battery.ui.model.ChargeIcon r7) {
        /*
            if (r7 == 0) goto L67
            boolean r0 = r7.isVisible
            r1 = 0
            r2 = 1
            if (r5 == 0) goto L24
            int r3 = r5.getVisibility()
            if (r3 != 0) goto L10
            r3 = r2
            goto L11
        L10:
            r3 = r1
        L11:
            if (r3 != r0) goto L24
            com.oplus.systemui.statusbar.pipeline.battery.ui.model.ChargeIcon r3 = r6.getBatteryReverse()
            if (r3 == 0) goto L24
            int r3 = r3.getThemeId()
            int r4 = r7.getThemeId()
            if (r3 != r4) goto L24
            goto L54
        L24:
            if (r5 == 0) goto L2e
            if (r0 == 0) goto L29
            goto L2b
        L29:
            r1 = 8
        L2b:
            r5.setVisibility(r1)
        L2e:
            if (r5 == 0) goto L54
            int r0 = r5.getVisibility()
            if (r0 != 0) goto L54
            int r0 = r7.getIconId()
            if (r0 <= 0) goto L54
            android.content.Context r6 = r6.getContext()
            int r0 = r7.getIconId()
            android.graphics.drawable.Drawable r6 = r6.getDrawable(r0)
            r5.setImageDrawable(r6)
            android.graphics.drawable.Drawable r6 = r5.getDrawable()
            if (r6 == 0) goto L54
            r6.setAutoMirrored(r2)
        L54:
            if (r5 == 0) goto L67
            int r6 = r5.getVisibility()
            if (r6 != 0) goto L67
            int r6 = r7.getTintColor()
            android.content.res.ColorStateList r6 = android.content.res.ColorStateList.valueOf(r6)
            r5.setImageTintList(r6)
        L67:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.pipeline.battery.ui.binder.BatteryViewBinder.bind$updateReverseChargeView(android.widget.ImageView, com.oplus.systemui.statusbar.pipeline.battery.ui.view.StatBatteryMeterView, com.oplus.systemui.statusbar.pipeline.battery.ui.model.ChargeIcon):void");
    }
}
