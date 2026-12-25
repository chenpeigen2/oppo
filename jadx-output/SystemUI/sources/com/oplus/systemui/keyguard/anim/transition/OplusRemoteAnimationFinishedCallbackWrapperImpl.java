package com.oplus.systemui.keyguard.anim.transition;

import android.content.Context;
import android.util.Log;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.RemoteAnimationTarget;
import android.window.ITransitionInfoExt;
import android.window.OplusTransitionExtendedInfo;
import android.window.TransitionInfo;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.anim.transition.OplusRemoteAnimationFinishedCallbackWrapper;
import com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0;
import com.oplus.base.ocrscanner.oseesdk.utils.ApplicationUtil$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusRemoteAnimationFinishedCallbackWrapperImpl extends OplusRemoteAnimationFinishedCallbackWrapper {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusRemoteAnimationRunnerWrapperImpl";
    private static final Lazy getAnimStartingPositionMethod$delegate;
    private static final Lazy getIsLaunchFromSpruceMethod$delegate;
    private static final Lazy transitionInfoExtField$delegate;
    private final Context context;
    private final IRemoteAnimationFinishedCallback originRunner;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        private final Method getGetAnimStartingPositionMethod() {
            return (Method) OplusRemoteAnimationFinishedCallbackWrapperImpl.getAnimStartingPositionMethod$delegate.getValue();
        }

        private final Method getGetIsLaunchFromSpruceMethod() {
            return (Method) OplusRemoteAnimationFinishedCallbackWrapperImpl.getIsLaunchFromSpruceMethod$delegate.getValue();
        }

        private final Field getTransitionInfoExtField() {
            return (Field) OplusRemoteAnimationFinishedCallbackWrapperImpl.transitionInfoExtField$delegate.getValue();
        }

        public final int[] getAnimStartingPosition(OplusTransitionExtendedInfo oplusTransitionExtendedInfo) {
            try {
                Method getAnimStartingPositionMethod = OplusRemoteAnimationFinishedCallbackWrapperImpl.Companion.getGetAnimStartingPositionMethod();
                Object objInvoke = getAnimStartingPositionMethod != null ? getAnimStartingPositionMethod.invoke(oplusTransitionExtendedInfo, null) : null;
                int[] iArr = objInvoke instanceof int[] ? (int[]) objInvoke : null;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "OplusRemoteAnimationRunnerWrapperImpl-->".concat("getAnimStartingPositionMethod ext=" + iArr));
                }
                return iArr;
            } catch (Throwable th) {
                Throwable thM = ApplicationUtil$$ExternalSyntheticOutline0.m(th);
                if (thM != null) {
                    OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("getAnimStartingPositionMethod err=", thM.getMessage(), OplusRemoteAnimationFinishedCallbackWrapperImpl.TAG);
                }
                return null;
            }
        }

        public final OplusTransitionExtendedInfo getExtInfo(TransitionInfo transitionInfo) {
            try {
                Field transitionInfoExtField = OplusRemoteAnimationFinishedCallbackWrapperImpl.Companion.getTransitionInfoExtField();
                Object obj = transitionInfoExtField != null ? transitionInfoExtField.get(transitionInfo) : null;
                ITransitionInfoExt iTransitionInfoExt = obj instanceof ITransitionInfoExt ? (ITransitionInfoExt) obj : null;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "OplusRemoteAnimationRunnerWrapperImpl-->".concat("getTransitionInfoExt ext=" + iTransitionInfoExt));
                }
                Object extendedInfo = iTransitionInfoExt != null ? iTransitionInfoExt.getExtendedInfo() : null;
                if (extendedInfo instanceof OplusTransitionExtendedInfo) {
                    return (OplusTransitionExtendedInfo) extendedInfo;
                }
                return null;
            } catch (Throwable th) {
                Throwable thM = ApplicationUtil$$ExternalSyntheticOutline0.m(th);
                if (thM != null) {
                    OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("getTransitionInfoExt err=", thM.getMessage(), OplusRemoteAnimationFinishedCallbackWrapperImpl.TAG);
                }
                return null;
            }
        }

        public final boolean getIsLaunchFromSpruce(OplusTransitionExtendedInfo oplusTransitionExtendedInfo) {
            try {
                Method getIsLaunchFromSpruceMethod = OplusRemoteAnimationFinishedCallbackWrapperImpl.Companion.getGetIsLaunchFromSpruceMethod();
                Object objInvoke = getIsLaunchFromSpruceMethod != null ? getIsLaunchFromSpruceMethod.invoke(oplusTransitionExtendedInfo, null) : null;
                Boolean bool = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "OplusRemoteAnimationRunnerWrapperImpl-->".concat("getIsLaunchFromSpruce=" + bool));
                }
                if (bool != null) {
                    return bool.booleanValue();
                }
                return false;
            } catch (Throwable th) {
                Throwable thM = ApplicationUtil$$ExternalSyntheticOutline0.m(th);
                if (thM != null) {
                    OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("getIsLaunchFromSpruce err=", thM.getMessage(), OplusRemoteAnimationFinishedCallbackWrapperImpl.TAG);
                }
                return false;
            }
        }
    }

    static {
        final int i = 0;
        transitionInfoExtField$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.keyguard.anim.transition.OplusRemoteAnimationFinishedCallbackWrapperImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return OplusRemoteAnimationFinishedCallbackWrapperImpl.transitionInfoExtField_delegate$lambda$6();
                    case 1:
                        return OplusRemoteAnimationFinishedCallbackWrapperImpl.getIsLaunchFromSpruceMethod_delegate$lambda$9();
                    default:
                        return OplusRemoteAnimationFinishedCallbackWrapperImpl.getAnimStartingPositionMethod_delegate$lambda$12();
                }
            }
        });
        final int i2 = 1;
        getIsLaunchFromSpruceMethod$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.keyguard.anim.transition.OplusRemoteAnimationFinishedCallbackWrapperImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return OplusRemoteAnimationFinishedCallbackWrapperImpl.transitionInfoExtField_delegate$lambda$6();
                    case 1:
                        return OplusRemoteAnimationFinishedCallbackWrapperImpl.getIsLaunchFromSpruceMethod_delegate$lambda$9();
                    default:
                        return OplusRemoteAnimationFinishedCallbackWrapperImpl.getAnimStartingPositionMethod_delegate$lambda$12();
                }
            }
        });
        final int i3 = 2;
        getAnimStartingPositionMethod$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.keyguard.anim.transition.OplusRemoteAnimationFinishedCallbackWrapperImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        return OplusRemoteAnimationFinishedCallbackWrapperImpl.transitionInfoExtField_delegate$lambda$6();
                    case 1:
                        return OplusRemoteAnimationFinishedCallbackWrapperImpl.getIsLaunchFromSpruceMethod_delegate$lambda$9();
                    default:
                        return OplusRemoteAnimationFinishedCallbackWrapperImpl.getAnimStartingPositionMethod_delegate$lambda$12();
                }
            }
        });
    }

    public OplusRemoteAnimationFinishedCallbackWrapperImpl(IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback, Context context) {
        super(iRemoteAnimationFinishedCallback);
        this.originRunner = iRemoteAnimationFinishedCallback;
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.reflect.Method getAnimStartingPositionMethod_delegate$lambda$12() {
        /*
            r0 = 0
            java.lang.Class<android.window.OplusTransitionExtendedInfo> r1 = android.window.OplusTransitionExtendedInfo.class
            java.lang.String r2 = "getAnimStartingPosition"
            r3 = 0
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch: java.lang.Throwable -> L19
            java.lang.reflect.Method r1 = r1.getDeclaredMethod(r2, r0)     // Catch: java.lang.Throwable -> L19
            r2 = 1
            r1.setAccessible(r2)     // Catch: java.lang.Throwable -> L19
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L17
            java.lang.Object r0 = kotlin.Result.m10817constructorimpl(r0)     // Catch: java.lang.Throwable -> L17
            goto L25
        L17:
            r0 = move-exception
            goto L1d
        L19:
            r1 = move-exception
            r4 = r1
            r1 = r0
            r0 = r4
        L1d:
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m10817constructorimpl(r0)
        L25:
            java.lang.Throwable r0 = kotlin.Result.m10818exceptionOrNullimpl(r0)
            if (r0 == 0) goto L36
            java.lang.String r0 = r0.getMessage()
            java.lang.String r2 = "getAnimStartingPositionMethod err="
            java.lang.String r3 = "OplusRemoteAnimationRunnerWrapperImpl"
            com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m(r2, r0, r3)
        L36:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.anim.transition.OplusRemoteAnimationFinishedCallbackWrapperImpl.getAnimStartingPositionMethod_delegate$lambda$12():java.lang.reflect.Method");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.reflect.Method getIsLaunchFromSpruceMethod_delegate$lambda$9() {
        /*
            r0 = 0
            java.lang.Class<android.window.OplusTransitionExtendedInfo> r1 = android.window.OplusTransitionExtendedInfo.class
            java.lang.String r2 = "getIsLaunchFromSpruce"
            r3 = 0
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch: java.lang.Throwable -> L19
            java.lang.reflect.Method r1 = r1.getDeclaredMethod(r2, r0)     // Catch: java.lang.Throwable -> L19
            r2 = 1
            r1.setAccessible(r2)     // Catch: java.lang.Throwable -> L19
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L17
            java.lang.Object r0 = kotlin.Result.m10817constructorimpl(r0)     // Catch: java.lang.Throwable -> L17
            goto L25
        L17:
            r0 = move-exception
            goto L1d
        L19:
            r1 = move-exception
            r4 = r1
            r1 = r0
            r0 = r4
        L1d:
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m10817constructorimpl(r0)
        L25:
            java.lang.Throwable r0 = kotlin.Result.m10818exceptionOrNullimpl(r0)
            if (r0 == 0) goto L37
            java.lang.String r0 = r0.getMessage()
            java.lang.String r2 = "transitionInfoExtField err="
            java.lang.String r3 = "OplusRemoteAnimationRunnerWrapperImpl"
            com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m(r2, r0, r3)
        L37:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.anim.transition.OplusRemoteAnimationFinishedCallbackWrapperImpl.getIsLaunchFromSpruceMethod_delegate$lambda$9():java.lang.reflect.Method");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.reflect.Field transitionInfoExtField_delegate$lambda$6() {
        /*
            r0 = 0
            java.lang.Class<android.window.TransitionInfo> r1 = android.window.TransitionInfo.class
            java.lang.String r2 = "mExt"
            java.lang.reflect.Field r1 = r1.getDeclaredField(r2)     // Catch: java.lang.Throwable -> L16
            r2 = 1
            r1.setAccessible(r2)     // Catch: java.lang.Throwable -> L16
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L14
            java.lang.Object r0 = kotlin.Result.m10817constructorimpl(r0)     // Catch: java.lang.Throwable -> L14
            goto L22
        L14:
            r0 = move-exception
            goto L1a
        L16:
            r1 = move-exception
            r4 = r1
            r1 = r0
            r0 = r4
        L1a:
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m10817constructorimpl(r0)
        L22:
            java.lang.Throwable r0 = kotlin.Result.m10818exceptionOrNullimpl(r0)
            if (r0 == 0) goto L34
            java.lang.String r0 = r0.getMessage()
            java.lang.String r2 = "transitionInfoExtField err="
            java.lang.String r3 = "OplusRemoteAnimationRunnerWrapperImpl"
            com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m(r2, r0, r3)
        L34:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.anim.transition.OplusRemoteAnimationFinishedCallbackWrapperImpl.transitionInfoExtField_delegate$lambda$6():java.lang.reflect.Field");
    }

    @Override // com.android.systemui.keyguard.anim.transition.OplusRemoteAnimationFinishedCallbackWrapper
    public IRemoteAnimationFinishedCallback getOriginRunner() {
        return this.originRunner;
    }

    @Override // com.android.systemui.keyguard.anim.transition.OplusRemoteAnimationFinishedCallbackWrapper
    public boolean isKeyguardToFrontTransitionInWorkshopDimming() {
        boolean z = AODDisplayUtil.getInstance(this.context).getAODProcessType() == 2001 && (getInfoFlags() & 2048) != 0;
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("isKeyguardToFrontTransitionInWorkshopDimming result=", TAG, z);
        return z;
    }

    @Override // com.android.systemui.keyguard.anim.transition.OplusRemoteAnimationFinishedCallbackWrapper
    public void onAnimationEnd() {
        getBundle().clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.keyguard.anim.transition.OplusRemoteAnimationFinishedCallbackWrapper
    public void onAnimationStartForNewTransition(TransitionInfo transitionInfo, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3) {
        Object objM10817constructorimpl;
        int i;
        try {
            setInfoFlags(transitionInfo.getFlags());
            OplusTransitionExtendedInfo extInfo = Companion.getExtInfo(transitionInfo);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                StringBuilder sb = new StringBuilder("OplusRemoteAnimationRunnerWrapperImpl-->");
                String string = remoteAnimationTargetArr != null ? Arrays.toString(remoteAnimationTargetArr) : null;
                sb.append("parseTransitionInfoForNewAnimation for occlude, apps=" + string + " extInfo=" + extInfo + " infoFlags= " + getInfoFlags());
                Log.d("SystemUi--Keyguard", sb.toString());
            }
            if (extInfo != null) {
                boolean isLaunchFromSpruce = extInfo.getIsLaunchFromSpruce();
                int[] animStartingPosition = extInfo.getAnimStartingPosition();
                i = isLaunchFromSpruce;
                if (animStartingPosition != null) {
                    getBundle().putIntArray(OplusRemoteAnimationFinishedCallbackWrapper.KEY_ANIM_START_POSITION, animStartingPosition);
                    i = isLaunchFromSpruce;
                }
            } else {
                i = 0;
            }
            getBundle().putInt(OplusRemoteAnimationFinishedCallbackWrapper.KEY_ANIM_TYPE, i);
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("parseTransitionInfoForNewAnimation err=", thM10818exceptionOrNullimpl.getMessage(), TAG);
        }
    }
}
