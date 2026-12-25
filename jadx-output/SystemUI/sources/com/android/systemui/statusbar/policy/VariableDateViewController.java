package com.android.systemui.statusbar.policy;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.icu.text.DateFormat;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.os.UserHandle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.shade.ShadeLogger;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.util.ViewController;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import java.lang.invoke.VarHandle;
import java.util.Date;
import kotlin.Function;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VariableDateViewController extends ViewController {
    private final BroadcastDispatcher broadcastDispatcher;
    private Date currentTime;
    private DateFormat dateFormat;
    private String datePattern;
    private final BroadcastReceiver intentReceiver;
    public boolean isQsExpanded;
    private String lastText;
    public int lastWidth;
    private final VariableDateViewController$onMeasureListener$1 onMeasureListener;
    private final ShadeInteractor shadeInteractor;
    private final ShadeLogger shadeLogger;
    private final SystemClock systemClock;
    private final Handler timeTickHandler;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Factory {
        private final BroadcastDispatcher broadcastDispatcher;
        private final Handler handler;
        private final ShadeInteractor shadeInteractor;
        private final ShadeLogger shadeLogger;
        private final SystemClock systemClock;

        public Factory(SystemClock systemClock, BroadcastDispatcher broadcastDispatcher, ShadeInteractor shadeInteractor, ShadeLogger shadeLogger, Handler handler) {
            this.systemClock = systemClock;
            this.broadcastDispatcher = broadcastDispatcher;
            this.shadeInteractor = shadeInteractor;
            this.shadeLogger = shadeLogger;
            this.handler = handler;
        }

        public final VariableDateViewController create(VariableDateView variableDateView) {
            return new VariableDateViewController(this.systemClock, this.broadcastDispatcher, this.shadeInteractor, this.shadeLogger, this.handler, variableDateView);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.policy.VariableDateViewController$onViewAttached$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.policy.VariableDateViewController$onViewAttached$1$1, reason: invalid class name and collision with other inner class name */
        final class C05681 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ VariableDateViewController this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.policy.VariableDateViewController$onViewAttached$1$1$1, reason: invalid class name and collision with other inner class name */
            public final /* synthetic */ class C05691 implements FlowCollector, FunctionAdapter {
                public /* synthetic */ VariableDateViewController $tmp0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    float fFloatValue = ((Number) obj).floatValue();
                    VariableDateViewController variableDateViewController = this.$tmp0;
                    variableDateViewController.getClass();
                    boolean z = ((double) fFloatValue) > 0.5d;
                    if (z != variableDateViewController.isQsExpanded) {
                        variableDateViewController.isQsExpanded = z;
                        VariableDateViewController$$ExternalSyntheticLambda0 variableDateViewController$$ExternalSyntheticLambda0 = new VariableDateViewController$$ExternalSyntheticLambda0();
                        variableDateViewController$$ExternalSyntheticLambda0.f$0 = variableDateViewController;
                        VarHandle.storeStoreFence();
                        variableDateViewController.post(variableDateViewController$$ExternalSyntheticLambda0);
                    }
                    Unit unit = Unit.INSTANCE;
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    return unit;
                }

                public final boolean equals(Object obj) {
                    if ((obj instanceof FlowCollector) && (obj instanceof FunctionAdapter)) {
                        return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                    }
                    return false;
                }

                @Override // kotlin.jvm.internal.FunctionAdapter
                public final Function getFunctionDelegate() {
                    return new AdaptedFunctionReference(2, this.$tmp0, VariableDateViewController.class, "onQsExpansionFractionChanged", "onQsExpansionFractionChanged(F)V", 4);
                }

                public final int hashCode() {
                    return getFunctionDelegate().hashCode();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C05681(VariableDateViewController variableDateViewController, Continuation continuation) {
                super(2, continuation);
                this.this$0 = variableDateViewController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C05681(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C05681) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow qsExpansion = this.this$0.shadeInteractor.getQsExpansion();
                    VariableDateViewController variableDateViewController = this.this$0;
                    C05691 c05691 = new C05691();
                    c05691.$tmp0 = variableDateViewController;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (qsExpansion.collect(c05691, this) == coroutine_suspended) {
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

        public AnonymousClass1(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = VariableDateViewController.this.new AnonymousClass1((Continuation) obj3);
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
                Lifecycle.State state = Lifecycle.State.STARTED;
                C05681 c05681 = new C05681(VariableDateViewController.this, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c05681, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.statusbar.policy.VariableDateViewController$onViewAttached$2, reason: invalid class name */
    final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0 {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            VariableDateViewController.access$updateClock((VariableDateViewController) this.receiver);
            return Unit.INSTANCE;
        }
    }

    public VariableDateViewController(SystemClock systemClock, BroadcastDispatcher broadcastDispatcher, ShadeInteractor shadeInteractor, ShadeLogger shadeLogger, Handler handler, VariableDateView variableDateView) {
        super(variableDateView);
        this.systemClock = systemClock;
        this.broadcastDispatcher = broadcastDispatcher;
        this.shadeInteractor = shadeInteractor;
        this.shadeLogger = shadeLogger;
        this.timeTickHandler = handler;
        this.datePattern = variableDateView.getLongerPattern();
        this.lastWidth = Integer.MAX_VALUE;
        this.lastText = "";
        this.currentTime = new Date();
        this.intentReceiver = new BroadcastReceiver() { // from class: com.android.systemui.statusbar.policy.VariableDateViewController$intentReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                String action = intent.getAction();
                if ("android.intent.action.LOCALE_CHANGED".equals(action) || "android.intent.action.TIMEZONE_CHANGED".equals(action)) {
                    this.this$0.dateFormat = null;
                    this.this$0.shadeLogger.d("VariableDateViewController received intent to refresh date format");
                }
                Handler handler2 = ((VariableDateView) this.this$0.mView).getHandler();
                if (handler2 == null) {
                    this.this$0.shadeLogger.d("VariableDateViewController received intent but handler was null");
                    return;
                }
                if ("android.intent.action.TIME_TICK".equals(action) || "android.intent.action.TIME_SET".equals(action) || "android.intent.action.TIMEZONE_CHANGED".equals(action) || "android.intent.action.LOCALE_CHANGED".equals(action)) {
                    VariableDateViewController variableDateViewController = this.this$0;
                    VariableDateViewController$intentReceiver$1$onReceive$1 variableDateViewController$intentReceiver$1$onReceive$1 = new VariableDateViewController$intentReceiver$1$onReceive$1();
                    variableDateViewController$intentReceiver$1$onReceive$1.$tmp0 = variableDateViewController;
                    VarHandle.storeStoreFence();
                    handler2.post(variableDateViewController$intentReceiver$1$onReceive$1);
                }
            }
        };
        VariableDateViewController$onMeasureListener$1 variableDateViewController$onMeasureListener$1 = new VariableDateViewController$onMeasureListener$1();
        variableDateViewController$onMeasureListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.onMeasureListener = variableDateViewController$onMeasureListener$1;
    }

    public static final void access$maybeChangeFormat(VariableDateViewController variableDateViewController, int i) {
        if (((VariableDateView) variableDateViewController.mView).getFreezeSwitching()) {
            return;
        }
        if (i <= variableDateViewController.lastWidth || !Intrinsics.areEqual(variableDateViewController.datePattern, variableDateViewController.getLongerPattern())) {
            if (i >= variableDateViewController.lastWidth || !Intrinsics.areEqual(variableDateViewController.datePattern, "")) {
                float f = i;
                if (((VariableDateView) variableDateViewController.mView).getDesiredWidthForText(VariableDateViewControllerKt.getTextForFormat(variableDateViewController.currentTime, VariableDateViewControllerKt.getFormatFromPattern(variableDateViewController.getLongerPattern()))) <= f) {
                    String longerPattern = variableDateViewController.getLongerPattern();
                    if (longerPattern.equals(variableDateViewController.datePattern)) {
                        return;
                    }
                    variableDateViewController.setDatePattern(longerPattern);
                    return;
                }
                if (((VariableDateView) variableDateViewController.mView).getDesiredWidthForText(VariableDateViewControllerKt.getTextForFormat(variableDateViewController.currentTime, VariableDateViewControllerKt.getFormatFromPattern(variableDateViewController.getShorterPattern()))) > f) {
                    if ("".equals(variableDateViewController.datePattern)) {
                        return;
                    }
                    variableDateViewController.setDatePattern("");
                } else {
                    String shorterPattern = variableDateViewController.getShorterPattern();
                    if (shorterPattern.equals(variableDateViewController.datePattern)) {
                        return;
                    }
                    variableDateViewController.setDatePattern(shorterPattern);
                }
            }
        }
    }

    public static final void access$updateClock(VariableDateViewController variableDateViewController) {
        if (variableDateViewController.dateFormat == null) {
            variableDateViewController.dateFormat = VariableDateViewControllerKt.getFormatFromPattern(variableDateViewController.datePattern);
        }
        Date date = variableDateViewController.currentTime;
        ((SystemClockImpl) variableDateViewController.systemClock).getClass();
        date.setTime(System.currentTimeMillis());
        Date date2 = variableDateViewController.currentTime;
        DateFormat dateFormat = variableDateViewController.dateFormat;
        dateFormat.getClass();
        String textForFormat = VariableDateViewControllerKt.getTextForFormat(date2, dateFormat);
        if (Intrinsics.areEqual(textForFormat, variableDateViewController.lastText)) {
            return;
        }
        ((VariableDateView) variableDateViewController.mView).setText(textForFormat);
        variableDateViewController.lastText = textForFormat;
    }

    private final String getLongerPattern() {
        return ((VariableDateView) this.mView).getLongerPattern();
    }

    private final String getShorterPattern() {
        return ((VariableDateView) this.mView).getShorterPattern();
    }

    private final void setDatePattern(String str) {
        if (Intrinsics.areEqual(this.datePattern, str)) {
            return;
        }
        this.datePattern = str;
        this.dateFormat = null;
        if (isAttachedToWindow()) {
            post(new VariableDateViewController$datePattern$1(0, this, VariableDateViewController.class, "updateClock", "updateClock()V", 0));
        }
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.TIME_TICK");
        intentFilter.addAction("android.intent.action.TIME_SET");
        intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
        intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
        BroadcastDispatcher.registerReceiver$default(this.broadcastDispatcher, this.intentReceiver, intentFilter, new HandlerExecutor(this.timeTickHandler), UserHandle.SYSTEM, 0, 48);
        RepeatWhenAttachedKt.repeatWhenAttached$default(this.mView, null, new AnonymousClass1(null), 3);
        post(new AnonymousClass2(0, this, VariableDateViewController.class, "updateClock", "updateClock()V", 0));
        ((VariableDateView) this.mView).onAttach(this.onMeasureListener);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        this.dateFormat = null;
        ((VariableDateView) this.mView).onAttach(null);
        this.broadcastDispatcher.unregisterReceiver(this.intentReceiver);
    }

    public final void post(Function0 function0) {
        Handler handler = ((VariableDateView) this.mView).getHandler();
        if (handler != null) {
            VariableDateViewControllerKt$sam$java_lang_Runnable$0 variableDateViewControllerKt$sam$java_lang_Runnable$0 = new VariableDateViewControllerKt$sam$java_lang_Runnable$0();
            variableDateViewControllerKt$sam$java_lang_Runnable$0.function = function0;
            VarHandle.storeStoreFence();
            handler.post(variableDateViewControllerKt$sam$java_lang_Runnable$0);
        }
    }
}
