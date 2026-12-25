package com.oplus.systemui.notification.row.material;

import android.content.Context;
import android.util.Log;
import androidx.tracing.Trace;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundView;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt;
import com.android.systemui.statusbar.notification.row.OplusExpandableViewEx;
import com.android.systemui.statusbar.notification.stack.AmbientState;
import com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx;
import com.android.systemui.statusbar.notification.stack.ViewState;
import com.android.systemui.statusbar.phone.ScrimControllerEx;
import com.oplus.systemui.blur.GaussBlurUtils;
import com.oplus.systemui.notification.aod.OplusPanoramicAodCoreStartable;
import com.oplus.systemui.notification.aod.notification.NotificationAodTransition;
import com.oplus.systemui.notification.blur.ViewBlurManager;
import com.oplus.systemui.notification.headsup.windowframe.HeadsUpLayoutController;
import com.oplus.systemui.statusbar.notification.stack.OplusExpandableViewStateExImpl;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationMaterialColorExImpl extends NotificationMaterialColorEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "NotificationMaterialColorExImpl";
    private final MutableStateFlow _blurMode;
    private final MutableStateFlow _currentMaterialColor;
    private final MutableStateFlow _isCurrentMaterialColor;
    private final MutableStateFlow _isKeyguardReverseColor;
    private final StateFlow blurMode;
    private final Context context;
    private final CoroutineScope coroutineScope;
    private final StateFlow currentMaterialColor;
    private final Lazy headsUpLayoutController;
    private final StateFlow isKeyguardReverseColor;
    private final StateFlow isMaterialColor;
    private final MaterialColorApplier materialColorApplier;
    private final NotificationMaterialColorModeController materialColorModeController;
    private final Lazy materialUiModeController;
    private final Lazy notificationAodTransition;
    private final Lazy panoramicAodRepository;
    private final Lazy viewBlurManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.row.material.NotificationMaterialColorExImpl$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.notification.row.material.NotificationMaterialColorExImpl$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        public final class C07781 implements FlowCollector {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ NotificationMaterialColorExImpl this$0;

            public /* synthetic */ C07781(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                switch (this.$r8$classId) {
                    case 0:
                        MaterialColorMode materialColorMode = (MaterialColorMode) obj;
                        NotificationMaterialColorExImpl notificationMaterialColorExImpl = this.this$0;
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                            Log.d("SystemUi--Notification", "NotificationMaterialColorExImpl-->".concat("cur color mode=" + materialColorMode));
                        }
                        notificationMaterialColorExImpl._currentMaterialColor.setValue(materialColorMode);
                        notificationMaterialColorExImpl._isCurrentMaterialColor.setValue(Boxing.boxBoolean(materialColorMode == MaterialColorMode.MATERIAL));
                        break;
                    case 1:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        NotificationMaterialColorExImpl notificationMaterialColorExImpl2 = this.this$0;
                        if (zBooleanValue != ((Boolean) notificationMaterialColorExImpl2._isKeyguardReverseColor.getValue()).booleanValue()) {
                            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                                Log.d("SystemUi--Notification", "NotificationMaterialColorExImpl-->".concat("isKeyguardReverseColor=" + zBooleanValue + ", useReverseColor=" + notificationMaterialColorExImpl2.materialColorModeController.getUseReverseColor().getValue() + ", state=" + notificationMaterialColorExImpl2.materialColorModeController.getStatusBarState().getValue()));
                            }
                            notificationMaterialColorExImpl2._isKeyguardReverseColor.setValue(Boxing.boxBoolean(zBooleanValue));
                        }
                        break;
                    default:
                        NotificationBlurMode notificationBlurMode = (NotificationBlurMode) obj;
                        NotificationMaterialColorExImpl notificationMaterialColorExImpl3 = this.this$0;
                        if (notificationBlurMode != notificationMaterialColorExImpl3.getBlurMode().getValue()) {
                            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                                Log.d("SystemUi--Notification", "NotificationMaterialColorExImpl-->".concat("blurMode cur=" + notificationBlurMode + ", last=" + notificationMaterialColorExImpl3.getBlurMode().getValue()));
                            }
                            notificationMaterialColorExImpl3._blurMode.setValue(notificationBlurMode);
                        }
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
            return NotificationMaterialColorExImpl.this.new AnonymousClass1(continuation);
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
                StateFlow currentMaterialColorMode = NotificationMaterialColorExImpl.this.materialColorModeController.getCurrentMaterialColorMode();
                NotificationMaterialColorExImpl notificationMaterialColorExImpl = NotificationMaterialColorExImpl.this;
                C07781 c07781 = new C07781(0);
                c07781.this$0 = notificationMaterialColorExImpl;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (currentMaterialColorMode.collect(c07781, this) == coroutine_suspended) {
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
    /* renamed from: com.oplus.systemui.notification.row.material.NotificationMaterialColorExImpl$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.notification.row.material.NotificationMaterialColorExImpl$2$1, reason: invalid class name */
        /* loaded from: classes.dex */
        final class AnonymousClass1 extends SuspendLambda implements Function3 {
            /* synthetic */ int I$0;
            /* synthetic */ boolean Z$0;
            int label;

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int iIntValue = ((Number) obj2).intValue();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
                anonymousClass1.Z$0 = zBooleanValue;
                anonymousClass1.I$0 = iIntValue;
                return anonymousClass1.invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x0017  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                /*
                    r2 = this;
                    boolean r0 = r2.Z$0
                    int r1 = r2.I$0
                    kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r2.label
                    if (r2 != 0) goto L1d
                    kotlin.ResultKt.throwOnFailure(r3)
                    if (r0 == 0) goto L17
                    r2 = 1
                    if (r1 == r2) goto L18
                    r3 = 2
                    if (r1 != r3) goto L17
                    goto L18
                L17:
                    r2 = 0
                L18:
                    java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
                    return r2
                L1d:
                    java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                    okio.Path$$ExternalSyntheticBUOutline0.m$1(r2)
                    r2 = 0
                    return r2
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.row.material.NotificationMaterialColorExImpl.AnonymousClass2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return NotificationMaterialColorExImpl.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.combine(NotificationMaterialColorExImpl.this.materialColorModeController.getUseReverseColor(), NotificationMaterialColorExImpl.this.materialColorModeController.getStatusBarState(), new AnonymousClass1(3, null)));
                NotificationMaterialColorExImpl notificationMaterialColorExImpl = NotificationMaterialColorExImpl.this;
                AnonymousClass1.C07781 c07781 = new AnonymousClass1.C07781(i2);
                c07781.this$0 = notificationMaterialColorExImpl;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowDistinctUntilChanged.collect(c07781, this) == coroutine_suspended) {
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
    /* renamed from: com.oplus.systemui.notification.row.material.NotificationMaterialColorExImpl$3, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return NotificationMaterialColorExImpl.this.new AnonymousClass3(continuation);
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
                StateFlow blurMode = NotificationMaterialColorExImpl.this.materialColorModeController.getBlurMode();
                NotificationMaterialColorExImpl notificationMaterialColorExImpl = NotificationMaterialColorExImpl.this;
                AnonymousClass1.C07781 c07781 = new AnonymousClass1.C07781(2);
                c07781.this$0 = notificationMaterialColorExImpl;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (blurMode.collect(c07781, this) == coroutine_suspended) {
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
    public final class Companion {
        public final boolean isSupported(Context context) {
            if (!GaussBlurUtils.isGaussBlurDisabled()) {
                ScrimControllerEx.Companion.getClass();
                if (!ScrimControllerEx.isThirdTheme && ScrimUtil.isMiddleOrHighAnimLevel(context, false)) {
                    return true;
                }
            }
            return false;
        }
    }

    public NotificationMaterialColorExImpl(Context context, NotificationMaterialColorModeController notificationMaterialColorModeController, MaterialColorApplier materialColorApplier, CoroutineScope coroutineScope, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5) {
        this.context = context;
        this.materialColorModeController = notificationMaterialColorModeController;
        this.materialColorApplier = materialColorApplier;
        this.coroutineScope = coroutineScope;
        this.panoramicAodRepository = lazy;
        this.notificationAodTransition = lazy2;
        this.materialUiModeController = lazy3;
        this.headsUpLayoutController = lazy4;
        this.viewBlurManager = lazy5;
        Boolean bool = Boolean.FALSE;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this._isCurrentMaterialColor = MutableStateFlow;
        this.isMaterialColor = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(MaterialColorMode.UNINITIATED);
        this._currentMaterialColor = MutableStateFlow2;
        this.currentMaterialColor = FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(bool);
        this._isKeyguardReverseColor = MutableStateFlow3;
        this.isKeyguardReverseColor = FlowKt.asStateFlow(MutableStateFlow3);
        MutableStateFlow MutableStateFlow4 = StateFlowKt.MutableStateFlow(NotificationBlurMode.UNINITIATED);
        this._blurMode = MutableStateFlow4;
        this.blurMode = FlowKt.asStateFlow(MutableStateFlow4);
        BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass1(null), 2);
        BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass2(null), 2);
        BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass3(null), 2);
    }

    public static final boolean isSupported(Context context) {
        return Companion.isSupported(context);
    }

    @Override // com.oplus.systemui.notification.row.material.NotificationMaterialColorEx
    public void applyColorModeForHeadsUp(ExpandableNotificationRow expandableNotificationRow, boolean z, boolean z2) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            String key = expandableNotificationRow.getKey();
            OplusExpandableViewEx oplusExpandableViewEx = expandableNotificationRow.mExpandableViewEx;
            MaterialColorMode materialColorMode = oplusExpandableViewEx != null ? oplusExpandableViewEx.getMaterialColorMode() : null;
            OplusExpandableViewEx oplusExpandableViewEx2 = expandableNotificationRow.mExpandableViewEx;
            NotificationBlurMode notificationBlurMode = oplusExpandableViewEx2 != null ? oplusExpandableViewEx2.getNotificationBlurMode() : null;
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("applyColorModeForHeadsUp key=", key, ", animate=", z2, ", color mode=");
            sbM.append(materialColorMode);
            sbM.append(", blur mode=");
            sbM.append(notificationBlurMode);
            Log.d("SystemUi--Notification", "NotificationMaterialColorExImpl-->".concat(sbM.toString()));
        }
        ((HeadsUpLayoutController) this.headsUpLayoutController.get()).notifyMaterialColorChanged(z2);
    }

    @Override // com.oplus.systemui.notification.row.material.NotificationMaterialColorEx
    public void applyColorModeForRow(ExpandableNotificationRow expandableNotificationRow, MaterialColorMode materialColorMode) {
        float panoramicAodProgress = ((OplusPanoramicAodCoreStartable) this.panoramicAodRepository.get()).getPanoramicAodProgress();
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "applyColorModeForRow key=" + expandableNotificationRow.getKey() + ", mode=" + materialColorMode + ",panoramicAodProgress=" + panoramicAodProgress, null, 8);
        Trace.beginSection("NotificationMaterialColorExImpl applyColorModeForRow");
        boolean zIsAnimating = ViewState.isAnimating(expandableNotificationRow, OplusExpandableViewStateExImpl.Companion.getANIMATION_COLOR_TRANSITION_PROPERTY());
        if (!expandableNotificationRow.isHeadsUpState() || !zIsAnimating) {
            this.materialColorApplier.applyColorMode(this.context, expandableNotificationRow, materialColorMode);
        }
        if (panoramicAodProgress != 0.0f) {
            ((NotificationAodTransition) this.notificationAodTransition.get()).notifyProgressChanged(expandableNotificationRow, panoramicAodProgress, "afterApplyColorMode");
        }
        android.os.Trace.endSection();
    }

    @Override // com.oplus.systemui.notification.row.material.NotificationMaterialColorEx
    public void applyColorTransition(ExpandableNotificationRow expandableNotificationRow, float f, float f2) {
        NotificationBackgroundView notificationBackgroundView;
        NotificationBackgroundViewExt ext;
        float f3;
        if (!expandableNotificationRow.isHeadsUpState() || !this.materialColorModeController.isMiddleOrHighAnimLevel || (notificationBackgroundView = expandableNotificationRow.mBackgroundNormal) == null || (ext = notificationBackgroundView.getExt()) == null) {
            return;
        }
        if ((f2 == 0.0f || f2 == 1.0f) && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            String key = expandableNotificationRow.getKey();
            OplusExpandableViewEx oplusExpandableViewEx = expandableNotificationRow.mExpandableViewEx;
            MaterialColorMode materialColorMode = oplusExpandableViewEx != null ? oplusExpandableViewEx.getMaterialColorMode() : null;
            OplusExpandableViewEx oplusExpandableViewEx2 = expandableNotificationRow.mExpandableViewEx;
            Log.d("SystemUi--Notification", "NotificationMaterialColorExImpl-->".concat("updateColorForHeadsUp key=" + key + ", color mode=" + materialColorMode + ", blur mode=" + (oplusExpandableViewEx2 != null ? oplusExpandableViewEx2.getNotificationBlurMode() : null) + ", progress=" + f2));
        }
        ViewBlurProxy viewBlurProxy = ext.getViewBlurProxy();
        if (viewBlurProxy != null) {
            ((ViewBlurManager) this.viewBlurManager.get()).refreshHeadsUpMotionMixByProgress(viewBlurProxy, f2);
        }
        MaterialColorMode materialColorMode2 = (MaterialColorMode) getCurrentMaterialColor().getValue();
        MaterialColorMode materialColorMode3 = MaterialColorMode.NORMAL_LIGHT;
        if (materialColorMode2 != materialColorMode3) {
            f3 = f2;
            this.materialColorApplier.applyColorTransition(this.context, expandableNotificationRow, materialColorMode2, materialColorMode3, f3);
        } else {
            f3 = f2;
        }
        Boolean boolIsStatusBarDarkChanged = NotificationMaterialColorModeController.Companion.isStatusBarDarkChanged(f, f3);
        if (boolIsStatusBarDarkChanged != null) {
            ext.refreshHeadsUpShadowUiStyle(boolIsStatusBarDarkChanged.booleanValue());
        }
    }

    @Override // com.oplus.systemui.notification.row.material.NotificationMaterialColorEx
    public StateFlow getBlurMode() {
        return this.blurMode;
    }

    @Override // com.oplus.systemui.notification.row.material.NotificationMaterialColorEx
    public NotificationBlurMode getBlurModeForRow(ExpandableNotificationRow expandableNotificationRow, boolean z) {
        return this.materialColorModeController.getMaterialBlurModeForRow(expandableNotificationRow, z);
    }

    @Override // com.oplus.systemui.notification.row.material.NotificationMaterialColorEx
    public MaterialColorMode getColorModeForRow(ExpandableNotificationRow expandableNotificationRow) {
        return this.materialColorModeController.getMaterialColorModeForRow(expandableNotificationRow, false);
    }

    @Override // com.oplus.systemui.notification.row.material.NotificationMaterialColorEx
    public StateFlow getCurrentMaterialColor() {
        return this.currentMaterialColor;
    }

    @Override // com.oplus.systemui.notification.row.material.NotificationMaterialColorEx
    public StateFlow isKeyguardReverseColor() {
        return this.isKeyguardReverseColor;
    }

    @Override // com.oplus.systemui.notification.row.material.NotificationMaterialColorEx
    public StateFlow isMaterialColor() {
        return this.isMaterialColor;
    }

    @Override // com.oplus.systemui.notification.row.material.NotificationMaterialColorEx
    public void updateColorOnModeChanged(ExpandableNotificationRow expandableNotificationRow) {
        ((NotificationMaterialUiModeController) this.materialUiModeController.get()).updateColorOnModeChanged(this.context, expandableNotificationRow, expandableNotificationRow.mRowEx.getNotificationBlurMode());
    }

    @Override // com.oplus.systemui.notification.row.material.NotificationMaterialColorEx
    public void updateNotificationColorMode(List<? extends ExpandableView> list, AmbientState ambientState) {
        List<ExpandableNotificationRow> attachedChildren;
        MaterialColorMode materialColorMode = (MaterialColorMode) this.materialColorModeController.getCurrentMaterialColorMode().getValue();
        NotificationBlurMode notificationBlurMode = (NotificationBlurMode) getBlurMode().getValue();
        if (list != null) {
            for (ExpandableView expandableView : list) {
                if (expandableView instanceof ExpandableNotificationRow) {
                    ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) expandableView;
                    OplusExpandableViewStateEx oplusExpandableViewStateEx = expandableNotificationRow.getViewState().mExpandableViewStateEx;
                    if (oplusExpandableViewStateEx != null && (oplusExpandableViewStateEx.getNotificationBlurMode() != notificationBlurMode || oplusExpandableViewStateEx.getMaterialColorMode() == MaterialColorMode.UNINITIATED || (oplusExpandableViewStateEx.getMaterialColorMode() != materialColorMode && oplusExpandableViewStateEx.getMaterialColorMode() != MaterialColorMode.COLOR_NOTIFICATION))) {
                        MaterialColorMode materialColorModeForRow = this.materialColorModeController.getMaterialColorModeForRow(expandableNotificationRow, false);
                        if (expandableNotificationRow.mIsSummaryWithChildren && (attachedChildren = expandableNotificationRow.getAttachedChildren()) != null) {
                            for (ExpandableNotificationRow expandableNotificationRow2 : attachedChildren) {
                                OplusExpandableViewStateEx oplusExpandableViewStateEx2 = expandableNotificationRow2.getViewState().mExpandableViewStateEx;
                                if (oplusExpandableViewStateEx2 != null) {
                                    oplusExpandableViewStateEx2.setMaterialColorMode(materialColorModeForRow);
                                }
                                OplusExpandableViewStateEx oplusExpandableViewStateEx3 = expandableNotificationRow2.getViewState().mExpandableViewStateEx;
                                if (oplusExpandableViewStateEx3 != null) {
                                    oplusExpandableViewStateEx3.setNotificationBlurMode(notificationBlurMode);
                                }
                            }
                        }
                        oplusExpandableViewStateEx.setMaterialColorMode(materialColorModeForRow);
                        oplusExpandableViewStateEx.setNotificationBlurMode(notificationBlurMode);
                        if (oplusExpandableViewStateEx.getColorTransitionProgress() != 0.0f) {
                            oplusExpandableViewStateEx.setColorTransitionProgress(0.0f);
                        }
                    }
                }
            }
        }
    }

    @Override // com.oplus.systemui.notification.row.material.NotificationMaterialColorEx
    public void updateNotificationColorMode(ExpandableNotificationRow expandableNotificationRow) {
        OplusExpandableViewStateEx oplusExpandableViewStateEx = expandableNotificationRow.getViewState().mExpandableViewStateEx;
        if (oplusExpandableViewStateEx == null) {
            return;
        }
        MaterialColorMode materialColorModeForRow = this.materialColorModeController.getMaterialColorModeForRow(expandableNotificationRow, false);
        if (oplusExpandableViewStateEx.getMaterialColorMode() != materialColorModeForRow) {
            oplusExpandableViewStateEx.setMaterialColorMode(materialColorModeForRow);
        }
        NotificationBlurMode materialBlurModeForRow = this.materialColorModeController.getMaterialBlurModeForRow(expandableNotificationRow, false);
        if (oplusExpandableViewStateEx.getNotificationBlurMode() != materialBlurModeForRow) {
            oplusExpandableViewStateEx.setNotificationBlurMode(materialBlurModeForRow);
        }
        float f = (expandableNotificationRow.isHeadsUpState() && this.materialColorModeController.isMiddleOrHighAnimLevel && oplusExpandableViewStateEx.getMaterialColorMode().isNeedChangeColor() && ((Boolean) this.materialColorModeController.getStatusBarDark().getValue()).booleanValue()) ? 1.0f : 0.0f;
        if (oplusExpandableViewStateEx.getColorTransitionProgress() == f) {
            return;
        }
        oplusExpandableViewStateEx.setColorTransitionProgress(f);
    }
}
