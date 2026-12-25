package com.oplus.systemui.shared.clocks;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.icu.util.TimeZone;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.graphics.ColorUtils;
import com.android.systemui.R;
import com.android.systemui.colorextraction.SysuiColorExtractor;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockConfig;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockEventListeners;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.ChargeUtils;
import com.oplus.systemui.keyguard.charginganim.ChargingAnimationImpl;
import com.oplusos.systemui.common.feature.ChargingFeatureOption;
import com.oplusos.systemui.common.feature.FeatureOption;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DualClockController extends OplusClockController {
    public static final Companion Companion = new Companion();
    public static final String TAG = "DualClockController";
    private final SysuiColorExtractor colorExtractor;
    private final Lazy config$delegate;
    private final ClockEventListeners eventListeners;
    private final ClockEvents events;
    private AnimatorSet mAnimSet;
    public boolean mBatteryIsLow;
    public int mChargingAnimState;
    private Context mContext;
    public boolean mIsCharging;
    private final LayoutInflater mLayoutInflater;
    private final DualClockController$mListener$1 mListener;
    private DualClockView mLockClockContainer;
    private TextView mTvExtraContent;
    private final OplusClockFaceController smallClock;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.shared.clocks.DualClockController$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnAttachStateChangeListener {
        public /* synthetic */ DualClockController this$0;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            Context context = this.this$0.mContext;
            if (context != null) {
                ChargingAnimationImpl.getInstance(context).registerCallback(new WeakReference(this.this$0.mListener));
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            DualClockView dualClockView = this.this$0.mLockClockContainer;
            if (dualClockView != null) {
                dualClockView.removeOnAttachStateChangeListener(this);
            }
            Context context = this.this$0.mContext;
            if (context != null) {
                ChargingAnimationImpl.getInstance(context).unregisterCallback(new WeakReference(this.this$0.mListener));
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DualClockEvents extends OplusClockEvents {
        public /* synthetic */ DualClockController this$0;

        @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
        public final void onColorChange() {
            DualClockController dualClockController = this.this$0;
            Context context = dualClockController.mContext;
            if (context != null) {
                KeyguardUtils.Companion companion = KeyguardUtils.Companion;
                if (!companion.getKeyguardUtils(context).isClockGlobalThemeEnable || companion.isDefaultKeyguardInSettings(context)) {
                    int iBlendARGB = ColorUtils.blendARGB(dualClockController.getColorExtractor().getNeutralColors().supportsDarkText() ? -16777216 : -1, -1, 0.0f);
                    DualClockView dualClockView = dualClockController.mLockClockContainer;
                    if (dualClockView != null) {
                        dualClockView.setTextColor(iBlendARGB);
                    }
                    TextView textView = dualClockController.mTvExtraContent;
                    if (textView != null) {
                        textView.setTextColor(iBlendARGB);
                    }
                }
            }
        }

        @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
        public final void onFinishedWakingUp() {
            DualClockController dualClockController = this.this$0;
            if (dualClockController.mIsCharging) {
                if (dualClockController.mAnimSet == null) {
                    dualClockController.mAnimSet = ChargeUtils.getScaleAnimSet(dualClockController.mTvExtraContent);
                }
                AnimatorSet animatorSet = dualClockController.mAnimSet;
                if (animatorSet != null) {
                    animatorSet.start();
                }
            }
        }

        @Override // com.oplus.systemui.shared.clocks.OplusClockEvents, com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
        public final void onStartedGoingToSleep() {
            AnimatorSet animatorSet;
            DualClockController dualClockController = this.this$0;
            if (dualClockController.mIsCharging && (animatorSet = dualClockController.mAnimSet) != null) {
                animatorSet.cancel();
            }
        }

        @Override // com.oplus.systemui.shared.clocks.OplusClockEvents, com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
        public void onTimeZoneChanged(TimeZone timeZone) throws Resources.NotFoundException {
            DualClockView dualClockView = this.this$0.mLockClockContainer;
            if (dualClockView != null) {
                dualClockView.refresh(false);
            }
        }
    }

    public DualClockController(Context context, LayoutInflater layoutInflater, SysuiColorExtractor sysuiColorExtractor) {
        super(context);
        this.colorExtractor = sysuiColorExtractor;
        this.eventListeners = new ClockEventListeners();
        this.config$delegate = LazyKt__LazyJVMKt.lazy(new DualClockController$$ExternalSyntheticLambda0());
        DualClockController$mListener$1 dualClockController$mListener$1 = new DualClockController$mListener$1();
        dualClockController$mListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mListener = dualClockController$mListener$1;
        this.mChargingAnimState = 4;
        Context contextUpdateDisplayConfiguration$default = KeyguardUtils.Companion.updateDisplayConfiguration$default(KeyguardUtils.Companion, context, false, 6);
        this.mContext = contextUpdateDisplayConfiguration$default;
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextUpdateDisplayConfiguration$default);
        this.mLayoutInflater = layoutInflaterCloneInContext;
        this.smallClock = new DualClockFaceController(this, (DualClockView) layoutInflaterCloneInContext.inflate(R.layout.kgd_dual_clock, (ViewGroup) null));
        this.mLockClockContainer = ((DualClockFaceController) getSmallClock()).getView();
        ChargingFeatureOption.INSTANCE.getClass();
        if (ChargingFeatureOption.isSupportFullScreenChargeAnim) {
            DualClockView dualClockView = this.mLockClockContainer;
            if (dualClockView != null) {
                dualClockView.setClipChildren(false);
            }
            DualClockView dualClockView2 = this.mLockClockContainer;
            if (dualClockView2 != null) {
                dualClockView2.setClipToPadding(false);
            }
        }
        DualClockView dualClockView3 = this.mLockClockContainer;
        this.mTvExtraContent = dualClockView3 != null ? (TextView) dualClockView3.findViewById(R.id.dual_clock_charging) : null;
        DualClockEvents dualClockEvents = new DualClockEvents();
        dualClockEvents.this$0 = this;
        VarHandle.storeStoreFence();
        this.events = dualClockEvents;
        DualClockView dualClockView4 = this.mLockClockContainer;
        if (dualClockView4 != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            dualClockView4.addOnAttachStateChangeListener(anonymousClass1);
        }
    }

    @Override // com.oplus.systemui.shared.clocks.OplusClockController, com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public void dump(PrintWriter printWriter) {
    }

    @Override // com.oplus.systemui.shared.clocks.OplusClockController, com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public int getClockOffsetY() {
        Resources resources;
        Context context = this.mContext;
        if (context == null || (resources = context.getResources()) == null) {
            return 0;
        }
        return resources.getDimensionPixelSize(R.dimen.dual_clock_y_offset);
    }

    public final SysuiColorExtractor getColorExtractor() {
        return this.colorExtractor;
    }

    @Override // com.oplus.systemui.shared.clocks.OplusClockController, com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public ClockConfig getConfig() {
        return (ClockConfig) this.config$delegate.getValue();
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public ClockEventListeners getEventListeners() {
        return this.eventListeners;
    }

    @Override // com.oplus.systemui.shared.clocks.OplusClockController, com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public ClockEvents getEvents() {
        return this.events;
    }

    @Override // com.oplus.systemui.shared.clocks.OplusClockController, com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public final void initialize(boolean z, float f, float f2) {
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public final void release() {
    }

    public final void setExtraTextVisibility(int i) {
        TextView textView = this.mTvExtraContent;
        if (textView == null || textView == null) {
            return;
        }
        textView.setVisibility(i);
    }

    @Override // com.oplus.systemui.shared.clocks.OplusClockController, com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public void updateContext(Configuration configuration) {
        Configuration configuration2;
        FeatureOption.INSTANCE.getClass();
        boolean z = FeatureOption.isFoldDevice() && !FeatureOption.isFoldRemapDisabled();
        Context context = this.mContext;
        if (context == null || !z) {
            return;
        }
        Resources resources = context.getResources();
        if (resources == null || (configuration2 = resources.getConfiguration()) == null || configuration.smallestScreenWidthDp != configuration2.smallestScreenWidthDp) {
            KeyguardUtils.Companion companion = KeyguardUtils.Companion;
            Context context2 = this.mContext;
            this.mContext = KeyguardUtils.Companion.updateDisplayConfiguration$default(companion, context2 != null ? context2.createConfigurationContext(configuration) : null, false, 6);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DualClockFaceController extends OplusClockFaceController {
        private final OplusClockFaceEvents events;
        private final DualClockView view;

        public DualClockFaceController(DualClockController dualClockController, DualClockView dualClockView) {
            this.view = dualClockView;
            DualClockController$DualClockFaceController$events$1 dualClockController$DualClockFaceController$events$1 = new DualClockController$DualClockFaceController$events$1();
            dualClockController$DualClockFaceController$events$1.this$0 = dualClockController;
            VarHandle.storeStoreFence();
            this.events = dualClockController$DualClockFaceController$events$1;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController
        public OplusClockFaceEvents getEvents() {
            return this.events;
        }

        @Override // com.oplus.systemui.shared.clocks.OplusClockFaceController, com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController
        public DualClockView getView() {
            return this.view;
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public OplusClockFaceController getSmallClock() {
        return this.smallClock;
    }
}
