package com.oplus.keyguard.plugin;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.keyguard.CommonConstants;
import com.oplus.keyguard.IOplusStyleBase;
import com.oplus.keyguard.IOplusStyleBaseCallback;
import com.oplus.keyguard.IOplusStyleKeyguard;
import com.oplus.keyguard.comm.OplusStylePluginComm;
import com.oplus.keyguard.compat.content.CompatContext;
import com.oplus.keyguard.plugin.KeyguardStyleDescriptor;
import com.oplus.keyguard.util.ext.ContextExtKt;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$keyguardStyleCallback$1;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Constructor;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardPlugin implements IOplusStyleKeyguard {
    public static final Companion Companion = new Companion();
    private static final String TAG = "KeyguardPlugin";
    private final PluginCommandDispatcher dispatcher;
    public int loadedSetupScope;
    private final KeyguardPlugin$pluginCallback$1 pluginCallback;
    private final ViewGroup pluginContainer;
    private IOplusStyleBase pluginInstance;
    private OplusStylePluginComm.IPluginProvider pluginProvider;
    private final KeyguardStyleDescriptor styleDescriptor;
    private final ClockPlugin clockPlugin = new ClockPlugin();
    private final WidgetPlugin widgetPlugin = new WidgetPlugin();
    private final BaseUIPlugin baseUIPlugin = new BaseUIPlugin();
    private final CopyOnWriteArrayList<IOplusStyleKeyguard.Callback> callbacks = new CopyOnWriteArrayList<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public KeyguardPlugin(ViewGroup viewGroup) {
        this.pluginContainer = viewGroup;
        KeyguardPlugin$pluginCallback$1 keyguardPlugin$pluginCallback$1 = new KeyguardPlugin$pluginCallback$1();
        keyguardPlugin$pluginCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.pluginCallback = keyguardPlugin$pluginCallback$1;
        this.styleDescriptor = new KeyguardStyleDescriptor(new KeyguardPlugin$styleDescriptor$1(2, this, KeyguardPlugin.class, "sendCommand", "sendCommand(Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;", 0));
        this.dispatcher = new PluginCommandDispatcher(TAG);
    }

    public final void blockRender() {
        this.clockPlugin.sendCommand("blockRender", null);
    }

    public final BaseUIPlugin getBaseUIPlugin() {
        return this.baseUIPlugin;
    }

    public final ClockPlugin getClockPlugin() {
        return this.clockPlugin;
    }

    @Override // com.oplus.keyguard.IOplusStyleKeyguard
    public String getDumpMessage(String[] strArr) {
        Bundle bundle = new Bundle();
        bundle.putStringArray("args", strArr);
        Bundle bundleSendCommand = sendCommand("getDumpMessage", bundle);
        if (bundleSendCommand != null) {
            return bundleSendCommand.getString("dumpMessage");
        }
        return null;
    }

    @Override // com.oplus.keyguard.IOplusStyleKeyguard
    public String getStyleData() {
        Bundle bundle = new Bundle();
        bundle.putInt("styleDataSource", 1);
        Bundle bundleSendCommand = sendCommand("getStyleData", bundle);
        if (bundleSendCommand != null) {
            return bundleSendCommand.getString(CommonConstants.STYLE_DATA);
        }
        return null;
    }

    @Override // com.oplus.keyguard.IOplusStyleKeyguard
    public String getStyleDataForApply() {
        Bundle bundle = new Bundle();
        bundle.putInt("styleDataSource", 0);
        Bundle bundleSendCommand = sendCommand("getStyleData", bundle);
        if (bundleSendCommand != null) {
            return bundleSendCommand.getString(CommonConstants.STYLE_DATA);
        }
        return null;
    }

    public final KeyguardStyleDescriptor getStyleDescriptor() {
        return this.pluginInstance != null ? this.styleDescriptor : KeyguardStyleDescriptor.ReadOnlyKeyguardStyleDescriptor.INSTANCE;
    }

    @Override // com.oplus.keyguard.IOplusStyleKeyguard, com.oplus.keyguard.IOplusStyleBase
    public View getView(int i) {
        IOplusStyleBase iOplusStyleBase = this.pluginInstance;
        if (iOplusStyleBase != null) {
            return iOplusStyleBase.getView(i);
        }
        return null;
    }

    public final WidgetPlugin getWidgetPlugin() {
        return this.widgetPlugin;
    }

    @Override // com.oplus.keyguard.IOplusStyleKeyguard
    public void onAppConfigChanged(Configuration configuration) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("configuration", configuration);
        sendCommand("onAppConfigChanged", bundle);
    }

    @Override // com.oplus.keyguard.IOplusStyleKeyguard, com.oplus.keyguard.IOplusStyleBase
    public Bundle onCall(String str, Bundle bundle) {
        return sendCommand(str, bundle);
    }

    @Override // com.oplus.keyguard.IOplusStyleKeyguard, com.oplus.keyguard.IOplusStyleBase
    public void registerCallback(IOplusStyleBaseCallback iOplusStyleBaseCallback) {
        if (!(iOplusStyleBaseCallback instanceof IOplusStyleKeyguard.Callback)) {
            Path$$ExternalSyntheticBUOutline0.m("callback type must be IOplusStyleKeyguard.Callback");
        } else {
            if (this.callbacks.contains(iOplusStyleBaseCallback)) {
                return;
            }
            this.callbacks.add(iOplusStyleBaseCallback);
        }
    }

    public final void release() {
        IOplusStyleBase iOplusStyleBase = this.pluginInstance;
        if (iOplusStyleBase == null) {
            Log.d(TAG, "release: no plugin to unload");
            return;
        }
        Log.d(TAG, "release: pluginInstance=" + iOplusStyleBase);
        View view = iOplusStyleBase.getView(0);
        if (Intrinsics.areEqual(view != null ? view.getParent() : null, this.pluginContainer)) {
            this.pluginContainer.removeView(view);
        }
        iOplusStyleBase.onCall("release", null);
        iOplusStyleBase.unregisterCallback(this.pluginCallback);
        this.clockPlugin.release$keyguardPluginLibrary_release();
        this.widgetPlugin.release$keyguardPluginLibrary_release();
        this.baseUIPlugin.release$keyguardPluginLibrary_release();
        this.pluginInstance = null;
        this.pluginProvider = null;
        this.loadedSetupScope = 0;
        this.dispatcher.onPluginReleased();
    }

    public final Bundle sendCommand(String str, Bundle bundle) {
        return this.dispatcher.send(str, bundle, this.pluginInstance);
    }

    public final void setKgdUnlockToAodClockAnimEnabled(boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isKgdUnlockToAodClockAnimEnabled", z);
        sendCommand("setKgdUnlockToAodClockAnimEnabled", bundle);
    }

    @Override // com.oplus.keyguard.IOplusStyleKeyguard
    public void setStyleData(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(CommonConstants.STYLE_DATA, str);
        sendCommand("setStyleData", bundle);
    }

    @Override // com.oplus.keyguard.IOplusStyleKeyguard
    public void setSuperPowerSaveEnable(boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("superPowerSaveEnable", z);
        sendCommand("setSuperPowerSaveEnable", bundle);
    }

    public final void setUp(int i, int i2) {
        Object objM10817constructorimpl;
        Object objValueOf;
        IOplusStyleBase iOplusStyleBase = this.pluginInstance;
        if (iOplusStyleBase != null) {
            Log.w(TAG, "setUp: plugin has been loaded!");
            return;
        }
        Context contextCreatePackageContextCompat = ContextExtKt.createPackageContextCompat(this.pluginContainer.getContext(), "com.oplus.keyguard.clock.base", i);
        if (contextCreatePackageContextCompat != null) {
            Log.d(TAG, "setUp");
            try {
                ContextExtKt.decoratedPluginContext(this.pluginContainer.getContext(), contextCreatePackageContextCompat);
                Constructor<?> constructor = contextCreatePackageContextCompat.getClassLoader().loadClass("com.oplus.keyguard.KeyguardStylePluginProvider").getConstructor(Context.class, Context.class);
                constructor.setAccessible(true);
                Object objNewInstance = constructor.newInstance(this.pluginContainer.getContext(), contextCreatePackageContextCompat);
                OplusStylePluginComm oplusStylePluginComm = OplusStylePluginComm.INSTANCE;
                OplusStylePluginComm.IPluginProvider iPluginProviderAsProvider = oplusStylePluginComm.asProvider(objNewInstance);
                this.pluginProvider = iPluginProviderAsProvider;
                IOplusStyleBase iOplusStyleBaseAsPlugin = oplusStylePluginComm.asPlugin(iPluginProviderAsProvider, "com.oplus.keyguard.clock.base");
                View view = iOplusStyleBaseAsPlugin != null ? iOplusStyleBaseAsPlugin.getView(0) : null;
                if (view != null) {
                    this.pluginInstance = iOplusStyleBaseAsPlugin;
                    iOplusStyleBaseAsPlugin.registerCallback(this.pluginCallback);
                    setupSubPlugins(i2, iPluginProviderAsProvider);
                    Bundle bundle = new Bundle();
                    bundle.putInt("setupScope", i2);
                    iOplusStyleBaseAsPlugin.onCall("setUp", bundle);
                    this.pluginContainer.addView(view);
                    this.dispatcher.flushOnPluginLoaded(iOplusStyleBaseAsPlugin);
                    objValueOf = Unit.INSTANCE;
                } else {
                    objValueOf = Integer.valueOf(Log.w(TAG, "setUp: Plugin wrap failed, plugin=" + objNewInstance));
                }
                objM10817constructorimpl = Result.m10817constructorimpl(objValueOf);
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                Log.e(TAG, "setUp: Load plugin error", thM10818exceptionOrNullimpl);
            }
        } else {
            Log.e(TAG, "setUp: Plugin context create failed");
        }
        if (Intrinsics.areEqual(this.pluginInstance, iOplusStyleBase)) {
            return;
        }
        boolean z = this.pluginInstance != null;
        for (IOplusStyleKeyguard.Callback callback : CollectionsKt___CollectionsKt.toList(this.callbacks)) {
            if (z) {
                KeyguardStyleClockControllerImpl$keyguardStyleCallback$1 keyguardStyleClockControllerImpl$keyguardStyleCallback$1 = (KeyguardStyleClockControllerImpl$keyguardStyleCallback$1) callback;
                keyguardStyleClockControllerImpl$keyguardStyleCallback$1.getClass();
                IOplusStyleKeyguard.Callback.DefaultImpls.onKeyguardPluginLoadedSuccess(keyguardStyleClockControllerImpl$keyguardStyleCallback$1);
            } else {
                KeyguardStyleClockControllerImpl$keyguardStyleCallback$1 keyguardStyleClockControllerImpl$keyguardStyleCallback$12 = (KeyguardStyleClockControllerImpl$keyguardStyleCallback$1) callback;
                keyguardStyleClockControllerImpl$keyguardStyleCallback$12.getClass();
                IOplusStyleKeyguard.Callback.DefaultImpls.onKeyguardPluginUnavailable(keyguardStyleClockControllerImpl$keyguardStyleCallback$12);
            }
        }
    }

    @Override // com.oplus.keyguard.IOplusStyleKeyguard
    public void setWallpaperBitmap(Bitmap bitmap, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("wallpaperBitmap", bitmap);
        bundle2.putBundle("wallpaperBitmapOptionData", bundle);
        bundle2.putBoolean("isCacheCommand", false);
        sendCommand("setWallpaperBitmap", bundle2);
    }

    public final void setupSubPlugins(int i, OplusStylePluginComm.IPluginProvider iPluginProvider) {
        if ((i & 2) != 0 && (this.loadedSetupScope & 2) == 0) {
            this.clockPlugin.setUp$keyguardPluginLibrary_release(OplusStylePluginComm.INSTANCE.asPlugin(iPluginProvider, CommonConstants.PERSONALITY_CLOCKS_PKG_NAME));
        }
        if ((i & 4) != 0 && (this.loadedSetupScope & 4) == 0) {
            this.widgetPlugin.setUp$keyguardPluginLibrary_release(OplusStylePluginComm.INSTANCE.asPlugin(iPluginProvider, CommonConstants.WIDGETS_PLUGIN_PKG_NAME));
        }
        if ((i & 8) != 0 && (this.loadedSetupScope & 8) == 0) {
            this.baseUIPlugin.setUp$keyguardPluginLibrary_release(OplusStylePluginComm.INSTANCE.asPlugin(iPluginProvider, CommonConstants.BASE_UI_PLUGIN_CLASS_NAME));
        }
        int i2 = this.loadedSetupScope | i;
        this.loadedSetupScope = i2;
        Log.i(TAG, "setupSubPlugins: requested=" + i + " loaded=" + i2);
    }

    @Override // com.oplus.keyguard.IOplusStyleKeyguard
    public void transFrom(String str, int i, boolean z, boolean z2) {
        Bundle bundle = new Bundle();
        bundle.putString(CommonConstants.STYLE_DATA, str);
        bundle.putInt("transformTarget", i);
        bundle.putBoolean("excludeColorConfig", z);
        bundle.putBoolean("excludeFontHeight", z2);
        sendCommand("transFrom", bundle);
    }

    public final void unblockRender() {
        this.clockPlugin.sendCommand("unblockRender", null);
    }

    @Override // com.oplus.keyguard.IOplusStyleKeyguard, com.oplus.keyguard.IOplusStyleBase
    public void unregisterCallback(IOplusStyleBaseCallback iOplusStyleBaseCallback) {
        if (CollectionsKt___CollectionsKt.contains(this.callbacks, iOplusStyleBaseCallback)) {
            TypeIntrinsics.asMutableCollection(this.callbacks).remove(iOplusStyleBaseCallback);
        }
    }

    public final void transFrom(KeyguardPlugin keyguardPlugin, int i, boolean z, boolean z2) {
        transFrom(keyguardPlugin.getStyleDataForApply(), i, z, z2);
    }

    @Override // com.oplus.keyguard.IOplusStyleKeyguard
    public void setUp(int i) {
        if (!Intrinsics.areEqual(this.pluginContainer.getContext().getPackageName(), "com.android.systemui")) {
            setUp(CompatContext.getUserId(this.pluginContainer.getContext()), i);
        } else {
            Path$$ExternalSyntheticBUOutline0.m("In SystemUI use setUp(userId).");
        }
    }
}
