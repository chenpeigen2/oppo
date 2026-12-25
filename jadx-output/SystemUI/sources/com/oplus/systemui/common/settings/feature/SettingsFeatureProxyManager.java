package com.oplus.systemui.common.settings.feature;

import android.content.Context;
import com.oplusos.systemui.common.util.ThreadManager;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SettingsFeatureProxyManager {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SettingsFeatureProxyManager";
    private static volatile SettingsFeatureProxyManager sInstance;
    private final ArrayList<AbsSettingsFeatureProxy> mProxies = new ArrayList<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final SettingsFeatureProxyManager getInstance() {
            if (SettingsFeatureProxyManager.sInstance == null) {
                synchronized (SettingsFeatureProxyManager.class) {
                    if (SettingsFeatureProxyManager.sInstance == null) {
                        SettingsFeatureProxyManager.sInstance = new SettingsFeatureProxyManager();
                    }
                }
            }
            SettingsFeatureProxyManager settingsFeatureProxyManager = SettingsFeatureProxyManager.sInstance;
            settingsFeatureProxyManager.getClass();
            return settingsFeatureProxyManager;
        }
    }

    public static Unit $r8$lambda$MMBDWhSeE9YPt2D4WJEwRT8JAjI(SettingsFeatureProxyManager settingsFeatureProxyManager, Context context) {
        ArrayList<AbsSettingsFeatureProxy> arrayList = settingsFeatureProxyManager.mProxies;
        SettingsFeatureProxyManager$sendMsgs$1$1 settingsFeatureProxyManager$sendMsgs$1$1 = new SettingsFeatureProxyManager$sendMsgs$1$1();
        settingsFeatureProxyManager$sendMsgs$1$1.$context = context;
        VarHandle.storeStoreFence();
        arrayList.forEach(settingsFeatureProxyManager$sendMsgs$1$1);
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$UDR-0B8jioBrowO0pinGz2DTrHQ, reason: not valid java name */
    public static Unit m10173$r8$lambda$UDR0B8jioBrowO0pinGz2DTrHQ(SettingsFeatureProxyManager settingsFeatureProxyManager, String str, String str2, Context context) {
        ArrayList<AbsSettingsFeatureProxy> arrayList = settingsFeatureProxyManager.mProxies;
        SettingsFeatureProxyManager$deleteMsg$1$1 settingsFeatureProxyManager$deleteMsg$1$1 = new SettingsFeatureProxyManager$deleteMsg$1$1();
        settingsFeatureProxyManager$deleteMsg$1$1.$msgId = str;
        settingsFeatureProxyManager$deleteMsg$1$1.$pkgName = str2;
        settingsFeatureProxyManager$deleteMsg$1$1.$context = context;
        VarHandle.storeStoreFence();
        arrayList.removeIf(settingsFeatureProxyManager$deleteMsg$1$1);
        return Unit.INSTANCE;
    }

    public void deleteMsg(Context context, String str, String str2) {
        ThreadManager companion = ThreadManager.Companion.getInstance();
        SettingsFeatureProxyManager$$ExternalSyntheticLambda0 settingsFeatureProxyManager$$ExternalSyntheticLambda0 = new SettingsFeatureProxyManager$$ExternalSyntheticLambda0();
        settingsFeatureProxyManager$$ExternalSyntheticLambda0.f$0 = this;
        settingsFeatureProxyManager$$ExternalSyntheticLambda0.f$1 = str;
        settingsFeatureProxyManager$$ExternalSyntheticLambda0.f$2 = str2;
        settingsFeatureProxyManager$$ExternalSyntheticLambda0.f$3 = context;
        VarHandle.storeStoreFence();
        companion.postInThread(settingsFeatureProxyManager$$ExternalSyntheticLambda0);
    }

    public final void init(ArrayList<AbsSettingsFeatureProxy> arrayList) {
        this.mProxies.addAll(arrayList);
    }

    public void sendMsgs(Context context) {
        ThreadManager companion = ThreadManager.Companion.getInstance();
        SettingsFeatureProxyManager$$ExternalSyntheticLambda1 settingsFeatureProxyManager$$ExternalSyntheticLambda1 = new SettingsFeatureProxyManager$$ExternalSyntheticLambda1();
        settingsFeatureProxyManager$$ExternalSyntheticLambda1.f$0 = this;
        settingsFeatureProxyManager$$ExternalSyntheticLambda1.f$1 = context;
        VarHandle.storeStoreFence();
        companion.postInThread(settingsFeatureProxyManager$$ExternalSyntheticLambda1);
    }
}
