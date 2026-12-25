package com.oplus.systemui.volume.view;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Debug;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.VolumeDialogController;
import com.android.systemui.volume.ConfigurableTexts;
import com.android.systemui.volume.Events;
import com.android.wm.shell.hierarchy.updates.HierarchySnapshot;
import com.coui.appcompat.animation.COUISpringInterpolator;
import com.coui.appcompat.snackbar.COUISnackBar;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.osense.OsenseResClient;
import com.oplus.systemui.opthreekey.observer.ThreeKeyStealthModeObserver;
import com.oplus.systemui.volume.OplusCaptionsToggleImageButton;
import com.oplus.systemui.volume.OplusVolumeCaptions;
import com.oplus.systemui.volume.OplusVolumeDialogImpl;
import com.oplus.systemui.volume.OplusVolumeSeekBar;
import com.oplus.systemui.volume.VolumeListAdapter;
import com.oplus.systemui.volume.VolumeListAdapter$switchToDataSourceSide$1;
import com.oplus.systemui.volume.anim.OplusVolumePanelAccessoryAnimator;
import com.oplus.systemui.volume.anim.OplusVolumeSideShowSession;
import com.oplus.systemui.volume.anim.PanelExpandPreludeAnimator;
import com.oplus.systemui.volume.anim.PanelTransitionSession;
import com.oplus.systemui.volume.anim.VolumeItemAnimator;
import com.oplus.systemui.volume.eximpl.OplusVolumeControllerExImpl;
import com.oplus.systemui.volume.observer.AnimationScaleSettingsObserver;
import com.oplus.systemui.volume.repository.MultiMediaRepository;
import com.oplus.systemui.volume.utils.OplusVolumeAnimationJankTrace;
import com.oplus.systemui.volume.utils.OplusVolumeFrameRateUtilKt;
import com.oplus.systemui.volume.utils.OplusVolumePanelTiming;
import com.oplus.systemui.volume.utils.VolumeAnimUtil;
import com.oplus.systemui.volume.utils.VolumeLayoutUtil;
import com.oplus.systemui.volume.utils.effect.OplusVolumeMaterialEffectObserver;
import com.oplus.systemui.volume.utils.material.OplusVolumeSettingsButtonDrawableHelper;
import com.oplus.systemui.volume.utils.material.VolumeBgBlurHost;
import com.oplus.systemui.volume.utils.material.VolumeBgBlurRuntime;
import com.oplus.systemui.volume.utils.material.VolumeBlurManager;
import com.oplus.systemui.volume.utils.material.VolumePlatformBlurHostHelper;
import com.oplus.systemui.volume.utils.material.VolumePlatformBlurSession;
import com.oplus.util.OplusDarkModeUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.feature.VolumeFeatureOption;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.SupervisorKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusVolumeDialogView {
    public static final Companion Companion = new Companion();
    public static final String MULTI_APP_VOLUME_COUNT = "multi_app_volume_show_count";
    public static final String TAG = "OplusVolumeDialogView";
    public static float sScale;
    public static int screenHeight;
    private final VolumePlatformBlurHostHelper blurHostHelper;
    public boolean configChanged;
    private final Context context;
    private Job dismissFallbackJob;
    public boolean iconParentButtonSizeChanged;
    public boolean isSeekbarBgReplaced;
    private OplusVolumeSideAccessoryButton mAppVolumeAdjustFl;
    private ConfigurableTexts mConfigurableTexts;
    private ViewGroup mDialogView;
    public int mGfxSceneId;
    public boolean mHovering;
    public boolean mIsDialogAnimRunning;
    public boolean mIsRowParentAnimRunning;
    private OplusVolumeSideAccessoryButton mMoreRowStreamLl;
    private ImageButton mMoreStreamsButton;
    private EffectiveAnimationView mODICaptionsAnimation;
    private OplusCaptionsToggleImageButton mODICaptionsIcon;
    private ViewStub mODICaptionsTooltipViewStub;
    private OplusVolumeSideAccessoryButton mODICaptionsView;
    private ViewTreeObserver.OnComputeInternalInsetsListener mOnComputeInternalInsetsListener;
    private View mPortraitPanelSliderTouchTarget;
    private OplusVolumeSettingsButton mSettingsButton;
    private COUISnackBar mSnackBar;
    private ViewGroup mVerticalRowIconParent;
    private TextView mVolumePanelTipsText;
    private ImageView mVolumePanelTitleIcon;
    private TextView mVolumePanelTitleText;
    private RecyclerView mVolumeRecyclerview;
    private TextView mVolumeSettingText;
    private Window mWindow;
    public float marginLeft;
    private Runnable materialEffectUnregister;
    private Context newContext;
    private final OplusVolumePanelAccessoryAnimator panelAccessoryAnimator;
    private final PanelExpandPreludeAnimator panelExpandPrelude;
    private Runnable panelHideEndRunnable;
    private Runnable pendingTerminalHide;
    private View pendingTerminalHideRoot;
    private final VolumePlatformBlurSession platformBlurSession;
    private final Function1 sideAccessoryBlurReadyListener;
    private FrameLayout singleAppVolumeButtonContainer;
    public long terminalHideGeneration;
    private final CoroutineScope viewScope;
    private final ArrayList<OplusVolumeRow> visibleRowList;
    private final ArrayList<ConstraintLayout.LayoutParams> visibleSlideList;
    private final VolumeBgBlurHost volumeBgBlurHost;
    private final VolumeBgBlurRuntime volumeBgBlurRuntime;
    private CustomDialog volumeDialog;
    private final Lazy volumeDimensions$delegate;
    private final OplusVolumeDialogImpl volumeInteractor;
    private VolumeListAdapter volumeListAdapter;
    private SliderState sliderState = SliderState.DISMISSED;
    public boolean mIsDefaultVolumeTheme = true;
    private final PanelTransitionSession panelTransitionSession = new PanelTransitionSession();
    private final OplusVolumeSideShowSession sideShowSession = new OplusVolumeSideShowSession();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Companion {
        public static /* synthetic */ void getSScale$annotations() {
        }

        public final float getSScale() {
            return OplusVolumeDialogView.sScale;
        }

        public final int getScreenHeight() {
            return OplusVolumeDialogView.screenHeight;
        }

        public final void setSScale(float f) {
            OplusVolumeDialogView.sScale = f;
        }

        public final void setScreenHeight(int i) {
            OplusVolumeDialogView.screenHeight = i;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CustomDialog extends Dialog implements DialogInterface {
        public CustomDialog(Context context) {
            super(context, R.style.qs_theme);
        }

        @Override // android.app.Dialog, android.view.Window.Callback
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            OplusVolumeDialogView.this.getVolumeInteractor().rescheduleTimeoutH();
            if (OplusVolumeDialogView.access$tryDispatchPortraitPanelSliderTouch(OplusVolumeDialogView.this, motionEvent)) {
                return true;
            }
            return super.dispatchTouchEvent(motionEvent);
        }

        @Override // android.app.Dialog
        public final void onBackPressed() {
            OplusVolumeDialogView.this.getVolumeInteractor().dismissH$1(1);
        }

        @Override // android.app.Dialog
        public final void onStart() {
            setCanceledOnTouchOutside(true);
            super.onStart();
        }

        @Override // android.app.Dialog
        public final void onStop() {
            super.onStop();
            OplusVolumeDialogView.this.getVolumeInteractor().mHandler.sendEmptyMessage(4);
        }

        @Override // android.app.Dialog
        public boolean onTouchEvent(MotionEvent motionEvent) {
            boolean zInRangeOfView;
            boolean zInRangeOfView2;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                Log.d("SystemUi--Volume", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("onTouchEvent: mDialog.isShowing: ", "mShowing = ", "OplusVolumeDialogView-->", isShowing(), isShowing()));
            }
            if (isShowing()) {
                if (!OplusVolumeDialogView.this.getVolumeInteractor().mExpanded) {
                    OplusVolumeDialogImpl volumeInteractor = OplusVolumeDialogView.this.getVolumeInteractor();
                    OplusVolumeSideAccessoryButton oplusVolumeSideAccessoryButton = OplusVolumeDialogView.this.mMoreRowStreamLl;
                    volumeInteractor.getClass();
                    if (!OplusVolumeDialogImpl.inRangeOfView(motionEvent, oplusVolumeSideAccessoryButton)) {
                        OplusVolumeDialogView.this.getVolumeInteractor().dismiss(1);
                        return true;
                    }
                }
                if (OplusVolumeDialogView.this.getVolumeInteractor().mExpanded) {
                    OplusVolumeDialogImpl volumeInteractor2 = OplusVolumeDialogView.this.getVolumeInteractor();
                    OplusVolumeSideAccessoryButton oplusVolumeSideAccessoryButton2 = OplusVolumeDialogView.this.mMoreRowStreamLl;
                    volumeInteractor2.getClass();
                    if (!OplusVolumeDialogImpl.inRangeOfView(motionEvent, oplusVolumeSideAccessoryButton2)) {
                        OplusVolumeDialogView.this.getVolumeInteractor().dismiss(1);
                        return true;
                    }
                }
                if (motionEvent.getAction() == 1) {
                    OplusVolumeRow oplusVolumeRowFindRow = OplusVolumeDialogView.this.getVolumeInteractor().findRow(5);
                    OplusVolumeRow oplusVolumeRowFindRow2 = OplusVolumeDialogView.this.getVolumeInteractor().findRow(2);
                    if (oplusVolumeRowFindRow != null) {
                        OplusVolumeDialogImpl volumeInteractor3 = OplusVolumeDialogView.this.getVolumeInteractor();
                        FrameLayout sliderFrame = oplusVolumeRowFindRow.getSliderFrame();
                        volumeInteractor3.getClass();
                        zInRangeOfView = OplusVolumeDialogImpl.inRangeOfView(motionEvent, sliderFrame);
                    } else {
                        zInRangeOfView = false;
                    }
                    if (oplusVolumeRowFindRow2 != null) {
                        OplusVolumeDialogImpl volumeInteractor4 = OplusVolumeDialogView.this.getVolumeInteractor();
                        FrameLayout sliderFrame2 = oplusVolumeRowFindRow2.getSliderFrame();
                        volumeInteractor4.getClass();
                        zInRangeOfView2 = OplusVolumeDialogImpl.inRangeOfView(motionEvent, sliderFrame2);
                    } else {
                        zInRangeOfView2 = false;
                    }
                    FeatureOption.INSTANCE.getClass();
                    if (FeatureOption.isOplusAlertSlider() && OplusVolumeDialogView.this.getVolumeInteractor().mState != null && ((OplusVolumeDialogView.this.getVolumeInteractor().mState.ringerModeInternal == 0 || OplusVolumeDialogView.this.getVolumeInteractor().mState.ringerModeInternal == 1) && (zInRangeOfView || zInRangeOfView2))) {
                        if (OplusVolumeDialogView.this.getVolumeInteractor().mState.ringerModeInternal == 0 || ThreeKeyStealthModeObserver.Companion.getInstance().isStealthModeOn()) {
                            OplusVolumeDialogView.this.getVolumeInteractor().isNeedToShowToastUi(4);
                            return true;
                        }
                        OplusVolumeDialogView.this.getVolumeInteractor().isNeedToShowToastUi(5);
                        return true;
                    }
                }
            }
            return false;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class SliderState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SliderState[] $VALUES;
        public static final SliderState DISMISSED;
        public static final SliderState DISMISSING;
        public static final SliderState SHOWING;

        static {
            SliderState sliderState = new SliderState("DISMISSED", 0);
            DISMISSED = sliderState;
            SliderState sliderState2 = new SliderState("SHOWING", 1);
            SHOWING = sliderState2;
            SliderState sliderState3 = new SliderState("DISMISSING", 2);
            DISMISSING = sliderState3;
            SliderState[] sliderStateArr = {sliderState, sliderState2, sliderState3};
            $VALUES = sliderStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sliderStateArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static SliderState valueOf(String str) {
            return (SliderState) Enum.valueOf(SliderState.class, str);
        }

        public static SliderState[] values() {
            return (SliderState[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class VolumeDimensions {
        public float buttonHeight;
        public float cornerRadius;
        public float seekbarHeight;

        public VolumeDimensions(float f, float f2, float f3) {
            this.seekbarHeight = f;
            this.buttonHeight = f2;
            this.cornerRadius = f3;
        }

        public final VolumeDimensions copy(float f, float f2, float f3) {
            return new VolumeDimensions(f, f2, f3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VolumeDimensions)) {
                return false;
            }
            VolumeDimensions volumeDimensions = (VolumeDimensions) obj;
            return Float.compare(this.seekbarHeight, volumeDimensions.seekbarHeight) == 0 && Float.compare(this.buttonHeight, volumeDimensions.buttonHeight) == 0 && Float.compare(this.cornerRadius, volumeDimensions.cornerRadius) == 0;
        }

        public final float getButtonHeight() {
            return this.buttonHeight;
        }

        public final float getCornerRadius() {
            return this.cornerRadius;
        }

        public final float getSeekbarHeight() {
            return this.seekbarHeight;
        }

        public final int hashCode() {
            return Float.hashCode(this.cornerRadius) + ChangeSize$$ExternalSyntheticOutline0.m(this.buttonHeight, Float.hashCode(this.seekbarHeight) * 31, 31);
        }

        public final void setButtonHeight(float f) {
            this.buttonHeight = f;
        }

        public final void setCornerRadius(float f) {
            this.cornerRadius = f;
        }

        public final void setSeekbarHeight(float f) {
            this.seekbarHeight = f;
        }

        public String toString() {
            return DpCornerSize$$ExternalSyntheticOutline0.m(this.cornerRadius, ")", MonoSpline$$ExternalSyntheticOutline0.m("VolumeDimensions(seekbarHeight=", this.seekbarHeight, ", buttonHeight=", this.buttonHeight, ", cornerRadius="));
        }

        public final void updateDimensions(Resources resources) {
            this.seekbarHeight = resources.getDimensionPixelSize(R.dimen.volume_vertical_seek_bar_height);
            this.buttonHeight = resources.getDimensionPixelSize(R.dimen.volume_vertical_button_height);
            this.cornerRadius = resources.getDimensionPixelSize(R.dimen.volume_vertical_row_radius_os17);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.view.OplusVolumeDialogView$applyAppPanelExpandWindowFlags$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.volume.view.OplusVolumeDialogView$applyAppPanelExpandWindowFlags$1$1, reason: invalid class name and collision with other inner class name */
        final class C10071 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ OplusVolumeDialogView this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C10071(OplusVolumeDialogView oplusVolumeDialogView, Continuation continuation) {
                super(2, continuation);
                this.this$0 = oplusVolumeDialogView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C10071(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C10071) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                Window window = this.this$0.mWindow;
                if (window != null) {
                    window.setFlags(131072, 131080);
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OplusVolumeDialogView.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x004a, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(r6, r1, r5) == r0) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1d
                if (r1 == r3) goto L19
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r6)
                goto L4d
            L12:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                r5 = 0
                return r5
            L19:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L2b
            L1d:
                kotlin.ResultKt.throwOnFailure(r6)
                r5.label = r3
                r3 = 400(0x190, double:1.976E-321)
                java.lang.Object r6 = kotlinx.coroutines.DelayKt.delay(r3, r5)
                if (r6 != r0) goto L2b
                goto L4c
            L2b:
                com.oplus.systemui.volume.view.OplusVolumeDialogView r6 = com.oplus.systemui.volume.view.OplusVolumeDialogView.this
                com.oplus.systemui.volume.OplusVolumeDialogImpl r6 = r6.getVolumeInteractor()
                boolean r6 = r6.mExpanded
                if (r6 != 0) goto L38
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            L38:
                kotlinx.coroutines.MainCoroutineDispatcher r6 = kotlinx.coroutines.Dispatchers.getMain()
                com.oplus.systemui.volume.view.OplusVolumeDialogView$applyAppPanelExpandWindowFlags$1$1 r1 = new com.oplus.systemui.volume.view.OplusVolumeDialogView$applyAppPanelExpandWindowFlags$1$1
                com.oplus.systemui.volume.view.OplusVolumeDialogView r3 = com.oplus.systemui.volume.view.OplusVolumeDialogView.this
                r4 = 0
                r1.<init>(r3, r4)
                r5.label = r2
                java.lang.Object r5 = kotlinx.coroutines.BuildersKt.withContext(r6, r1, r5)
                if (r5 != r0) goto L4d
            L4c:
                return r0
            L4d:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.volume.view.OplusVolumeDialogView.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.view.OplusVolumeDialogView$doShowOrHideAnimate$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes2.dex */
    public final class RunnableC23041 implements Runnable {
        public /* synthetic */ boolean $changeAlpha;
        public /* synthetic */ boolean $expanded;
        public /* synthetic */ boolean $needResetY;
        public /* synthetic */ Runnable $onEnd;
        public /* synthetic */ int $reason;
        public /* synthetic */ View $target;
        public /* synthetic */ boolean $toShow;
        public /* synthetic */ float $translationX;
        public /* synthetic */ OplusVolumeDialogView this$0;

        @Override // java.lang.Runnable
        public final void run() {
            VolumeAnimUtil.resetShowOrHideAnimateView(this.$target, this.$translationX, this.$toShow, 3, Boolean.valueOf(this.$needResetY));
            if (this.$changeAlpha) {
                if (this.$toShow) {
                    this.this$0.getVolumeInteractor().rescheduleTimeoutH();
                } else {
                    int i = this.$reason;
                    if (i != -1) {
                        this.this$0.doAfterHide(i, this.$expanded);
                    }
                }
            }
            this.$onEnd.run();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.view.OplusVolumeDialogView$getSeekbarInternalInsetsListener$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    public final class ViewTreeObserverOnComputeInternalInsetsListenerC23051 implements ViewTreeObserver.OnComputeInternalInsetsListener {
        public /* synthetic */ OplusVolumeDialogView this$0;

        public final void onComputeInternalInsets(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
            internalInsetsInfo.setTouchableInsets(3);
            Region region = new Region();
            Rect rect = new Rect();
            OplusVolumeSideAccessoryButton oplusVolumeSideAccessoryButton = this.this$0.mMoreRowStreamLl;
            if (oplusVolumeSideAccessoryButton != null && oplusVolumeSideAccessoryButton.getGlobalVisibleRect(rect)) {
                region.op(rect, Region.Op.UNION);
            }
            OplusVolumeSideAccessoryButton oplusVolumeSideAccessoryButton2 = this.this$0.mAppVolumeAdjustFl;
            if (oplusVolumeSideAccessoryButton2 != null && oplusVolumeSideAccessoryButton2.getGlobalVisibleRect(rect)) {
                region.op(rect, Region.Op.UNION);
            }
            RecyclerView recyclerView = this.this$0.mVolumeRecyclerview;
            if (recyclerView != null) {
                OplusVolumeDialogView oplusVolumeDialogView = this.this$0;
                if (recyclerView.getGlobalVisibleRect(rect)) {
                    region.op(rect, Region.Op.UNION);
                    OplusVolumeDialogView.access$cutRecyclerViewBlankArea(oplusVolumeDialogView, recyclerView, region);
                }
            }
            COUISnackBar cOUISnackBar = this.this$0.mSnackBar;
            if (cOUISnackBar != null && cOUISnackBar.getGlobalVisibleRect(rect)) {
                region.op(rect, Region.Op.UNION);
            }
            OplusVolumeSideAccessoryButton oplusVolumeSideAccessoryButton3 = this.this$0.mODICaptionsView;
            if (oplusVolumeSideAccessoryButton3 != null && oplusVolumeSideAccessoryButton3.getGlobalVisibleRect(rect)) {
                region.op(rect, Region.Op.UNION);
            }
            internalInsetsInfo.touchableRegion.set(region);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.view.OplusVolumeDialogView$initDialog$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    public final class ViewOnHoverListenerC23061 implements View.OnHoverListener {
        public /* synthetic */ OplusVolumeDialogView this$0;

        @Override // android.view.View.OnHoverListener
        public final boolean onHover(View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            this.this$0.setMHovering(actionMasked == 9 || actionMasked == 7);
            this.this$0.getVolumeInteractor().rescheduleTimeoutH();
            if (actionMasked == 9 && this.this$0.getVolumeInteractor().mExpanded) {
                int rawX = (int) motionEvent.getRawX();
                int rawY = (int) motionEvent.getRawY();
                View viewAccess$findVolumeSliderAtPosition = OplusVolumeDialogView.access$findVolumeSliderAtPosition(this.this$0, rawX, rawY);
                if (viewAccess$findVolumeSliderAtPosition == null) {
                    viewAccess$findVolumeSliderAtPosition = OplusVolumeDialogView.access$findVolumeTextAtPosition(this.this$0, rawX, rawY);
                }
                if (viewAccess$findVolumeSliderAtPosition != null) {
                    viewAccess$findVolumeSliderAtPosition.performAccessibilityAction(64, null);
                }
            }
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.view.OplusVolumeDialogView$initDialog$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass2 implements View.OnAttachStateChangeListener {
        public /* synthetic */ OplusVolumeDialogView this$0;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            LogUtil.i$default(LogUtil.TAG_VOLUME, OplusVolumeDialogView.TAG, PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("onViewAttachedToWindow isLowGaussianLevelOrSuperPowerSave: ", ", mIsDefaultVolumeTheme = ", VolumeBlurManager.INSTANCE.isGaussianBlurDisable(this.this$0.getContext()), this.this$0.getMIsDefaultVolumeTheme()), null, 8);
            this.this$0.blurHostHelper.registerOliveTuning();
            this.this$0.volumeBgBlurRuntime.onDialogViewAttached();
            Runnable runnable = this.this$0.materialEffectUnregister;
            if (runnable != null) {
                runnable.run();
            }
            OplusVolumeDialogView oplusVolumeDialogView = this.this$0;
            Context context = oplusVolumeDialogView.getContext();
            OplusVolumeDialogView oplusVolumeDialogView2 = this.this$0;
            OplusVolumeDialogView$startHideAnimWhenExpanded$2 oplusVolumeDialogView$startHideAnimWhenExpanded$2 = new OplusVolumeDialogView$startHideAnimWhenExpanded$2(1);
            oplusVolumeDialogView$startHideAnimWhenExpanded$2.this$0 = oplusVolumeDialogView2;
            VarHandle.storeStoreFence();
            OplusVolumeDialogView$startHideAnimWhenExpanded$2 oplusVolumeDialogView$startHideAnimWhenExpanded$22 = new OplusVolumeDialogView$startHideAnimWhenExpanded$2(2);
            oplusVolumeDialogView$startHideAnimWhenExpanded$22.this$0 = oplusVolumeDialogView2;
            VarHandle.storeStoreFence();
            oplusVolumeDialogView.materialEffectUnregister = OplusVolumeMaterialEffectObserver.register(context, oplusVolumeDialogView$startHideAnimWhenExpanded$2, oplusVolumeDialogView$startHideAnimWhenExpanded$22);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            Runnable runnable = this.this$0.materialEffectUnregister;
            if (runnable != null) {
                runnable.run();
            }
            this.this$0.materialEffectUnregister = null;
            this.this$0.blurHostHelper.unregisterOliveTuning();
            this.this$0.removeInsetsListener();
            this.this$0.volumeBgBlurRuntime.onVolumeDialogDismiss(false);
            VolumeBgBlurRuntime.Companion.uninstall(this.this$0.volumeBgBlurRuntime);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.view.OplusVolumeDialogView$startShowOrHideAnimWithOnlyRow$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes2.dex */
    public final class RunnableC23071 implements Runnable {
        public /* synthetic */ int $enterAttachRetry;
        public /* synthetic */ int $reason;
        public /* synthetic */ OplusVolumeRow $row;
        public /* synthetic */ Long $sideEnterGeneration;
        public /* synthetic */ boolean $toShow;
        public /* synthetic */ float $translationX;
        public /* synthetic */ OplusVolumeDialogView this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.startShowOrHideAnimWithOnlyRow(this.$translationX, this.$toShow, this.$reason, this.$row, this.$enterAttachRetry + 1, this.$sideEnterGeneration);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.view.OplusVolumeDialogView$updateAppVolumeAdjust$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes.dex */
    final class C23082 extends SuspendLambda implements Function2 {
        final /* synthetic */ Ref$IntRef $buttonUnderSeekbarNumber;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.volume.view.OplusVolumeDialogView$updateAppVolumeAdjust$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ Ref$IntRef $buttonUnderSeekbarNumber;
            int label;
            final /* synthetic */ OplusVolumeDialogView this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(OplusVolumeDialogView oplusVolumeDialogView, Ref$IntRef ref$IntRef, Continuation continuation) {
                super(2, continuation);
                this.this$0 = oplusVolumeDialogView;
                this.$buttonUnderSeekbarNumber = ref$IntRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, this.$buttonUnderSeekbarNumber, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                FeatureOption.INSTANCE.getClass();
                if (!FeatureOption.isExpRegion()) {
                    Settings.System.putInt(this.this$0.getContext().getContentResolver(), OplusVolumeDialogView.MULTI_APP_VOLUME_COUNT, this.$buttonUnderSeekbarNumber.element);
                    Ref$IntRef ref$IntRef = this.$buttonUnderSeekbarNumber;
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                        KeyguardService$$ExternalSyntheticOutline0.m(ref$IntRef.element, "set MULTI_APP_VOLUME_COUNT : ", "OplusVolumeDialogView-->", "SystemUi--Volume");
                    }
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23082(Ref$IntRef ref$IntRef, Continuation continuation) {
            super(2, continuation);
            this.$buttonUnderSeekbarNumber = ref$IntRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OplusVolumeDialogView.this.new C23082(this.$buttonUnderSeekbarNumber, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C23082) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(OplusVolumeDialogView.this, this.$buttonUnderSeekbarNumber, null);
                this.label = 1;
                if (BuildersKt.withContext(io2, anonymousClass1, this) == coroutine_suspended) {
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
    /* renamed from: com.oplus.systemui.volume.view.OplusVolumeDialogView$updateRowsH$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes.dex */
    final class C23091 extends SuspendLambda implements Function2 {
        final /* synthetic */ OplusVolumeRow $activeRow;
        final /* synthetic */ Function0 $onComplete;
        final /* synthetic */ boolean $sideNotify;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.volume.view.OplusVolumeDialogView$updateRowsH$1$1, reason: invalid class name and collision with other inner class name */
        final class C10081 extends SuspendLambda implements Function2 {
            final /* synthetic */ OplusVolumeRow $activeRow;
            final /* synthetic */ Function0 $onComplete;
            final /* synthetic */ boolean $sideNotify;
            int label;
            final /* synthetic */ OplusVolumeDialogView this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C10081(OplusVolumeDialogView oplusVolumeDialogView, OplusVolumeRow oplusVolumeRow, boolean z, Function0 function0, Continuation continuation) {
                super(2, continuation);
                this.this$0 = oplusVolumeDialogView;
                this.$activeRow = oplusVolumeRow;
                this.$sideNotify = z;
                this.$onComplete = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C10081(this.this$0, this.$activeRow, this.$sideNotify, this.$onComplete, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C10081) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                OplusVolumeDialogView.access$updateSystemRows(this.this$0, this.$activeRow);
                if (!this.this$0.getVolumeInteractor().mExpanded && this.$sideNotify && this.this$0.isSliderShowing() && !this.this$0.isDismissing()) {
                    OplusVolumeDialogView.access$requestSideStructuralUpdate(this.this$0);
                }
                Function0 function0 = this.$onComplete;
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23091(OplusVolumeRow oplusVolumeRow, boolean z, Function0 function0, Continuation continuation) {
            super(2, continuation);
            this.$activeRow = oplusVolumeRow;
            this.$sideNotify = z;
            this.$onComplete = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OplusVolumeDialogView.this.new C23091(this.$activeRow, this.$sideNotify, this.$onComplete, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C23091) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OplusVolumeDialogView.this.getVolumeInteractor().mAudioDataRepository.fetchStreamActiveState();
                MainCoroutineDispatcher main = Dispatchers.getMain();
                C10081 c10081 = new C10081(OplusVolumeDialogView.this, this.$activeRow, this.$sideNotify, this.$onComplete, null);
                this.label = 1;
                if (BuildersKt.withContext(main, c10081, this) == coroutine_suspended) {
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

    public static boolean $r8$lambda$1BFdyl26VaukWNmNIpFbwyq2h0E(OplusVolumeDialogView oplusVolumeDialogView) {
        VolumeListAdapter volumeListAdapter = oplusVolumeDialogView.volumeListAdapter;
        boolean z = false;
        if (volumeListAdapter != null && !volumeListAdapter.isSystemPanel) {
            z = true;
        }
        return !z;
    }

    public static VolumeDimensions $r8$lambda$3TLQ4uLzK5Lh9hj4X1udsgcbcCs(OplusVolumeDialogView oplusVolumeDialogView) {
        Resources resources;
        VolumeDimensions volumeDimensions = new VolumeDimensions(0.0f, 0.0f, 0.0f);
        Context context = oplusVolumeDialogView.newContext;
        if (context != null && (resources = context.getResources()) != null) {
            volumeDimensions.updateDimensions(resources);
        }
        return volumeDimensions;
    }

    /* renamed from: $r8$lambda$5hMb88bCr1D-Of6UnBJA7J1RGg0, reason: not valid java name */
    public static Context m10614$r8$lambda$5hMb88bCr1DOf6UnBJA7J1RGg0(OplusVolumeDialogView oplusVolumeDialogView) {
        Context context = oplusVolumeDialogView.newContext;
        return context == null ? oplusVolumeDialogView.context : context;
    }

    /* renamed from: $r8$lambda$L2HRpWTcJtSzCJWxnqoXEky-O_w, reason: not valid java name */
    public static Unit m10615$r8$lambda$L2HRpWTcJtSzCJWxnqoXEkyO_w(OplusVolumeDialogView oplusVolumeDialogView, float f) {
        oplusVolumeDialogView.volumeBgBlurRuntime.setPanelAmount(f, true);
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$MjwvRhSGBrtUQ7wTFUjcaHngFY0(OplusVolumeDialogView oplusVolumeDialogView, OplusVolumeDialogView$$ExternalSyntheticLambda11 oplusVolumeDialogView$$ExternalSyntheticLambda11) {
        if (oplusVolumeDialogView.volumeInteractor.mExpanded) {
            return Unit.INSTANCE;
        }
        VolumeListAdapter volumeListAdapter = oplusVolumeDialogView.volumeListAdapter;
        if (volumeListAdapter != null) {
            volumeListAdapter.submitSideListForEnter(oplusVolumeDialogView$$ExternalSyntheticLambda11);
        } else {
            oplusVolumeDialogView$$ExternalSyntheticLambda11.invoke();
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$Q9uElmLjozOXbSKGeE1lTqQyCLE(OplusVolumeDialogView oplusVolumeDialogView, OplusVolumeRow oplusVolumeRow, boolean z, OplusVolumeDialogView$$ExternalSyntheticLambda18 oplusVolumeDialogView$$ExternalSyntheticLambda18) {
        List<OplusVolumeRow> volumeRowList;
        oplusVolumeRow.getClass();
        VolumeListAdapter volumeListAdapter = oplusVolumeDialogView.volumeListAdapter;
        if (volumeListAdapter == null || volumeListAdapter.isSystemPanel) {
            if (volumeListAdapter == null || (volumeRowList = volumeListAdapter.getVolumeRowList()) == null) {
                volumeRowList = oplusVolumeDialogView.volumeInteractor.mRows;
            }
            for (OplusVolumeRow oplusVolumeRow2 : volumeRowList) {
                if (!z) {
                    oplusVolumeRow2.setShowInPanel(oplusVolumeDialogView.volumeInteractor.shouldBeVisibleH(oplusVolumeRow2, oplusVolumeRow, true));
                }
                if (oplusVolumeRow2.isShowInPanel && !oplusVolumeRow2.isMultiMediaVolume) {
                    oplusVolumeDialogView.convertRowLayout(oplusVolumeRow2, true);
                    View view = oplusVolumeRow2.getView();
                    if (view != null) {
                        view.setVisibility(0);
                    }
                    OplusVolumeDialogImpl oplusVolumeDialogImpl = oplusVolumeDialogView.volumeInteractor;
                    oplusVolumeDialogImpl.mIconAbility.updateVolumeRowH(oplusVolumeRow2, false, oplusVolumeDialogImpl.mState);
                }
            }
        }
        VolumeListAdapter volumeListAdapter2 = oplusVolumeDialogView.volumeListAdapter;
        if (volumeListAdapter2 != null) {
            VolumeListAdapter.Companion companion = VolumeListAdapter.Companion;
            volumeListAdapter2.switchToColdPanelExpand(null);
        }
        oplusVolumeDialogView$$ExternalSyntheticLambda18.invoke();
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$S5eHIL7jRIGIg4cNwIQbvDmHQYY(OplusVolumeDialogView oplusVolumeDialogView, boolean z, OplusVolumeRow oplusVolumeRow) {
        int color;
        oplusVolumeDialogView.hideBySingleButton(false);
        oplusVolumeDialogView.removeInsetsListener();
        oplusVolumeDialogView.resetSeekBarAndResetAnimateState(true);
        COUISnackBar cOUISnackBar = oplusVolumeDialogView.mSnackBar;
        if (cOUISnackBar != null) {
            cOUISnackBar.dismiss();
        }
        oplusVolumeDialogView.checkSettingButtonIsVisible(false);
        boolean zIsGaussianBlurDisable = VolumeBlurManager.INSTANCE.isGaussianBlurDisable(oplusVolumeDialogView.context);
        if (zIsGaussianBlurDisable && oplusVolumeDialogView.configChanged) {
            oplusVolumeDialogView.configChanged = false;
            boolean zIsNightMode = OplusDarkModeUtil.isNightMode(oplusVolumeDialogView.context);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                Log.d("SystemUi--Volume", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("nightModeChangeOnGaussianBlurDisable, currentNightMode: ", ", mIsDefaultVolumeTheme: ", "OplusVolumeDialogView-->", zIsNightMode, oplusVolumeDialogView.mIsDefaultVolumeTheme));
            }
            if (zIsNightMode) {
                ImageView imageView = oplusVolumeDialogView.mVolumePanelTitleIcon;
                if (imageView != null) {
                    imageView.setImageTintList(ColorStateList.valueOf(-1));
                }
                oplusVolumeDialogView.applySettingsButtonDrawable(-1);
                TextView textView = oplusVolumeDialogView.mVolumeSettingText;
                if (textView != null) {
                    textView.setTextColor(-1);
                }
                TextView textView2 = oplusVolumeDialogView.mVolumePanelTipsText;
                if (textView2 != null) {
                    textView2.setTextColor(-1);
                }
                TextView textView3 = oplusVolumeDialogView.mVolumePanelTitleText;
                if (textView3 != null) {
                    textView3.setTextColor(-1);
                }
                VolumeListAdapter volumeListAdapter = oplusVolumeDialogView.volumeListAdapter;
                if (volumeListAdapter != null) {
                    volumeListAdapter.textColor = -1;
                }
            } else {
                if (oplusVolumeDialogView.mIsDefaultVolumeTheme) {
                    ImageView imageView2 = oplusVolumeDialogView.mVolumePanelTitleIcon;
                    color = -16777216;
                    if (imageView2 != null) {
                        imageView2.setImageTintList(ColorStateList.valueOf(-16777216));
                    }
                    oplusVolumeDialogView.applySettingsButtonDrawable(-16777216);
                } else {
                    color = oplusVolumeDialogView.context.getColor(R.color.oplus_volume_plane_text_color);
                }
                TextView textView4 = oplusVolumeDialogView.mVolumeSettingText;
                if (textView4 != null) {
                    textView4.setTextColor(color);
                }
                TextView textView5 = oplusVolumeDialogView.mVolumePanelTipsText;
                if (textView5 != null) {
                    textView5.setTextColor(color);
                }
                TextView textView6 = oplusVolumeDialogView.mVolumePanelTitleText;
                if (textView6 != null) {
                    textView6.setTextColor(color);
                }
                VolumeListAdapter volumeListAdapter2 = oplusVolumeDialogView.volumeListAdapter;
                if (volumeListAdapter2 != null) {
                    volumeListAdapter2.textColor = color;
                }
            }
            oplusVolumeDialogView.refreshVolumeSpotLightType(true);
        } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            Log.d("SystemUi--Volume", "OplusVolumeDialogView-->".concat(IconProvider$$ExternalSyntheticOutline0.m("nightModeChangeOnGaussianBlurDisable , isGaussianBlurDisable: ", ", configChanged: ", " return", zIsGaussianBlurDisable, oplusVolumeDialogView.configChanged)));
        }
        oplusVolumeDialogView.volumeBgBlurRuntime.bindVisibleHosts();
        oplusVolumeDialogView.panelAccessoryAnimator.performExpandAnimations();
        if (!z) {
            oplusVolumeRow.getClass();
            updateRowsH$default(oplusVolumeDialogView, oplusVolumeRow, false, 6);
        }
        oplusVolumeDialogView.watchPanelExpandCompletion();
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$THfRvFTc8MIPEyJgbfvToJhFLgE(OplusVolumeDialogView oplusVolumeDialogView, RecyclerView recyclerView, Runnable runnable) {
        if (oplusVolumeDialogView.volumeInteractor.mExpanded) {
            return Unit.INSTANCE;
        }
        recyclerView.setAlpha(1.0f);
        OplusVolumeDialogView$startHideAnimWhenExpanded$2 oplusVolumeDialogView$startHideAnimWhenExpanded$2 = new OplusVolumeDialogView$startHideAnimWhenExpanded$2(4);
        oplusVolumeDialogView$startHideAnimWhenExpanded$2.this$0 = runnable;
        VarHandle.storeStoreFence();
        recyclerView.post(oplusVolumeDialogView$startHideAnimWhenExpanded$2);
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$eytxA2xZhMw2GH03BmZxoyRrjIE(OplusVolumeDialogView oplusVolumeDialogView, long j) {
        VolumePlatformBlurHostHelper volumePlatformBlurHostHelper = oplusVolumeDialogView.blurHostHelper;
        OplusVolumeDialogView$$ExternalSyntheticLambda11 oplusVolumeDialogView$$ExternalSyntheticLambda11 = new OplusVolumeDialogView$$ExternalSyntheticLambda11(1);
        oplusVolumeDialogView$$ExternalSyntheticLambda11.f$0 = oplusVolumeDialogView;
        oplusVolumeDialogView$$ExternalSyntheticLambda11.f$1 = j;
        VarHandle.storeStoreFence();
        volumePlatformBlurHostHelper.enterSideCaptureWhenSettled(oplusVolumeDialogView$$ExternalSyntheticLambda11);
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$oTI6j8mS1M_vQr6tsMrPGfqAnI0(OplusVolumeDialogView oplusVolumeDialogView, long j) {
        oplusVolumeDialogView.showOrHideAnimation(oplusVolumeDialogView.getSideAnimTranslationX(), true, -1, Long.valueOf(j));
        return Unit.INSTANCE;
    }

    public OplusVolumeDialogView(Context context, OplusVolumeDialogImpl oplusVolumeDialogImpl) {
        this.context = context;
        this.volumeInteractor = oplusVolumeDialogImpl;
        OplusVolumeDialogView$initODICaptionsH$1 oplusVolumeDialogView$initODICaptionsH$1 = new OplusVolumeDialogView$initODICaptionsH$1(3);
        oplusVolumeDialogView$initODICaptionsH$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.volumeBgBlurHost = oplusVolumeDialogView$initODICaptionsH$1;
        OplusVolumeDialogView$initODICaptionsH$1 oplusVolumeDialogView$initODICaptionsH$12 = new OplusVolumeDialogView$initODICaptionsH$1(1);
        oplusVolumeDialogView$initODICaptionsH$12.this$0 = this;
        VarHandle.storeStoreFence();
        VolumePlatformBlurSession volumePlatformBlurSession = new VolumePlatformBlurSession(context, oplusVolumeDialogView$initODICaptionsH$12);
        this.platformBlurSession = volumePlatformBlurSession;
        VolumePlatformBlurHostHelper volumePlatformBlurHostHelper = new VolumePlatformBlurHostHelper(oplusVolumeDialogView$initODICaptionsH$1, oplusVolumeDialogImpl.mVolumeThemeRepository);
        this.blurHostHelper = volumePlatformBlurHostHelper;
        VolumeBgBlurRuntime volumeBgBlurRuntime = new VolumeBgBlurRuntime(volumePlatformBlurSession, volumePlatformBlurHostHelper, oplusVolumeDialogView$initODICaptionsH$1);
        this.volumeBgBlurRuntime = volumeBgBlurRuntime;
        this.sideAccessoryBlurReadyListener = new OplusVolumeDialogView$sideAccessoryBlurReadyListener$1(1, volumeBgBlurRuntime, VolumeBgBlurRuntime.class, "bindAccessoryIfReady", "bindAccessoryIfReady(Lcom/oplus/systemui/volume/view/OplusVolumeSideAccessoryButton;)V", 0);
        OplusVolumeDialogView$$ExternalSyntheticLambda0 oplusVolumeDialogView$$ExternalSyntheticLambda0 = new OplusVolumeDialogView$$ExternalSyntheticLambda0(0);
        oplusVolumeDialogView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        OplusVolumeDialogView$$ExternalSyntheticLambda0 oplusVolumeDialogView$$ExternalSyntheticLambda02 = new OplusVolumeDialogView$$ExternalSyntheticLambda0(5);
        oplusVolumeDialogView$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        OplusVolumeDialogView$$ExternalSyntheticLambda0 oplusVolumeDialogView$$ExternalSyntheticLambda03 = new OplusVolumeDialogView$$ExternalSyntheticLambda0(7);
        oplusVolumeDialogView$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        OplusVolumeDialogView$$ExternalSyntheticLambda0 oplusVolumeDialogView$$ExternalSyntheticLambda04 = new OplusVolumeDialogView$$ExternalSyntheticLambda0(8);
        oplusVolumeDialogView$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        OplusVolumeDialogView$$ExternalSyntheticLambda0 oplusVolumeDialogView$$ExternalSyntheticLambda05 = new OplusVolumeDialogView$$ExternalSyntheticLambda0(9);
        oplusVolumeDialogView$$ExternalSyntheticLambda05.f$0 = this;
        VarHandle.storeStoreFence();
        OplusVolumePanelAccessoryAnimator oplusVolumePanelAccessoryAnimator = new OplusVolumePanelAccessoryAnimator(context, oplusVolumeDialogView$$ExternalSyntheticLambda0, oplusVolumeDialogView$$ExternalSyntheticLambda02, oplusVolumeDialogView$$ExternalSyntheticLambda03, oplusVolumeDialogView$$ExternalSyntheticLambda04, oplusVolumeDialogView$$ExternalSyntheticLambda05);
        OplusVolumeDialogView$$ExternalSyntheticLambda5 oplusVolumeDialogView$$ExternalSyntheticLambda5 = new OplusVolumeDialogView$$ExternalSyntheticLambda5();
        oplusVolumeDialogView$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        oplusVolumePanelAccessoryAnimator.setOnPanelBackgroundProgress(oplusVolumeDialogView$$ExternalSyntheticLambda5);
        this.panelAccessoryAnimator = oplusVolumePanelAccessoryAnimator;
        OplusVolumeDialogView$$ExternalSyntheticLambda0 oplusVolumeDialogView$$ExternalSyntheticLambda06 = new OplusVolumeDialogView$$ExternalSyntheticLambda0(10);
        oplusVolumeDialogView$$ExternalSyntheticLambda06.f$0 = this;
        VarHandle.storeStoreFence();
        this.panelExpandPrelude = new PanelExpandPreludeAnimator(oplusVolumeDialogView$$ExternalSyntheticLambda06);
        this.visibleSlideList = new ArrayList<>();
        this.visibleRowList = new ArrayList<>();
        this.configChanged = true;
        this.viewScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob(null).plus(Dispatchers.getDefault()));
        OplusVolumeDialogView$$ExternalSyntheticLambda0 oplusVolumeDialogView$$ExternalSyntheticLambda07 = new OplusVolumeDialogView$$ExternalSyntheticLambda0(11);
        oplusVolumeDialogView$$ExternalSyntheticLambda07.f$0 = this;
        VarHandle.storeStoreFence();
        this.volumeDimensions$delegate = LazyKt__LazyJVMKt.lazy(oplusVolumeDialogView$$ExternalSyntheticLambda07);
    }

    public static final void access$applyDialogSessionCleanup(OplusVolumeDialogView oplusVolumeDialogView) {
        int i = oplusVolumeDialogView.mGfxSceneId;
        int i2 = 0;
        if (i != 0) {
            OplusVolumeAnimationJankTrace.endScene(oplusVolumeDialogView.context, i);
            oplusVolumeDialogView.mGfxSceneId = 0;
        }
        OplusVolumeDialogImpl oplusVolumeDialogImpl = oplusVolumeDialogView.volumeInteractor;
        oplusVolumeDialogImpl.mIsIconClicked = false;
        oplusVolumeDialogImpl.mController.notifyVisible(false);
        oplusVolumeDialogView.volumeInteractor.mOplusVolumeController.setPanelExpandedSysUiFlag(false);
        VolumeListAdapter volumeListAdapter = oplusVolumeDialogView.volumeListAdapter;
        if (volumeListAdapter != null) {
            volumeListAdapter.startBackAim();
        }
        OplusVolumeDialogImpl oplusVolumeDialogImpl2 = oplusVolumeDialogView.volumeInteractor;
        OsenseResClient osenseResClient = oplusVolumeDialogImpl2.mOsenseResClient;
        if (osenseResClient != null) {
            osenseResClient.osenseClrSceneAction(oplusVolumeDialogImpl2.mRequest);
        }
        oplusVolumeDialogView.blurHostHelper.clearPanelBackgroundCache();
        oplusVolumeDialogView.blurHostHelper.clearBarBackgroundCache();
        oplusVolumeDialogView.volumeInteractor.setHasTopUi(false);
        oplusVolumeDialogView.volumeInteractor.resetRowTrackingState();
        OplusSysUiSchedMgr.Companion.getInstance().schedForVolumeDialog(false);
        EffectiveAnimationView effectiveAnimationView = oplusVolumeDialogView.mODICaptionsAnimation;
        if (effectiveAnimationView != null) {
            effectiveAnimationView.removeAllAnimatorListeners();
        }
        if (oplusVolumeDialogView.volumeInteractor.getExpandedState().booleanValue()) {
            ViewGroup viewGroup = oplusVolumeDialogView.mDialogView;
            if (viewGroup != null) {
                OplusVolumeFrameRateUtilKt.resetFrameRate(viewGroup, 20502);
            }
        } else {
            ViewGroup viewGroup2 = oplusVolumeDialogView.mVerticalRowIconParent;
            if (viewGroup2 != null) {
                OplusVolumeFrameRateUtilKt.resetFrameRate(viewGroup2, 20501);
            }
        }
        OplusVolumeRow activeRow = oplusVolumeDialogView.volumeInteractor.getActiveRow();
        ObjectAnimator anim = activeRow != null ? activeRow.getAnim() : null;
        if (anim != null) {
            anim.removeAllListeners();
        }
        VolumeListAdapter volumeListAdapter2 = oplusVolumeDialogView.volumeListAdapter;
        if (volumeListAdapter2 != null) {
            volumeListAdapter2.resumeItemAnimatorAfterSideEnterBind();
            volumeListAdapter2.prepareSideDataSource();
            VolumeListAdapter$switchToDataSourceSide$1 volumeListAdapter$switchToDataSourceSide$1 = new VolumeListAdapter$switchToDataSourceSide$1(i2);
            volumeListAdapter$switchToDataSourceSide$1.this$0 = volumeListAdapter2;
            VarHandle.storeStoreFence();
            SystemUIThreadUtil.runOnUiThread(volumeListAdapter$switchToDataSourceSide$1);
        }
    }

    public static final void access$cutRecyclerViewBlankArea(OplusVolumeDialogView oplusVolumeDialogView, RecyclerView recyclerView, Region region) {
        Rect rect = new Rect();
        recyclerView.getGlobalVisibleRect(rect);
        Region region2 = new Region();
        int childCount = recyclerView.getChildCount();
        if (childCount > 1) {
            for (int i = 0; i < childCount; i++) {
                View childAt = recyclerView.getChildAt(i);
                Rect rect2 = new Rect();
                childAt.getGlobalVisibleRect(rect2);
                region2.op(rect2, Region.Op.UNION);
            }
        } else {
            Rect rect3 = new Rect();
            Rect rect4 = new Rect();
            View childAt2 = recyclerView.getChildAt(0);
            FrameLayout frameLayout = childAt2 != null ? (FrameLayout) childAt2.findViewById(R.id.row_slider_frame) : null;
            if (frameLayout != null) {
                frameLayout.getGlobalVisibleRect(rect3);
                region2.op(rect3, Region.Op.UNION);
            }
            OplusVolumeSideAccessoryButton oplusVolumeSideAccessoryButton = oplusVolumeDialogView.mMoreRowStreamLl;
            if (oplusVolumeSideAccessoryButton != null) {
                oplusVolumeSideAccessoryButton.getGlobalVisibleRect(rect4);
            }
            region2.op(rect4, Region.Op.UNION);
        }
        Region region3 = new Region(rect);
        Region.Op op = Region.Op.DIFFERENCE;
        region3.op(region2, op);
        region.op(region3, op);
    }

    public static final View access$findVolumeSliderAtPosition(OplusVolumeDialogView oplusVolumeDialogView, int i, int i2) {
        RecyclerView recyclerView = oplusVolumeDialogView.mVolumeRecyclerview;
        if (recyclerView == null) {
            return null;
        }
        int childCount = recyclerView.getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                return null;
            }
            View viewFindViewById = recyclerView.getChildAt(childCount).findViewById(R.id.row_slider);
            if (viewFindViewById != null && VolumeLayoutUtil.containsPanelAccessibilityBounds(viewFindViewById, i, i2)) {
                return viewFindViewById;
            }
        }
    }

    public static final View access$findVolumeTextAtPosition(OplusVolumeDialogView oplusVolumeDialogView, int i, int i2) {
        RecyclerView recyclerView = oplusVolumeDialogView.mVolumeRecyclerview;
        if (recyclerView == null) {
            return null;
        }
        int childCount = recyclerView.getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                return null;
            }
            View viewFindViewById = recyclerView.getChildAt(childCount).findViewById(R.id.volume_text);
            if (viewFindViewById != null && VolumeLayoutUtil.containsPanelAccessibilityBounds(viewFindViewById, i, i2)) {
                return viewFindViewById;
            }
        }
    }

    public static final void access$refreshVolumeBlurLight(OplusVolumeDialogView oplusVolumeDialogView) {
        ArrayList<OplusVolumeRow> volumeRowList;
        VolumeListAdapter volumeListAdapter = oplusVolumeDialogView.volumeListAdapter;
        if (volumeListAdapter != null && (volumeRowList = volumeListAdapter.getVolumeRowList()) != null) {
            int size = volumeRowList.size();
            int i = 0;
            while (i < size) {
                OplusVolumeRow oplusVolumeRow = volumeRowList.get(i);
                i++;
                OplusVolumeSeekBar slider = oplusVolumeRow.getSlider();
                if (slider != null) {
                    slider.mMaterialHost.refreshPlatformLightForGateChange();
                }
            }
        }
        OplusVolumeSettingsButton oplusVolumeSettingsButton = oplusVolumeDialogView.mSettingsButton;
        if (oplusVolumeSettingsButton != null) {
            oplusVolumeSettingsButton.refreshBlurLightEnableState(oplusVolumeDialogView.mIsDefaultVolumeTheme);
        }
        oplusVolumeDialogView.refreshSideAccessoryBlurLight();
    }

    public static final void access$refreshVolumeSpotLight(OplusVolumeDialogView oplusVolumeDialogView) {
        ArrayList<OplusVolumeRow> volumeRowList;
        int i = 0;
        oplusVolumeDialogView.refreshVolumeSpotLightType(false);
        VolumeListAdapter volumeListAdapter = oplusVolumeDialogView.volumeListAdapter;
        if (volumeListAdapter != null && (volumeRowList = volumeListAdapter.getVolumeRowList()) != null) {
            int size = volumeRowList.size();
            while (i < size) {
                OplusVolumeRow oplusVolumeRow = volumeRowList.get(i);
                i++;
                OplusVolumeSeekBar slider = oplusVolumeRow.getSlider();
                if (slider != null) {
                    slider.refreshSpotLightEnableState();
                }
            }
        }
        OplusVolumeSettingsButton oplusVolumeSettingsButton = oplusVolumeDialogView.mSettingsButton;
        if (oplusVolumeSettingsButton != null) {
            oplusVolumeSettingsButton.isDefaultVolumeTheme = oplusVolumeDialogView.mIsDefaultVolumeTheme;
            oplusVolumeSettingsButton.applySpotLightPolicy();
        }
        oplusVolumeDialogView.refreshSideAccessorySpotLight();
    }

    public static final void access$requestSideStructuralUpdate(OplusVolumeDialogView oplusVolumeDialogView) {
        if (oplusVolumeDialogView.volumeInteractor.mExpanded) {
            return;
        }
        VolumeListAdapter volumeListAdapter = oplusVolumeDialogView.volumeListAdapter;
        if (volumeListAdapter != null) {
            volumeListAdapter.filterSideList();
        }
        VolumeListAdapter volumeListAdapter2 = oplusVolumeDialogView.volumeListAdapter;
        if (volumeListAdapter2 == null || !volumeListAdapter2.needsSideStructuralSubmit()) {
            return;
        }
        if (oplusVolumeDialogView.sideShowSession.shouldDeferStructuralSubmit() || oplusVolumeDialogView.shouldBlockSideStructuralForAnim()) {
            oplusVolumeDialogView.sideShowSession.enqueueStructuralUpdate();
            return;
        }
        VolumeListAdapter volumeListAdapter3 = oplusVolumeDialogView.volumeListAdapter;
        if (volumeListAdapter3 != null) {
            OplusVolumeDialogView$$ExternalSyntheticLambda0 oplusVolumeDialogView$$ExternalSyntheticLambda0 = new OplusVolumeDialogView$$ExternalSyntheticLambda0(2);
            oplusVolumeDialogView$$ExternalSyntheticLambda0.f$0 = oplusVolumeDialogView;
            VarHandle.storeStoreFence();
            volumeListAdapter3.flushPendingSideList(oplusVolumeDialogView$$ExternalSyntheticLambda0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean access$tryDispatchPortraitPanelSliderTouch(com.oplus.systemui.volume.view.OplusVolumeDialogView r11, android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.volume.view.OplusVolumeDialogView.access$tryDispatchPortraitPanelSliderTouch(com.oplus.systemui.volume.view.OplusVolumeDialogView, android.view.MotionEvent):boolean");
    }

    public static final void access$updateSystemRows(OplusVolumeDialogView oplusVolumeDialogView, OplusVolumeRow oplusVolumeRow) {
        Iterator it;
        VolumeDialogController.StreamState ss;
        ObjectAnimator anim;
        Iterator it2 = oplusVolumeDialogView.volumeInteractor.mRows.iterator();
        while (it2.hasNext()) {
            OplusVolumeRow oplusVolumeRow2 = (OplusVolumeRow) it2.next();
            boolean zAreEqual = Intrinsics.areEqual(oplusVolumeRow2, oplusVolumeRow);
            OplusVolumeDialogImpl oplusVolumeDialogImpl = oplusVolumeDialogView.volumeInteractor;
            boolean zShouldBeVisibleH = oplusVolumeDialogImpl.shouldBeVisibleH(oplusVolumeRow2, oplusVolumeRow, oplusVolumeDialogImpl.mExpanded);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                int size = ((ArrayList) oplusVolumeDialogView.volumeInteractor.mRows).size();
                int stream = oplusVolumeRow2.getStream();
                boolean z = !oplusVolumeRow2.isVerticalLayout;
                boolean z2 = !oplusVolumeRow2.isMultiMediaVolume;
                View view = oplusVolumeRow2.getView();
                Boolean boolValueOf = view != null ? Boolean.valueOf(view.isShown()) : null;
                it = it2;
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("mRows size:", size, stream, " ,row stream=", " ,shouldBeVisible=");
                KeyguardLogger$$ExternalSyntheticOutline0.m(" ,!row.isVerticalLayout=", " ,!row.isMultiMediaVolume=", sbM, zShouldBeVisibleH, z);
                sbM.append(z2);
                sbM.append(" ,row.view.isShown()=");
                sbM.append(boolValueOf);
                Log.d("SystemUi--Volume", "OplusVolumeDialogView-->".concat(sbM.toString()));
            } else {
                it = it2;
            }
            oplusVolumeRow2.setShowInSide(oplusVolumeDialogView.volumeInteractor.shouldBeVisibleH(oplusVolumeRow2, oplusVolumeRow, false));
            oplusVolumeRow2.setShowInPanel(oplusVolumeDialogView.volumeInteractor.shouldBeVisibleH(oplusVolumeRow2, oplusVolumeRow, true));
            if (oplusVolumeDialogView.volumeInteractor.mExpanded) {
                if (!oplusVolumeRow2.isVerticalLayout && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                    OplusLockIconView$$ExternalSyntheticOutline0.m("updateRowsH shouldBeVisible:", "OplusVolumeDialogView-->", "SystemUi--Volume", zShouldBeVisibleH);
                }
            } else if (zShouldBeVisibleH && !oplusVolumeRow2.isVerticalLayout && !oplusVolumeRow2.isMultiMediaVolume) {
                oplusVolumeDialogView.convertRowLayout(oplusVolumeRow2, false);
                OplusVolumeSeekBar slider = oplusVolumeRow2.getSlider();
                if (slider != null) {
                    slider.mMaterialHost.syncElevationAndOutline();
                    if (!oplusVolumeDialogView.isDismissing() && oplusVolumeDialogView.isSliderShowing()) {
                        oplusVolumeDialogView.volumeBgBlurRuntime.bindAttachedSeekBar(slider);
                        boolean z3 = Math.abs(slider.getTranslationX()) > 1.0f;
                        VolumeDialogController.StreamState ss2 = oplusVolumeRow2.getSs();
                        boolean z4 = ss2 != null && OplusVolumeRow.Companion.getImpliedLevel(slider, slider.getProgress()) == ss2.level;
                        if (!oplusVolumeRow2.getTracking() && ((oplusVolumeRow2.getAnim() == null || (anim = oplusVolumeRow2.getAnim()) == null || !anim.isRunning()) && !z3 && !z4 && (ss = oplusVolumeRow2.getSs()) != null)) {
                            int i = ss.muted ? 0 : ss.level * 100;
                            if (slider.getProgress() != i) {
                                slider.setProgress(i);
                            }
                        }
                    }
                }
            }
            View view2 = oplusVolumeRow2.getView();
            if (view2 != null && view2.isShown()) {
                oplusVolumeDialogView.volumeInteractor.getClass();
                if (zAreEqual) {
                    oplusVolumeRow2.getSlider().requestFocus();
                }
            }
            it2 = it;
        }
    }

    public static boolean dispatchTouchFromRecyclerToDescendant(RecyclerView recyclerView, View view, MotionEvent motionEvent, float f, float f2) {
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.setLocation(f, f2);
        ArrayList arrayList = new ArrayList();
        View view2 = view;
        while (view2 != null && view2 != recyclerView) {
            arrayList.add(0, view2);
            Object parent = view2.getParent();
            view2 = parent instanceof View ? (View) parent : null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            View view3 = (View) obj;
            ViewParent parent2 = view3.getParent();
            if ((parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null) == null) {
                motionEventObtain.recycle();
                return false;
            }
            motionEventObtain.offsetLocation(r3.getScrollX() - view3.getLeft(), r3.getScrollY() - view3.getTop());
            if (!view3.hasIdentityMatrix()) {
                Matrix matrix = new Matrix(view3.getMatrix());
                Matrix matrix2 = new Matrix();
                if (!matrix.invert(matrix2)) {
                    motionEventObtain.recycle();
                    return false;
                }
                motionEventObtain.transform(matrix2);
            }
        }
        boolean zDispatchTouchEvent = view.dispatchTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
        return zDispatchTouchEvent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getCornerRadius() {
        return getVolumeDimensions().getCornerRadius();
    }

    private final float getIconHalfDelta() {
        return getVolumeDimensions().getButtonHeight() / 2.0f;
    }

    public static final float getSScale() {
        return Companion.getSScale();
    }

    private final ViewTreeObserver.OnComputeInternalInsetsListener getSeekbarInternalInsetsListener() {
        ViewTreeObserverOnComputeInternalInsetsListenerC23051 viewTreeObserverOnComputeInternalInsetsListenerC23051 = new ViewTreeObserverOnComputeInternalInsetsListenerC23051();
        viewTreeObserverOnComputeInternalInsetsListenerC23051.this$0 = this;
        VarHandle.storeStoreFence();
        return viewTreeObserverOnComputeInternalInsetsListenerC23051;
    }

    private final float getSideAnimTranslationX() {
        List<Object> currentList;
        int size;
        VolumeListAdapter volumeListAdapter = this.volumeListAdapter;
        int i = 1;
        if (volumeListAdapter != null && (currentList = volumeListAdapter.getCurrentList()) != null && (size = currentList.size()) > 1) {
            i = size;
        }
        FeatureOption.INSTANCE.getClass();
        boolean zIsOplusVolumeKeyInRight = FeatureOption.isOplusVolumeKeyInRight();
        Context context = this.newContext;
        return zIsOplusVolumeKeyInRight ? VolumeLayoutUtil.dp2Px(i * 56.0f, context) + this.marginLeft : (-VolumeLayoutUtil.dp2Px(i * 56.0f, context)) - this.marginLeft;
    }

    private final Context getUpdateNewContext() {
        Context context = this.newContext;
        return context == null ? this.context : context;
    }

    private final VolumeDimensions getVolumeDimensions() {
        return (VolumeDimensions) this.volumeDimensions$delegate.getValue();
    }

    public static final void setSScale(float f) {
        Companion.setSScale(f);
    }

    private final void setViewsAlpha(float f) {
        OplusVolumeSideAccessoryButton oplusVolumeSideAccessoryButton = this.mMoreRowStreamLl;
        if (oplusVolumeSideAccessoryButton != null) {
            oplusVolumeSideAccessoryButton.setAlpha(f);
        }
        OplusVolumeSideAccessoryButton oplusVolumeSideAccessoryButton2 = this.mAppVolumeAdjustFl;
        if (oplusVolumeSideAccessoryButton2 != null) {
            oplusVolumeSideAccessoryButton2.setAlpha(f);
        }
    }

    public static /* synthetic */ void updateRowsH$default(OplusVolumeDialogView oplusVolumeDialogView, OplusVolumeRow oplusVolumeRow, boolean z, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        oplusVolumeDialogView.updateRowsH(oplusVolumeRow, z, null);
    }

    public final void adaptThemeDrawable(View view, View view2, View view3) throws Resources.NotFoundException {
        boolean z = false;
        this.iconParentButtonSizeChanged = false;
        this.isSeekbarBgReplaced = false;
        if (this.volumeInteractor.mVolumeThemeRepository.isDefaultTheme()) {
            return;
        }
        if (!this.volumeInteractor.mVolumeThemeRepository.isOS17AccessoryButtonBgReplaced) {
            this.iconParentButtonSizeChanged = true;
            int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.volume_vertical_seek_bar_height);
            VolumeLayoutUtil.setHeight(view, dimensionPixelSize);
            VolumeLayoutUtil.setHeight(view2, dimensionPixelSize);
            VolumeLayoutUtil.setHeight(view3, dimensionPixelSize);
        }
        Drawable drawable = this.context.getDrawable(R.drawable.systemui_icon_volume_seekbar_bg);
        if (drawable != null && !(drawable instanceof GradientDrawable)) {
            z = true;
        }
        this.isSeekbarBgReplaced = z;
    }

    public final void addInsetsListener(ViewTreeObserver.OnComputeInternalInsetsListener onComputeInternalInsetsListener) {
        ViewTreeObserver viewTreeObserver;
        removeInsetsListener();
        ViewGroup viewGroup = this.mDialogView;
        if (viewGroup != null && (viewTreeObserver = viewGroup.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnComputeInternalInsetsListener(onComputeInternalInsetsListener);
        }
        this.mOnComputeInternalInsetsListener = onComputeInternalInsetsListener;
    }

    public final void addSingleAppVolumeButtonController(FrameLayout frameLayout) {
        if (this.singleAppVolumeButtonContainer != null) {
            return;
        }
        ViewParent parent = frameLayout.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(frameLayout);
        }
        ViewGroup viewGroup2 = this.mDialogView;
        if (viewGroup2 != null) {
            viewGroup2.addView(frameLayout);
            this.singleAppVolumeButtonContainer = frameLayout;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                Log.d("SystemUi--Volume", "OplusVolumeDialogView-->SingleAppVolumeButton container dynamically added to mDialogView");
            }
        }
    }

    public final void applyAppPanelExpandWindowFlags() {
        BuildersKt.launch$default(this.viewScope, null, null, new AnonymousClass1(null), 3);
    }

    public final void applyPanelLeaveCleanup() {
        endGfxSceneIfActive(this.newContext, 302);
        ViewGroup viewGroup = this.mDialogView;
        if (viewGroup != null) {
            OplusVolumeFrameRateUtilKt.endFrameRateElevate(viewGroup, 20502);
        }
        this.volumeInteractor.mOplusVolumeController.setPanelExpandedSysUiFlag(false);
        this.panelTransitionSession.reset();
        this.volumeInteractor.resetRowTrackingState();
        OplusVolumeDialogImpl oplusVolumeDialogImpl = this.volumeInteractor;
        OsenseResClient osenseResClient = oplusVolumeDialogImpl.mOsenseResClient;
        if (osenseResClient != null) {
            osenseResClient.osenseClrSceneAction(oplusVolumeDialogImpl.mRequest);
        }
        this.panelAccessoryAnimator.prepareTitleForCollapsedState();
        OplusVolumeSettingsButton oplusVolumeSettingsButton = this.mSettingsButton;
        if (oplusVolumeSettingsButton != null) {
            oplusVolumeSettingsButton.setVisibility(8);
        }
        TextView textView = this.mVolumeSettingText;
        if (textView != null) {
            textView.setVisibility(8);
        }
        setViewsAlpha(1.0f);
        ImageButton imageButton = this.mMoreStreamsButton;
        if (imageButton != null) {
            imageButton.setImageAlpha(255);
        }
        Window window = this.mWindow;
        if (window != null) {
            window.clearFlags(131072);
            window.addFlags(8);
        }
    }

    public final void applySettingsButtonDrawable(int i) {
        OplusVolumeSettingsButton oplusVolumeSettingsButton = this.mSettingsButton;
        if (oplusVolumeSettingsButton == null) {
            return;
        }
        if (this.mIsDefaultVolumeTheme) {
            Drawable drawableCreate = OplusVolumeSettingsButtonDrawableHelper.create(oplusVolumeSettingsButton.getContext(), i);
            if (drawableCreate == null) {
                return;
            }
            oplusVolumeSettingsButton.setImageDrawable(drawableCreate);
            oplusVolumeSettingsButton.refreshIconTintForPlatformBlur();
        }
        oplusVolumeSettingsButton.refreshBlurLightEnableState(this.mIsDefaultVolumeTheme);
        oplusVolumeSettingsButton.isDefaultVolumeTheme = this.mIsDefaultVolumeTheme;
        oplusVolumeSettingsButton.applySpotLightPolicy();
        refreshSideAccessoryBlurLight();
        refreshSideAccessorySpotLight();
    }

    public final void beforeShowSingleAppVolumeButton(ViewTreeObserver.OnComputeInternalInsetsListener onComputeInternalInsetsListener) {
        this.volumeInteractor.mMultiMediaRepository.updateRowsHMultiMediaRows();
        this.volumeBgBlurRuntime.onVolumeDialogDismiss(false);
        hideBySingleButton(true);
        ViewGroup viewGroup = this.mVerticalRowIconParent;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        RecyclerView recyclerView = this.mVolumeRecyclerview;
        if (recyclerView != null) {
            recyclerView.setVisibility(4);
        }
        if (onComputeInternalInsetsListener != null) {
            addInsetsListener(onComputeInternalInsetsListener);
        }
    }

    public final void beginGfxScene(Context context, int i) {
        int i2 = this.mGfxSceneId;
        if (i2 != 0) {
            OplusVolumeAnimationJankTrace.endScene(context, i2);
        }
        OplusVolumeAnimationJankTrace.beginScene(context, i);
        this.mGfxSceneId = i;
    }

    public final void cancelBtnAnim() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorAnimate3;
        OplusVolumeSideAccessoryButton oplusVolumeSideAccessoryButton = this.mMoreRowStreamLl;
        if (oplusVolumeSideAccessoryButton != null && (viewPropertyAnimatorAnimate3 = oplusVolumeSideAccessoryButton.animate()) != null) {
            viewPropertyAnimatorAnimate3.cancel();
        }
        OplusVolumeSideAccessoryButton oplusVolumeSideAccessoryButton2 = this.mAppVolumeAdjustFl;
        if (oplusVolumeSideAccessoryButton2 != null && (viewPropertyAnimatorAnimate2 = oplusVolumeSideAccessoryButton2.animate()) != null) {
            viewPropertyAnimatorAnimate2.cancel();
        }
        OplusVolumeSideAccessoryButton oplusVolumeSideAccessoryButton3 = this.mODICaptionsView;
        if (oplusVolumeSideAccessoryButton3 == null || (viewPropertyAnimatorAnimate = oplusVolumeSideAccessoryButton3.animate()) == null) {
            return;
        }
        viewPropertyAnimatorAnimate.cancel();
    }

    public final void cancelDismissAnimationsForFallback() {
        RecyclerView.ItemAnimator itemAnimator;
        ArrayList<OplusVolumeRow> sideShowList;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        cancelPanelAccessoryHideAnimations();
        this.panelExpandPrelude.cancelRunningAnimationOnly();
        VolumeListAdapter volumeListAdapter = this.volumeListAdapter;
        if (volumeListAdapter != null && (sideShowList = volumeListAdapter.getSideShowList()) != null) {
            int size = sideShowList.size();
            int i = 0;
            while (i < size) {
                OplusVolumeRow oplusVolumeRow = sideShowList.get(i);
                i++;
                View view = oplusVolumeRow.getView();
                if (view != null && (viewPropertyAnimatorAnimate = view.animate()) != null) {
                    viewPropertyAnimatorAnimate.cancel();
                }
            }
        }
        RecyclerView recyclerView = this.mVolumeRecyclerview;
        if (recyclerView == null || (itemAnimator = recyclerView.getItemAnimator()) == null) {
            return;
        }
        itemAnimator.endAnimations();
    }

    public final void cancelDismissFallback() {
        Job job = this.dismissFallbackJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.dismissFallbackJob = null;
    }

    public final void cancelPanelAccessoryHideAnimations() {
        ViewGroup viewGroup;
        Runnable runnable = this.panelHideEndRunnable;
        if (runnable != null && (viewGroup = this.mDialogView) != null) {
            viewGroup.removeCallbacks(runnable);
        }
        this.panelHideEndRunnable = null;
        OplusVolumePanelAccessoryAnimator oplusVolumePanelAccessoryAnimator = this.panelAccessoryAnimator;
        oplusVolumePanelAccessoryAnimator.accessoryFadeGeneration++;
        Iterator it = oplusVolumePanelAccessoryAnimator.dismissAccessoryViews().iterator();
        while (it.hasNext()) {
            ((View) it.next()).animate().cancel();
        }
    }

    public final void cancelPendingTerminalHide(boolean z) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        View view;
        this.terminalHideGeneration++;
        Runnable runnable = this.pendingTerminalHide;
        if (runnable != null && (view = this.pendingTerminalHideRoot) != null) {
            view.removeCallbacks(runnable);
        }
        this.pendingTerminalHide = null;
        this.pendingTerminalHideRoot = null;
        if (!z || (viewGroup = this.mDialogView) == null || viewGroup.getVisibility() != 4 || (viewGroup2 = this.mDialogView) == null) {
            return;
        }
        viewGroup2.setVisibility(0);
    }

    public final void checkODICaptionsTooltip(boolean z) {
        OplusVolumeDialogImpl oplusVolumeDialogImpl = this.volumeInteractor;
        if (oplusVolumeDialogImpl.mHasSeenODICaptionsTooltip || z || this.mODICaptionsTooltipViewStub == null) {
            return;
        }
        oplusVolumeDialogImpl.mController.getCaptionsComponentState(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void checkSettingButtonIsVisible(boolean r4) {
        /*
            r3 = this;
            com.oplus.systemui.volume.view.OplusVolumeSettingsButton r0 = r3.mSettingsButton
            if (r0 == 0) goto L4e
            android.content.Context r1 = r3.context
            java.lang.String r2 = "activity"
            java.lang.Object r1 = r1.getSystemService(r2)
            android.app.ActivityManager r1 = (android.app.ActivityManager) r1
            com.oplus.systemui.volume.OplusVolumeDialogImpl r2 = r3.volumeInteractor
            com.android.systemui.statusbar.policy.DeviceProvisionedController r2 = r2.mDeviceProvisionedController
            com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl r2 = (com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl) r2
            boolean r2 = r2.isCurrentUserSetup()
            if (r2 == 0) goto L36
            int r1 = r1.getLockTaskModeState()
            if (r1 != 0) goto L36
            com.oplus.systemui.qs.pipeline.data.repository.SuperPowerSaveRepositoryImpl$Companion r1 = com.oplus.systemui.qs.pipeline.data.repository.SuperPowerSaveRepositoryImpl.Companion
            r1.getClass()
            boolean r1 = com.oplus.systemui.qs.pipeline.data.repository.SuperPowerSaveRepositoryImpl.Companion.isSuperPowerSaveModel()
            if (r1 != 0) goto L36
            com.oplus.systemui.volume.VolumeListAdapter r1 = r3.volumeListAdapter
            if (r1 == 0) goto L36
            boolean r1 = r1.isSystemPanel
            r2 = 1
            if (r1 != r2) goto L36
            r1 = 0
            goto L37
        L36:
            r1 = 4
        L37:
            int r2 = r0.getVisibility()
            if (r1 == r2) goto L4e
            r0.setVisibility(r1)
            android.widget.TextView r0 = r3.mVolumeSettingText
            if (r0 == 0) goto L47
            r0.setVisibility(r1)
        L47:
            if (r4 == 0) goto L4e
            com.oplus.systemui.volume.utils.material.VolumeBgBlurRuntime r3 = r3.volumeBgBlurRuntime
            r3.bindVisibleHosts()
        L4e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.volume.view.OplusVolumeDialogView.checkSettingButtonIsVisible(boolean):void");
    }

    public final boolean convertRowLayout(OplusVolumeRow oplusVolumeRow, boolean z) {
        if (oplusVolumeRow == null) {
            LogUtil.w$default(LogUtil.TAG_VOLUME, TAG, "row is null", null, 8);
            return false;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            Log.d("SystemUi--Volume", KeyguardVFXController$$ExternalSyntheticOutline0.m("convertRowLayout horizontal: ", oplusVolumeRow.getStream(), ", row.stream: ", "OplusVolumeDialogView-->", z));
        }
        if (z) {
            oplusVolumeRow.setVerticalLayout(false);
            FlavorOneFeatureOption.INSTANCE.getClass();
            if (VolumeFeatureOption.INSTANCE.getSFlavorOneMultiMediaDevice() && oplusVolumeRow.isMultiMediaVolume) {
                boolean z2 = ListPopupWindow$$ExternalSyntheticOutline0.m(this.context) == 1;
                TextView nameText = oplusVolumeRow.getNameText();
                if (nameText != null) {
                    nameText.setTextDirection(z2 ? 4 : 5);
                }
            }
        } else if (!oplusVolumeRow.isMultiMediaVolume) {
            oplusVolumeRow.setVerticalLayout(true);
        }
        VolumeFeatureOption.INSTANCE.getClass();
        if (VolumeFeatureOption.isOplusSuperVolume()) {
            this.volumeInteractor.mSuperVolumeRepository.showSuperVolume(oplusVolumeRow.isSuperVolume, oplusVolumeRow);
        }
        return true;
    }

    public final void dismissH(int i) {
        OplusVolumeDialogView oplusVolumeDialogView;
        int i2;
        ArrayList<OplusVolumeRow> panelShowList;
        int size;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        cancelPendingTerminalHide(false);
        String caller = Debug.getCaller();
        boolean z = this.volumeInteractor.mExpanded;
        boolean zIsDismissing = isDismissing();
        boolean zIsSliderShowing = isSliderShowing();
        CustomDialog customDialog = this.volumeDialog;
        Boolean boolValueOf = customDialog != null ? Boolean.valueOf(customDialog.isShowing()) : null;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(i, "mDialog.dismiss() reason: ", ",from: ", caller, ",mExpanded = ");
        KeyguardLogger$$ExternalSyntheticOutline0.m(",mDismissing = ", ",isSliderShowing = ", sbM, z, zIsDismissing);
        sbM.append(zIsSliderShowing);
        sbM.append(",volumeDialog.isShowing: ");
        sbM.append(boolValueOf);
        LogUtil.i$default(LogUtil.TAG_VOLUME, TAG, sbM.toString(), null, 8);
        CustomDialog customDialog2 = this.volumeDialog;
        int i3 = 1;
        if (customDialog2 != null) {
            COUISnackBar cOUISnackBar = this.mSnackBar;
            if (cOUISnackBar != null) {
                cOUISnackBar.dismiss(!customDialog2.isShowing());
            }
            if (!customDialog2.isShowing()) {
                cancelDismissFallback();
                return;
            } else if (isDismissing() && i != 4) {
                return;
            }
        }
        ViewGroup viewGroup = this.mDialogView;
        if (viewGroup != null && (viewPropertyAnimatorAnimate = viewGroup.animate()) != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
        checkODICaptionsTooltip(true);
        if (i == 4) {
            cancelDismissAnimationsForFallback();
            if (isSliderShowing()) {
                setSliderState(SliderState.DISMISSING);
            }
            doAfterHide(i, this.volumeInteractor.mExpanded);
            return;
        }
        if (!isSliderShowing()) {
            cancelDismissFallback();
            resetSliderState();
            this.volumeBgBlurRuntime.onVolumeDialogDismiss(false);
            CustomDialog customDialog3 = this.volumeDialog;
            if (customDialog3 != null) {
                customDialog3.dismiss();
                return;
            }
            return;
        }
        setSliderState(SliderState.DISMISSING);
        CustomDialog customDialog4 = this.volumeDialog;
        if (customDialog4 != null && customDialog4.isShowing() && isSliderShowing()) {
            cancelDismissFallback();
            VolumeListAdapter volumeListAdapter = this.volumeListAdapter;
            if (volumeListAdapter != null && (panelShowList = volumeListAdapter.getPanelShowList()) != null && (size = panelShowList.size()) >= 1) {
                i3 = size;
            }
            oplusVolumeDialogView = this;
            i2 = i;
            oplusVolumeDialogView.dismissFallbackJob = BuildersKt.launch$default(this.viewScope, null, null, new OplusVolumeDialogView$scheduleDismissFallback$1(OplusVolumePanelTiming.resolveDismissFallbackTimeoutMs(this.context, i3, Math.max(AnimationScaleSettingsObserver.Companion.getInstance().getAnimationScale(), 1.0f)), oplusVolumeDialogView, i2, null), 3);
        } else {
            oplusVolumeDialogView = this;
            i2 = i;
            oplusVolumeDialogView.cancelDismissFallback();
        }
        if (oplusVolumeDialogView.mVolumeRecyclerview != null) {
            oplusVolumeDialogView.showOrHideAnimation(oplusVolumeDialogView.getSideAnimTranslationX(), false, i2, null);
        } else {
            oplusVolumeDialogView.doAfterHide(i2, oplusVolumeDialogView.volumeInteractor.mExpanded);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v22, types: [T, com.oplus.systemui.volume.view.OplusVolumeDialogView$scheduleTerminalHide$2, java.lang.Object, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r4v3, types: [T, com.oplus.systemui.volume.view.OplusVolumeDialogView$scheduleTerminalHide$1, java.lang.Object] */
    public final void doAfterHide(int i, boolean z) {
        CustomDialog customDialog;
        ViewGroup viewGroup;
        cancelDismissFallback();
        if (this.sliderState == SliderState.SHOWING) {
            LogUtil.i$default(LogUtil.TAG_VOLUME, TAG, "doAfterHide skip: already SHOWING (side reshow race)", null, 8);
            return;
        }
        this.mIsDialogAnimRunning = false;
        this.mIsRowParentAnimRunning = false;
        this.volumeInteractor.mIsMultiRowShowing = false;
        resetSeekBar();
        updateRowsH$default(this, this.volumeInteractor.getActiveRow(), false, 6);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            Log.d("SystemUi--Volume", "OplusVolumeDialogView-->dismissH: onAnimationEnd");
        }
        FlavorOneFeatureOption.INSTANCE.getClass();
        int i2 = 1;
        if (VolumeFeatureOption.INSTANCE.getSFlavorOneMultiMediaDevice()) {
            OplusVolumeDialogImpl oplusVolumeDialogImpl = this.volumeInteractor;
            if (oplusVolumeDialogImpl.mDialogShowingForMultiMedia) {
                MultiMediaRepository multiMediaRepository = oplusVolumeDialogImpl.mMultiMediaRepository;
                multiMediaRepository.getClass();
                MultiMediaRepository.RunnableC22991 runnableC22991 = new MultiMediaRepository.RunnableC22991(i2);
                runnableC22991.this$0 = multiMediaRepository;
                VarHandle.storeStoreFence();
                SystemUIThreadUtil.runOnUiThread(runnableC22991);
            }
        }
        if (z) {
            this.panelTransitionSession.reset();
            ViewGroup viewGroup2 = this.mDialogView;
            if (viewGroup2 != null) {
                viewGroup2.setAlpha(1.0f);
            }
            RecyclerView recyclerView = this.mVolumeRecyclerview;
            if (recyclerView != null) {
                recyclerView.setAlpha(1.0f);
            }
            for (View view : this.panelAccessoryAnimator.dismissAccessoryViews()) {
                view.setAlpha(1.0f);
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
            }
            setViewsAlpha(1.0f);
            ImageButton imageButton = this.mMoreStreamsButton;
            if (imageButton != null) {
                imageButton.setImageAlpha(255);
            }
            Window window = this.mWindow;
            if (window != null) {
                window.setFlags(8, 131080);
            }
        } else {
            for (OplusVolumeRow oplusVolumeRow : this.volumeInteractor.mRows) {
                if (oplusVolumeRow.getStream() == 3 || oplusVolumeRow.getStream() == 2) {
                    if (oplusVolumeRow.getIcon().effectiveDrawable.isAnimating()) {
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", "handleAbnormalIconAnimEnd:" + oplusVolumeRow.getStream() + ",isAnim " + oplusVolumeRow.getIcon().effectiveDrawable.isAnimating() + ",max_frame: " + oplusVolumeRow.getIcon().getMaxFrame());
                        }
                        if (oplusVolumeRow.getIcon().getSpeed() > 0.0f) {
                            oplusVolumeRow.getIcon().setFrame((int) oplusVolumeRow.getIcon().getMaxFrame());
                        } else {
                            oplusVolumeRow.getIcon().setFrame((int) oplusVolumeRow.getIcon().getMinFrame());
                        }
                    }
                }
            }
            this.sideShowSession.reset();
        }
        resetSliderState();
        if (i == 4 || (customDialog = this.volumeDialog) == null || !customDialog.isShowing() || (viewGroup = this.mDialogView) == null || !viewGroup.isAttachedToWindow()) {
            releaseBlurResourcesAndDismiss(i);
            return;
        }
        cancelPendingTerminalHide(false);
        ViewGroup viewGroup3 = this.mDialogView;
        if (viewGroup3 == 0) {
            releaseBlurResourcesAndDismiss(i);
            return;
        }
        CustomDialog customDialog2 = this.volumeDialog;
        if (customDialog2 == null) {
            releaseBlurResourcesAndDismiss(i);
            return;
        }
        long j = this.terminalHideGeneration + 1;
        this.terminalHideGeneration = j;
        viewGroup3.setVisibility(4);
        this.volumeBgBlurRuntime.unregisterCaptureLayoutListener();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ?? oplusVolumeDialogView$scheduleTerminalHide$1 = new OplusVolumeDialogView$scheduleTerminalHide$1();
        oplusVolumeDialogView$scheduleTerminalHide$1.this$0 = this;
        oplusVolumeDialogView$scheduleTerminalHide$1.$terminalHide = ref$ObjectRef;
        oplusVolumeDialogView$scheduleTerminalHide$1.$generation = j;
        oplusVolumeDialogView$scheduleTerminalHide$1.$dialog = customDialog2;
        oplusVolumeDialogView$scheduleTerminalHide$1.$reason = i;
        VarHandle.storeStoreFence();
        ref$ObjectRef.element = oplusVolumeDialogView$scheduleTerminalHide$1;
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        ?? oplusVolumeDialogView$scheduleTerminalHide$2 = new OplusVolumeDialogView$scheduleTerminalHide$2();
        oplusVolumeDialogView$scheduleTerminalHide$2.$generation = j;
        oplusVolumeDialogView$scheduleTerminalHide$2.this$0 = this;
        oplusVolumeDialogView$scheduleTerminalHide$2.$waitForInvisibleFrame = ref$ObjectRef2;
        oplusVolumeDialogView$scheduleTerminalHide$2.$terminalHide = ref$ObjectRef;
        oplusVolumeDialogView$scheduleTerminalHide$2.$root = viewGroup3;
        VarHandle.storeStoreFence();
        ref$ObjectRef2.element = oplusVolumeDialogView$scheduleTerminalHide$2;
        this.pendingTerminalHide = oplusVolumeDialogView$scheduleTerminalHide$2;
        this.pendingTerminalHideRoot = viewGroup3;
        viewGroup3.postOnAnimation(oplusVolumeDialogView$scheduleTerminalHide$2);
    }

    public final void doShowOrHideAnimate(View view, long j, long j2, float f, boolean z, int i, Runnable runnable, Runnable runnable2, boolean z2) {
        boolean z3 = this.volumeInteractor.mExpanded;
        COUISpringInterpolator cOUISpringInterpolator = z ? VolumeAnimUtil.VOLUME_SHOW_INTERPOLATOR : VolumeAnimUtil.VOLUME_HIDE_INTERPOLATOR;
        float f2 = z ? 0.0f : f;
        float f3 = z ? 1.0f : 0.5f;
        float f4 = z ? 1.0f : 0.0f;
        RunnableC23041 runnableC23041 = new RunnableC23041();
        runnableC23041.$target = view;
        runnableC23041.$translationX = f;
        runnableC23041.$toShow = z;
        runnableC23041.$needResetY = z2;
        runnableC23041.$changeAlpha = true;
        runnableC23041.this$0 = this;
        runnableC23041.$reason = i;
        runnableC23041.$expanded = z3;
        runnableC23041.$onEnd = runnable2;
        VarHandle.storeStoreFence();
        VolumeAnimUtil.startViewPropertyAnimation(view, j2, j, cOUISpringInterpolator, f2, 0.0f, f3, f4, runnable, runnableC23041, null, 13);
    }

    public final void endGfxSceneIfActive(Context context, int i) {
        if (this.mGfxSceneId == i) {
            OplusVolumeAnimationJankTrace.endScene(context, i);
            this.mGfxSceneId = 0;
        }
    }

    public final void ensureBlurForFastReshow() {
        boolean zIsLeaseActive = this.volumeBgBlurRuntime.isLeaseActive();
        VolumeBgBlurRuntime volumeBgBlurRuntime = this.volumeBgBlurRuntime;
        if (zIsLeaseActive) {
            volumeBgBlurRuntime.bindVisibleHosts();
        } else {
            volumeBgBlurRuntime.onVolumeDialogShow();
        }
    }

    public final void flushRowAndIconParent() {
        ArrayList<OplusVolumeRow> sideShowList;
        VolumeListAdapter volumeListAdapter = this.volumeListAdapter;
        if (volumeListAdapter != null && (sideShowList = volumeListAdapter.getSideShowList()) != null) {
            int size = sideShowList.size();
            int i = 0;
            while (i < size) {
                OplusVolumeRow oplusVolumeRow = sideShowList.get(i);
                i++;
                OplusVolumeRow oplusVolumeRow2 = oplusVolumeRow;
                View view = oplusVolumeRow2.getView();
                if (view != null) {
                    view.animate().cancel();
                    OplusVolumeSeekBar slider = oplusVolumeRow2.getSlider();
                    if (slider != null) {
                        slider.resetSeekBar();
                    }
                    this.volumeBgBlurRuntime.bindRow(oplusVolumeRow2);
                    VolumeAnimUtil.resetShowOrHideAnimateView(view, 0.0f, true, 1, Boolean.TRUE);
                }
            }
        }
        ViewGroup viewGroup = this.mVerticalRowIconParent;
        if (viewGroup != null) {
            viewGroup.animate().cancel();
            cancelBtnAnim();
            VolumeAnimUtil.resetShowOrHideAnimateView(viewGroup, 0.0f, true, 1, Boolean.TRUE);
        }
        this.volumeBgBlurRuntime.bindVisibleHosts();
    }

    public final boolean flushSideStructuralUpdateIfReady() {
        VolumeListAdapter volumeListAdapter;
        if (this.volumeInteractor.mExpanded || shouldBlockSideStructuralForAnim()) {
            return false;
        }
        VolumeListAdapter volumeListAdapter2 = this.volumeListAdapter;
        if (volumeListAdapter2 != null) {
            volumeListAdapter2.filterSideList();
        }
        VolumeListAdapter volumeListAdapter3 = this.volumeListAdapter;
        if (volumeListAdapter3 != null && volumeListAdapter3.needsSideStructuralSubmit() && (volumeListAdapter = this.volumeListAdapter) != null) {
            OplusVolumeDialogView$$ExternalSyntheticLambda0 oplusVolumeDialogView$$ExternalSyntheticLambda0 = new OplusVolumeDialogView$$ExternalSyntheticLambda0(6);
            oplusVolumeDialogView$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            volumeListAdapter.flushPendingSideList(oplusVolumeDialogView$$ExternalSyntheticLambda0);
        }
        return true;
    }

    public final Context getContext() {
        return this.context;
    }

    public final ConfigurableTexts getMConfigurableTexts() {
        return this.mConfigurableTexts;
    }

    public final boolean getMHovering() {
        return this.mHovering;
    }

    public final boolean getMIsDefaultVolumeTheme() {
        return this.mIsDefaultVolumeTheme;
    }

    public final ViewGroup getMVerticalRowIconParent() {
        return this.mVerticalRowIconParent;
    }

    public final Context getNewContext() {
        return this.newContext;
    }

    public final SliderState getSliderState() {
        return this.sliderState;
    }

    public final ArrayList<View> getVisRows() {
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        ArrayList<View> arrayList = new ArrayList<>();
        RecyclerView recyclerView = this.mVolumeRecyclerview;
        RecyclerView.LayoutManager layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null && (iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition()) <= (iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition())) {
            while (true) {
                View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
                if (viewFindViewByPosition != null) {
                    arrayList.add(((FrameLayout) viewFindViewByPosition.findViewById(R.id.volume_container)).getChildAt(0));
                }
                if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                    break;
                }
                iFindFirstVisibleItemPosition++;
            }
        }
        return arrayList;
    }

    public final CustomDialog getVolumeDialog() {
        return this.volumeDialog;
    }

    public final OplusVolumeDialogImpl getVolumeInteractor() {
        return this.volumeInteractor;
    }

    public final VolumeListAdapter getVolumeListAdapter() {
        return this.volumeListAdapter;
    }

    public final void hideBySingleButton(boolean z) {
        int i = z ? 8 : 0;
        RecyclerView recyclerView = this.mVolumeRecyclerview;
        if (recyclerView != null) {
            recyclerView.setVisibility(i);
        }
        OplusVolumeSettingsButton oplusVolumeSettingsButton = this.mSettingsButton;
        if (oplusVolumeSettingsButton != null) {
            oplusVolumeSettingsButton.setVisibility(i);
        }
        TextView textView = this.mVolumeSettingText;
        if (textView != null) {
            textView.setVisibility(i);
        }
        TextView textView2 = this.mVolumePanelTipsText;
        if (textView2 != null) {
            textView2.setVisibility(i);
        }
        if (z) {
            ImageView imageView = this.mVolumePanelTitleIcon;
            if (imageView != null) {
                imageView.setVisibility(i);
            }
            TextView textView3 = this.mVolumePanelTitleText;
            if (textView3 != null) {
                textView3.setVisibility(i);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void initDialog() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.volume.view.OplusVolumeDialogView.initDialog():void");
    }

    public final void initODICaptionsAnimation() {
        EffectiveAnimationView effectiveAnimationView;
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isExpRegion() || (effectiveAnimationView = this.mODICaptionsAnimation) == null) {
            return;
        }
        effectiveAnimationView.removeAllAnimatorListeners();
        OplusVolumeDialogView$initODICaptionsAnimation$1$1 oplusVolumeDialogView$initODICaptionsAnimation$1$1 = new OplusVolumeDialogView$initODICaptionsAnimation$1$1();
        oplusVolumeDialogView$initODICaptionsAnimation$1$1.this$0 = this;
        oplusVolumeDialogView$initODICaptionsAnimation$1$1.$it = effectiveAnimationView;
        VarHandle.storeStoreFence();
        effectiveAnimationView.effectiveDrawable.animator.addListener(oplusVolumeDialogView$initODICaptionsAnimation$1$1);
    }

    public final void initSnackBar() {
        Window window;
        View decorView;
        CustomDialog customDialog = this.volumeDialog;
        if (customDialog != null && (window = customDialog.getWindow()) != null && (decorView = window.getDecorView()) != null) {
            this.mSnackBar = COUISnackBar.make(decorView, this.context.getString(R.string.go_to_close));
        }
        COUISnackBar cOUISnackBar = this.mSnackBar;
        if (cOUISnackBar != null) {
            cOUISnackBar.setFocusableInTouchMode(false);
        }
    }

    public final boolean isDismissing() {
        return this.sliderState == SliderState.DISMISSING;
    }

    public final boolean isSideVolumeRowTracking() {
        ArrayList<OplusVolumeRow> sideShowList;
        VolumeListAdapter volumeListAdapter = this.volumeListAdapter;
        if (volumeListAdapter != null && (sideShowList = volumeListAdapter.getSideShowList()) != null && !sideShowList.isEmpty()) {
            int size = sideShowList.size();
            int i = 0;
            while (i < size) {
                OplusVolumeRow oplusVolumeRow = sideShowList.get(i);
                i++;
                if (oplusVolumeRow.getTracking()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean isSliderShowing() {
        SliderState sliderState = this.sliderState;
        return sliderState == SliderState.SHOWING || sliderState == SliderState.DISMISSING;
    }

    public final void notifySideEnterAnimationEnded(Long l) {
        if (l != null) {
            long jLongValue = l.longValue();
            OplusVolumeSideShowSession oplusVolumeSideShowSession = this.sideShowSession;
            OplusVolumeDialogView$$ExternalSyntheticLambda0 oplusVolumeDialogView$$ExternalSyntheticLambda0 = new OplusVolumeDialogView$$ExternalSyntheticLambda0(4);
            oplusVolumeDialogView$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            if (oplusVolumeSideShowSession.markEnterCompleted(jLongValue, oplusVolumeDialogView$$ExternalSyntheticLambda0)) {
                this.blurHostHelper.onSideEnterAnimationEnded();
            }
        }
    }

    public final void onAppVolumeAdjustClick() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            Log.d("SystemUi--Volume", "OplusVolumeDialogView-->appVolumeAdjustClick");
        }
        if (this.volumeInteractor.mExpanded) {
            return;
        }
        VolumeListAdapter volumeListAdapter = this.volumeListAdapter;
        if (volumeListAdapter != null) {
            volumeListAdapter.setPanelType(false);
        }
        setSliderState(SliderState.SHOWING);
        this.volumeInteractor.expandPanel();
        applyAppPanelExpandWindowFlags();
    }

    public final void onConfigChanged(Configuration configuration) {
        updateContext();
        this.mIsRowParentAnimRunning = false;
        this.volumeInteractor.mIsMultiRowShowing = false;
        CustomDialog customDialog = this.volumeDialog;
        if (customDialog == null || !customDialog.isShowing()) {
            return;
        }
        customDialog.dismiss();
        this.mHovering = false;
        resetSliderState();
    }

    public final void onThemeChanged() {
        CustomDialog customDialog = this.volumeDialog;
        if (customDialog != null) {
            customDialog.dismiss();
        }
        COUISnackBar cOUISnackBar = this.mSnackBar;
        if (cOUISnackBar != null) {
            cOUISnackBar.dismiss(!isSliderShowing());
        }
    }

    public final void performPanelExpand(boolean z, boolean z2) {
        endGfxSceneIfActive(this.newContext, HierarchySnapshot.CHANGED_INSETS);
        beginGfxScene(this.newContext, 302);
        this.volumeBgBlurRuntime.onVolumePanelExpanded();
        this.sideShowSession.reset();
        PanelTransitionSession.markExpandStarted$default(this.panelTransitionSession);
        this.panelExpandPrelude.start();
        refreshVolumeSpotLightType(false);
        OplusVolumeRow activeRow = this.volumeInteractor.getActiveRow();
        OplusVolumeDialogView$$ExternalSyntheticLambda18 oplusVolumeDialogView$$ExternalSyntheticLambda18 = new OplusVolumeDialogView$$ExternalSyntheticLambda18();
        oplusVolumeDialogView$$ExternalSyntheticLambda18.f$0 = this;
        oplusVolumeDialogView$$ExternalSyntheticLambda18.f$1 = z;
        oplusVolumeDialogView$$ExternalSyntheticLambda18.f$2 = activeRow;
        VarHandle.storeStoreFence();
        if (z) {
            OplusVolumeDialogView$$ExternalSyntheticLambda19 oplusVolumeDialogView$$ExternalSyntheticLambda19 = new OplusVolumeDialogView$$ExternalSyntheticLambda19();
            oplusVolumeDialogView$$ExternalSyntheticLambda19.f$0 = this;
            oplusVolumeDialogView$$ExternalSyntheticLambda19.f$1 = activeRow;
            oplusVolumeDialogView$$ExternalSyntheticLambda19.f$2 = z2;
            oplusVolumeDialogView$$ExternalSyntheticLambda19.f$3 = oplusVolumeDialogView$$ExternalSyntheticLambda18;
            VarHandle.storeStoreFence();
            if (z2) {
                oplusVolumeDialogView$$ExternalSyntheticLambda19.invoke();
                return;
            } else {
                activeRow.getClass();
                updateRowsH(activeRow, false, oplusVolumeDialogView$$ExternalSyntheticLambda19);
                return;
            }
        }
        resetSeekBarAndResetAnimateState(false);
        RecyclerView recyclerView = this.mVolumeRecyclerview;
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = recyclerView.getChildAt(i);
                if (childAt != null) {
                    childAt.animate().cancel();
                    childAt.setAlpha(1.0f);
                    childAt.setTranslationX(0.0f);
                    childAt.setTranslationY(0.0f);
                }
            }
        }
        VolumeListAdapter volumeListAdapter = this.volumeListAdapter;
        if (volumeListAdapter != null) {
            VolumeListAdapter.Companion companion = VolumeListAdapter.Companion;
            volumeListAdapter.switchToDataSourcePanel(false);
        }
        oplusVolumeDialogView$$ExternalSyntheticLambda18.invoke();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void prepareDirectPanelExpand(java.lang.Runnable r8) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.volume.view.OplusVolumeDialogView.prepareDirectPanelExpand(java.lang.Runnable):void");
    }

    public final void prepareForDialogShow() {
        cancelPendingTerminalHide(true);
        this.volumeBgBlurRuntime.resumeCaptureIfNeeded();
    }

    public final void refreshSideAccessoryBlurLight() {
        Iterator it = CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new OplusVolumeSideAccessoryButton[]{this.mMoreRowStreamLl, this.mAppVolumeAdjustFl, this.mODICaptionsView}).iterator();
        while (it.hasNext()) {
            ((OplusVolumeSideAccessoryButton) it.next()).refreshBlurLightEnableState(this.volumeInteractor.mVolumeThemeRepository.isDefaultTheme());
        }
    }

    public final void refreshSideAccessorySpotLight() {
        for (OplusVolumeSideAccessoryButton oplusVolumeSideAccessoryButton : CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new OplusVolumeSideAccessoryButton[]{this.mMoreRowStreamLl, this.mAppVolumeAdjustFl, this.mODICaptionsView})) {
            oplusVolumeSideAccessoryButton.isDefaultVolumeTheme = this.volumeInteractor.mVolumeThemeRepository.isDefaultTheme();
            oplusVolumeSideAccessoryButton.applySpotLightPolicy();
        }
    }

    public final void refreshVisibleRow(OplusVolumeRow oplusVolumeRow) {
        ArrayList<OplusVolumeRow> sideShowList;
        if (!this.visibleRowList.isEmpty()) {
            this.visibleRowList.clear();
        }
        if (!this.visibleSlideList.isEmpty()) {
            this.visibleSlideList.clear();
        }
        VolumeListAdapter volumeListAdapter = this.volumeListAdapter;
        if (volumeListAdapter == null || (sideShowList = volumeListAdapter.getSideShowList()) == null || !oplusVolumeRow.isVerticalLayout || sideShowList.size() <= 1) {
            return;
        }
        int size = sideShowList.size();
        for (int i = 0; i < size; i++) {
            for (OplusVolumeRow oplusVolumeRow2 : this.volumeInteractor.mRows) {
                if (Intrinsics.areEqual(oplusVolumeRow2, sideShowList.get(i)) && this.volumeInteractor.shouldBeVisibleH(oplusVolumeRow2, oplusVolumeRow, false)) {
                    this.visibleRowList.add(oplusVolumeRow2);
                    FrameLayout sliderFrame = oplusVolumeRow2.getSliderFrame();
                    ViewGroup.LayoutParams layoutParams = sliderFrame != null ? sliderFrame.getLayoutParams() : null;
                    ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
                    if (layoutParams2 != null) {
                        this.visibleSlideList.add(layoutParams2);
                    }
                }
            }
        }
    }

    public final void refreshVolumeSpotLightType(boolean z) {
        ArrayList<OplusVolumeRow> volumeRowList;
        boolean z2 = this.volumeInteractor.mExpanded;
        VolumeListAdapter volumeListAdapter = this.volumeListAdapter;
        if (volumeListAdapter != null && (volumeRowList = volumeListAdapter.getVolumeRowList()) != null) {
            int size = volumeRowList.size();
            int i = 0;
            while (i < size) {
                OplusVolumeRow oplusVolumeRow = volumeRowList.get(i);
                i++;
                OplusVolumeSeekBar slider = oplusVolumeRow.getSlider();
                if (slider != null) {
                    slider.mSpotLightHelper.refreshSpotLightType(z2, z);
                }
            }
        }
        OplusVolumeSettingsButton oplusVolumeSettingsButton = this.mSettingsButton;
        if (oplusVolumeSettingsButton != null) {
            oplusVolumeSettingsButton.refreshSpotLightType();
        }
    }

    public final void releaseBlurResourcesAndDismiss(int i) {
        CustomDialog customDialog = this.volumeDialog;
        boolean z = false;
        if (customDialog != null && customDialog.isShowing()) {
            z = true;
        }
        this.volumeBgBlurRuntime.onVolumeDialogDismiss(z);
        if (customDialog != null) {
            if (customDialog.isShowing()) {
                Events.writeEvent(1, Integer.valueOf(i));
            }
            customDialog.dismiss();
        }
    }

    public final void removeInsetsListener() {
        ViewGroup viewGroup;
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver.OnComputeInternalInsetsListener onComputeInternalInsetsListener = this.mOnComputeInternalInsetsListener;
        if (onComputeInternalInsetsListener != null && (viewGroup = this.mDialogView) != null && (viewTreeObserver = viewGroup.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnComputeInternalInsetsListener(onComputeInternalInsetsListener);
        }
        this.mOnComputeInternalInsetsListener = null;
    }

    public final void resetBtnThinkAnim(float f) {
        OplusVolumeSideAccessoryButton oplusVolumeSideAccessoryButton = this.mMoreRowStreamLl;
        Boolean bool = Boolean.TRUE;
        VolumeAnimUtil.resetShowOrHideAnimateView(oplusVolumeSideAccessoryButton, f, true, 1, bool);
        VolumeAnimUtil.resetShowOrHideAnimateView(this.mAppVolumeAdjustFl, f, true, 1, bool);
        VolumeAnimUtil.resetShowOrHideAnimateView(this.mODICaptionsView, f, true, 1, bool);
    }

    public final void resetSeekBar() {
        ArrayList<OplusVolumeRow> sideShowList;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            Log.d("SystemUi--Volume", "OplusVolumeDialogView-->resetSeekBar");
        }
        VolumeListAdapter volumeListAdapter = this.volumeListAdapter;
        if (volumeListAdapter == null || (sideShowList = volumeListAdapter.getSideShowList()) == null) {
            return;
        }
        Iterator<OplusVolumeRow> it = sideShowList.iterator();
        while (it.hasNext()) {
            OplusVolumeRow next = it.next();
            if (!next.getTracking()) {
                OplusVolumeSeekBar slider = next.getSlider();
                if (slider != null) {
                    slider.resetSeekBar();
                }
            } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                Log.d("SystemUi--Volume", "OplusVolumeDialogView-->resetSeekBar skip while tracking");
            }
        }
    }

    public final void resetSeekBarAndResetAnimateState(boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            Log.d("SystemUi--Volume", "OplusVolumeDialogView-->resetSeekBarAndResetAnimateState");
        }
        VolumeListAdapter volumeListAdapter = this.volumeListAdapter;
        ArrayList<OplusVolumeRow> sideShowList = null;
        if (z) {
            if (volumeListAdapter != null) {
                sideShowList = volumeListAdapter.getPanelShowList();
            }
        } else if (volumeListAdapter != null) {
            sideShowList = volumeListAdapter.getSideShowList();
        }
        if (sideShowList != null) {
            int size = sideShowList.size();
            int i = 0;
            while (i < size) {
                OplusVolumeRow oplusVolumeRow = sideShowList.get(i);
                i++;
                OplusVolumeRow oplusVolumeRow2 = oplusVolumeRow;
                if (!oplusVolumeRow2.getTracking()) {
                    VolumeAnimUtil.resetShowOrHideAnimateView(oplusVolumeRow2.getView(), 0.0f, true, 1, Boolean.TRUE);
                    OplusVolumeSeekBar slider = oplusVolumeRow2.getSlider();
                    if (slider != null) {
                        slider.resetSeekBar();
                    }
                } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                    Log.d("SystemUi--Volume", "OplusVolumeDialogView-->resetSeekBarAndResetAnimateState skip row while tracking");
                }
            }
        }
    }

    public final void resetSliderState() {
        setSliderState(SliderState.DISMISSED);
        this.mPortraitPanelSliderTouchTarget = null;
    }

    public final void setExpandSuperVolumeAnim(OplusVolumeRow oplusVolumeRow, boolean z) throws Resources.NotFoundException {
        int dimensionPixelSize = getUpdateNewContext().getResources().getDimensionPixelSize(z ? R.dimen.volume_vertical_row_slider_margin_top_percentage : R.dimen.volume_vertical_row_slider_margin_top);
        FrameLayout sliderFrame = oplusVolumeRow.getSliderFrame();
        if (sliderFrame != null) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) sliderFrame.getLayoutParams();
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(((ViewGroup.MarginLayoutParams) layoutParams).topMargin, dimensionPixelSize);
            valueAnimatorOfInt.setDuration(483L);
            valueAnimatorOfInt.setInterpolator(VolumeAnimUtil.SUPER_VOLUME_MAIN_INTERPOLATOR);
            OplusVolumeDialogView$setExpandSuperVolumeAnim$1$1 oplusVolumeDialogView$setExpandSuperVolumeAnim$1$1 = new OplusVolumeDialogView$setExpandSuperVolumeAnim$1$1();
            oplusVolumeDialogView$setExpandSuperVolumeAnim$1$1.$slideParams = layoutParams;
            oplusVolumeDialogView$setExpandSuperVolumeAnim$1$1.$it = sliderFrame;
            oplusVolumeDialogView$setExpandSuperVolumeAnim$1$1.this$0 = this;
            oplusVolumeDialogView$setExpandSuperVolumeAnim$1$1.$activeRow = oplusVolumeRow;
            VarHandle.storeStoreFence();
            valueAnimatorOfInt.addUpdateListener(oplusVolumeDialogView$setExpandSuperVolumeAnim$1$1);
        }
    }

    public final void setMConfigurableTexts(ConfigurableTexts configurableTexts) {
        this.mConfigurableTexts = configurableTexts;
    }

    public final void setMHovering(boolean z) {
        this.mHovering = z;
    }

    public final void setMIsDefaultVolumeTheme(boolean z) {
        this.mIsDefaultVolumeTheme = z;
    }

    public final void setMVerticalRowIconParent(ViewGroup viewGroup) {
        this.mVerticalRowIconParent = viewGroup;
    }

    public final void setNewContext(Context context) {
        this.newContext = context;
    }

    public final void setSliderState(SliderState sliderState) {
        this.sliderState = sliderState;
    }

    public final void setVolumeDialog(CustomDialog customDialog) {
        this.volumeDialog = customDialog;
    }

    public final void setVolumeListAdapter(VolumeListAdapter volumeListAdapter) {
        this.volumeListAdapter = volumeListAdapter;
    }

    public final boolean shouldBlockSideStructuralForAnim() {
        ArrayList<OplusVolumeRow> sideShowList;
        if (isSideVolumeRowTracking()) {
            return true;
        }
        ViewGroup viewGroup = this.mVerticalRowIconParent;
        if (viewGroup != null && (viewGroup.getScaleX() > 1.0f || viewGroup.getScaleY() > 1.0f || viewGroup.getTranslationY() < -1.0f)) {
            return true;
        }
        VolumeListAdapter volumeListAdapter = this.volumeListAdapter;
        if (volumeListAdapter != null && (sideShowList = volumeListAdapter.getSideShowList()) != null) {
            int size = sideShowList.size();
            int i = 0;
            while (i < size) {
                OplusVolumeRow oplusVolumeRow = sideShowList.get(i);
                i++;
                OplusVolumeRow oplusVolumeRow2 = oplusVolumeRow;
                View view = oplusVolumeRow2.getView();
                if (view != null && (view.getScaleX() > 1.0f || view.getScaleY() > 1.0f || view.getTranslationY() < -1.0f)) {
                    return true;
                }
                OplusVolumeSeekBar slider = oplusVolumeRow2.getSlider();
                if (slider != null && Math.abs(slider.getTranslationX()) > 1.0f) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void showOrHideAnimation(float f, boolean z, int i, Long l) {
        ArrayList<OplusVolumeRow> sideShowList;
        ArrayList<OplusVolumeRow> panelShowList;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        RecyclerView recyclerView;
        OplusVolumeDialogImpl oplusVolumeDialogImpl = this.volumeInteractor;
        boolean z2 = oplusVolumeDialogImpl.mExpanded;
        boolean z3 = oplusVolumeDialogImpl.mIsMultiRowShowing;
        StringBuilder sb = new StringBuilder("showOrHideAnimation translationX: ");
        sb.append(f);
        sb.append(" ,toShow: ");
        sb.append(z);
        sb.append(" ,reason: ");
        ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(i, " ,mExpanded: ", " , mIsMultiRowShowing = ", sb, z2);
        sb.append(z3);
        OplusVolumeSeekBar.OnBottomDeformedListener onBottomDeformedListener = null;
        LogUtil.i$default(LogUtil.TAG_VOLUME, TAG, sb.toString(), null, 8);
        if (z && (recyclerView = this.mVolumeRecyclerview) != null) {
            recyclerView.setAlpha(1.0f);
        }
        ViewGroup viewGroup = this.mDialogView;
        if (viewGroup != null && (viewPropertyAnimatorAnimate = viewGroup.animate()) != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
        PanelExpandPreludeAnimator panelExpandPreludeAnimator = this.panelExpandPrelude;
        int i2 = 1;
        if (z) {
            panelExpandPreludeAnimator.cancelHandoff(true);
        } else {
            panelExpandPreludeAnimator.cancelRunningAnimationOnly();
        }
        cancelBtnAnim();
        if (z) {
            cancelDismissFallback();
            setSliderState(SliderState.SHOWING);
            resetSeekBar();
        }
        int i3 = 0;
        if (!z && this.volumeInteractor.mExpanded) {
            ViewGroup viewGroup2 = this.mDialogView;
            if (viewGroup2 == null) {
                return;
            }
            VolumeListAdapter volumeListAdapter = this.volumeListAdapter;
            List list = (volumeListAdapter == null || (panelShowList = volumeListAdapter.getPanelShowList()) == null) ? null : CollectionsKt___CollectionsKt.toList(panelShowList);
            if (list == null) {
                list = CollectionsKt__CollectionsKt.emptyList();
            }
            PathInterpolator pathInterpolator = VolumeAnimUtil.VOLUME_MAIN_INTERPOLATOR;
            RecyclerView recyclerView2 = this.mVolumeRecyclerview;
            RecyclerView.ItemAnimator itemAnimator = recyclerView2 != null ? recyclerView2.getItemAnimator() : null;
            VolumeItemAnimator volumeItemAnimator = itemAnimator instanceof VolumeItemAnimator ? (VolumeItemAnimator) itemAnimator : null;
            if (volumeItemAnimator != null) {
                volumeItemAnimator.setPanelTransitionSession(this.panelTransitionSession);
            }
            int size = list.size();
            this.panelTransitionSession.planCollapse(this.context, size < 1 ? 1 : size, volumeItemAnimator != null && volumeItemAnimator.isPanelExpandRunning(), volumeItemAnimator != null && volumeItemAnimator.hasPanelExpandStarted(), i == 5 && VolumeLayoutUtil.isLandscape(this.context) && this.volumeInteractor.mExpanded, SystemClock.uptimeMillis());
            PanelExpandPreludeAnimator panelExpandPreludeAnimator2 = this.panelExpandPrelude;
            long iconParentFadeDurationMs = this.panelTransitionSession.getIconParentFadeDurationMs();
            pathInterpolator.getClass();
            VolumeListAdapter volumeListAdapter2 = this.volumeListAdapter;
            panelExpandPreludeAnimator2.collapseForPanelDismiss(iconParentFadeDurationMs, pathInterpolator, volumeListAdapter2 != null && volumeListAdapter2.isSystemPanel && volumeListAdapter2.getSideShowList().size() == 1);
            cancelPanelAccessoryHideAnimations();
            viewGroup2.animate().cancel();
            viewGroup2.setAlpha(1.0f);
            RecyclerView recyclerView3 = this.mVolumeRecyclerview;
            if (recyclerView3 != null) {
                recyclerView3.setAlpha(1.0f);
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((OplusVolumeRow) it.next()).setTouchable(false);
            }
            this.mIsDialogAnimRunning = true;
            OplusVolumeFrameRateUtilKt.startFrameRateElevate(viewGroup2, 20502);
            if (this.panelTransitionSession.isNormalPanelCollapseMode()) {
                VolumeListAdapter volumeListAdapter3 = this.volumeListAdapter;
                if (volumeListAdapter3 != null) {
                    VolumeListAdapter.Companion companion = VolumeListAdapter.Companion;
                    volumeListAdapter3.clearPanel(null);
                }
            } else {
                if (volumeItemAnimator != null) {
                    volumeItemAnimator.handoffExpandForCollapse(this.mVolumeRecyclerview);
                }
                RecyclerView recyclerView4 = this.mVolumeRecyclerview;
                if (recyclerView4 != null) {
                    OplusVolumeDialogView$startHideAnimWhenExpanded$2 oplusVolumeDialogView$startHideAnimWhenExpanded$2 = new OplusVolumeDialogView$startHideAnimWhenExpanded$2(i3);
                    oplusVolumeDialogView$startHideAnimWhenExpanded$2.this$0 = this;
                    VarHandle.storeStoreFence();
                    recyclerView4.post(oplusVolumeDialogView$startHideAnimWhenExpanded$2);
                }
            }
            this.panelAccessoryAnimator.collapseForDismiss(this.panelTransitionSession, new OplusVolumeDialogView$$ExternalSyntheticLambda17());
            long hideDurationMs = this.panelTransitionSession.getHideDurationMs();
            boolean zIsNormalPanelCollapseMode = this.panelTransitionSession.isNormalPanelCollapseMode();
            Runnable runnable = this.panelHideEndRunnable;
            if (runnable != null) {
                viewGroup2.removeCallbacks(runnable);
            }
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            OplusVolumeDialogView$schedulePanelHideEnd$finishHide$1 oplusVolumeDialogView$schedulePanelHideEnd$finishHide$1 = new OplusVolumeDialogView$schedulePanelHideEnd$finishHide$1();
            oplusVolumeDialogView$schedulePanelHideEnd$finishHide$1.$finished = ref$BooleanRef;
            oplusVolumeDialogView$schedulePanelHideEnd$finishHide$1.this$0 = this;
            oplusVolumeDialogView$schedulePanelHideEnd$finishHide$1.$reason = i;
            oplusVolumeDialogView$schedulePanelHideEnd$finishHide$1.$dialogView = viewGroup2;
            oplusVolumeDialogView$schedulePanelHideEnd$finishHide$1.$panelRows = list;
            VarHandle.storeStoreFence();
            this.panelHideEndRunnable = oplusVolumeDialogView$schedulePanelHideEnd$finishHide$1;
            RecyclerView recyclerView5 = this.mVolumeRecyclerview;
            RecyclerView.ItemAnimator itemAnimator2 = recyclerView5 != null ? recyclerView5.getItemAnimator() : null;
            if (!zIsNormalPanelCollapseMode && itemAnimator2 != null && itemAnimator2.isRunning()) {
                OplusVolumeDialogView$schedulePanelHideEnd$2 oplusVolumeDialogView$schedulePanelHideEnd$2 = new OplusVolumeDialogView$schedulePanelHideEnd$2();
                oplusVolumeDialogView$schedulePanelHideEnd$2.$dialogView = viewGroup2;
                oplusVolumeDialogView$schedulePanelHideEnd$2.$finishHide = oplusVolumeDialogView$schedulePanelHideEnd$finishHide$1;
                VarHandle.storeStoreFence();
                if (itemAnimator2.isRunning()) {
                    itemAnimator2.mFinishedListeners.add(oplusVolumeDialogView$schedulePanelHideEnd$2);
                } else {
                    oplusVolumeDialogView$schedulePanelHideEnd$2.onAnimationsFinished();
                }
            }
            viewGroup2.postDelayed(oplusVolumeDialogView$schedulePanelHideEnd$finishHide$1, hideDurationMs + 32);
            return;
        }
        if (!z && !this.volumeInteractor.mExpanded) {
            this.sideShowSession.beginExit();
        }
        VolumeListAdapter volumeListAdapter4 = this.volumeListAdapter;
        if (volumeListAdapter4 != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(volumeListAdapter4.getSideShowList());
            int size2 = arrayList.size();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                KeyguardService$$ExternalSyntheticOutline0.m(size2, "showOrHideAnimation visChildCount: ", "OplusVolumeDialogView-->", "SystemUi--Volume");
            }
            if (size2 == 0) {
                if (z) {
                    notifySideEnterAnimationEnded(l);
                    return;
                } else {
                    LogUtil.w$default(LogUtil.TAG_VOLUME, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "showOrHideAnimation: visChildCount==0 on hide, doAfterHide reason="), null, 8);
                    doAfterHide(i, this.volumeInteractor.mExpanded);
                    return;
                }
            }
            FeatureOption.INSTANCE.getClass();
            boolean zIsOplusVolumeKeyInRight = FeatureOption.isOplusVolumeKeyInRight();
            int i4 = zIsOplusVolumeKeyInRight ? size2 - 1 : 0;
            int i5 = (!(z && zIsOplusVolumeKeyInRight) && (z || zIsOplusVolumeKeyInRight)) ? 0 : size2 - 1;
            int i6 = 0;
            while (i6 < size2) {
                OplusVolumeSeekBar slider = ((OplusVolumeRow) arrayList.get(i6)).getSlider();
                if (slider != null) {
                    if (i6 == i4 && z) {
                        OplusVolumeDialogView$initODICaptionsH$1 oplusVolumeDialogView$initODICaptionsH$1 = new OplusVolumeDialogView$initODICaptionsH$1(2);
                        oplusVolumeDialogView$initODICaptionsH$1.this$0 = this;
                        VarHandle.storeStoreFence();
                        slider.setOnBottomDeformedListener(oplusVolumeDialogView$initODICaptionsH$1);
                    } else {
                        slider.mBottomDeformedListener = onBottomDeformedListener;
                    }
                }
                i6++;
                onBottomDeformedListener = null;
                i2 = 1;
            }
            if (size2 == i2) {
                startShowOrHideAnimWithOnlyRow(f, z, i, (OplusVolumeRow) arrayList.get(0), 0, l);
                return;
            }
            if (!this.volumeInteractor.mIsMultiRowShowing) {
                if (z) {
                    resetBtnThinkAnim(f);
                }
                boolean z4 = !z;
                VolumeAnimUtil.resetShowOrHideAnimateView(this.mVerticalRowIconParent, f, z4, 3, Boolean.TRUE);
                VolumeListAdapter volumeListAdapter5 = this.volumeListAdapter;
                if (volumeListAdapter5 != null && (sideShowList = volumeListAdapter5.getSideShowList()) != null) {
                    int i7 = 0;
                    for (int size3 = sideShowList.size(); i7 < size3; size3 = size3) {
                        VolumeAnimUtil.resetShowOrHideAnimateView(sideShowList.get(i7).getView(), f, z4, 3, Boolean.TRUE);
                        i7++;
                        sideShowList = sideShowList;
                    }
                }
            }
            RecyclerView recyclerView6 = this.mVolumeRecyclerview;
            if (recyclerView6 != null) {
                OplusVolumeDialogView$showOrHideAnimation$1$3 oplusVolumeDialogView$showOrHideAnimation$1$3 = new OplusVolumeDialogView$showOrHideAnimation$1$3();
                oplusVolumeDialogView$showOrHideAnimation$1$3.$visChildCount = size2;
                oplusVolumeDialogView$showOrHideAnimation$1$3.$toShow = z;
                oplusVolumeDialogView$showOrHideAnimation$1$3.$isRight = zIsOplusVolumeKeyInRight;
                oplusVolumeDialogView$showOrHideAnimation$1$3.$visChild = arrayList;
                oplusVolumeDialogView$showOrHideAnimation$1$3.$index = i4;
                oplusVolumeDialogView$showOrHideAnimation$1$3.this$0 = this;
                oplusVolumeDialogView$showOrHideAnimation$1$3.$translationX = f;
                oplusVolumeDialogView$showOrHideAnimation$1$3.$reason = i;
                oplusVolumeDialogView$showOrHideAnimation$1$3.$lastAnimatedRowIndex = i5;
                oplusVolumeDialogView$showOrHideAnimation$1$3.$sideEnterGeneration = l;
                VarHandle.storeStoreFence();
                recyclerView6.post(oplusVolumeDialogView$showOrHideAnimation$1$3);
            }
        }
        if (z || this.volumeListAdapter != null) {
            return;
        }
        LogUtil.w$default(LogUtil.TAG_VOLUME, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "showOrHideAnimation: volumeListAdapter==null on hide, doAfterHide reason="), null, 8);
        doAfterHide(i, this.volumeInteractor.mExpanded);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0177  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void showSliderVolume(com.oplus.systemui.volume.view.OplusVolumeRow r10) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.volume.view.OplusVolumeDialogView.showSliderVolume(com.oplus.systemui.volume.view.OplusVolumeRow):void");
    }

    public final void startBtnThickAnim(float f, boolean z) {
        COUISpringInterpolator cOUISpringInterpolator;
        if (this.newContext != null) {
            long j = z ? 450L : 600L;
            if (z) {
                cOUISpringInterpolator = VolumeAnimUtil.VOLUME_START_THICK_INTERPOLATOR;
                cOUISpringInterpolator.getClass();
            } else {
                cOUISpringInterpolator = VolumeAnimUtil.VOLUME_END_THICK_INTERPOLATOR;
                cOUISpringInterpolator.getClass();
            }
            COUISpringInterpolator cOUISpringInterpolator2 = cOUISpringInterpolator;
            OplusVolumeSideAccessoryButton oplusVolumeSideAccessoryButton = this.mMoreRowStreamLl;
            OplusVolumeSideAccessoryButton oplusVolumeSideAccessoryButton2 = this.mMoreRowStreamLl;
            Triple triple = new Triple(oplusVolumeSideAccessoryButton, 1, Boolean.valueOf(oplusVolumeSideAccessoryButton2 != null && oplusVolumeSideAccessoryButton2.getVisibility() == 0));
            OplusVolumeSideAccessoryButton oplusVolumeSideAccessoryButton3 = this.mAppVolumeAdjustFl;
            OplusVolumeSideAccessoryButton oplusVolumeSideAccessoryButton4 = this.mAppVolumeAdjustFl;
            Triple triple2 = new Triple(oplusVolumeSideAccessoryButton3, 2, Boolean.valueOf(oplusVolumeSideAccessoryButton4 != null && oplusVolumeSideAccessoryButton4.getVisibility() == 0));
            OplusVolumeSideAccessoryButton oplusVolumeSideAccessoryButton5 = this.mODICaptionsView;
            OplusVolumeSideAccessoryButton oplusVolumeSideAccessoryButton6 = this.mODICaptionsView;
            int i = 0;
            for (Triple triple3 : CollectionsKt__CollectionsKt.listOf((Object[]) new Triple[]{triple, triple2, new Triple(oplusVolumeSideAccessoryButton5, 3, Boolean.valueOf(oplusVolumeSideAccessoryButton6 != null && oplusVolumeSideAccessoryButton6.getVisibility() == 0))})) {
                OplusVolumeSideAccessoryButton oplusVolumeSideAccessoryButton7 = (OplusVolumeSideAccessoryButton) triple3.component1();
                int iIntValue = ((Number) triple3.component2()).intValue();
                if (((Boolean) triple3.component3()).booleanValue()) {
                    int i2 = iIntValue - i;
                    float iconHalfDelta = (-((i2 * 2) - 1)) * getIconHalfDelta();
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                        Log.d("SystemUi--Volume", "OplusVolumeDialogView-->".concat("startBtnThickAnim : iconIndex" + i2 + ",transY:" + iconHalfDelta));
                    }
                    float f2 = z ? f : 0.0f;
                    float f3 = z ? iconHalfDelta : 0.0f;
                    float f4 = !z ? 1 : 0;
                    VolumeAnimUtil.startViewPropertyAnimation(oplusVolumeSideAccessoryButton7, 0L, j, cOUISpringInterpolator2, f2, f3, f4, f4, null, null, null, 15);
                } else {
                    i++;
                }
            }
        }
    }

    public final void startShowOrHideAnimWithOnlyRow(float f, boolean z, int i, OplusVolumeRow oplusVolumeRow, int i2, Long l) {
        View view;
        View view2;
        if (z) {
            resetBtnThinkAnim(f);
            View view3 = oplusVolumeRow.getView();
            Boolean bool = Boolean.TRUE;
            VolumeAnimUtil.resetShowOrHideAnimateView(view3, f, false, 3, bool);
            VolumeAnimUtil.resetShowOrHideAnimateView(this.mVerticalRowIconParent, f, false, 3, bool);
        } else if (!this.mIsRowParentAnimRunning) {
            View view4 = oplusVolumeRow.getView();
            Boolean bool2 = Boolean.TRUE;
            VolumeAnimUtil.resetShowOrHideAnimateView(view4, f, true, 3, bool2);
            VolumeAnimUtil.resetShowOrHideAnimateView(this.mVerticalRowIconParent, f, true, 3, bool2);
        }
        if ((oplusVolumeRow.getView() == null || !((view2 = oplusVolumeRow.getView()) == null || view2.isAttachedToWindow())) && !z) {
            View view5 = oplusVolumeRow.getView();
            LogUtil.w$default(LogUtil.TAG_VOLUME, TAG, "startShowOrHideAnimWithOnlyRow view is null or row.view.isAttachedToWindow " + (view5 != null ? Boolean.valueOf(view5.isAttachedToWindow()) : null), null, 8);
            doAfterHide(i, this.volumeInteractor.mExpanded);
            return;
        }
        if (!z || (oplusVolumeRow.getView() != null && ((view = oplusVolumeRow.getView()) == null || view.isAttachedToWindow()))) {
            View view6 = oplusVolumeRow.getView();
            if (view6 != null) {
                OplusVolumeDialogView$startShowOrHideAnimWithOnlyRow$2$1 oplusVolumeDialogView$startShowOrHideAnimWithOnlyRow$2$1 = new OplusVolumeDialogView$startShowOrHideAnimWithOnlyRow$2$1();
                oplusVolumeDialogView$startShowOrHideAnimWithOnlyRow$2$1.this$0 = this;
                oplusVolumeDialogView$startShowOrHideAnimWithOnlyRow$2$1.$row = oplusVolumeRow;
                oplusVolumeDialogView$startShowOrHideAnimWithOnlyRow$2$1.$it = view6;
                oplusVolumeDialogView$startShowOrHideAnimWithOnlyRow$2$1.$toShow = z;
                oplusVolumeDialogView$startShowOrHideAnimWithOnlyRow$2$1.$translationX = f;
                oplusVolumeDialogView$startShowOrHideAnimWithOnlyRow$2$1.$reason = i;
                oplusVolumeDialogView$startShowOrHideAnimWithOnlyRow$2$1.$sideEnterGeneration = l;
                VarHandle.storeStoreFence();
                view6.postOnAnimation(oplusVolumeDialogView$startShowOrHideAnimWithOnlyRow$2$1);
                return;
            }
            return;
        }
        if (i2 >= 2) {
            LogUtil.w$default(LogUtil.TAG_VOLUME, TAG, "startShowOrHideAnimWithOnlyRow view not attached after retry, skip enter anim", null, 8);
            notifySideEnterAnimationEnded(l);
            return;
        }
        RecyclerView recyclerView = this.mVolumeRecyclerview;
        if (recyclerView != null) {
            RunnableC23071 runnableC23071 = new RunnableC23071();
            runnableC23071.this$0 = this;
            runnableC23071.$translationX = f;
            runnableC23071.$toShow = z;
            runnableC23071.$reason = i;
            runnableC23071.$row = oplusVolumeRow;
            runnableC23071.$enterAttachRetry = i2;
            runnableC23071.$sideEnterGeneration = l;
            VarHandle.storeStoreFence();
            recyclerView.postOnAnimation(runnableC23071);
        }
    }

    public final void tryFlushPendingSideStructuralUpdate() {
        OplusVolumeSideShowSession oplusVolumeSideShowSession = this.sideShowSession;
        OplusVolumeDialogView$$ExternalSyntheticLambda0 oplusVolumeDialogView$$ExternalSyntheticLambda0 = new OplusVolumeDialogView$$ExternalSyntheticLambda0(3);
        oplusVolumeDialogView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        oplusVolumeSideShowSession.flushPendingStructuralUpdate(oplusVolumeDialogView$$ExternalSyntheticLambda0);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateAppVolumeAdjust() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 561
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.volume.view.OplusVolumeDialogView.updateAppVolumeAdjust():void");
    }

    public final void updateCaptionsIcon(int i) {
        OplusCaptionsToggleImageButton oplusCaptionsToggleImageButton;
        boolean zAreCaptionsEnabled = ((OplusVolumeControllerExImpl) this.volumeInteractor.mOplusVolumeController).areCaptionsEnabled();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            Log.d("SystemUi--Volume", KeyguardVFXController$$ExternalSyntheticOutline0.m("updateCaptionsIcon captionsEnabled=", i, "reason=", "OplusVolumeDialogView-->", zAreCaptionsEnabled));
        }
        OplusCaptionsToggleImageButton oplusCaptionsToggleImageButton2 = this.mODICaptionsIcon;
        if ((oplusCaptionsToggleImageButton2 != null ? Boolean.valueOf(oplusCaptionsToggleImageButton2.getCaptionsEnabled()) : null) != Boolean.valueOf(zAreCaptionsEnabled)) {
            if (i != 0) {
                if (i == 1 && (oplusCaptionsToggleImageButton = this.mODICaptionsIcon) != null) {
                    oplusCaptionsToggleImageButton.post(oplusCaptionsToggleImageButton.setCaptionsEnabled(zAreCaptionsEnabled));
                    return;
                }
                return;
            }
            EffectiveAnimationView effectiveAnimationView = this.mODICaptionsAnimation;
            if (effectiveAnimationView != null) {
                if (effectiveAnimationView.effectiveDrawable.isAnimating()) {
                    effectiveAnimationView.cancelAnimation();
                }
                effectiveAnimationView.setVisibility(0);
                effectiveAnimationView.setAnimation(zAreCaptionsEnabled ? "volumeui/ic_volume_odi_caption_enable_light.json" : "volumeui/ic_volume_odi_caption_disable_light.json");
                OplusVolumeSideAccessoryButton oplusVolumeSideAccessoryButton = this.mODICaptionsView;
                if (oplusVolumeSideAccessoryButton != null) {
                    oplusVolumeSideAccessoryButton.refreshIconTintForPlatformBlur();
                }
                effectiveAnimationView.playAnimation();
                OplusCaptionsToggleImageButton oplusCaptionsToggleImageButton3 = this.mODICaptionsIcon;
                if (oplusCaptionsToggleImageButton3 != null) {
                    oplusCaptionsToggleImageButton3.post(oplusCaptionsToggleImageButton3.setCaptionsEnabled(zAreCaptionsEnabled));
                }
            }
        }
    }

    public final void updateContext() {
        int initialDisplayDensity = KeyguardUtils.Companion.getInitialDisplayDensity();
        DisplayMetrics displayMetrics = this.context.getResources().getDisplayMetrics();
        Configuration configuration = new Configuration(this.context.getResources().getConfiguration());
        configuration.densityDpi = (int) Math.min(displayMetrics.densityDpi, initialDisplayDensity);
        this.newContext = this.context.createConfigurationContext(configuration);
        sScale = configuration.densityDpi / 160.0f;
        screenHeight = displayMetrics.heightPixels;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            Log.d("SystemUi--Volume", "OplusVolumeDialogView-->".concat("initDialog: set fixed density:" + sScale + ", screenHeight:" + screenHeight));
        }
    }

    public final void updateODICaptionsH(boolean z) {
        OplusVolumeCaptions oplusVolumeCaptionEx = this.volumeInteractor.getOplusVolumeCaptionEx();
        boolean z2 = this.volumeInteractor.mExpanded;
        OplusVolumeSideAccessoryButton oplusVolumeSideAccessoryButton = this.mODICaptionsView;
        oplusVolumeCaptionEx.getClass();
        if (oplusVolumeSideAccessoryButton != null) {
            oplusVolumeSideAccessoryButton.setVisibility((!z || z2) ? 8 : 0);
        }
        if (z) {
            updateCaptionsIcon(1);
        }
    }

    public final void updateRowsH(OplusVolumeRow oplusVolumeRow, boolean z, Function0 function0) {
        CustomDialog customDialog;
        VolumeListAdapter volumeListAdapter;
        ArrayList<OplusVolumeRow> sideShowList;
        LogUtil.i$default(LogUtil.TAG_VOLUME, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("updateRowsH activeRow stream=", oplusVolumeRow.getStream(), ", show:", isSliderShowing()), null, 8);
        if (!isSliderShowing()) {
            this.volumeInteractor.trimObsoleteH();
        }
        BuildersKt.launch$default(this.viewScope, null, null, new C23091(oplusVolumeRow, z, function0, null), 3);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            OplusVolumeDialogImpl oplusVolumeDialogImpl = this.volumeInteractor;
            Log.d("SystemUi--Volume", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("updateRowsH mDialogShowed:", " mExpanded:", "OplusVolumeDialogView-->", oplusVolumeDialogImpl.mDialogShowingForMultiMedia, oplusVolumeDialogImpl.mExpanded));
        }
        FlavorOneFeatureOption.INSTANCE.getClass();
        if (VolumeFeatureOption.INSTANCE.getSFlavorOneMultiMediaDevice()) {
            this.volumeInteractor.mMultiMediaRepository.updateRowsHMultiMediaRows();
        }
        if (!this.volumeInteractor.mExpanded || (customDialog = this.volumeDialog) == null || !customDialog.isShowing() || (volumeListAdapter = this.volumeListAdapter) == null || !volumeListAdapter.isSystemPanel || (sideShowList = volumeListAdapter.getSideShowList()) == null) {
            return;
        }
        int size = sideShowList.size();
        int i = 0;
        while (i < size) {
            OplusVolumeRow oplusVolumeRow2 = sideShowList.get(i);
            i++;
            convertRowLayout(oplusVolumeRow2, true);
        }
    }

    public final void updateState(boolean z) {
        updateODICaptionsH(z);
        Window window = this.mWindow;
        if (window != null) {
            OplusVolumeDialogImpl oplusVolumeDialogImpl = this.volumeInteractor;
            window.setTitle(oplusVolumeDialogImpl.mContext.getString(R.string.volume_dialog_title, oplusVolumeDialogImpl.mIconAbility.getStreamLabelH(oplusVolumeDialogImpl.getActiveRow().getSs())));
        }
    }

    public final void watchPanelExpandCompletion() {
        RecyclerView recyclerView = this.mVolumeRecyclerview;
        if (recyclerView == null) {
            return;
        }
        OplusVolumeDialogView$showOrHideAnimation$1$3$2$1 oplusVolumeDialogView$showOrHideAnimation$1$3$2$1 = new OplusVolumeDialogView$showOrHideAnimation$1$3$2$1(1);
        oplusVolumeDialogView$showOrHideAnimation$1$3$2$1.this$0 = this;
        oplusVolumeDialogView$showOrHideAnimation$1$3$2$1.$it = recyclerView;
        VarHandle.storeStoreFence();
        recyclerView.postOnAnimation(oplusVolumeDialogView$showOrHideAnimation$1$3$2$1);
    }

    public final void updateRowsH(OplusVolumeRow oplusVolumeRow, boolean z) {
        updateRowsH$default(this, oplusVolumeRow, z, 4);
    }

    public final void updateRowsH(OplusVolumeRow oplusVolumeRow) {
        updateRowsH$default(this, oplusVolumeRow, false, 6);
    }
}
