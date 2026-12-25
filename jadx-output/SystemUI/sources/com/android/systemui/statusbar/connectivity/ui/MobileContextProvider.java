package com.android.systemui.statusbar.connectivity.ui;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.telephony.SubscriptionInfo;
import android.view.ContextThemeWrapper;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.demomode.DemoMode;
import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.statusbar.connectivity.NetworkController;
import com.android.systemui.statusbar.connectivity.NetworkControllerImpl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MobileContextProvider implements Dumpable, DemoMode {
    public static final Companion Companion = new Companion();
    private Integer demoMcc;
    private Integer demoMnc;
    private final DemoModeController demoModeController;
    private final MobileContextProvider$signalCallback$1 signalCallback;
    private final Map<Integer, SubscriptionInfo> subscriptions = new LinkedHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public MobileContextProvider(NetworkController networkController, DumpManager dumpManager, DemoModeController demoModeController) {
        this.demoModeController = demoModeController;
        MobileContextProvider$signalCallback$1 mobileContextProvider$signalCallback$1 = new MobileContextProvider$signalCallback$1();
        mobileContextProvider$signalCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.signalCallback = mobileContextProvider$signalCallback$1;
        ((NetworkControllerImpl) networkController).addCallback(mobileContextProvider$signalCallback$1);
        dumpManager.registerDumpable(this);
        demoModeController.addCallback((DemoMode) this);
    }

    @Override // com.android.systemui.demomode.DemoMode
    public List<String> demoCommands() {
        return CollectionsKt__CollectionsJVMKt.listOf("network");
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public void dispatchDemoCommand(String str, Bundle bundle) {
        String string = bundle.getString("mccmnc");
        if (string == null) {
            return;
        }
        if (string.length() == 5 || string.length() == 6) {
            this.demoMcc = Integer.valueOf(Integer.parseInt(string.subSequence(0, 3).toString()));
            this.demoMnc = Integer.valueOf(Integer.parseInt(string.subSequence(3, string.length()).toString()));
        }
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("Subscriptions below will be inflated with a configuration context with MCC/MNC overrides");
        for (Map.Entry<Integer, SubscriptionInfo> entry : this.subscriptions.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            SubscriptionInfo value = entry.getValue();
            int mcc = value.getMcc();
            int mnc = value.getMnc();
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("  Subscription with subId(", iIntValue, mcc, ") with MCC/MNC(", "/");
            sbM.append(mnc);
            sbM.append(")");
            printWriter.println(sbM.toString());
        }
        Object obj = this.demoMcc;
        if (obj == null) {
            obj = "(none)";
        }
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("  MCC override: ", obj, printWriter);
        Object obj2 = this.demoMnc;
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("  MNC override: ", obj2 != null ? obj2 : "(none)", printWriter);
    }

    public final Context getMobileContextForSub(int i, Context context) {
        if (this.demoModeController.isInDemoMode) {
            Companion companion = Companion;
            Integer num = this.demoMcc;
            int iIntValue = num != null ? num.intValue() : 0;
            Integer num2 = this.demoMnc;
            int iIntValue2 = num2 != null ? num2.intValue() : 0;
            companion.getClass();
            Configuration configuration = new Configuration();
            configuration.mcc = iIntValue;
            configuration.mnc = iIntValue2;
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, context.getTheme());
            contextThemeWrapper.applyOverrideConfiguration(configuration);
            return contextThemeWrapper;
        }
        SubscriptionInfo subscriptionInfo = this.subscriptions.get(Integer.valueOf(i));
        if (subscriptionInfo == null) {
            return context;
        }
        Companion companion2 = Companion;
        int mcc = subscriptionInfo.getMcc();
        int mnc = subscriptionInfo.getMnc();
        companion2.getClass();
        Configuration configuration2 = new Configuration();
        configuration2.mcc = mcc;
        configuration2.mnc = mnc;
        ContextThemeWrapper contextThemeWrapper2 = new ContextThemeWrapper(context, context.getTheme());
        contextThemeWrapper2.applyOverrideConfiguration(configuration2);
        return contextThemeWrapper2;
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void onDemoModeFinished() {
        this.demoMcc = null;
        this.demoMnc = null;
    }
}
