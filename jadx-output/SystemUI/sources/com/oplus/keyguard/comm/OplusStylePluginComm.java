package com.oplus.keyguard.comm;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.oplus.keyguard.IOplusStyleBase;
import com.oplus.keyguard.IOplusStyleBaseCallback;
import java.lang.invoke.VarHandle;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.IntFunction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusStylePluginComm {
    public static final OplusStylePluginComm INSTANCE = new OplusStylePluginComm();
    private static final String TAG = "OplusStylePluginComm";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface IPluginProvider {
        Object get(String str);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class PluginProxy implements IOplusStyleBase {
        private IOplusStyleBaseCallback callback;
        private BiFunction<String, Bundle, Bundle> callbackDelegate;
        private BiPredicate<BiFunction<String, Bundle, Bundle>, Boolean> callbackRegisterMethod;
        private IntFunction<View> getViewMethod;
        private BiFunction<String, Bundle, Bundle> onCallMethod;

        public PluginProxy(Object obj) {
            Log.i(OplusStylePluginComm.TAG, "PluginProxy.init: transport=" + (obj != null ? obj.getClass().getSuperclass() : null));
            if (obj instanceof IntFunction) {
                this.getViewMethod = (IntFunction) obj;
            }
            if (obj instanceof BiFunction) {
                this.onCallMethod = (BiFunction) obj;
            }
            if (obj instanceof BiPredicate) {
                this.callbackRegisterMethod = (BiPredicate) obj;
            }
        }

        @Override // com.oplus.keyguard.IOplusStyleBase
        public View getView(int i) {
            IntFunction<View> intFunction = this.getViewMethod;
            if (intFunction != null) {
                return intFunction.apply(i);
            }
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "PluginProxy.getView: Get view fail with type ", OplusStylePluginComm.TAG);
            return null;
        }

        public final boolean isValid() {
            return (this.getViewMethod == null && this.onCallMethod == null && this.callbackRegisterMethod == null) ? false : true;
        }

        @Override // com.oplus.keyguard.IOplusStyleBase
        public Bundle onCall(String str, Bundle bundle) {
            BiFunction<String, Bundle, Bundle> biFunction = this.onCallMethod;
            if (biFunction != null) {
                return biFunction.apply(str, bundle != null ? bundle.deepCopy() : null);
            }
            ConstraintSet$$ExternalSyntheticOutline0.m("PluginProxy.onCall: Calling ", str, " fail", OplusStylePluginComm.TAG);
            return null;
        }

        @Override // com.oplus.keyguard.IOplusStyleBase
        public void registerCallback(IOplusStyleBaseCallback iOplusStyleBaseCallback) {
            BiPredicate<BiFunction<String, Bundle, Bundle>, Boolean> biPredicate = this.callbackRegisterMethod;
            if (biPredicate == null) {
                Log.w(OplusStylePluginComm.TAG, "PluginProxy.registerCallback: Register callback fail");
                return;
            }
            OplusStylePluginComm$PluginProxy$$ExternalSyntheticLambda0 oplusStylePluginComm$PluginProxy$$ExternalSyntheticLambda0 = new OplusStylePluginComm$PluginProxy$$ExternalSyntheticLambda0();
            oplusStylePluginComm$PluginProxy$$ExternalSyntheticLambda0.f$0 = iOplusStyleBaseCallback;
            VarHandle.storeStoreFence();
            if (biPredicate.test(oplusStylePluginComm$PluginProxy$$ExternalSyntheticLambda0, Boolean.TRUE)) {
                this.callback = iOplusStyleBaseCallback;
                this.callbackDelegate = oplusStylePluginComm$PluginProxy$$ExternalSyntheticLambda0;
            }
        }

        @Override // com.oplus.keyguard.IOplusStyleBase
        public void unregisterCallback(IOplusStyleBaseCallback iOplusStyleBaseCallback) {
            BiPredicate<BiFunction<String, Bundle, Bundle>, Boolean> biPredicate = this.callbackRegisterMethod;
            if (biPredicate == null) {
                Log.w(OplusStylePluginComm.TAG, "PluginProxy.unregisterCallback: Unregister callback fail");
                return;
            }
            BiFunction<String, Bundle, Bundle> biFunction = this.callbackDelegate;
            if (biFunction != null) {
                if (this.callback != iOplusStyleBaseCallback) {
                    biFunction = null;
                }
                if (biFunction != null && biPredicate.test(biFunction, Boolean.FALSE)) {
                    this.callback = null;
                    this.callbackDelegate = null;
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ProviderProxy implements IPluginProvider {
        private Function<String, Object> getMethod;

        public ProviderProxy(Object obj) {
            Log.i(OplusStylePluginComm.TAG, "ProviderProxy.init: transport=" + (obj != null ? obj.getClass().getSuperclass() : null));
            if (obj instanceof Function) {
                this.getMethod = (Function) obj;
            }
        }

        @Override // com.oplus.keyguard.comm.OplusStylePluginComm.IPluginProvider
        public Object get(String str) {
            Function<String, Object> function = this.getMethod;
            if (function != null) {
                return function.apply(str);
            }
            ConstraintSet$$ExternalSyntheticOutline0.m("ProviderProxy.get: Get ", str, " plugin fail", OplusStylePluginComm.TAG);
            return null;
        }

        public final boolean isValid() {
            return this.getMethod != null;
        }
    }

    public final IOplusStyleBase asPlugin(IPluginProvider iPluginProvider, String str) {
        Object obj;
        if (iPluginProvider == null || (obj = iPluginProvider.get(str)) == null) {
            return null;
        }
        return asPlugin(obj);
    }

    public final IPluginProvider asProvider(Object obj) {
        ProviderProxy providerProxy = new ProviderProxy(obj);
        if (providerProxy.isValid()) {
            return providerProxy;
        }
        return null;
    }

    public final IOplusStyleBase asPlugin(Object obj) {
        PluginProxy pluginProxy = new PluginProxy(obj);
        if (pluginProxy.isValid()) {
            return pluginProxy;
        }
        return null;
    }

    public final IOplusStyleBase asPlugin(Object obj, String str) {
        if (obj == null) {
            return null;
        }
        return asPlugin(asProvider(obj), str);
    }
}
