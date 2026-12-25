package com.oplus.systemui.separate;

import android.content.Context;
import android.content.DialogInterface;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.SystemProperties;
import android.provider.Settings;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.core.app.ActivityCompat;
import androidx.core.view.ViewKt$$ExternalSyntheticBUOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.coui.appcompat.panel.COUIPanelContentLayout;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.oplus.systemui.aod.display.OplusWakeUpController;
import com.oplus.systemui.plugins.qs.guide.OplusQsGuideSpUtils;
import com.oplus.systemui.separate.QsCenterModeSelectDialogController;
import com.oplus.systemui.separate.guide.OplusQsGuideEventExternalTransfer;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.QSFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.common.utils.DeviceUtil;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class QsCenterModeSelectDialogController {
    private static final String GUIDE_DIALOG_HAS_DISPLAYED = "guide_dialog_has_displayed";
    private static final String QS_EXPAND_TIMES = "qs_expand_times";
    private static final String SEPARATE_NOTI_AND_QS_ENABLE = "separate_noti_and_qs_enable";
    private static final String SEPARATE_NOTI_AND_QS_ENABLE_DEFAULT = "separate_noti_and_qs_enable_default";
    private static final String TAG = "QsCenterModeSelectDialogController";
    private final Handler bgHandler;
    private Context colorContext;
    private final ConfigurationController configurationController;
    private COUIButton confirmButton;
    private final Context context;
    private TextView descriptionText;
    private final OplusQsGuideEventExternalTransfer guideEventTransfer;
    public int guideMode;
    public boolean isChinaModel;
    public boolean isCollecting;
    public boolean isFoldedLarge;
    public boolean isModeChange;
    private final StateFlow isShadeCollapsed;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private COUIBottomSheetDialog mBottomSheetDialog;
    private final ConfigurationController.ConfigurationListener mConfigurationListener;
    public boolean mNightMode;
    private AppCompatImageView meldModeGuidePic;
    private LinearLayout meldPartLayout;
    private RadioButton meldRadioButton;
    private TextView meldText;
    public int qsExpandTimes;
    private final OplusSeparateNotificationAndQSState qsState;
    private final CoroutineScope scope;
    private AppCompatImageView separateModeGuidePic;
    private LinearLayout separatePartLayout;
    private RadioButton separateRadioButton;
    private TextView separateText;
    private final QsCenterModeSelectDialogController$settingsObserver$1 settingsObserver;
    private final ShadeInteractor shadeInteractor;
    private final StatusBarStateController statusBarStateController;
    private final UserTracker.Callback userCallback;
    private final UserTracker userTracker;
    public static final Companion Companion = new Companion();
    public static final int FIRST_API_LEVEL = SystemProperties.getInt(OplusWakeUpController.PROP_FIRST_API_LEVEL, -1);
    public static final boolean IS_AUTO_TEST = SystemProperties.getBoolean("oplus.autotest.skipguide", false);
    public boolean isNeedUpdate = true;
    public boolean isGuideDialogHasShown = true;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.separate.QsCenterModeSelectDialogController$init$2, reason: invalid class name */
    public final class AnonymousClass2 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ QsCenterModeSelectDialogController this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.context.getContentResolver().registerContentObserver(Settings.Secure.getUriFor(QsCenterModeSelectDialogController.GUIDE_DIALOG_HAS_DISPLAYED), false, this.this$0.settingsObserver);
                    QsCenterModeSelectDialogController qsCenterModeSelectDialogController = this.this$0;
                    qsCenterModeSelectDialogController.isGuideDialogHasShown = qsCenterModeSelectDialogController.getDialogDisplayedBySettings();
                    LogUtil.i$default(LogUtil.TAG_QS, QsCenterModeSelectDialogController.TAG, OplusLockIconView$$ExternalSyntheticOutline0.m(" init : hasShown = ", " ", this.this$0.isGuideDialogHasShown), null, 8);
                    FeatureOption.INSTANCE.getClass();
                    if (!FeatureOption.isAgingVersion() && !QsCenterModeSelectDialogController.IS_AUTO_TEST && !FeatureOption.isFactoryMode()) {
                        if (!this.this$0.isGuideDialogHasShown) {
                            int i = QsCenterModeSelectDialogController.FIRST_API_LEVEL;
                            boolean z = i <= 34;
                            boolean notShowGuideDialog = QSFeatureOption.INSTANCE.getNotShowGuideDialog();
                            boolean separateModeBySettings = this.this$0.getSeparateModeBySettings();
                            this.this$0.isChinaModel = !FeatureOption.isExpRegion();
                            QsCenterModeSelectDialogController qsCenterModeSelectDialogController2 = this.this$0;
                            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                                boolean z2 = qsCenterModeSelectDialogController2.isChinaModel;
                                StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("init,isAlreadySeparateMode: ", ",  needSetSeparateMode: ", ",  isChinaModel: ", separateModeBySettings, notShowGuideDialog);
                                sbM.append(z2);
                                sbM.append(", FIRST_API_LEVEL: ");
                                sbM.append(i);
                                Log.d("SystemUi--QuickSettings", "QsCenterModeSelectDialogController-->".concat(sbM.toString()));
                            }
                            if (!separateModeBySettings) {
                                if (!notShowGuideDialog || !z) {
                                    if (!notShowGuideDialog && z) {
                                        this.this$0.readyToShowGuideDialog();
                                        break;
                                    } else {
                                        this.this$0.setSeparateModeBySettings(true);
                                        this.this$0.setDialogDisplayedBySettings(1);
                                        this.this$0.setDefaultSeparateModeBySettings(true);
                                        this.this$0.guideEventTransfer.notifyModeSelectGuideDialogDismiss();
                                        break;
                                    }
                                } else {
                                    this.this$0.readyToShowGuideDialog();
                                    break;
                                }
                            } else {
                                this.this$0.setDialogDisplayedBySettings(1);
                                this.this$0.setDefaultSeparateModeBySettings(true);
                                this.this$0.guideEventTransfer.notifyModeSelectGuideDialogDismiss();
                                break;
                            }
                        }
                    } else {
                        LogUtil.i$default(LogUtil.TAG_QS, QsCenterModeSelectDialogController.TAG, " init return is auto test ", null, 8);
                        this.this$0.setDialogDisplayedBySettings(1);
                        break;
                    }
                    break;
                case 1:
                    LogUtil.i$default(LogUtil.TAG_QS, QsCenterModeSelectDialogController.TAG, KeyguardLogger$$ExternalSyntheticOutline0.m(" handleGuideComplete： ", this.this$0.isGuideDialogHasShown), null, 8);
                    QsCenterModeSelectDialogController qsCenterModeSelectDialogController3 = this.this$0;
                    if (!qsCenterModeSelectDialogController3.isGuideDialogHasShown) {
                        qsCenterModeSelectDialogController3.setQsExpandTimes(0);
                        QsCenterModeSelectDialogController qsCenterModeSelectDialogController4 = this.this$0;
                        qsCenterModeSelectDialogController4.isGuideDialogHasShown = true;
                        qsCenterModeSelectDialogController4.setDialogDisplayedBySettings(1);
                        boolean separateModeBySettings2 = this.this$0.getSeparateModeBySettings();
                        QsCenterModeSelectDialogController qsCenterModeSelectDialogController5 = this.this$0;
                        if (!separateModeBySettings2) {
                            qsCenterModeSelectDialogController5.setSupportGuideBySettings(false);
                            break;
                        } else {
                            qsCenterModeSelectDialogController5.guideEventTransfer.notifyModeSelectGuideDialogDismiss();
                            break;
                        }
                    }
                    break;
                case 2:
                    this.this$0.setDefaultSeparateModeBySettings(true);
                    break;
                case 3:
                    QsCenterModeSelectDialogController.access$handleDialogDismiss(this.this$0);
                    break;
                case 4:
                    boolean dialogDisplayedBySettings = this.this$0.getDialogDisplayedBySettings();
                    QsCenterModeSelectDialogController qsCenterModeSelectDialogController6 = this.this$0;
                    if (dialogDisplayedBySettings != qsCenterModeSelectDialogController6.isGuideDialogHasShown) {
                        qsCenterModeSelectDialogController6.isGuideDialogHasShown = dialogDisplayedBySettings;
                    }
                    LogUtil.i$default(LogUtil.TAG_QS, QsCenterModeSelectDialogController.TAG, KeyguardLogger$$ExternalSyntheticOutline0.m(" settings change : ", dialogDisplayedBySettings, ", user= ", qsCenterModeSelectDialogController6.userTracker.getUserId()), null, 8);
                    if (!dialogDisplayedBySettings) {
                        this.this$0.readyToShowGuideDialog();
                        break;
                    } else {
                        Handler mainHandler = SystemUIThreadUtil.getMainHandler();
                        QsCenterModeSelectDialogController qsCenterModeSelectDialogController7 = this.this$0;
                        AnonymousClass2 anonymousClass2 = new AnonymousClass2(3);
                        anonymousClass2.this$0 = qsCenterModeSelectDialogController7;
                        VarHandle.storeStoreFence();
                        mainHandler.post(anonymousClass2);
                        break;
                    }
                default:
                    this.this$0.showGuideDialog();
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.separate.QsCenterModeSelectDialogController$readyToShowGuideDialog$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.separate.QsCenterModeSelectDialogController$readyToShowGuideDialog$1$1, reason: invalid class name and collision with other inner class name */
        public final class C08901 implements FlowCollector {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ QsCenterModeSelectDialogController this$0;

            public /* synthetic */ C08901(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                int i = 1;
                switch (this.$r8$classId) {
                    case 0:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        QsCenterModeSelectDialogController qsCenterModeSelectDialogController = this.this$0;
                        Handler handler = qsCenterModeSelectDialogController.bgHandler;
                        QsCenterModeSelectDialogController$changeQsMode$1 qsCenterModeSelectDialogController$changeQsMode$1 = new QsCenterModeSelectDialogController$changeQsMode$1(i);
                        qsCenterModeSelectDialogController$changeQsMode$1.this$0 = qsCenterModeSelectDialogController;
                        qsCenterModeSelectDialogController$changeQsMode$1.$separateMode = zBooleanValue;
                        VarHandle.storeStoreFence();
                        handler.post(qsCenterModeSelectDialogController$changeQsMode$1);
                        break;
                    case 1:
                        boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                        QsCenterModeSelectDialogController qsCenterModeSelectDialogController2 = this.this$0;
                        if (qsCenterModeSelectDialogController2.statusBarStateController.getState() != 1) {
                            Handler handler2 = qsCenterModeSelectDialogController2.bgHandler;
                            QsCenterModeSelectDialogController$changeQsMode$1 qsCenterModeSelectDialogController$changeQsMode$12 = new QsCenterModeSelectDialogController$changeQsMode$1(2);
                            qsCenterModeSelectDialogController$changeQsMode$12.this$0 = qsCenterModeSelectDialogController2;
                            qsCenterModeSelectDialogController$changeQsMode$12.$separateMode = zBooleanValue2;
                            VarHandle.storeStoreFence();
                            handler2.post(qsCenterModeSelectDialogController$changeQsMode$12);
                            break;
                        } else {
                            LogUtil.i$default(LogUtil.TAG_QS, QsCenterModeSelectDialogController.TAG, "updateShadeExpand return keyGuard", null, 8);
                            break;
                        }
                    default:
                        boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                        QsCenterModeSelectDialogController qsCenterModeSelectDialogController3 = this.this$0;
                        Handler handler3 = qsCenterModeSelectDialogController3.bgHandler;
                        QsCenterModeSelectDialogController$changeQsMode$1 qsCenterModeSelectDialogController$changeQsMode$13 = new QsCenterModeSelectDialogController$changeQsMode$1(3);
                        qsCenterModeSelectDialogController$changeQsMode$13.this$0 = qsCenterModeSelectDialogController3;
                        qsCenterModeSelectDialogController$changeQsMode$13.$separateMode = zBooleanValue3;
                        VarHandle.storeStoreFence();
                        handler3.post(qsCenterModeSelectDialogController$changeQsMode$13);
                        break;
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return QsCenterModeSelectDialogController.this.new AnonymousClass1(continuation);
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
                StateFlow stateFlow = QsCenterModeSelectDialogController.this.isShadeCollapsed;
                QsCenterModeSelectDialogController qsCenterModeSelectDialogController = QsCenterModeSelectDialogController.this;
                C08901 c08901 = new C08901(0);
                c08901.this$0 = qsCenterModeSelectDialogController;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (stateFlow.collect(c08901, this) == coroutine_suspended) {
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
    /* renamed from: com.oplus.systemui.separate.QsCenterModeSelectDialogController$readyToShowGuideDialog$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C22462 extends SuspendLambda implements Function2 {
        int label;

        public C22462(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return QsCenterModeSelectDialogController.this.new C22462(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C22462) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow stateFlowIsAnyFullyExpanded = QsCenterModeSelectDialogController.this.shadeInteractor.isAnyFullyExpanded();
                QsCenterModeSelectDialogController qsCenterModeSelectDialogController = QsCenterModeSelectDialogController.this;
                AnonymousClass1.C08901 c08901 = new AnonymousClass1.C08901(i2);
                c08901.this$0 = qsCenterModeSelectDialogController;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (stateFlowIsAnyFullyExpanded.collect(c08901, this) == coroutine_suspended) {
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
    /* renamed from: com.oplus.systemui.separate.QsCenterModeSelectDialogController$readyToShowGuideDialog$3, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return QsCenterModeSelectDialogController.this.new AnonymousClass3(continuation);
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
                StateFlow enableSeparateNotificationAndQS = QsCenterModeSelectDialogController.this.qsState.getEnableSeparateNotificationAndQS();
                QsCenterModeSelectDialogController qsCenterModeSelectDialogController = QsCenterModeSelectDialogController.this;
                AnonymousClass1.C08901 c08901 = new AnonymousClass1.C08901(2);
                c08901.this$0 = qsCenterModeSelectDialogController;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (enableSeparateNotificationAndQS.collect(c08901, this) == coroutine_suspended) {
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
    /* renamed from: com.oplus.systemui.separate.QsCenterModeSelectDialogController$showGuideDialog$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class ViewOnClickListenerC22471 implements View.OnClickListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ QsCenterModeSelectDialogController this$0;

        public /* synthetic */ ViewOnClickListenerC22471(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            switch (this.$r8$classId) {
                case 0:
                    QsCenterModeSelectDialogController.access$handleModeClick(this.this$0, 1);
                    break;
                case 1:
                    QsCenterModeSelectDialogController.access$handleModeClick(this.this$0, 0);
                    break;
                case 2:
                    QsCenterModeSelectDialogController.access$handleModeClick(this.this$0, 1);
                    break;
                case 3:
                    QsCenterModeSelectDialogController.access$handleModeClick(this.this$0, 0);
                    break;
                default:
                    LogUtil.i$default(LogUtil.TAG_QS, QsCenterModeSelectDialogController.TAG, "confirmButton OnClickListener", null, 8);
                    QsCenterModeSelectDialogController.access$handleButtonClick(this.this$0);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.separate.QsCenterModeSelectDialogController$showGuideDialog$5, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass5 implements View.OnTouchListener {
        public static final AnonymousClass5 INSTANCE = new AnonymousClass5();

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            if (!LogUtil.getNormalDebug() || !LogUtil.isTagValid(LogUtil.TAG_QS)) {
                return true;
            }
            Log.d("SystemUi--QuickSettings", "QsCenterModeSelectDialogController-->OutSideViewTouch ");
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.separate.QsCenterModeSelectDialogController$showGuideDialog$6, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass6 implements OnBackInvokedCallback {
        public /* synthetic */ QsCenterModeSelectDialogController this$0;

        @Override // android.window.OnBackInvokedCallback
        public final void onBackInvoked() {
            LogUtil.i$default(LogUtil.TAG_QS, QsCenterModeSelectDialogController.TAG, "OnBackInvokedCallback", null, 8);
            QsCenterModeSelectDialogController.access$handleDialogDismiss(this.this$0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.separate.QsCenterModeSelectDialogController$showGuideDialog$7, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass7 implements DialogInterface.OnDismissListener {
        public /* synthetic */ QsCenterModeSelectDialogController this$0;

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            LogUtil.i$default(LogUtil.TAG_QS, QsCenterModeSelectDialogController.TAG, "OnDismissListener: " + dialogInterface + ", " + this.this$0.mBottomSheetDialog, null, 8);
            this.this$0.configurationController.removeCallback(this.this$0.mConfigurationListener);
            this.this$0.userTracker.removeCallback(this.this$0.userCallback);
            if (Intrinsics.areEqual(this.this$0.mBottomSheetDialog, dialogInterface)) {
                QsCenterModeSelectDialogController.access$handleDialogDismiss(this.this$0);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.separate.QsCenterModeSelectDialogController$showGuideDialog$8, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass8 implements DialogInterface.OnShowListener {
        public /* synthetic */ QsCenterModeSelectDialogController this$0;

        @Override // android.content.DialogInterface.OnShowListener
        public final void onShow(DialogInterface dialogInterface) {
            ViewGroup.LayoutParams layoutParams;
            TextView textView = this.this$0.separateText;
            Integer numValueOf = textView != null ? Integer.valueOf(textView.getHeight()) : null;
            TextView textView2 = this.this$0.meldText;
            LogUtil.i$default(LogUtil.TAG_QS, QsCenterModeSelectDialogController.TAG, "OnShowListener: " + dialogInterface + " separateHeight:" + numValueOf + " meldHeight:" + (textView2 != null ? Integer.valueOf(textView2.getHeight()) : null), null, 8);
            TextView textView3 = this.this$0.separateText;
            if (textView3 != null) {
                QsCenterModeSelectDialogController qsCenterModeSelectDialogController = this.this$0;
                if (!textView3.isLaidOut() || textView3.isLayoutRequested()) {
                    QsCenterModeSelectDialogController$showGuideDialog$8$onShow$$inlined$doOnLayout$1 qsCenterModeSelectDialogController$showGuideDialog$8$onShow$$inlined$doOnLayout$1 = new QsCenterModeSelectDialogController$showGuideDialog$8$onShow$$inlined$doOnLayout$1();
                    qsCenterModeSelectDialogController$showGuideDialog$8$onShow$$inlined$doOnLayout$1.this$0 = qsCenterModeSelectDialogController;
                    VarHandle.storeStoreFence();
                    textView3.addOnLayoutChangeListener(qsCenterModeSelectDialogController$showGuideDialog$8$onShow$$inlined$doOnLayout$1);
                } else {
                    TextView textView4 = qsCenterModeSelectDialogController.separateText;
                    if (textView4 != null) {
                        int height = textView4.getHeight();
                        TextView textView5 = qsCenterModeSelectDialogController.meldText;
                        if (textView5 != null && (layoutParams = textView5.getLayoutParams()) != null) {
                            layoutParams.height = height;
                        }
                        TextView textView6 = qsCenterModeSelectDialogController.meldText;
                        if (textView6 != null) {
                            TextView textView7 = qsCenterModeSelectDialogController.meldText;
                            textView6.setLayoutParams(textView7 != null ? textView7.getLayoutParams() : null);
                        }
                    }
                    TextView textView8 = qsCenterModeSelectDialogController.separateText;
                    Integer numValueOf2 = textView8 != null ? Integer.valueOf(textView8.getHeight()) : null;
                    TextView textView9 = qsCenterModeSelectDialogController.meldText;
                    LogUtil.i$default(LogUtil.TAG_QS, QsCenterModeSelectDialogController.TAG, "separateTextHeight:" + numValueOf2 + " meldTextHeight:" + (textView9 != null ? Integer.valueOf(textView9.getHeight()) : null), null, 8);
                }
            }
            this.this$0.configurationController.addCallback(this.this$0.mConfigurationListener);
            this.this$0.userTracker.addCallback(this.this$0.userCallback, this.this$0.context.getMainExecutor());
        }
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [com.oplus.systemui.separate.QsCenterModeSelectDialogController$settingsObserver$1] */
    public QsCenterModeSelectDialogController(Context context, ConfigurationController configurationController, OplusQsGuideEventExternalTransfer oplusQsGuideEventExternalTransfer, OplusSeparateNotificationAndQSState oplusSeparateNotificationAndQSState, KeyguardUpdateMonitor keyguardUpdateMonitor, UserTracker userTracker, ShadeInteractor shadeInteractor, StatusBarStateController statusBarStateController, Handler handler, CoroutineScope coroutineScope) {
        this.context = context;
        this.configurationController = configurationController;
        this.guideEventTransfer = oplusQsGuideEventExternalTransfer;
        this.qsState = oplusSeparateNotificationAndQSState;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.userTracker = userTracker;
        this.shadeInteractor = shadeInteractor;
        this.statusBarStateController = statusBarStateController;
        this.bgHandler = handler;
        this.scope = coroutineScope;
        this.qsExpandTimes = context.getSharedPreferences("qs_guide_sp", 0).getInt(QS_EXPAND_TIMES, 0);
        this.isShadeCollapsed = FlowKt.stateIn(FlowKt.distinctUntilChanged(FlowKt.combine(shadeInteractor.isUserInteracting(), shadeInteractor.isAnyFullyCollapsed(), new QsCenterModeSelectDialogController$isShadeCollapsed$1(3, null))), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), Boolean.FALSE);
        QsCenterModeSelectDialogController$mConfigurationListener$1 qsCenterModeSelectDialogController$mConfigurationListener$1 = new QsCenterModeSelectDialogController$mConfigurationListener$1();
        qsCenterModeSelectDialogController$mConfigurationListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mConfigurationListener = qsCenterModeSelectDialogController$mConfigurationListener$1;
        this.settingsObserver = new ContentObserver() { // from class: com.oplus.systemui.separate.QsCenterModeSelectDialogController$settingsObserver$1
            {
                super(null);
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                super.onChange(z);
                Handler handler2 = this.this$0.bgHandler;
                QsCenterModeSelectDialogController qsCenterModeSelectDialogController = this.this$0;
                QsCenterModeSelectDialogController.AnonymousClass2 anonymousClass2 = new QsCenterModeSelectDialogController.AnonymousClass2(4);
                anonymousClass2.this$0 = qsCenterModeSelectDialogController;
                VarHandle.storeStoreFence();
                handler2.post(anonymousClass2);
            }
        };
        QsCenterModeSelectDialogController$userCallback$1 qsCenterModeSelectDialogController$userCallback$1 = new QsCenterModeSelectDialogController$userCallback$1();
        qsCenterModeSelectDialogController$userCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.userCallback = qsCenterModeSelectDialogController$userCallback$1;
    }

    public static final void access$handleButtonClick(QsCenterModeSelectDialogController qsCenterModeSelectDialogController) {
        int i = 0;
        int i2 = 1;
        boolean z = qsCenterModeSelectDialogController.guideMode == 1;
        Handler handler = qsCenterModeSelectDialogController.bgHandler;
        QsCenterModeSelectDialogController$changeQsMode$1 qsCenterModeSelectDialogController$changeQsMode$1 = new QsCenterModeSelectDialogController$changeQsMode$1(i);
        qsCenterModeSelectDialogController$changeQsMode$1.this$0 = qsCenterModeSelectDialogController;
        qsCenterModeSelectDialogController$changeQsMode$1.$separateMode = z;
        VarHandle.storeStoreFence();
        handler.post(qsCenterModeSelectDialogController$changeQsMode$1);
        if (qsCenterModeSelectDialogController.mBottomSheetDialog != null) {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, " handleButtonClick", null, 8);
            COUIBottomSheetDialog cOUIBottomSheetDialog = qsCenterModeSelectDialogController.mBottomSheetDialog;
            if (cOUIBottomSheetDialog != null) {
                cOUIBottomSheetDialog.dismiss();
            }
            qsCenterModeSelectDialogController.mBottomSheetDialog = null;
            Handler handler2 = qsCenterModeSelectDialogController.bgHandler;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(i2);
            anonymousClass2.this$0 = qsCenterModeSelectDialogController;
            VarHandle.storeStoreFence();
            handler2.post(anonymousClass2);
        }
    }

    public static final void access$handleDialogDismiss(QsCenterModeSelectDialogController qsCenterModeSelectDialogController) {
        if (qsCenterModeSelectDialogController.mBottomSheetDialog != null) {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, TextFieldBuffer$$ExternalSyntheticOutline0.m(qsCenterModeSelectDialogController.qsExpandTimes, qsCenterModeSelectDialogController.guideMode, " handleDialogDismiss：time = ", ", mode = "), null, 8);
            COUIBottomSheetDialog cOUIBottomSheetDialog = qsCenterModeSelectDialogController.mBottomSheetDialog;
            if (cOUIBottomSheetDialog != null) {
                cOUIBottomSheetDialog.dismiss();
            }
            qsCenterModeSelectDialogController.mBottomSheetDialog = null;
            int i = 1;
            if (qsCenterModeSelectDialogController.qsExpandTimes >= 9 || qsCenterModeSelectDialogController.guideMode == 1) {
                Handler handler = qsCenterModeSelectDialogController.bgHandler;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(i);
                anonymousClass2.this$0 = qsCenterModeSelectDialogController;
                VarHandle.storeStoreFence();
                handler.post(anonymousClass2);
            }
        }
    }

    public static final void access$handleModeClick(QsCenterModeSelectDialogController qsCenterModeSelectDialogController, int i) {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(i, " handleModeClick: mode = "), null, 8);
        if (qsCenterModeSelectDialogController.guideMode != i) {
            qsCenterModeSelectDialogController.guideMode = i;
            qsCenterModeSelectDialogController.setQSCenterMode(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getSeparateModeBySettings() {
        return "true".equals(Settings.System.getStringForUser(this.context.getContentResolver(), SEPARATE_NOTI_AND_QS_ENABLE, this.context.getUserId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDefaultSeparateModeBySettings(boolean z) {
        Settings.System.putStringForUser(this.context.getContentResolver(), SEPARATE_NOTI_AND_QS_ENABLE_DEFAULT, z ? "true" : "false", this.context.getUserId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDialogDisplayedBySettings(int i) {
        Settings.Secure.putInt(this.context.getContentResolver(), GUIDE_DIALOG_HAS_DISPLAYED, i);
    }

    private final void setQSCenterMode(int i) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "setOsCenterMode mode: ", "QsCenterModeSelectDialogController-->", "SystemUi--QuickSettings");
        }
        if (i == 0) {
            RadioButton radioButton = this.separateRadioButton;
            if (radioButton != null) {
                radioButton.setChecked(false);
            }
            RadioButton radioButton2 = this.meldRadioButton;
            if (radioButton2 != null) {
                radioButton2.setChecked(true);
            }
            TextView textView = this.meldText;
            if (textView != null) {
                textView.setTextColor(COUIContextUtil.getAttrColor(this.colorContext, R.attr.couiColorPrimaryText));
            }
            TextView textView2 = this.descriptionText;
            if (textView2 != null) {
                textView2.setText(R.string.qs_center_guide_dialog_meld_mode_description);
            }
            TextView textView3 = this.separateText;
            if (textView3 != null) {
                textView3.setTextColor(ActivityCompat.getColorStateList(R.color.qs_mode_unselected_color, this.context));
                return;
            }
            return;
        }
        if (i != 1) {
            return;
        }
        RadioButton radioButton3 = this.separateRadioButton;
        if (radioButton3 != null) {
            radioButton3.setChecked(true);
        }
        RadioButton radioButton4 = this.meldRadioButton;
        if (radioButton4 != null) {
            radioButton4.setChecked(false);
        }
        TextView textView4 = this.separateText;
        if (textView4 != null) {
            textView4.setTextColor(COUIContextUtil.getAttrColor(this.colorContext, R.attr.couiColorPrimaryText));
        }
        TextView textView5 = this.descriptionText;
        if (textView5 != null) {
            textView5.setText(R.string.qs_center_guide_dialog_separate_mode_description);
        }
        TextView textView6 = this.meldText;
        if (textView6 != null) {
            textView6.setTextColor(ActivityCompat.getColorStateList(R.color.qs_mode_unselected_color, this.context));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setQsExpandTimes(int i) {
        if (this.qsExpandTimes != i) {
            this.qsExpandTimes = i;
            Handler handler = this.bgHandler;
            QsCenterModeSelectDialogController$qsExpandTimes$1 qsCenterModeSelectDialogController$qsExpandTimes$1 = new QsCenterModeSelectDialogController$qsExpandTimes$1();
            qsCenterModeSelectDialogController$qsExpandTimes$1.$value = i;
            qsCenterModeSelectDialogController$qsExpandTimes$1.this$0 = this;
            VarHandle.storeStoreFence();
            handler.post(qsCenterModeSelectDialogController$qsExpandTimes$1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSeparateModeBySettings(boolean z) {
        Settings.System.putStringForUser(this.context.getContentResolver(), SEPARATE_NOTI_AND_QS_ENABLE, z ? "true" : "false", this.context.getUserId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSupportGuideBySettings(boolean z) {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m(" setSupportGuideBySettings： ", z), null, 8);
        Settings.System.putIntForUser(this.context.getContentResolver(), OplusQsGuideSpUtils.SUPPORT_SEPARATE_GUIDE, z ? 1 : 0, this.context.getUserId());
    }

    public static void updateContentAndSize(AppCompatImageView appCompatImageView, int i, int i2, int i3) {
        appCompatImageView.setImageResource(i);
        ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
        if (layoutParams == null) {
            ViewKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            return;
        }
        layoutParams.width = appCompatImageView.getContext().getResources().getDimensionPixelSize(i2);
        layoutParams.height = appCompatImageView.getContext().getResources().getDimensionPixelSize(i3);
        appCompatImageView.setLayoutParams(layoutParams);
    }

    public final boolean getDialogDisplayedBySettings() {
        return Settings.Secure.getInt(this.context.getContentResolver(), GUIDE_DIALOG_HAS_DISPLAYED, 0) == 1;
    }

    public final void init() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "QsCenterModeSelectDialogController-->start init ");
        }
        Handler handler = this.bgHandler;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass2);
    }

    public final boolean isDeviceProvisioned(Context context) {
        return Settings.Global.getInt(context.getContentResolver(), "device_provisioned", 0) != 0;
    }

    public final boolean isDialogShowing() {
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        return cOUIBottomSheetDialog != null && cOUIBottomSheetDialog.isShowing();
    }

    public final boolean isPhoneLandscape() {
        FeatureOption.INSTANCE.getClass();
        return ((!FeatureOption.isFoldDevice() || !DeviceUtil.shouldUseLargeFoldConfig(this.context.getResources())) && !FeatureOption.isTablet()) && DeviceUtil.isLandscape(this.context);
    }

    public final void reShowDialog() {
        if (this.mBottomSheetDialog == null || !isDialogShowing()) {
            return;
        }
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.dismiss();
        }
        this.mBottomSheetDialog = null;
        showGuideDialog();
    }

    public final void readyToShowGuideDialog() {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, " readyToShowGuideDialog: qsExpandTimes=" + this.qsExpandTimes + ", isCollecting=" + this.isCollecting + " ", null, 8);
        this.guideMode = 1;
        if (this.isCollecting) {
            return;
        }
        this.isCollecting = true;
        BuildersKt.launch$default(this.scope, null, null, new AnonymousClass1(null), 3);
        BuildersKt.launch$default(this.scope, null, null, new C22462(null), 3);
        BuildersKt.launch$default(this.scope, null, null, new AnonymousClass3(null), 3);
    }

    public final void separateModeChange(boolean z) {
        if (this.isGuideDialogHasShown || !this.userTracker.getUserInfo().isMain()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                boolean z2 = this.isGuideDialogHasShown;
                SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("QsCenterModeSelectDialogController-->", "SystemUi--QuickSettings", TextFieldImplKt$$ExternalSyntheticOutline0.m(" separateModeChange: ", " , hasShow = ", ", isMain = ", z, z2), this.userTracker.getUserInfo().isMain());
                return;
            }
            return;
        }
        if (!z || isDialogShowing()) {
            return;
        }
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "separateModeChange true, guide complete", null, 8);
        Handler handler = this.bgHandler;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(1);
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass2);
    }

    public final void shadeCollapsedStateChange(boolean z) {
        if (this.isGuideDialogHasShown || !this.userTracker.getUserInfo().isMain()) {
            if (z && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(" Shade Collapsed ,return : hasShow = ", ", isMain = ", "QsCenterModeSelectDialogController-->", this.isGuideDialogHasShown, this.userTracker.getUserInfo().isMain()));
                return;
            }
            return;
        }
        LogUtil.i$default(LogUtil.TAG_QS, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("Shade Collapsed change : ", z), null, 8);
        if (z) {
            this.isNeedUpdate = true;
            if (isDialogShowing() && this.isModeChange) {
                setSeparateModeBySettings(this.guideMode == 1);
                this.isModeChange = false;
            }
        }
    }

    public final void showGuideDialog() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        COUIPanelContentLayout dragableLinearLayout;
        ImageView dragView;
        BottomSheetBehavior<FrameLayout> behavior;
        ViewTreeObserver viewTreeObserver;
        if (this.mBottomSheetDialog == null && isDeviceProvisioned(this.context)) {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, "showGuideDialog ", null, 8);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "QsCenterModeSelectDialogController-->initModeSelectDialog");
            }
            this.isFoldedLarge = DeviceUtil.shouldUseLargeFoldConfig(this.context.getResources());
            int i = 1;
            int i2 = 0;
            boolean z = (this.context.getResources().getConfiguration().uiMode & 48) == 32;
            this.mNightMode = z;
            this.colorContext = new ContextThemeWrapper(this.context, z ? R.style.Theme_COUI_Main_Dark : R.style.Theme_COUI_Main);
            COUIThemeOverlay.getInstance().applyThemeOverlays(this.colorContext);
            View viewInflate = LayoutInflater.from(this.colorContext).inflate(R.layout.qs_center_mode_select_guide_dialog, (ViewGroup) null);
            Context context = this.colorContext;
            this.mBottomSheetDialog = context != null ? new COUIBottomSheetDialog(context, R.style.DefaultBottomSheetDialog) : null;
            View viewFindViewById = viewInflate.findViewById(R.id.separate_radioButton);
            this.separateRadioButton = viewFindViewById instanceof RadioButton ? (RadioButton) viewFindViewById : null;
            View viewFindViewById2 = viewInflate.findViewById(R.id.meld_radioButton);
            this.meldRadioButton = viewFindViewById2 instanceof RadioButton ? (RadioButton) viewFindViewById2 : null;
            View viewFindViewById3 = viewInflate.findViewById(R.id.qs_center_separate_mode_guid_title);
            this.separateText = viewFindViewById3 instanceof TextView ? (TextView) viewFindViewById3 : null;
            View viewFindViewById4 = viewInflate.findViewById(R.id.guide_dialog_description);
            TextView textView = viewFindViewById4 instanceof TextView ? (TextView) viewFindViewById4 : null;
            this.descriptionText = textView;
            if (textView != null && (viewTreeObserver = textView.getViewTreeObserver()) != null) {
                QsCenterModeSelectDialogController$initModeSelectDialog$3 qsCenterModeSelectDialogController$initModeSelectDialog$3 = new QsCenterModeSelectDialogController$initModeSelectDialog$3();
                qsCenterModeSelectDialogController$initModeSelectDialog$3.this$0 = this;
                VarHandle.storeStoreFence();
                viewTreeObserver.addOnGlobalLayoutListener(qsCenterModeSelectDialogController$initModeSelectDialog$3);
            }
            View viewFindViewById5 = viewInflate.findViewById(R.id.qs_center_meld_mode_guid_title);
            this.meldText = viewFindViewById5 instanceof TextView ? (TextView) viewFindViewById5 : null;
            View viewFindViewById6 = viewInflate.findViewById(R.id.qs_center_separate_mode_guid_pic);
            this.separateModeGuidePic = viewFindViewById6 instanceof AppCompatImageView ? (AppCompatImageView) viewFindViewById6 : null;
            View viewFindViewById7 = viewInflate.findViewById(R.id.qs_center_meld_mode_guid_pic);
            this.meldModeGuidePic = viewFindViewById7 instanceof AppCompatImageView ? (AppCompatImageView) viewFindViewById7 : null;
            View viewFindViewById8 = viewInflate.findViewById(R.id.guide_dialog_confirm_button);
            this.confirmButton = viewFindViewById8 instanceof COUIButton ? (COUIButton) viewFindViewById8 : null;
            this.separatePartLayout = (LinearLayout) viewInflate.findViewById(R.id.separate_part_layout);
            this.meldPartLayout = (LinearLayout) viewInflate.findViewById(R.id.meld_part_layout);
            COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
            Window window = cOUIBottomSheetDialog != null ? cOUIBottomSheetDialog.getWindow() : null;
            if (window != null) {
                window.setType(2008);
            }
            if (window != null) {
                window.addFlags(131072);
            }
            WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
            if (attributes != null) {
                attributes.setTitle("QsCenterModeSelectDialog");
                attributes.privateFlags |= 16;
                window.setAttributes(attributes);
            }
            COUIBottomSheetDialog cOUIBottomSheetDialog2 = this.mBottomSheetDialog;
            if (cOUIBottomSheetDialog2 != null) {
                cOUIBottomSheetDialog2.setContentView(viewInflate);
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "QsCenterModeSelectDialogController-->initModeGuidePic");
            }
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isTablet()) {
                AppCompatImageView appCompatImageView = this.separateModeGuidePic;
                if (appCompatImageView != null) {
                    updateContentAndSize(appCompatImageView, R.drawable.qs_guide_dialog_separate_tablet, R.dimen.qs_center_guide_image_width_tablet, R.dimen.qs_center_guide_image_height_tablet);
                }
                AppCompatImageView appCompatImageView2 = this.meldModeGuidePic;
                if (appCompatImageView2 != null) {
                    updateContentAndSize(appCompatImageView2, R.drawable.qs_guide_dialog_meld_tablet, R.dimen.qs_center_guide_image_width_tablet, R.dimen.qs_center_guide_image_height_tablet);
                }
            } else if (FeatureOption.isFoldDevice() && this.isFoldedLarge) {
                AppCompatImageView appCompatImageView3 = this.separateModeGuidePic;
                if (appCompatImageView3 != null) {
                    updateContentAndSize(appCompatImageView3, R.drawable.qs_guide_dialog_separate_fold, R.dimen.qs_center_guide_image_width_fold, R.dimen.qs_center_guide_image_height_fold);
                }
                AppCompatImageView appCompatImageView4 = this.meldModeGuidePic;
                if (appCompatImageView4 != null) {
                    updateContentAndSize(appCompatImageView4, R.drawable.qs_guide_dialog_meld_fold, R.dimen.qs_center_guide_image_width_fold, R.dimen.qs_center_guide_image_height_fold);
                }
            } else {
                AppCompatImageView appCompatImageView5 = this.separateModeGuidePic;
                if (appCompatImageView5 != null) {
                    updateContentAndSize(appCompatImageView5, R.drawable.qs_guide_dialog_separate_standard, R.dimen.qs_center_guide_image_width_standard, R.dimen.qs_center_guide_image_height_standard);
                }
                AppCompatImageView appCompatImageView6 = this.meldModeGuidePic;
                if (appCompatImageView6 != null) {
                    updateContentAndSize(appCompatImageView6, R.drawable.qs_guide_dialog_meld_standard, R.dimen.qs_center_guide_image_width_standard, R.dimen.qs_center_guide_image_height_standard);
                }
            }
            setQSCenterMode(this.guideMode);
            Handler handler = this.bgHandler;
            int i3 = 2;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(i3);
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            handler.post(anonymousClass2);
            RadioButton radioButton = this.separateRadioButton;
            if (radioButton != null) {
                ViewOnClickListenerC22471 viewOnClickListenerC22471 = new ViewOnClickListenerC22471(i2);
                viewOnClickListenerC22471.this$0 = this;
                VarHandle.storeStoreFence();
                radioButton.setOnClickListener(viewOnClickListenerC22471);
            }
            RadioButton radioButton2 = this.meldRadioButton;
            if (radioButton2 != null) {
                ViewOnClickListenerC22471 viewOnClickListenerC224712 = new ViewOnClickListenerC22471(i);
                viewOnClickListenerC224712.this$0 = this;
                VarHandle.storeStoreFence();
                radioButton2.setOnClickListener(viewOnClickListenerC224712);
            }
            LinearLayout linearLayout = this.separatePartLayout;
            if (linearLayout != null) {
                ViewOnClickListenerC22471 viewOnClickListenerC224713 = new ViewOnClickListenerC22471(i3);
                viewOnClickListenerC224713.this$0 = this;
                VarHandle.storeStoreFence();
                linearLayout.setOnClickListener(viewOnClickListenerC224713);
            }
            LinearLayout linearLayout2 = this.meldPartLayout;
            if (linearLayout2 != null) {
                ViewOnClickListenerC22471 viewOnClickListenerC224714 = new ViewOnClickListenerC22471(3);
                viewOnClickListenerC224714.this$0 = this;
                VarHandle.storeStoreFence();
                linearLayout2.setOnClickListener(viewOnClickListenerC224714);
            }
            COUIBottomSheetDialog cOUIBottomSheetDialog3 = this.mBottomSheetDialog;
            if (cOUIBottomSheetDialog3 != null) {
                cOUIBottomSheetDialog3.setCanceledOnTouchOutside(false);
            }
            COUIBottomSheetDialog cOUIBottomSheetDialog4 = this.mBottomSheetDialog;
            if (cOUIBottomSheetDialog4 != null && (behavior = cOUIBottomSheetDialog4.getBehavior()) != null) {
                behavior.setDraggable(false);
            }
            COUIBottomSheetDialog cOUIBottomSheetDialog5 = this.mBottomSheetDialog;
            if (cOUIBottomSheetDialog5 != null && (dragableLinearLayout = cOUIBottomSheetDialog5.getDragableLinearLayout()) != null && (dragView = dragableLinearLayout.getDragView()) != null) {
                dragView.setVisibility(8);
            }
            COUIBottomSheetDialog cOUIBottomSheetDialog6 = this.mBottomSheetDialog;
            if (cOUIBottomSheetDialog6 != null) {
                cOUIBottomSheetDialog6.setOutSideViewTouchListener(AnonymousClass5.INSTANCE);
            }
            COUIBottomSheetDialog cOUIBottomSheetDialog7 = this.mBottomSheetDialog;
            if (cOUIBottomSheetDialog7 != null && (onBackInvokedDispatcher = cOUIBottomSheetDialog7.getOnBackInvokedDispatcher()) != null) {
                AnonymousClass6 anonymousClass6 = new AnonymousClass6();
                anonymousClass6.this$0 = this;
                VarHandle.storeStoreFence();
                onBackInvokedDispatcher.registerOnBackInvokedCallback(0, anonymousClass6);
            }
            COUIBottomSheetDialog cOUIBottomSheetDialog8 = this.mBottomSheetDialog;
            if (cOUIBottomSheetDialog8 != null) {
                AnonymousClass7 anonymousClass7 = new AnonymousClass7();
                anonymousClass7.this$0 = this;
                VarHandle.storeStoreFence();
                cOUIBottomSheetDialog8.setOnDismissListener(anonymousClass7);
            }
            COUIBottomSheetDialog cOUIBottomSheetDialog9 = this.mBottomSheetDialog;
            if (cOUIBottomSheetDialog9 != null) {
                AnonymousClass8 anonymousClass8 = new AnonymousClass8();
                anonymousClass8.this$0 = this;
                VarHandle.storeStoreFence();
                cOUIBottomSheetDialog9.setOnShowListener(anonymousClass8);
            }
            COUIButton cOUIButton = this.confirmButton;
            if (cOUIButton != null) {
                ViewOnClickListenerC22471 viewOnClickListenerC224715 = new ViewOnClickListenerC22471(4);
                viewOnClickListenerC224715.this$0 = this;
                VarHandle.storeStoreFence();
                cOUIButton.setOnClickListener(viewOnClickListenerC224715);
            }
            COUIBottomSheetDialog cOUIBottomSheetDialog10 = this.mBottomSheetDialog;
            if (cOUIBottomSheetDialog10 != null) {
                cOUIBottomSheetDialog10.show();
            }
        }
    }

    public final void updateShadeExpand(boolean z) {
        if (this.isGuideDialogHasShown || !this.userTracker.getUserInfo().isMain()) {
            if (z && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(" updateShadeExpand: qs Expand , hasShow = ", ", isMain = ", "QsCenterModeSelectDialogController-->", this.isGuideDialogHasShown, this.userTracker.getUserInfo().isMain()));
                return;
            }
            return;
        }
        LogUtil.i$default(LogUtil.TAG_QS, TAG, OplusLockIconView$$ExternalSyntheticOutline0.m(" updateShadeExpand: ", " ", z), null, 8);
        if (z) {
            boolean zIsDialogShowing = isDialogShowing();
            boolean z2 = this.isNeedUpdate;
            int i = this.qsExpandTimes;
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("updateShadeExpand ,qs Expand: isNeedUpdate=", ", isDialogShowing=", ", qsExpandTimes=", z2, zIsDialogShowing);
            sbM.append(i);
            LogUtil.i$default(LogUtil.TAG_QS, TAG, sbM.toString(), null, 8);
            if (!this.isNeedUpdate || zIsDialogShowing || this.keyguardUpdateMonitor.mKeyguardShowing) {
                return;
            }
            this.isNeedUpdate = false;
            int i2 = this.qsExpandTimes;
            if (1 <= i2 && i2 < 10) {
                LogUtil.i$default(LogUtil.TAG_QS, TAG, ActionsConstraints$$ExternalSyntheticOutline0.m(i2, "qsExpandTimes no match, need add 1 : ", " "), null, 8);
                setQsExpandTimes(this.qsExpandTimes + 1);
                return;
            }
            if (this.isGuideDialogHasShown) {
                LogUtil.i$default(LogUtil.TAG_QS, TAG, "shouldShowDialog: false, isGuideDialogHasShown", null, 8);
                return;
            }
            if (isDialogShowing()) {
                LogUtil.i$default(LogUtil.TAG_QS, TAG, "shouldShowDialog: false, isDialogShowing", null, 8);
                return;
            }
            if (this.keyguardUpdateMonitor.mKeyguardShowing) {
                LogUtil.i$default(LogUtil.TAG_QS, TAG, "shouldShowDialog: false, isKeyguardShowing", null, 8);
                return;
            }
            if (isPhoneLandscape()) {
                LogUtil.i$default(LogUtil.TAG_QS, TAG, "shouldShowDialog: false, isPhoneLandscape", null, 8);
                return;
            }
            if (!isDeviceProvisioned(this.context)) {
                LogUtil.i$default(LogUtil.TAG_QS, TAG, "shouldShowDialog: false , not isDeviceProvisioned", null, 8);
                return;
            }
            LogUtil.i$default(LogUtil.TAG_QS, TAG, "shouldShowDialog: true", null, 8);
            int i3 = this.qsExpandTimes;
            if (i3 == 0) {
                setQsExpandTimes(i3 + 1);
            }
            LogUtil.i$default(LogUtil.TAG_QS, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(this.qsExpandTimes, "ShowDialog, "), null, 8);
            Handler mainHandler = SystemUIThreadUtil.getMainHandler();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(5);
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            mainHandler.post(anonymousClass2);
        }
    }
}
