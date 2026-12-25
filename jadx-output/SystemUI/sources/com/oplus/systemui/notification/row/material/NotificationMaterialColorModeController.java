package com.oplus.systemui.notification.row.material;

import android.content.Context;
import android.util.Log;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.pipeline.data.repository.SuperPowerSaveRepository;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundView;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt;
import com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx;
import com.android.systemui.statusbar.phone.DarkIconDispatcherImpl;
import com.android.systemui.statusbar.phone.ScrimControllerEx;
import com.android.systemui.statusbar.phone.SysuiDarkIconDispatcher;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.kotlin.Quint;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.wallpaper.OplusLockscreenWallpaperDimmingHelper;
import com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager;
import com.oplus.util.OplusDarkModeUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationMaterialColorModeController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "MaterialColorController";
    private final MutableStateFlow _blurMode;
    private final MutableStateFlow _currentMaterialColorMode;
    private final MutableStateFlow _darkMode;
    private final MutableStateFlow _isWallpaperDimmingNotSupported;
    private final MutableStateFlow _isWallpaperInRegionB;
    private final MutableStateFlow _statusBarDark;
    private final MutableStateFlow _statusBarState;
    private final MutableStateFlow _useReverseColor;
    private final Lazy configurationControllerLazy;
    private final NotificationMaterialColorModeController$configurationListener$1 configurationListener;
    private final Context context;
    private final CoroutineScope coroutineScope;
    private MaterialColorMode currentMaterialColorModeValue;
    private final Flow isMaterialDisabled;
    public final boolean isMiddleOrHighAnimLevel;
    private final StateFlow statusBarDark;
    private final StateFlow statusBarState;
    private final StatusBarStateController statusBarStateController;
    private final NotificationMaterialColorModeController$statusBarStateListener$1 statusBarStateListener;
    private final SuperPowerSaveRepository superPowerSaveRepository;
    private final Lazy sysuiDarkIconDispatcher;
    private final OplusLockscreenWallpaperDimmingHelper.WallpaperDimmingSnapshotListener wallpaperDimmingSnapshotListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final Boolean isStatusBarDarkChanged(float f, float f2) {
            boolean z = ((double) f) >= 0.5d;
            boolean z2 = ((double) f2) >= 0.5d;
            if (z == z2) {
                return null;
            }
            return Boolean.valueOf(z2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.row.material.NotificationMaterialColorModeController$start$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        boolean Z$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.notification.row.material.NotificationMaterialColorModeController$start$1$1, reason: invalid class name and collision with other inner class name */
        final class C07791 extends SuspendLambda implements Function2 {
            final /* synthetic */ boolean $isWallpaperDimmingNotSupported;
            int label;
            final /* synthetic */ NotificationMaterialColorModeController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C07791(boolean z, NotificationMaterialColorModeController notificationMaterialColorModeController, Continuation continuation) {
                super(2, continuation);
                this.$isWallpaperDimmingNotSupported = z;
                this.this$0 = notificationMaterialColorModeController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C07791(this.$isWallpaperDimmingNotSupported, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C07791) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                if (this.$isWallpaperDimmingNotSupported != ((Boolean) this.this$0._isWallpaperDimmingNotSupported.getValue()).booleanValue()) {
                    this.this$0._isWallpaperDimmingNotSupported.setValue(Boxing.boxBoolean(this.$isWallpaperDimmingNotSupported));
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return NotificationMaterialColorModeController.this.new AnonymousClass1(continuation);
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
                boolean zAccess$isWallpaperDimmingNotSupported = NotificationMaterialColorModeController.access$isWallpaperDimmingNotSupported(NotificationMaterialColorModeController.this);
                MainCoroutineDispatcher main = Dispatchers.getMain();
                C07791 c07791 = new C07791(zAccess$isWallpaperDimmingNotSupported, NotificationMaterialColorModeController.this, null);
                this.Z$0 = zAccess$isWallpaperDimmingNotSupported;
                this.label = 1;
                if (BuildersKt.withContext(main, c07791, this) == coroutine_suspended) {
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
    /* renamed from: com.oplus.systemui.notification.row.material.NotificationMaterialColorModeController$start$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.notification.row.material.NotificationMaterialColorModeController$start$2$1, reason: invalid class name */
        /* loaded from: classes.dex */
        final class AnonymousClass1 extends SuspendLambda implements Function6 {
            /* synthetic */ int I$0;
            /* synthetic */ boolean Z$0;
            /* synthetic */ boolean Z$1;
            /* synthetic */ boolean Z$2;
            /* synthetic */ boolean Z$3;
            int label;

            public AnonymousClass1(Continuation continuation) {
                super(6, continuation);
            }

            @Override // kotlin.jvm.functions.Function6
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                int iIntValue = ((Number) obj).intValue();
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                boolean zBooleanValue3 = ((Boolean) obj4).booleanValue();
                boolean zBooleanValue4 = ((Boolean) obj5).booleanValue();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1((Continuation) obj6);
                anonymousClass1.I$0 = iIntValue;
                anonymousClass1.Z$0 = zBooleanValue;
                anonymousClass1.Z$1 = zBooleanValue2;
                anonymousClass1.Z$2 = zBooleanValue3;
                anonymousClass1.Z$3 = zBooleanValue4;
                return anonymousClass1.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                int i = this.I$0;
                boolean z = this.Z$0;
                boolean z2 = this.Z$1;
                boolean z3 = this.Z$2;
                boolean z4 = this.Z$3;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return new Quint(Boxing.boxInt(i), Boxing.boxBoolean(z), Boxing.boxBoolean(z2), Boxing.boxBoolean(z3), Boxing.boxBoolean(z4));
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.notification.row.material.NotificationMaterialColorModeController$start$2$2, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        final class C07802 extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ NotificationMaterialColorModeController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C07802(NotificationMaterialColorModeController notificationMaterialColorModeController, Continuation continuation) {
                super(2, continuation);
                this.this$0 = notificationMaterialColorModeController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C07802 c07802 = new C07802(this.this$0, continuation);
                c07802.L$0 = obj;
                return c07802;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C07802) create((Quint) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Quint quint = (Quint) this.L$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                int iIntValue = ((Number) quint.first).intValue();
                boolean zBooleanValue = ((Boolean) quint.second).booleanValue();
                boolean zBooleanValue2 = ((Boolean) quint.third).booleanValue();
                boolean zBooleanValue3 = ((Boolean) quint.fourth).booleanValue();
                boolean zBooleanValue4 = ((Boolean) quint.fifth).booleanValue();
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("state changed: state: ", iIntValue, ", isDark=", ", reverse=", zBooleanValue);
                    KeyguardLogger$$ExternalSyntheticOutline0.m(", isMaterialDisabled=", ",isRegionB=", sbM, zBooleanValue2, zBooleanValue3);
                    SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("MaterialColorController-->", "SystemUi--Notification", sbM, zBooleanValue4);
                }
                NotificationMaterialColorModeController.access$updateBlurMode(this.this$0, iIntValue, zBooleanValue, zBooleanValue3, zBooleanValue2, zBooleanValue4);
                NotificationMaterialColorModeController.access$updateMaterialColorMode(this.this$0, iIntValue, zBooleanValue, zBooleanValue2, zBooleanValue3);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return NotificationMaterialColorModeController.this.new AnonymousClass2(continuation);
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
                Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.combine(NotificationMaterialColorModeController.this.getStatusBarState(), NotificationMaterialColorModeController.this.getDarkMode(), NotificationMaterialColorModeController.this.getUseReverseColor(), NotificationMaterialColorModeController.this.isMaterialDisabled, NotificationMaterialColorModeController.this.isWallpaperInRegionB(), new AnonymousClass1(null)));
                C07802 c07802 = new C07802(NotificationMaterialColorModeController.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(flowDistinctUntilChanged, c07802, this) == coroutine_suspended) {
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

    public NotificationMaterialColorModeController(Context context, Lazy lazy, StatusBarStateController statusBarStateController, CoroutineScope coroutineScope, SuperPowerSaveRepository superPowerSaveRepository, Lazy lazy2) {
        this.context = context;
        this.configurationControllerLazy = lazy;
        this.statusBarStateController = statusBarStateController;
        this.coroutineScope = coroutineScope;
        this.superPowerSaveRepository = superPowerSaveRepository;
        this.sysuiDarkIconDispatcher = lazy2;
        MaterialColorMode materialColorMode = MaterialColorMode.UNINITIATED;
        this.currentMaterialColorModeValue = materialColorMode;
        this._currentMaterialColorMode = StateFlowKt.MutableStateFlow(materialColorMode);
        Boolean bool = Boolean.FALSE;
        this._useReverseColor = StateFlowKt.MutableStateFlow(bool);
        this._isWallpaperDimmingNotSupported = StateFlowKt.MutableStateFlow(Boolean.TRUE);
        this._isWallpaperInRegionB = StateFlowKt.MutableStateFlow(bool);
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Integer.valueOf(statusBarStateController.getState()));
        this._statusBarState = MutableStateFlow;
        this.statusBarState = MutableStateFlow;
        this._darkMode = StateFlowKt.MutableStateFlow(Boolean.valueOf(OplusDarkModeUtil.isNightMode(context)));
        this._blurMode = StateFlowKt.MutableStateFlow(NotificationBlurMode.UNINITIATED);
        this.isMiddleOrHighAnimLevel = ScrimUtil.isMiddleOrHighAnimLevel(context, false);
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this._statusBarDark = MutableStateFlow2;
        this.statusBarDark = FlowKt.asStateFlow(MutableStateFlow2);
        this.isMaterialDisabled = FlowKt.combine(superPowerSaveRepository.getSuperPowerSaveMode(), ScrimControllerEx.Companion.isThirdThemeMode(), new NotificationMaterialColorModeController$isMaterialDisabled$1(3, null));
        NotificationMaterialColorModeController$wallpaperDimmingSnapshotListener$1 notificationMaterialColorModeController$wallpaperDimmingSnapshotListener$1 = new NotificationMaterialColorModeController$wallpaperDimmingSnapshotListener$1();
        notificationMaterialColorModeController$wallpaperDimmingSnapshotListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wallpaperDimmingSnapshotListener = notificationMaterialColorModeController$wallpaperDimmingSnapshotListener$1;
        NotificationMaterialColorModeController$statusBarStateListener$1 notificationMaterialColorModeController$statusBarStateListener$1 = new NotificationMaterialColorModeController$statusBarStateListener$1();
        notificationMaterialColorModeController$statusBarStateListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.statusBarStateListener = notificationMaterialColorModeController$statusBarStateListener$1;
        NotificationMaterialColorModeController$configurationListener$1 notificationMaterialColorModeController$configurationListener$1 = new NotificationMaterialColorModeController$configurationListener$1();
        notificationMaterialColorModeController$configurationListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configurationListener = notificationMaterialColorModeController$configurationListener$1;
    }

    public static final boolean access$isWallpaperDimmingNotSupported(NotificationMaterialColorModeController notificationMaterialColorModeController) {
        notificationMaterialColorModeController.getClass();
        return !OplusLockscreenWallpaperDimmingHelper.INSTANCE.isWallpaperDimmingSupported(notificationMaterialColorModeController.context);
    }

    public static final void access$updateBlurMode(NotificationMaterialColorModeController notificationMaterialColorModeController, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        notificationMaterialColorModeController.getClass();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("calculateBlurMode: state=", i, ", isDark=", ", isMaterialDisabled=", z);
            KeyguardLogger$$ExternalSyntheticOutline0.m(", isRegionA=", ", isRegionB=", sbM, z2, z3);
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("MaterialColorController-->", "SystemUi--Notification", sbM, z4);
        }
        NotificationBlurMode notificationBlurMode = (z2 || !NotificationMaterialColorExImpl.Companion.isSupported(notificationMaterialColorModeController.context)) ? z ? NotificationBlurMode.NO_BLUR_DARK : NotificationBlurMode.NO_BLUR_LIGHT : (i == 1 || i == 2) ? z3 ? NotificationBlurMode.WALLPAPER_A : NotificationBlurMode.WALLPAPER_B : z ? NotificationBlurMode.SHADE_DARK : NotificationBlurMode.SHADE_LIGHT;
        if (notificationMaterialColorModeController.getBlurMode().getValue() != notificationBlurMode) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "MaterialColorController-->".concat("updateBlurMode: blurMode mode=" + notificationBlurMode + ", last=" + notificationMaterialColorModeController.getBlurMode().getValue()));
            }
            notificationMaterialColorModeController._blurMode.setValue(notificationBlurMode);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void access$updateMaterialColorMode(com.oplus.systemui.notification.row.material.NotificationMaterialColorModeController r5, int r6, boolean r7, boolean r8, boolean r9) {
        /*
            java.lang.String r0 = "MaterialColorController-->"
            java.lang.String r1 = "SystemUi--Notification"
            java.lang.String r2 = "Notification"
            if (r9 != 0) goto L4c
            com.oplus.systemui.notification.row.material.NotificationMaterialColorExImpl$Companion r3 = com.oplus.systemui.notification.row.material.NotificationMaterialColorExImpl.Companion
            android.content.Context r4 = r5.context
            boolean r3 = r3.isSupported(r4)
            if (r3 != 0) goto L13
            goto L4f
        L13:
            r9 = 1
            if (r6 == r9) goto L2d
            r9 = 2
            if (r6 == r9) goto L2d
            boolean r6 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r6 == 0) goto L2a
            boolean r6 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r2)
            if (r6 == 0) goto L2a
            java.lang.String r6 = "MaterialColorController-->calculateMaterialColorModeCommon: in Shade, use material"
            android.util.Log.d(r1, r6)
        L2a:
            com.oplus.systemui.notification.row.material.MaterialColorMode r6 = com.oplus.systemui.notification.row.material.MaterialColorMode.MATERIAL
            goto L6d
        L2d:
            boolean r6 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r6 == 0) goto L44
            boolean r6 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r2)
            if (r6 == 0) goto L44
            java.lang.String r6 = "calculateMaterialColorModeCommon: in lockscreen, darkMode: "
            java.lang.String r9 = ", useReverseColor="
            java.lang.String r6 = com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(r6, r9, r0, r7, r8)
            android.util.Log.d(r1, r6)
        L44:
            if (r8 == 0) goto L49
            com.oplus.systemui.notification.row.material.MaterialColorMode r6 = com.oplus.systemui.notification.row.material.MaterialColorMode.NORMAL_LIGHT
            goto L6d
        L49:
            com.oplus.systemui.notification.row.material.MaterialColorMode r6 = com.oplus.systemui.notification.row.material.MaterialColorMode.MATERIAL
            goto L6d
        L4c:
            r5.getClass()
        L4f:
            boolean r6 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r6 == 0) goto L66
            boolean r6 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r2)
            if (r6 == 0) goto L66
            java.lang.String r6 = "calculateMaterialColorModeCommon: normal color, darkMode: "
            java.lang.String r8 = ", isMaterialDisabled="
            java.lang.String r6 = com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(r6, r8, r0, r7, r9)
            android.util.Log.d(r1, r6)
        L66:
            if (r7 == 0) goto L6b
            com.oplus.systemui.notification.row.material.MaterialColorMode r6 = com.oplus.systemui.notification.row.material.MaterialColorMode.NORMAL_DARK
            goto L6d
        L6b:
            com.oplus.systemui.notification.row.material.MaterialColorMode r6 = com.oplus.systemui.notification.row.material.MaterialColorMode.NORMAL_LIGHT
        L6d:
            com.oplus.systemui.notification.row.material.MaterialColorMode r7 = r5.currentMaterialColorModeValue
            if (r7 == r6) goto L9c
            r5.currentMaterialColorModeValue = r6
            kotlinx.coroutines.flow.MutableStateFlow r7 = r5._currentMaterialColorMode
            r7.setValue(r6)
            boolean r6 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r6 == 0) goto L9c
            boolean r6 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r2)
            if (r6 == 0) goto L9c
            com.oplus.systemui.notification.row.material.MaterialColorMode r5 = r5.currentMaterialColorModeValue
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "updateMaterialColorMode: mode="
            r6.<init>(r7)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            java.lang.String r5 = r0.concat(r5)
            android.util.Log.d(r1, r5)
        L9c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.row.material.NotificationMaterialColorModeController.access$updateMaterialColorMode(com.oplus.systemui.notification.row.material.NotificationMaterialColorModeController, int, boolean, boolean, boolean):void");
    }

    public static final void access$updateReverseColorState(NotificationMaterialColorModeController notificationMaterialColorModeController, OplusLockscreenWallpaperDimmingHelper.WallpaperHsbRegion wallpaperHsbRegion, String str) {
        boolean z = wallpaperHsbRegion == OplusLockscreenWallpaperDimmingHelper.WallpaperHsbRegion.REGION_A;
        boolean z2 = wallpaperHsbRegion == OplusLockscreenWallpaperDimmingHelper.WallpaperHsbRegion.REGION_B;
        OplusWallpaperColorManager.INSTANCE.getClass();
        boolean z3 = OplusWallpaperColorManager.isLightColor;
        boolean z4 = z || z3;
        KeyguardUtils.Companion.getKeyguardUtils(notificationMaterialColorModeController.context).isUseReverseColor = z4;
        if (((Boolean) notificationMaterialColorModeController.getUseReverseColor().getValue()).booleanValue() != z4) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Object value = notificationMaterialColorModeController.getUseReverseColor().getValue();
                StringBuilder sb = new StringBuilder("updateReverseColorState reason=");
                sb.append(str);
                sb.append(", old=");
                sb.append(value);
                sb.append(", region=");
                sb.append(wallpaperHsbRegion);
                sb.append(", useReverse=");
                sb.append(z4);
                sb.append(", lightColor=");
                SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("MaterialColorController-->", "SystemUi--Notification", sb, z3);
            }
            notificationMaterialColorModeController._useReverseColor.setValue(Boolean.valueOf(z4));
        }
        if (((Boolean) notificationMaterialColorModeController.isWallpaperInRegionB().getValue()).booleanValue() != z2) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "MaterialColorController-->".concat("updateReverseBlurState reason=" + str + ", old=" + notificationMaterialColorModeController.isWallpaperInRegionB().getValue() + ", region=" + wallpaperHsbRegion + ", isRegionAB=" + z2));
            }
            notificationMaterialColorModeController._isWallpaperInRegionB.setValue(Boolean.valueOf(z2));
        }
    }

    public static final Boolean isStatusBarDarkChanged(float f, float f2) {
        return Companion.isStatusBarDarkChanged(f, f2);
    }

    public final StateFlow getBlurMode() {
        return this._blurMode;
    }

    public final StateFlow getCurrentMaterialColorMode() {
        return this._currentMaterialColorMode;
    }

    public final StateFlow getDarkMode() {
        return this._darkMode;
    }

    public final NotificationBlurMode getMaterialBlurModeForRow(ExpandableNotificationRow expandableNotificationRow, boolean z) {
        return ((z || (expandableNotificationRow != null && expandableNotificationRow.isHeadsUpState())) && this.isMiddleOrHighAnimLevel) ? ((Boolean) ScrimControllerEx.Companion.isThirdThemeMode().getValue()).booleanValue() ? ((Boolean) getDarkMode().getValue()).booleanValue() ? NotificationBlurMode.NO_BLUR_DARK : NotificationBlurMode.NO_BLUR_LIGHT : ((Boolean) this.statusBarDark.getValue()).booleanValue() ? NotificationBlurMode.HEADS_UP_MATERIAL_DARK : NotificationBlurMode.HEADS_UP_MATERIAL_LIGHT : (NotificationBlurMode) getBlurMode().getValue();
    }

    public final MaterialColorMode getMaterialColorModeForRow(ExpandableNotificationRow expandableNotificationRow, boolean z) {
        OplusExpandableNotificationRowEx oplusExpandableNotificationRowEx;
        NotificationBackgroundView notiBgView;
        NotificationBackgroundViewExt ext;
        return (expandableNotificationRow == null || (oplusExpandableNotificationRowEx = expandableNotificationRow.mRowEx) == null || (notiBgView = oplusExpandableNotificationRowEx.getNotiBgView()) == null || (ext = notiBgView.getExt()) == null || ext.noColorized()) ? (z || (expandableNotificationRow != null && expandableNotificationRow.isHeadsUpState())) ? (this.isMiddleOrHighAnimLevel && !((Boolean) ScrimControllerEx.Companion.isThirdThemeMode().getValue()).booleanValue() && ((Boolean) this.statusBarDark.getValue()).booleanValue()) ? MaterialColorMode.NORMAL_LIGHT : this.currentMaterialColorModeValue : this.currentMaterialColorModeValue : MaterialColorMode.COLOR_NOTIFICATION;
    }

    public final StateFlow getStatusBarDark() {
        return this.statusBarDark;
    }

    public final StateFlow getStatusBarState() {
        return this.statusBarState;
    }

    public final StateFlow getUseReverseColor() {
        return this._useReverseColor;
    }

    public final StateFlow isWallpaperDimmingNotSupported() {
        return this._isWallpaperDimmingNotSupported;
    }

    public final StateFlow isWallpaperInRegionB() {
        return this._isWallpaperInRegionB;
    }

    public final void start() {
        ((ConfigurationController) this.configurationControllerLazy.get()).addCallback(this.configurationListener);
        this.statusBarStateController.addCallback(this.statusBarStateListener);
        OplusLockscreenWallpaperDimmingHelper.INSTANCE.setSnapshotListener(this.wallpaperDimmingSnapshotListener);
        BuildersKt.launch$default(this.coroutineScope, Dispatchers.getIO(), null, new AnonymousClass1(null), 2);
        BuildersKt.launch$default(this.coroutineScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass2(null), 2);
        if (this.isMiddleOrHighAnimLevel) {
            this._statusBarDark.setValue(Boolean.valueOf(((double) ((SysuiDarkIconDispatcher.DarkChange) FlowKt.asStateFlow(((DarkIconDispatcherImpl) ((SysuiDarkIconDispatcher) this.sysuiDarkIconDispatcher.get())).mDarkChangeFlow).getValue()).darkIntensity) >= 0.5d));
            BuildersKt.launch$default(this.coroutineScope, Dispatchers.getMain().getImmediate(), null, new NotificationMaterialColorModeController$startStatusBarDarkCollection$1(this, null), 2);
        }
    }
}
