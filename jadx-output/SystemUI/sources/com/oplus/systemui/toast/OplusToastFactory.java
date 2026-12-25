package com.oplus.systemui.toast;

import android.content.Context;
import android.view.LayoutInflater;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.plugins.Plugin;
import com.android.systemui.plugins.PluginListener;
import com.android.systemui.plugins.PluginManager;
import com.android.systemui.plugins.ToastPlugin;
import com.oplus.systemui.common.helper.ResponsiveUIModelHelper;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusToastFactory implements Dumpable {
    public ToastPlugin mPlugin;
    public final OplusToastBlurHelper mToastBlurHelper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.toast.OplusToastFactory$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements PluginListener {
        public /* synthetic */ OplusToastFactory this$0;

        @Override // com.android.systemui.plugins.PluginListener
        public final void onPluginConnected(Plugin plugin, Context context) {
            this.this$0.mPlugin = (ToastPlugin) plugin;
        }

        @Override // com.android.systemui.plugins.PluginListener
        public final void onPluginDisconnected(Plugin plugin) {
            OplusToastFactory oplusToastFactory = this.this$0;
            if (((ToastPlugin) plugin).equals(oplusToastFactory.mPlugin)) {
                oplusToastFactory.mPlugin = null;
            }
        }
    }

    public OplusToastFactory(LayoutInflater layoutInflater, PluginManager pluginManager, DumpManager dumpManager, OplusToastBlurHelper oplusToastBlurHelper) {
        this.mToastBlurHelper = oplusToastBlurHelper;
        dumpManager.registerDumpable("OplusToastFactory", this);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        pluginManager.addPluginListener(anonymousClass1, ToastPlugin.class, false);
    }

    public final OplusSystemUIToast createToast(Context context, CharSequence charSequence, String str, int i, int i2, ResponsiveUIModelHelper responsiveUIModelHelper) {
        if (this.mPlugin != null) {
            LayoutInflater.from(context);
            return new OplusSystemUIToast(context, charSequence, this.mPlugin.createToast(charSequence, str, i), str, i, i2, responsiveUIModelHelper, this.mToastBlurHelper);
        }
        LayoutInflater.from(context);
        return new OplusSystemUIToast(context, charSequence, null, str, i, i2, responsiveUIModelHelper, this.mToastBlurHelper);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("OplusToastFactory:", "    mAttachedPlugin=", printWriter);
        sbM.append(this.mPlugin);
        printWriter.println(sbM.toString());
    }
}
