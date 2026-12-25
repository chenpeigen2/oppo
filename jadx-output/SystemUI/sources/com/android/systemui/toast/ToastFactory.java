package com.android.systemui.toast;

import android.content.Context;
import android.view.LayoutInflater;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.plugins.Plugin;
import com.android.systemui.plugins.PluginListener;
import com.android.systemui.plugins.PluginManager;
import com.android.systemui.plugins.ToastPlugin;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class ToastFactory implements Dumpable {
    public ToastPlugin mPlugin;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.toast.ToastFactory$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements PluginListener {
        public /* synthetic */ ToastFactory this$0;

        @Override // com.android.systemui.plugins.PluginListener
        public final void onPluginConnected(Plugin plugin, Context context) {
            this.this$0.mPlugin = (ToastPlugin) plugin;
        }

        @Override // com.android.systemui.plugins.PluginListener
        public final void onPluginDisconnected(Plugin plugin) {
            ToastFactory toastFactory = this.this$0;
            if (((ToastPlugin) plugin).equals(toastFactory.mPlugin)) {
                toastFactory.mPlugin = null;
            }
        }
    }

    public ToastFactory(PluginManager pluginManager, DumpManager dumpManager) {
        dumpManager.registerDumpable("ToastFactory", this);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        pluginManager.addPluginListener(anonymousClass1, ToastPlugin.class, false);
    }

    public final SystemUIToast createToast(Context context, Context context2, CharSequence charSequence, String str, int i, int i2) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context2);
        ToastPlugin toastPlugin = this.mPlugin;
        return toastPlugin != null ? new SystemUIToast(layoutInflaterFrom, context, context2, charSequence, toastPlugin.createToast(charSequence, str, i), str, i, i2) : new SystemUIToast(layoutInflaterFrom, context, context2, charSequence, null, str, i, i2);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("ToastFactory:", "    mAttachedPlugin=", printWriter);
        sbM.append(this.mPlugin);
        printWriter.println(sbM.toString());
    }
}
