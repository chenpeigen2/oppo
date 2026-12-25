package com.oplus.systemui.navigationbar.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.hardware.display.DisplayManager;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.notification.collection.NotificationResolverEx;
import com.oplus.systemui.navigationbar.observer.OplusHomeButtonWakeUpOcrDialogObserver;
import com.oplus.systemui.navigationbar.observer.OplusHomeButtonWakeUpOcrObserver;
import com.oplus.systemui.navigationbar.observer.OplusHomeHandleWakeUpOcrDialogObserver;
import com.oplus.systemui.navigationbar.observer.OplusHomeHandleWakeUpOcrObserver;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.NavBarFeatureOption;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusNavBarUtils {
    private static final String TAG = "OplusNavBarUtils";
    public static boolean mFoldState;
    public static boolean mTaskbarEnable;
    public static final OplusNavBarUtils INSTANCE = new OplusNavBarUtils();
    private static final Lazy isSupportExternalTaskBar$delegate = LazyKt__LazyJVMKt.lazy(new OplusNavBarUtils$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.navigationbar.utils.OplusNavBarUtils$getPackageIcon$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ String $pkg;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$pkg = str;
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$pkg, this.$callback, continuation);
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
                NotificationResolverEx notificationResolverEx = (NotificationResolverEx) DependencyEx.sDependency.getDependency(NotificationResolverEx.class);
                String str = this.$pkg;
                this.label = 1;
                obj = notificationResolverEx.getPackageIcon(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            this.$callback.invoke((Drawable) obj);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.navigationbar.utils.OplusNavBarUtils$getPackageIconBlock$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C21031 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $pkg;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21031(String str, Continuation continuation) {
            super(2, continuation);
            this.$pkg = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C21031(this.$pkg, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C21031) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            NotificationResolverEx notificationResolverEx = (NotificationResolverEx) DependencyEx.sDependency.getDependency(NotificationResolverEx.class);
            String str = this.$pkg;
            this.label = 1;
            Object packageIcon = notificationResolverEx.getPackageIcon(str, this);
            return packageIcon == coroutine_suspended ? coroutine_suspended : packageIcon;
        }
    }

    @SuppressLint({"NewApi"})
    public static final void compatEdgeToEdge(Window window) {
        if (window != null) {
            window.setNavigationBarContrastEnforced(false);
            View decorView = window.getDecorView();
            if (decorView != null) {
                decorView.setOnApplyWindowInsetsListener(OplusNavBarUtils$compatEdgeToEdge$1$1.INSTANCE);
            }
        }
    }

    public static final void getPackageIcon(String str, Function1 function1) {
        BuildersKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new AnonymousClass1(str, function1, null), 3);
    }

    public static final Drawable getPackageIconBlock(String str) {
        return (Drawable) BuildersKt.runBlocking(EmptyCoroutineContext.INSTANCE, new C21031(str, null));
    }

    public static final void invokedCallback(View view, OnBackInvokedDispatcher onBackInvokedDispatcher, OnBackInvokedCallback onBackInvokedCallback) {
        if (view != null) {
            OplusNavBarUtils$invokedCallback$1$1 oplusNavBarUtils$invokedCallback$1$1 = new OplusNavBarUtils$invokedCallback$1$1();
            oplusNavBarUtils$invokedCallback$1$1.$onBackInvokedDispatcher = onBackInvokedDispatcher;
            oplusNavBarUtils$invokedCallback$1$1.$onBackInvokedCallback = onBackInvokedCallback;
            oplusNavBarUtils$invokedCallback$1$1.$it = view;
            VarHandle.storeStoreFence();
            view.addOnAttachStateChangeListener(oplusNavBarUtils$invokedCallback$1$1);
            if (!view.isAttachedToWindow() || onBackInvokedDispatcher == null) {
                return;
            }
            onBackInvokedDispatcher.registerOnBackInvokedCallback(0, onBackInvokedCallback);
        }
    }

    public static final boolean isEnableExternalDisplay(Context context, int i) {
        DisplayManager displayManager;
        Display display;
        INSTANCE.getClass();
        return (!((Boolean) isSupportExternalTaskBar$delegate.getValue()).booleanValue() || i == 0 || (displayManager = (DisplayManager) context.getSystemService(DisplayManager.class)) == null || (display = displayManager.getDisplay(i)) == null || display.getType() != 2) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean isEnableOcrScreen() {
        /*
            boolean r0 = isSupportOcrScreen()
            java.lang.String r1 = "SystemUi--NavBar"
            java.lang.String r2 = "NavBar"
            r3 = 0
            if (r0 == 0) goto L57
            com.oplus.systemui.navigationbar.utils.OcrScreenCompatVersion r0 = com.oplus.systemui.navigationbar.utils.OcrScreenCompatVersion.INSTANCE
            r0.getClass()
            boolean r0 = com.oplus.systemui.navigationbar.utils.OcrScreenCompatVersion.isMetaDataSupport
            if (r0 != 0) goto L15
            goto L57
        L15:
            boolean r0 = com.oplus.systemui.navigationbar.utils.NavBarUtils.isVirtualKeyMode()
            boolean r4 = com.oplus.systemui.navigationbar.utils.NavBarUtils.isGestureSideMode()
            r5 = 1
            if (r0 == 0) goto L2a
            com.oplus.systemui.navigationbar.observer.OplusHomeButtonWakeUpOcrObserver r0 = com.oplus.systemui.navigationbar.observer.OplusHomeButtonWakeUpOcrObserver.INSTANCE
            r0.getClass()
            int r0 = com.oplus.systemui.navigationbar.observer.OplusHomeButtonWakeUpOcrObserver.oplusHomeButtonWakeUpOcrState
            if (r0 != r5) goto L2a
            goto L42
        L2a:
            boolean r0 = isHomeButtonEnableOcrDialog()
            if (r0 != 0) goto L42
            if (r4 == 0) goto L3c
            com.oplus.systemui.navigationbar.observer.OplusHomeHandleWakeUpOcrObserver r0 = com.oplus.systemui.navigationbar.observer.OplusHomeHandleWakeUpOcrObserver.INSTANCE
            r0.getClass()
            int r0 = com.oplus.systemui.navigationbar.observer.OplusHomeHandleWakeUpOcrObserver.OPLUS_HOME_HANDLE_WAKE_UP_OCR
            if (r0 != r5) goto L3c
            goto L42
        L3c:
            boolean r0 = isHomeHandleEnableOcrDialog()
            if (r0 == 0) goto L43
        L42:
            r3 = r5
        L43:
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r0 == 0) goto L56
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r2)
            if (r0 == 0) goto L56
            java.lang.String r0 = "isEnableOcrScreen: result = "
            java.lang.String r2 = "OplusNavBarUtils-->"
            com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0.m(r0, r2, r1, r3)
        L56:
            return r3
        L57:
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r0 == 0) goto L68
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r2)
            if (r0 == 0) goto L68
            java.lang.String r0 = "OplusNavBarUtils-->isEnableOcrScreen: not support OCR or metadata"
            android.util.Log.d(r1, r0)
        L68:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.navigationbar.utils.OplusNavBarUtils.isEnableOcrScreen():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean isFoldOpenNavBar(android.content.Context r6) {
        /*
            com.oplusos.systemui.common.feature.FeatureOption r0 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.FeatureOption.isSupportNavBarButtonsPosition()
            r1 = 0
            if (r0 == 0) goto L57
            com.oplus.systemui.navigationbar.observer.TaskbarSettingsOberver r0 = com.oplus.systemui.navigationbar.observer.TaskbarSettingsOberver.INSTANCE
            int r0 = r0.getTaskbarEnable()
            r2 = 1
            if (r2 != r0) goto L20
            com.oplusos.systemui.common.feature.NavBarFeatureOption r0 = com.oplusos.systemui.common.feature.NavBarFeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.NavBarFeatureOption.sIsSupportTaskbar
            if (r0 == 0) goto L20
            r0 = r2
            goto L21
        L20:
            r0 = r1
        L21:
            com.oplus.systemui.navigationbar.utils.OplusNavBarUtils.mTaskbarEnable = r0
            if (r0 == 0) goto L2e
            com.oplusos.systemui.navigationbar.devicestate.DeviceStateController r6 = com.oplusos.systemui.navigationbar.devicestate.DeviceStateController.getInstance()
            boolean r6 = r6.isOpenOrHalfOpen()
            goto L36
        L2e:
            android.content.res.Resources r6 = r6.getResources()
            boolean r6 = com.oplusos.systemui.common.utils.DeviceUtil.shouldUseLargeFoldConfig(r6)
        L36:
            com.oplus.systemui.navigationbar.utils.OplusNavBarUtils.mFoldState = r6
            boolean r0 = com.oplus.systemui.navigationbar.utils.OplusNavBarUtils.mTaskbarEnable
            java.lang.String r3 = "isFoldOpenNavBar taskbarEnable="
            java.lang.String r4 = ",foldState="
            java.lang.String r6 = com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m(r3, r4, r0, r6)
            r0 = 0
            r3 = 8
            java.lang.String r4 = "NavBar"
            java.lang.String r5 = "OplusNavBarUtils"
            com.oplusos.systemui.common.util.LogUtil.i$default(r4, r5, r6, r0, r3)
            boolean r6 = com.oplus.systemui.navigationbar.utils.OplusNavBarUtils.mFoldState
            if (r6 != 0) goto L56
            boolean r6 = com.oplusos.systemui.common.feature.FeatureOption.isTablet()
            if (r6 == 0) goto L57
        L56:
            return r2
        L57:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.navigationbar.utils.OplusNavBarUtils.isFoldOpenNavBar(android.content.Context):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean isFoldOpenNavigationLayout(android.content.Context r6) {
        /*
            com.oplusos.systemui.common.feature.FeatureOption r0 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.FeatureOption.isSupportNavBarButtonsPosition()
            r1 = 0
            if (r0 == 0) goto L60
            com.oplus.systemui.navigationbar.observer.TaskbarSettingsOberver r0 = com.oplus.systemui.navigationbar.observer.TaskbarSettingsOberver.INSTANCE
            int r0 = r0.getTaskbarEnable()
            r2 = 1
            if (r2 != r0) goto L20
            com.oplusos.systemui.common.feature.NavBarFeatureOption r0 = com.oplusos.systemui.common.feature.NavBarFeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.NavBarFeatureOption.sIsSupportTaskbar
            if (r0 == 0) goto L20
            r0 = r2
            goto L21
        L20:
            r0 = r1
        L21:
            com.oplus.systemui.navigationbar.utils.OplusNavBarUtils.mTaskbarEnable = r0
            if (r0 == 0) goto L2e
            com.oplusos.systemui.navigationbar.devicestate.DeviceStateController r6 = com.oplusos.systemui.navigationbar.devicestate.DeviceStateController.getInstance()
            boolean r6 = r6.isOpenOrHalfOpen()
            goto L36
        L2e:
            android.content.res.Resources r6 = r6.getResources()
            boolean r6 = com.oplusos.systemui.common.utils.DeviceUtil.shouldUseLargeFoldConfig(r6)
        L36:
            com.oplus.systemui.navigationbar.utils.OplusNavBarUtils.mFoldState = r6
            boolean r0 = com.oplus.systemui.navigationbar.utils.OplusNavBarUtils.mTaskbarEnable
            java.lang.String r3 = "isFoldOpenNavigationLayout() taskbarEnable="
            java.lang.String r4 = ",foldState="
            java.lang.String r6 = com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m(r3, r4, r0, r6)
            r0 = 0
            r3 = 8
            java.lang.String r4 = "NavBar"
            java.lang.String r5 = "OplusNavBarUtils"
            com.oplusos.systemui.common.util.LogUtil.i$default(r4, r5, r6, r0, r3)
            boolean r6 = com.oplus.systemui.navigationbar.utils.OplusNavBarUtils.mFoldState
            if (r6 != 0) goto L56
            boolean r6 = com.oplusos.systemui.common.feature.FeatureOption.isTablet()
            if (r6 == 0) goto L60
        L56:
            com.oplus.systemui.navigationbar.observer.NavButtonsPositionObserver r6 = com.oplus.systemui.navigationbar.observer.NavButtonsPositionObserver.INSTANCE
            r6.getClass()
            int r6 = com.oplus.systemui.navigationbar.observer.NavButtonsPositionObserver.navButtonPosition
            if (r6 != r2) goto L60
            return r2
        L60:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.navigationbar.utils.OplusNavBarUtils.isFoldOpenNavigationLayout(android.content.Context):boolean");
    }

    public static final boolean isHomeButtonEnableOcrDialog() {
        if (!NavBarUtils.isVirtualKeyMode()) {
            return false;
        }
        OplusHomeButtonWakeUpOcrDialogObserver.INSTANCE.getClass();
        if (OplusHomeButtonWakeUpOcrDialogObserver.oplusHomeButtonWakeUpOcrDialogState != 1) {
            return false;
        }
        OplusHomeButtonWakeUpOcrObserver.INSTANCE.getClass();
        return OplusHomeButtonWakeUpOcrObserver.oplusHomeButtonWakeUpOcrState == 0;
    }

    public static final boolean isHomeHandleEnableOcrDialog() {
        if (!NavBarUtils.isGestureSideMode() && !NavBarUtils.isGestureUpMode()) {
            return false;
        }
        OplusHomeHandleWakeUpOcrDialogObserver.INSTANCE.getClass();
        if (OplusHomeHandleWakeUpOcrDialogObserver.OPLUS_HOME_HANDLE_WAKE_UP_OCR_Dialog != 1) {
            return false;
        }
        OplusHomeHandleWakeUpOcrObserver.INSTANCE.getClass();
        return OplusHomeHandleWakeUpOcrObserver.OPLUS_HOME_HANDLE_WAKE_UP_OCR == 0;
    }

    public static final boolean isSupportOcrScreen() {
        NavBarFeatureOption.INSTANCE.getClass();
        if (NavBarFeatureOption.sIsSupportTaskbar) {
            return false;
        }
        FeatureOption.INSTANCE.getClass();
        return !FeatureOption.isExpRegion();
    }

    public static final boolean isTrackpadFourFingerSwipe(MotionEvent motionEvent) {
        return motionEvent.getClassification() == 4 && motionEvent.getAxisValue(53) == 4.0f;
    }

    public static final boolean isTwoFingerSwipeTrackpadEvent(MotionEvent motionEvent) {
        return motionEvent.getSource() == 8194 && motionEvent.getToolType(0) == 1 && motionEvent.getClassification() == 3;
    }

    public static final boolean isEnableExternalDisplay(Display display) {
        if (display.getDisplayId() == 0) {
            return false;
        }
        INSTANCE.getClass();
        return ((Boolean) isSupportExternalTaskBar$delegate.getValue()).booleanValue() && display.getType() == 2;
    }
}
