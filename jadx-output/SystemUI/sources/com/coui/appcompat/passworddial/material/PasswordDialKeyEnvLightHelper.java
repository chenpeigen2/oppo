package com.coui.appcompat.passworddial.material;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticOutline0;
import com.coui.appcompat.passworddial.gesture.PasswordDialGestureLog;
import com.coui.appcompat.passworddial.material.PasswordDialKeyEnvLightHelper;
import com.coui.appcompat.passworddial.olivelink.PasswordDialEffectSwitchParamsHolder;
import com.coui.appcompat.passworddial.olivelink.PasswordDialKeyEnvLightParams;
import com.coui.appcompat.passworddial.olivelink.PasswordDialKeyEnvLightParamsHolder;
import com.oplus.view.OplusView;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PasswordDialKeyEnvLightHelper {
    public static final Companion Companion = new Companion();
    private static final String FQCN_RECEIVER_PARAMS = "com.oplus.view.envlight.EnvLightReceiverParams";
    private static final String FQCN_SOURCE_PARAMS = "com.oplus.view.envlight.EnvLightSourceParams";
    private static final String FQCN_UTIL = "com.oplus.view.envlight.EnvLightUtil";
    private static final String TAG = "PasswordDialEnvLight";
    private static final Class<Boolean> booleanType;
    private static final Lazy envLightUtilClass$delegate;
    private static final Class<Float> floatType;
    private static final Class<Integer> intType;
    private static final Lazy methodSetLightReceiverBasic$delegate;
    private static final Lazy methodSetLightReceiverUniformGlow$delegate;
    private static final Lazy receiverCtorUniform$delegate;
    private static final Lazy receiverParamsClass$delegate;
    private static final Lazy setEnvLightReceiverUtil$delegate;
    private static final Lazy setEnvLightSourceUtil$delegate;
    private static final Lazy sourceParamsClass$delegate;
    private static final Lazy sourceParamsCtor$delegate;
    private static final Lazy sourceSetAnchorX$delegate;
    private static final Lazy sourceSetAnchorY$delegate;
    private final View host;
    public float intensityFactor;
    public boolean receiverEnabled;
    public boolean sourceActive;
    public float scaleCompensation = 1.0f;
    public boolean receiverAllowedByHost = true;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final boolean access$isAvailable(Companion companion) {
            if (companion.getSetEnvLightSourceUtil() != null) {
                return ((companion.getSetEnvLightReceiverUtil() == null || companion.getReceiverCtorUniform() == null) && companion.getMethodSetLightReceiverUniformGlow() == null) ? false : true;
            }
            return false;
        }

        public static final Class access$loadClass(Companion companion, String str) {
            Object objM10817constructorimpl;
            companion.getClass();
            try {
                objM10817constructorimpl = Result.m10817constructorimpl(Class.forName(str));
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                Log.w(PasswordDialKeyEnvLightHelper.TAG, "Class not found: ".concat(str), thM10818exceptionOrNullimpl);
            }
            if (objM10817constructorimpl instanceof Result.Failure) {
                objM10817constructorimpl = null;
            }
            return (Class) objM10817constructorimpl;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static final Method access$loadUtilMethod(Companion companion, Class cls, String str, Class cls2) {
            Object objM10817constructorimpl;
            companion.getClass();
            try {
                objM10817constructorimpl = Result.m10817constructorimpl(cls.getMethod(str, View.class, cls2));
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                Log.w(PasswordDialKeyEnvLightHelper.TAG, cls.getName() + '.' + str + "(View, " + cls2.getName() + ") not found: " + thM10818exceptionOrNullimpl.getMessage(), thM10818exceptionOrNullimpl);
            }
            if (objM10817constructorimpl instanceof Result.Failure) {
                objM10817constructorimpl = null;
            }
            return (Method) objM10817constructorimpl;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Class<?> getEnvLightUtilClass() {
            return (Class) PasswordDialKeyEnvLightHelper.envLightUtilClass$delegate.getValue();
        }

        private final Method getMethodSetLightReceiverBasic() {
            return (Method) PasswordDialKeyEnvLightHelper.methodSetLightReceiverBasic$delegate.getValue();
        }

        private final Method getMethodSetLightReceiverUniformGlow() {
            return (Method) PasswordDialKeyEnvLightHelper.methodSetLightReceiverUniformGlow$delegate.getValue();
        }

        private final Constructor<? extends Object> getReceiverCtorUniform() {
            return (Constructor) PasswordDialKeyEnvLightHelper.receiverCtorUniform$delegate.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Class<?> getReceiverParamsClass() {
            return (Class) PasswordDialKeyEnvLightHelper.receiverParamsClass$delegate.getValue();
        }

        private final Method getSetEnvLightReceiverUtil() {
            return (Method) PasswordDialKeyEnvLightHelper.setEnvLightReceiverUtil$delegate.getValue();
        }

        private final Method getSetEnvLightSourceUtil() {
            return (Method) PasswordDialKeyEnvLightHelper.setEnvLightSourceUtil$delegate.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Class<?> getSourceParamsClass() {
            return (Class) PasswordDialKeyEnvLightHelper.sourceParamsClass$delegate.getValue();
        }

        private final Constructor<? extends Object> getSourceParamsCtor() {
            return (Constructor) PasswordDialKeyEnvLightHelper.sourceParamsCtor$delegate.getValue();
        }

        private final Method getSourceSetAnchorX() {
            return (Method) PasswordDialKeyEnvLightHelper.sourceSetAnchorX$delegate.getValue();
        }

        private final Method getSourceSetAnchorY() {
            return (Method) PasswordDialKeyEnvLightHelper.sourceSetAnchorY$delegate.getValue();
        }

        public static void logUnavailable(String str) {
            Log.d(PasswordDialKeyEnvLightHelper.TAG, str.concat(" unavailable — env-light SDK not on classpath"));
        }

        public static void setOptionalFloat(Object obj, String str, float f) {
            Object objM10817constructorimpl;
            try {
                objM10817constructorimpl = Result.m10817constructorimpl(obj.getClass().getMethod(str, PasswordDialKeyEnvLightHelper.floatType).invoke(obj, Float.valueOf(f)));
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x0088  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0091  */
        /* JADX WARN: Removed duplicated region for block: B:83:0x00f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean applyLightReceiver(android.view.View r9, boolean r10, int r11, float r12, float r13, float r14, float r15) {
            /*
                Method dump skipped, instructions count: 379
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.passworddial.material.PasswordDialKeyEnvLightHelper.Companion.applyLightReceiver(android.view.View, boolean, int, float, float, float, float):boolean");
        }

        public final boolean applyLightSource(View view, boolean z, int i, float f, float f2, float f3, float f4, float f5) {
            Object objM10817constructorimpl;
            Object objM10817constructorimpl2;
            Method setEnvLightSourceUtil = getSetEnvLightSourceUtil();
            if (setEnvLightSourceUtil == null) {
                logUnavailable("setEnvLightSource");
                return false;
            }
            if (!z) {
                try {
                    setEnvLightSourceUtil.invoke(null, view, null);
                    objM10817constructorimpl = Result.m10817constructorimpl(Boolean.TRUE);
                } catch (Throwable th) {
                    objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                if (thM10818exceptionOrNullimpl != null) {
                    Log.e(PasswordDialKeyEnvLightHelper.TAG, "applyLightSource(disable)", thM10818exceptionOrNullimpl);
                }
                return !(objM10817constructorimpl instanceof Result.Failure);
            }
            Constructor<? extends Object> sourceParamsCtor = getSourceParamsCtor();
            if (sourceParamsCtor == null) {
                logUnavailable("EnvLightSourceParams ctor");
                return false;
            }
            Method sourceSetAnchorX = getSourceSetAnchorX();
            if (sourceSetAnchorX == null) {
                logUnavailable("setAnchorX");
                return false;
            }
            Method sourceSetAnchorY = getSourceSetAnchorY();
            if (sourceSetAnchorY == null) {
                logUnavailable("setAnchorY");
                return false;
            }
            try {
                Object objNewInstance = sourceParamsCtor.newInstance(Boolean.valueOf(z), Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3));
                sourceSetAnchorX.invoke(objNewInstance, Float.valueOf(f4));
                sourceSetAnchorY.invoke(objNewInstance, Float.valueOf(f5));
                setEnvLightSourceUtil.invoke(null, view, objNewInstance);
                objM10817constructorimpl2 = Result.m10817constructorimpl(Boolean.TRUE);
            } catch (Throwable th2) {
                objM10817constructorimpl2 = Result.m10817constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable thM10818exceptionOrNullimpl2 = Result.m10818exceptionOrNullimpl(objM10817constructorimpl2);
            if (thM10818exceptionOrNullimpl2 != null) {
                Log.e(PasswordDialKeyEnvLightHelper.TAG, "applyLightSource", thM10818exceptionOrNullimpl2);
            }
            Boolean bool = Boolean.FALSE;
            if (objM10817constructorimpl2 instanceof Result.Failure) {
                objM10817constructorimpl2 = bool;
            }
            return ((Boolean) objM10817constructorimpl2).booleanValue();
        }
    }

    static {
        Class<Float> cls = Float.TYPE;
        cls.getClass();
        floatType = cls;
        Class<Boolean> cls2 = Boolean.TYPE;
        cls2.getClass();
        booleanType = cls2;
        Class<Integer> cls3 = Integer.TYPE;
        cls3.getClass();
        intType = cls3;
        sourceParamsClass$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.coui.appcompat.passworddial.material.PasswordDialKeyEnvLightHelper$Companion$sourceParamsClass$2
            @Override // kotlin.jvm.functions.Function0
            public final Class<?> invoke() {
                return PasswordDialKeyEnvLightHelper.Companion.access$loadClass(PasswordDialKeyEnvLightHelper.Companion, "com.oplus.view.envlight.EnvLightSourceParams");
            }
        });
        receiverParamsClass$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.coui.appcompat.passworddial.material.PasswordDialKeyEnvLightHelper$Companion$receiverParamsClass$2
            @Override // kotlin.jvm.functions.Function0
            public final Class<?> invoke() {
                return PasswordDialKeyEnvLightHelper.Companion.access$loadClass(PasswordDialKeyEnvLightHelper.Companion, "com.oplus.view.envlight.EnvLightReceiverParams");
            }
        });
        envLightUtilClass$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.coui.appcompat.passworddial.material.PasswordDialKeyEnvLightHelper$Companion$envLightUtilClass$2
            @Override // kotlin.jvm.functions.Function0
            public final Class<?> invoke() {
                return PasswordDialKeyEnvLightHelper.Companion.access$loadClass(PasswordDialKeyEnvLightHelper.Companion, "com.oplus.view.envlight.EnvLightUtil");
            }
        });
        setEnvLightSourceUtil$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.coui.appcompat.passworddial.material.PasswordDialKeyEnvLightHelper$Companion$setEnvLightSourceUtil$2
            @Override // kotlin.jvm.functions.Function0
            public final Method invoke() {
                Class sourceParamsClass;
                PasswordDialKeyEnvLightHelper.Companion companion = PasswordDialKeyEnvLightHelper.Companion;
                Class envLightUtilClass = companion.getEnvLightUtilClass();
                if (envLightUtilClass == null || (sourceParamsClass = companion.getSourceParamsClass()) == null) {
                    return null;
                }
                return PasswordDialKeyEnvLightHelper.Companion.access$loadUtilMethod(companion, envLightUtilClass, "setEnvLightSource", sourceParamsClass);
            }
        });
        setEnvLightReceiverUtil$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.coui.appcompat.passworddial.material.PasswordDialKeyEnvLightHelper$Companion$setEnvLightReceiverUtil$2
            @Override // kotlin.jvm.functions.Function0
            public final Method invoke() {
                Class receiverParamsClass;
                PasswordDialKeyEnvLightHelper.Companion companion = PasswordDialKeyEnvLightHelper.Companion;
                Class envLightUtilClass = companion.getEnvLightUtilClass();
                if (envLightUtilClass == null || (receiverParamsClass = companion.getReceiverParamsClass()) == null) {
                    return null;
                }
                return PasswordDialKeyEnvLightHelper.Companion.access$loadUtilMethod(companion, envLightUtilClass, "setEnvLightReceiver", receiverParamsClass);
            }
        });
        sourceParamsCtor$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.coui.appcompat.passworddial.material.PasswordDialKeyEnvLightHelper$Companion$sourceParamsCtor$2
            @Override // kotlin.jvm.functions.Function0
            public final Constructor<? extends Object> invoke() {
                Class sourceParamsClass = PasswordDialKeyEnvLightHelper.Companion.getSourceParamsClass();
                if (sourceParamsClass != null) {
                    return sourceParamsClass.getConstructor(PasswordDialKeyEnvLightHelper.booleanType, PasswordDialKeyEnvLightHelper.intType, PasswordDialKeyEnvLightHelper.floatType, PasswordDialKeyEnvLightHelper.floatType, PasswordDialKeyEnvLightHelper.floatType);
                }
                return null;
            }
        });
        sourceSetAnchorX$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.coui.appcompat.passworddial.material.PasswordDialKeyEnvLightHelper$Companion$sourceSetAnchorX$2
            @Override // kotlin.jvm.functions.Function0
            public final Method invoke() {
                Class sourceParamsClass = PasswordDialKeyEnvLightHelper.Companion.getSourceParamsClass();
                if (sourceParamsClass != null) {
                    return sourceParamsClass.getMethod("setAnchorX", PasswordDialKeyEnvLightHelper.floatType);
                }
                return null;
            }
        });
        sourceSetAnchorY$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.coui.appcompat.passworddial.material.PasswordDialKeyEnvLightHelper$Companion$sourceSetAnchorY$2
            @Override // kotlin.jvm.functions.Function0
            public final Method invoke() {
                Class sourceParamsClass = PasswordDialKeyEnvLightHelper.Companion.getSourceParamsClass();
                if (sourceParamsClass != null) {
                    return sourceParamsClass.getMethod("setAnchorY", PasswordDialKeyEnvLightHelper.floatType);
                }
                return null;
            }
        });
        receiverCtorUniform$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.coui.appcompat.passworddial.material.PasswordDialKeyEnvLightHelper$Companion$receiverCtorUniform$2
            @Override // kotlin.jvm.functions.Function0
            public final Constructor<? extends Object> invoke() {
                Object objM10817constructorimpl;
                try {
                    Class receiverParamsClass = PasswordDialKeyEnvLightHelper.Companion.getReceiverParamsClass();
                    objM10817constructorimpl = Result.m10817constructorimpl(receiverParamsClass != null ? receiverParamsClass.getConstructor(PasswordDialKeyEnvLightHelper.booleanType, PasswordDialKeyEnvLightHelper.intType, PasswordDialKeyEnvLightHelper.floatType, PasswordDialKeyEnvLightHelper.floatType) : null);
                } catch (Throwable th) {
                    objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                }
                return (Constructor) (objM10817constructorimpl instanceof Result.Failure ? null : objM10817constructorimpl);
            }
        });
        methodSetLightReceiverUniformGlow$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.coui.appcompat.passworddial.material.PasswordDialKeyEnvLightHelper$Companion$methodSetLightReceiverUniformGlow$2
            @Override // kotlin.jvm.functions.Function0
            public final Method invoke() throws NoSuchMethodException, SecurityException {
                try {
                    Class cls4 = Float.TYPE;
                    Method declaredMethod = OplusView.class.getDeclaredMethod("setEnvLightReceiver", View.class, Boolean.TYPE, Integer.TYPE, cls4, cls4, cls4, cls4);
                    declaredMethod.setAccessible(true);
                    return declaredMethod;
                } catch (NoSuchMethodException e) {
                    Log.w("PasswordDialEnvLight", "OplusView.setEnvLightReceiver(uniform+glow) not found", e);
                    return null;
                }
            }
        });
        methodSetLightReceiverBasic$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.coui.appcompat.passworddial.material.PasswordDialKeyEnvLightHelper$Companion$methodSetLightReceiverBasic$2
            @Override // kotlin.jvm.functions.Function0
            public final Method invoke() throws NoSuchMethodException, SecurityException {
                try {
                    Method declaredMethod = OplusView.class.getDeclaredMethod("setEnvLightReceiver", View.class, Boolean.TYPE, Integer.TYPE);
                    declaredMethod.setAccessible(true);
                    return declaredMethod;
                } catch (NoSuchMethodException e) {
                    Log.w("PasswordDialEnvLight", "OplusView.setEnvLightReceiver(basic) not found", e);
                    return null;
                }
            }
        });
    }

    public PasswordDialKeyEnvLightHelper(View view) {
        this.host = view;
    }

    public static void debugLog(String str) {
        PasswordDialGestureLog.INSTANCE.getClass();
        if (PasswordDialGestureLog.isDebugEnabled() || Log.isLoggable(TAG, 3)) {
            Log.d(TAG, str);
        }
    }

    public final void applySourceInternal(float f) {
        PasswordDialKeyEnvLightParams passwordDialKeyEnvLightParams = PasswordDialKeyEnvLightParamsHolder.INSTANCE.get();
        int width = this.host.getWidth();
        int height = this.host.getHeight();
        if (width < height) {
            width = height;
        }
        float sourceRadiusScale = passwordDialKeyEnvLightParams.getSourceRadiusScale() * width;
        float sourceRadiusMinDp = passwordDialKeyEnvLightParams.getSourceRadiusMinDp() * this.host.getResources().getDisplayMetrics().density;
        if (sourceRadiusScale < sourceRadiusMinDp) {
            sourceRadiusScale = sourceRadiusMinDp;
        }
        this.sourceActive = Companion.applyLightSource(this.host, true, passwordDialKeyEnvLightParams.getSourceColor().toArgb(), f, sourceRadiusScale / this.scaleCompensation, passwordDialKeyEnvLightParams.getSourceFalloff(), passwordDialKeyEnvLightParams.getSourceAnchorX(), passwordDialKeyEnvLightParams.getSourceAnchorY());
        invalidateHostAndNeighbors();
    }

    public final void disableEnvLight() {
        disableSource();
        disableReceiverOnly();
        this.host.invalidate();
    }

    public final void disableReceiverOnly() {
        if (this.receiverEnabled) {
            Companion.applyLightReceiver(this.host, false, 0, 0.0f, 2.0f, 2.0f, 3.0f);
            this.receiverEnabled = false;
        }
    }

    public final void disableSource() {
        if (!this.sourceActive) {
            this.intensityFactor = 0.0f;
            return;
        }
        Companion.applyLightSource(this.host, false, 0, 0.0f, 0.0f, 0.0f, 0.5f, 0.5f);
        this.sourceActive = false;
        this.intensityFactor = 0.0f;
        invalidateHostAndNeighbors();
        debugLog("disableSource");
    }

    public final float getCurrentIntensityFactor() {
        return this.intensityFactor;
    }

    public final void invalidateHostAndNeighbors() {
        this.host.invalidate();
        ViewParent parent = this.host.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            return;
        }
        viewGroup.invalidate();
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt != this.host) {
                childAt.invalidate();
            }
        }
    }

    public final void onDetached() {
        disableSource();
        if (this.receiverEnabled) {
            Companion.applyLightReceiver(this.host, false, 0, 0.0f, 2.0f, 2.0f, 3.0f);
            this.receiverEnabled = false;
        }
    }

    public final void refreshReceiver() {
        if (!this.receiverAllowedByHost) {
            disableReceiverOnly();
            debugLog("refreshReceiver skip: receiver disallowed by host (material alpha=0)");
            return;
        }
        Companion companion = Companion;
        if (!Companion.access$isAvailable(companion)) {
            debugLog("refreshReceiver skip: env light API unavailable");
            return;
        }
        if (!PasswordDialEffectSwitchParamsHolder.INSTANCE.get().getEnvLightEnabled()) {
            disableEnvLight();
            return;
        }
        if (this.host.getWidth() <= 0 || this.host.getHeight() <= 0) {
            debugLog("refreshReceiver skip: size not ready w=" + this.host.getWidth() + " h=" + this.host.getHeight());
            return;
        }
        PasswordDialKeyEnvLightParams passwordDialKeyEnvLightParams = PasswordDialKeyEnvLightParamsHolder.INSTANCE.get();
        float receiverCornerRadiusScale = passwordDialKeyEnvLightParams.getReceiverCornerRadiusScale() * this.host.getWidth();
        boolean zApplyLightReceiver = companion.applyLightReceiver(this.host, true, passwordDialKeyEnvLightParams.getReceiverBlendMode(), receiverCornerRadiusScale, passwordDialKeyEnvLightParams.getReceiverCornerSmooth(), passwordDialKeyEnvLightParams.getReceiverGlowIntensity(), this.host.getResources().getDisplayMetrics().density * passwordDialKeyEnvLightParams.getReceiverGlowThicknessDp());
        this.receiverEnabled = zApplyLightReceiver;
        StringBuilder sbM = NotificationPanelViewController$$ExternalSyntheticOutline0.m("refreshReceiver ok=", zApplyLightReceiver, " cornerRadius=", receiverCornerRadiusScale, " smooth=");
        sbM.append(passwordDialKeyEnvLightParams.getReceiverCornerSmooth());
        sbM.append(" glow=");
        sbM.append(passwordDialKeyEnvLightParams.getReceiverGlowIntensity());
        debugLog(sbM.toString());
    }

    public final void setReceiverAllowedByHost(boolean z) {
        if (this.receiverAllowedByHost == z) {
            return;
        }
        this.receiverAllowedByHost = z;
        if (z) {
            refreshReceiver();
        } else {
            disableReceiverOnly();
        }
    }

    public final void setScaleCompensation(float f) {
        if (f < 1.0f) {
            f = 1.0f;
        }
        this.scaleCompensation = f;
    }
}
